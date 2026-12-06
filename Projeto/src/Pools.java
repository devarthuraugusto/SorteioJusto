import com.devarthuraugusto.sorteiotimes.model.Atleta;
import com.devarthuraugusto.sorteiotimes.model.AtletaRankeado;

import java.util.ArrayList;
import java.util.List;

public class Pools {
    private List<Atleta> poolAtletas;

    public Pools() {
        this.poolAtletas = new ArrayList<>(List.of(
            new AtletaRankeado("Brenin", "A"),
            new AtletaRankeado("Ramon", "B"),
            new AtletaRankeado("Mais Negro", "C"),
            new AtletaRankeado("Kaiadas", "C"),
            new AtletaRankeado("China", "C"),
            new AtletaRankeado("Guimas", "D"),
            new AtletaRankeado("Lukinha", "A"),
            new AtletaRankeado("Inácio", "B"),
            new AtletaRankeado("Leandro", "C"),
            new AtletaRankeado("Christovam", "C"),
            new AtletaRankeado("Zigão Roxo", "C"),
            new AtletaRankeado("Pepe", "D"),
            new AtletaRankeado("Allan", "A"),
            new AtletaRankeado("Pradin", "B"),
            new AtletaRankeado("Ítalo", "C"),
            new AtletaRankeado("Anthony", "C"),
            new AtletaRankeado("Lopes", "C"),
            new AtletaRankeado("Lucas Gomes", "D"),
            new AtletaRankeado("Samuel", "A"),
            new AtletaRankeado("Tiago", "B"),
            new AtletaRankeado("Lázaro", "C"),
            new AtletaRankeado("Victor", "C"),
            new AtletaRankeado("K1", "C"),
            new AtletaRankeado("Gogo", "D"),
            new AtletaRankeado("Padilha", "A"),
            new AtletaRankeado("Barbosa", "B"),
            new AtletaRankeado("Ricarte", "B"),
            new AtletaRankeado("algue", "C"),
            new AtletaRankeado("Henry", "C"),
            new AtletaRankeado("Kayke", "D"),
            new AtletaRankeado("Taioba", "B"),
            new AtletaRankeado("Cauã 2", "B"),
            new AtletaRankeado("Fábio", "B"),
            new AtletaRankeado("Cauã 1", "C"),
            new AtletaRankeado("Ramon 212", "C"),
            new AtletaRankeado("Gustavo", "D")
        ));
    }

    public List<Atleta> getPoolAtletas() {
        return poolAtletas;
    }
}
