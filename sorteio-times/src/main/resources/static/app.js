const form = document.querySelector('#sorteio');
const fields = document.querySelector('#campos');
const mode = document.querySelector('#modo');
const players = document.querySelector('#atletas');
const rowTemplate = document.querySelector('#atleta');
const error = document.querySelector('#erro');
const status = document.querySelector('#status');
const teams = document.querySelector('#times');
const submit = document.querySelector('#sortear');
let nextPlayer = 1;

function updateMode() {
  const ranked = mode.value === 'RANKEADO';
  document.querySelector('#modo-ajuda').textContent = ranked
    ? 'Use ranks de A a D para equilibrar os times pelo coeficiente de rendimento (CIR).'
    : 'Os atletas são embaralhados e distribuídos entre os times.';
  for (const rank of players.querySelectorAll('.rank')) {
    rank.hidden = !ranked;
    rank.required = ranked;
  }
}

function addPlayer(focus = true) {
  const row = rowTemplate.content.firstElementChild.cloneNode(true);
  const name = row.querySelector('.nome');
  const rank = row.querySelector('.rank');
  const remove = row.querySelector('.remove');
  const number = nextPlayer++;
  name.setAttribute('aria-label', `Nome do atleta ${number}`);
  rank.setAttribute('aria-label', `Rank do atleta ${number}`);
  remove.setAttribute('aria-label', `Remover atleta ${number}`);
  remove.addEventListener('click', () => {
    const next = (row.nextElementSibling ?? row.previousElementSibling)?.querySelector('.nome');
    row.remove();
    (next ?? document.querySelector('#adicionar')).focus();
  });
  players.append(row);
  updateMode();
  if (focus) name.focus();
}

function showTeams(result) {
  const cards = result.map(team => {
    const card = document.createElement('article');
    const heading = document.createElement('h3');
    heading.textContent = team.nome;
    card.append(heading);

    if (team.cirTotal !== null) {
      const cir = document.createElement('p');
      cir.className = 'cir';
      cir.textContent = `CIR total ${team.cirTotal}`;
      card.append(cir);
    }

    const list = document.createElement('ul');
    for (const player of team.atletas) {
      const item = document.createElement('li');
      item.textContent = player.rank ? `${player.nome} · Rank ${player.rank}` : player.nome;
      list.append(item);
    }
    card.append(list);
    return card;
  });
  teams.replaceChildren(...cards);
  status.textContent = `${result.length} times sorteados.`;
}

mode.addEventListener('change', updateMode);
document.querySelector('#adicionar').addEventListener('click', () => addPlayer());
addPlayer(false);
addPlayer(false);

form.addEventListener('submit', async event => {
  event.preventDefault();
  error.hidden = true;
  const request = {
    modo: mode.value,
    quantidadeTimes: document.querySelector('#quantidade').valueAsNumber,
    atletas: Array.from(players.children, row => ({
      nome: row.querySelector('.nome').value.trim(),
      rank: mode.value === 'RANKEADO' ? row.querySelector('.rank').value : null,
    })),
  };

  fields.disabled = true;
  submit.textContent = 'Sorteando…';
  try {
    const response = await fetch('/api/sorteios', {
      method: 'POST',
      headers: {'Content-Type': 'application/json'},
      body: JSON.stringify(request),
    });
    const result = await response.json();
    if (!response.ok) {
      error.textContent = result.mensagem ?? 'O sorteio falhou. Tente novamente.';
      error.hidden = false;
      return;
    }
    showTeams(result.times);
  } catch {
    error.textContent = 'Não foi possível receber o resultado. Tente novamente.';
    error.hidden = false;
  } finally {
    fields.disabled = false;
    submit.textContent = 'Sortear times';
    submit.focus();
  }
});
