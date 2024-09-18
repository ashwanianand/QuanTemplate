package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import com.energygamessolver.translator.GameTranslator;
import com.utils.GraphsUtils;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.javatuples.Triplet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.*;

public class TranslationTests {
    @Test
    void testCorrectTranslation() {

        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/sampleFileCorrect.mpg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);

        EnergyGameGraph energyGameGraph = new GraphsUtils().getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        EnergyGameGraph expectedGraph = EnergyGameGraph.builderWithEdgesList()
                .vertices(new HashSet<>(Set.of(0, 1, 2, 3, 4)))
                .ownership(new HashMap<>(Map.of(0, Player.MAX,
                        1, Player.MIN,
                        2, Player.MAX,
                        3, Player.MIN,
                        4, Player.MAX)))
                .edges(new ArrayList<>(List.of(new Triplet<>(1, 1, 0),
                        new Triplet<>(2, 1, -1),
                        new Triplet<>(2, 3, 2),
                        new Triplet<>(3, 2, 3),
                        new Triplet<>(3, 4, -4),
                        new Triplet<>(4, 1, -5))))
                .build();


        assertEquals(expectedGraph.getVertices(), energyGameGraph.getVertices(), "The number of vertices should be 4");
        assertEquals(expectedGraph.getOutNeighbors(0), energyGameGraph.getOutNeighbors(0), "The out neighbors of 0 should be equal");
        assertEquals(expectedGraph.getOutNeighbors(1), energyGameGraph.getOutNeighbors(1), "The out neighbors of 1 should be equal");
        assertEquals(expectedGraph.getOutNeighbors(2), energyGameGraph.getOutNeighbors(2), "The out neighbors of 2 should be equal");
        assertEquals(expectedGraph.getOutNeighbors(3), energyGameGraph.getOutNeighbors(3), "The out neighbors of 3 should be equal");
        assertEquals(expectedGraph.getOutNeighbors(4), energyGameGraph.getOutNeighbors(4), "The out neighbors of 4 should be equal");

        assertEquals(expectedGraph.getIncomingEdges(), energyGameGraph.getIncomingEdges(), "The in neighbors should be equal");
        assertEquals(expectedGraph.getOwner(0), energyGameGraph.getOwner(0), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(1), energyGameGraph.getOwner(1), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(2), energyGameGraph.getOwner(2), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(3), energyGameGraph.getOwner(3), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(4), energyGameGraph.getOwner(4), "The ownership should be equal");

    }
}
