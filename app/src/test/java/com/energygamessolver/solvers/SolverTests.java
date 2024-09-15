/*
 * SolverTests
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver.solvers;


import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.translator.EnergyGameTranslator;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class SolverTests {

    @Test
    void testStandardEnergySolverConstructor() {

        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(Player.MIN);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addEdge(0, 1, -1);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(1, 0, 2);
        energyGameGraph.addEdge(1, 1, 0);
        energyGameGraph.addEdge(2, 0, 2);
        energyGameGraph.addEdge(2, 2, -1);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        assertNotNull(solver, "solver should be created");
    }

    @Test
    void testStandardEnergySolverValues() {
        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(Player.MIN);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addVertex(Player.MAX);
        energyGameGraph.addEdge(0, 1, -1);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(1, 0, 2);
        energyGameGraph.addEdge(1, 1, 0);
        energyGameGraph.addEdge(2, 0, 2);
        energyGameGraph.addEdge(2, 2, -1);
    }

    @Test
    void testEnergySolversEquivalence() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/sampleFileCorrect.mpg");
            System.out.println("File found");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        EnergyGameGraph gameGraph = new EnergyGameTranslator().translateEnergyGame(input);
        System.out.println("graph created");

        StandardEnergySolver solver = new StandardEnergySolver(gameGraph);
        System.out.println("standard");

        PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(gameGraph);
        System.out.println("permissive");
        assert solver.solveForPlayer(Player.MIN).equals(permissiveEnergySolver.solveForPlayer(Player.MIN));
        System.out.println("asserted");
        assert solver.solveForPlayer(Player.MAX).equals(permissiveEnergySolver.solveForPlayer(Player.MAX));
        System.out.println("asserted");

        System.out.println("done");

    }

}
