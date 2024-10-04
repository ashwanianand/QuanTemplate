/*
 * SolverTests
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver.solvers;


import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.games.ParityGameGraph;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import com.energygamessolver.translator.GameTranslator;
import com.utils.GraphsUtils;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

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
    @Test
    void testEnergySolvers() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemoryBefore = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Used Memory before " + usedMemoryBefore);
        CharStream input = null;
        try {
//            input = CharStreams.fromFileName("src/test/resources/energyGame.epg"); //HUGE FILE
            input = CharStreams.fromFileName("src/test/resources/sampleFileCorrect.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> gameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);

        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(gameGraph, 0);
        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);

        long usedMemoryAfterStandardComputation = runtime.totalMemory() - runtime.freeMemory();

        System.out.println("Memory increased:" + (usedMemoryAfterStandardComputation - usedMemoryBefore));

        PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(energyGameGraph);
        assertEquals(solver.solveForPlayer(Player.MIN), permissiveEnergySolver.solveForPlayer(Player.MIN));
        assertEquals(solver.solveForPlayer(Player.MAX), permissiveEnergySolver.solveForPlayer(Player.MAX));
        long usedMemoryAfter = runtime.totalMemory() - runtime.freeMemory();
        System.out.println("Memory increased:" + (usedMemoryAfter - usedMemoryAfterStandardComputation));
    }

    @Test
    void testEnergySolversEquivalence() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/sampleFileCorrect.epg");
            System.out.println("File found");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);

        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);


        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);


        PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(energyGameGraph);
        assert solver.solveForPlayer(Player.MIN).equals(permissiveEnergySolver.solveForPlayer(Player.MIN));
        assert solver.solveForPlayer(Player.MAX).equals(permissiveEnergySolver.solveForPlayer(Player.MAX));
    }

    @Test
    void testStandardEnergyParitySolver() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/simpleEnergyParity.epg");
            System.out.println("File found");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyParityGameGraph energyParityGameGraph = GraphsUtils.getEnergyParityGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        StandardEnergyParitySolver solver = new StandardEnergyParitySolver(energyParityGameGraph);
        assertEquals(solver.solveForPlayer(Player.MIN), new HashSet<>(Set.of(1,2)), "Solutions should be same");
    }

    @Test
    void testSimplerEnergyParity() {
        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(1, Player.MIN);
        energyGameGraph.addVertex(2, Player.MIN);
        energyGameGraph.addEdge(1, 1, -18);
        energyGameGraph.addEdge(1, 2, 9);
        energyGameGraph.addEdge(2, 1, 0);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        assertEquals(solver.solveForPlayer(Player.MIN), new HashSet<>(Set.of(1, 2)), "Solutions should be same");
    }

//    @Test
//    void testParityTemplateFinder() {
//
//        ParityGameGraph parityGameGraph = new ParityGameGraph();
//        parityGameGraph.addVertex(0, 0, Player.MAX);
//        parityGameGraph.addVertex(1, 1, Player.MIN);
//        parityGameGraph.addVertex(2, 0, Player.MAX);
//        parityGameGraph.addEdge(0, 1);
//        parityGameGraph.addEdge(1, 0);
//        parityGameGraph.addEdge(1, 1);
//
//        ParityTemplateFinder finder = new ParityTemplateFinder(parityGameGraph);
//        finder.findStrategyTemplate();
//
//    }

    @Test
    void testEnergyEdgeDeletion() {
        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(0, Player.MIN);
        energyGameGraph.addVertex(1, Player.MAX);
        energyGameGraph.addVertex(2, Player.MAX);
        energyGameGraph.addVertex(3, Player.MIN);
        energyGameGraph.addEdge(0, 0, 0);
        energyGameGraph.addEdge(0, 1, -1);
        energyGameGraph.addEdge(0, 2, -1);
        energyGameGraph.addEdge(1, 0, 1);
        energyGameGraph.addEdge(1, 1, 0);
        energyGameGraph.addEdge(2, 0, 1);
        energyGameGraph.addEdge(2, 2, 0);
        energyGameGraph.addEdge(3, 0, 0);

        PermissiveEnergySolver solver = new PermissiveEnergySolver(energyGameGraph);
        assertEquals(solver.solveForPlayer(Player.MIN), new HashSet<>(Set.of(0, 1, 2, 3)), "Solutions should be same");
        System.out.println(solver.getPermissiveEnergyStrategy());
        solver.updateMeasuresForMinEdgeDeletion(0, 0);
        assertEquals(solver.solveForPlayer(Player.MIN), new HashSet<>(Set.of(0, 1, 2, 3)), "Solutions should be same");
        System.out.println(solver.getPermissiveEnergyStrategy());
    }

    @Test
    void testSolverWithDeadEnd() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/synthcompEdgeDeleted.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);

        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        solver.solveForPlayer(Player.MIN);
//        assertDoesNotThrow(() -> solver.solveForPlayer(Player.MIN));
//        assertFalse(solver.getWinningRegion(Player.MIN).contains(1), "1 should not be in the winning region");

    }
}
