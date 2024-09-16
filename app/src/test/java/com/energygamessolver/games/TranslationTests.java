package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.translator.GeneralizedGameTranslator;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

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
        GeneralizedGameGraph gameGraph = new GeneralizedGameTranslator().translateGeneralizedGame(input);

        EnergyGameGraph energyGameGraph = gameGraph.getEnergyGameGraph(0);

        EnergyGameGraph expectedGraph = new EnergyGameGraph();
        expectedGraph.addVertex(Player.MAX);
        expectedGraph.addVertex(Player.MIN);
        expectedGraph.addVertex(Player.MAX);
        expectedGraph.addVertex(Player.MIN);
        expectedGraph.addVertex(Player.MAX);

        expectedGraph.addEdge(1, 1, 0);
        expectedGraph.addEdge(2, 1, -1);
        expectedGraph.addEdge(2, 3, 2);
        expectedGraph.addEdge(3, 2, 3);
        expectedGraph.addEdge(3, 4, -4);
        expectedGraph.addEdge(4, 1, -5);

        assertEquals(expectedGraph.numVertices, energyGameGraph.numVertices, "The number of vertices should be 600");
        assertEquals(expectedGraph.outNeighbors, energyGameGraph.outNeighbors, "The out neighbors should be equal");
        assertEquals(expectedGraph.inNeighbors, energyGameGraph.inNeighbors, "The in neighbors should be equal");
        assertEquals(expectedGraph.getOwner(0), energyGameGraph.getOwner(0), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(1), energyGameGraph.getOwner(1), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(2), energyGameGraph.getOwner(2), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(3), energyGameGraph.getOwner(3), "The ownership should be equal");
        assertEquals(expectedGraph.getOwner(4), energyGameGraph.getOwner(4), "The ownership should be equal");

    }
}
