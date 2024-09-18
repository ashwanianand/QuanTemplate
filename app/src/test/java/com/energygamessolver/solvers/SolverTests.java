/*
 * SolverTests
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver.solvers;


import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import com.energygamessolver.translator.GameTranslator;
import com.utils.GraphsUtils;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class SolverTests {

    @Test
    void testStandardEnergySolverConstructor() {

        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(0, Player.MIN);
        energyGameGraph.addVertex(2, Player.MAX);
        energyGameGraph.addVertex(3, Player.MAX);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(0, 3, -1);
        energyGameGraph.addEdge(2, 0, 2);
        energyGameGraph.addEdge(2, 3, 0);
        energyGameGraph.addEdge(3, 0, 2);
        energyGameGraph.addEdge(3, 2, -1);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        assertNotNull(solver, "solver should be created");
    }
//
//    @Test
//    void testStandardEnergySolverValues() {
//        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
//        energyGameGraph.addVertex(0, Player.MIN);
//        energyGameGraph.addVertex(2, Player.MAX);
//        energyGameGraph.addVertex(3, Player.MAX);
//        energyGameGraph.addEdge(0, 2, -1);
//        energyGameGraph.addEdge(0, 3, -1);
//        energyGameGraph.addEdge(2, 0, 2);
//        energyGameGraph.addEdge(2, 3, 0);
//        energyGameGraph.addEdge(3, 0, 2);
//        energyGameGraph.addEdge(3, 2, -1);
//    }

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
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);


        System.out.println("multi graph created");
        System.out.println(multiGameGraph);
        EnergyGameGraph energyGameGraph = new GraphsUtils().getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        System.out.println("graph created");

        System.out.println(energyGameGraph);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        System.out.println("standard");


        PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(energyGameGraph);
        System.out.println("permissive");
        System.out.println("standard solving");
        System.out.println(solver.solveForPlayer(Player.MIN));
        System.out.println("permissive solving");
        System.out.println(solver.solveForPlayer(Player.MIN));
        assert solver.solveForPlayer(Player.MIN).equals(permissiveEnergySolver.solveForPlayer(Player.MIN));
        System.out.println("asserted");
        assert solver.solveForPlayer(Player.MAX).equals(permissiveEnergySolver.solveForPlayer(Player.MAX));
        System.out.println("asserted");

        System.out.println("done");

    }

}
