import com.devarthuraugusto.sorteiotimes.model.Atleta;
import com.devarthuraugusto.sorteiotimes.model.AtletaRankeado;
import com.devarthuraugusto.sorteiotimes.model.ERank;
import com.devarthuraugusto.sorteiotimes.model.Pelada;
import com.devarthuraugusto.sorteiotimes.model.PeladaJusta;
import com.devarthuraugusto.sorteiotimes.model.PeladaRandom;
import com.devarthuraugusto.sorteiotimes.model.Time;

import java.util.Locale;

public class SjApplication {

    public void cabecalho(){IO.println("SORTEIO JUSTO");}

    public void interacaoAtleta(int i){
        IO.println(String.format("Adicione o atleta nº%s",i+1));
    }


    public int menu(){
        cabecalho();
        IO.println("===========================");
        IO.println("1 - Nova pelada");
        IO.println("2 - Adicionar Times na Pelada");
        IO.println("3 - Adicionar Atletas na Pelada");
        IO.println("0 - Sair");
        return lerNumero("Digite sua opção: ");
    }

    public Pelada tipoPelada(){
        int escolha = lerNumero("""
                Escolha o tipo de pelada:
                1:Pelada com sorteio aleatório
                2:Pelada com sorteio por rank\n""");
        if(escolha == 1){
            IO.println("Pelada criada com sucesso!");
            return new PeladaRandom();
        }
        else{
            IO.println("Pelada criada com sucesso!");
            return new PeladaJusta();
        }

    }

    public void fazerSorteio(Pelada atual){
        atual.sortear();
        IO.println(atual.toString());
    }


    void limparTela() {
        IO.print("\033[H\033[2J");
    }

    void pausa(){
        IO.readln("Digite <ENTER> para continuar");
        limparTela();
    }

    int lerNumero(String mensagem){
        return Integer.parseInt(IO.readln(mensagem));
    }

    void adicionarTimesNaPelada(Pelada atual){
        int quantidade = lerNumero("Quantos times vão jogar?");

        for(int i = 0; i<+ quantidade; i++){
            atual.adicionarTime(new Time(String.format("Time %s", i+1)));
        }
        IO.println(String.format("Foram adicionados %d times.", atual.qtdeTimes()));
    }

    void adicionarAtletasNaPelada(Pelada peladaAtual){
        int quantidade = lerNumero("Quantos atletas vão jogar?");

        if(peladaAtual.ehRankeada()){
            for (int i = 0; i < quantidade; i++){
                interacaoAtleta(i);
                String nome = IO.readln("Insira o nome do atleta: ");
                String rank = IO.readln("Insira o rank do atleta, de A até D: ").toUpperCase().trim();
                try {
                peladaAtual.adicionarAtleta(new AtletaRankeado(nome, ERank.valueOf(rank)));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                limparTela();
            }
        } else {
            for (int i = 0; i < quantidade; i++){
                interacaoAtleta(i);
                String nome = IO.readln("Insira o nome do atleta: ");
                try {
                peladaAtual.adicionarAtleta(new Atleta(nome));
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
                limparTela();
            }
        }
    }

    void main(){
        int opcao;
        Pelada atual = tipoPelada();
        do {
            opcao = menu();
            switch (opcao) {
                case 1 -> atual =tipoPelada();
                case 2 -> adicionarTimesNaPelada(atual);
                case 3 -> adicionarAtletasNaPelada(atual);
                case 4 -> fazerSorteio(atual);
                case 0 -> IO.println("Encerrando!");
                default -> IO.println("Opção inválida");
            }
            pausa();
        } while (opcao != 0);
    }
}

