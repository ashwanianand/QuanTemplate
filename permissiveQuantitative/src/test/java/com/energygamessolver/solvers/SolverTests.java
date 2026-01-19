/*
 * SolverTests
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver.solvers;


import com.energygamessolver.Player;
import com.energygamessolver.PermissiveQuantitative;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.games.ParityGameGraph;
import com.energygamessolver.games.graphs.MultiLabelledGameGraph;
import com.energygamessolver.templates.CoLive;
import com.energygamessolver.templates.Unsafe;
import com.energygamessolver.translator.GameTranslator;
import com.utils.GraphsUtils;
import com.utils.SolverUtils;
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
    void testEnergySolversEquivalenceFromEnergyParityGames() {
        EnergyParityGameGraph energyParityGameGraph = new EnergyParityGameGraph();
        energyParityGameGraph.addVertex(0, 0, Player.MAX);
        energyParityGameGraph.addVertex(1, 1, Player.MIN);
        energyParityGameGraph.addVertex(2, 0, Player.MIN);
        energyParityGameGraph.addVertex(3, 1, Player.MIN);
        energyParityGameGraph.addVertex(4, 0, Player.MAX);

        energyParityGameGraph.addEdge(0, 0, 0);
        energyParityGameGraph.addEdge(0, 1, 0);
        energyParityGameGraph.addEdge(1, 0, 0);
        energyParityGameGraph.addEdge(1, 2, 0);
        energyParityGameGraph.addEdge(2, 1, 0);
        energyParityGameGraph.addEdge(2, 2, 0);
        energyParityGameGraph.addEdge(2, 3, 0);
        energyParityGameGraph.addEdge(3, 2, 0);
        energyParityGameGraph.addEdge(3, 4, 0);
        energyParityGameGraph.addEdge(4, 3, 0);
        energyParityGameGraph.addEdge(4, 4, -1);

        EnergyGameGraph energyGameGraph2 = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0);
        PermissiveEnergySolver permissiveEnergySolver2 = new PermissiveEnergySolver(energyGameGraph2);
        HashSet<Integer> winningRegion = permissiveEnergySolver2.solveForPlayer(Player.MIN);
        assertEquals(winningRegion, new HashSet<>(Set.of(0, 1, 2, 3)));
    }

    @Test
    void testEnergySolversEquivalenceOnAnotherGame() {
        EnergyGameGraph energyGameGraph = new EnergyGameGraph();
        energyGameGraph.addVertex(0, Player.MAX);
        energyGameGraph.addVertex(1, Player.MIN);
        energyGameGraph.addVertex(2, Player.MAX);
//        energyGameGraph.addVertex(3, Player.MAX);
//        energyGameGraph.addVertex(4, Player.MAX);
//        energyGameGraph.addVertex(5, Player.MAX);

        energyGameGraph.addEdge(0, 1, -3);
        energyGameGraph.addEdge(1, 2, 1);
        energyGameGraph.addEdge(2, 0, 1);
//        energyGameGraph.addEdge(3, 1, -2);
//        energyGameGraph.addEdge(4, 1, -2);
//        energyGameGraph.addEdge(5, 1, -2);

        StandardEnergySolver solver = new StandardEnergySolver(energyGameGraph);
        PermissiveEnergySolver permissiveEnergySolver = new PermissiveEnergySolver(energyGameGraph);
        HashSet<Integer> winningRegion = solver.solveForPlayer(Player.MIN);
        HashSet<Integer> permissiveWinningRegion = permissiveEnergySolver.solveForPlayer(Player.MIN);
        System.out.println(permissiveEnergySolver.getPermissiveProgressMeasure());

        assertEquals(winningRegion, permissiveWinningRegion);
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
        assertEquals(solver.solveForPlayer(Player.MIN), permissiveEnergySolver.solveForPlayer(Player.MIN));
        assertEquals(solver.solveForPlayer(Player.MAX), permissiveEnergySolver.solveForPlayer(Player.MAX));
        assertTrue(solver.getPermissiveEnergyStrategy().isSameAs(permissiveEnergySolver.getPermissiveEnergyStrategy()));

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
        solver.updateMeasuresForMinEdgeDeletion(0, 0);
        assertEquals(solver.solveForPlayer(Player.MIN), new HashSet<>(Set.of(0, 1, 2, 3)), "Solutions should be same");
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


    @Test
    void testCoBuechiSolver() {
        EnergyParityGameGraph energyParityGameGraph = new EnergyParityGameGraph();
        energyParityGameGraph.addVertex(0, 0, Player.MAX);
        energyParityGameGraph.addVertex(1, 1, Player.MIN);
        energyParityGameGraph.addVertex(2, 0, Player.MIN);

        energyParityGameGraph.addEdge(0, 0, 0);
        energyParityGameGraph.addEdge(0, 1, 0);
        energyParityGameGraph.addEdge(1, 0, 0);
        energyParityGameGraph.addEdge(1, 2, 0);
        energyParityGameGraph.addEdge(2, 1, 0);
        energyParityGameGraph.addEdge(2, 2, 0);


        CoLive<Integer> coLive = new CoLive<>();
        coLive.addEdge(1, 0);
        coLive.addEdge(2, 1);

        assertEquals(SolverUtils.getCoBuechiWinningRegion(energyParityGameGraph, Player.MIN), new HashSet<>(Set.of(0, 1, 2)));
        assertEquals(SolverUtils.solveCoBuechi(energyParityGameGraph).getValue0(), new HashSet<>(Set.of(0, 1, 2)));
        assertTrue(SolverUtils.solveCoBuechi(energyParityGameGraph).getValue1().isEmpty());
        assertTrue(SolverUtils.solveCoBuechi(energyParityGameGraph).getValue2().contains(1, 0));
        assertTrue(SolverUtils.solveCoBuechi(energyParityGameGraph).getValue2().contains(2, 1));
    }

    @Test
    void testStandardMeanpayoffCoBuechiSolver() {

        EnergyParityGameGraph energyParityGameGraph = new EnergyParityGameGraph();
        energyParityGameGraph.addVertex(0, 0, Player.MAX);
        energyParityGameGraph.addVertex(1, 1, Player.MIN);
        energyParityGameGraph.addVertex(2, 0, Player.MIN);
        energyParityGameGraph.addVertex(3, 1, Player.MIN);
        energyParityGameGraph.addVertex(4, 0, Player.MAX);

        energyParityGameGraph.addEdge(0, 0, 0);
        energyParityGameGraph.addEdge(0, 1, 0);
        energyParityGameGraph.addEdge(1, 0, 0);
        energyParityGameGraph.addEdge(1, 2, 0);
        energyParityGameGraph.addEdge(2, 1, 0);
        energyParityGameGraph.addEdge(2, 2, 0);
        energyParityGameGraph.addEdge(2, 3, 0);
        energyParityGameGraph.addEdge(3, 2, 0);
        energyParityGameGraph.addEdge(3, 4, 0);
        energyParityGameGraph.addEdge(4, 3, 0);
        energyParityGameGraph.addEdge(4, 4, -1);

        StandardMeanpayoffCoBuechiSolver solver = new StandardMeanpayoffCoBuechiSolver(energyParityGameGraph);
        assertEquals(solver.getWinningRegion(Player.MIN), new HashSet<>(Set.of(0, 1, 2, 3)));

    }

    @Test
    void testIncompleteMeanpayoffCoBuechiSolverSimple() {

        EnergyParityGameGraph energyParityGameGraph = new EnergyParityGameGraph();
        energyParityGameGraph.addVertex(0, 0, Player.MAX);
        energyParityGameGraph.addVertex(1, 1, Player.MIN);
        energyParityGameGraph.addVertex(2, 0, Player.MIN);

        energyParityGameGraph.addEdge(0, 0, 0);
        energyParityGameGraph.addEdge(0, 1, 0);
        energyParityGameGraph.addEdge(1, 0, 0);
        energyParityGameGraph.addEdge(1, 2, -1);
        energyParityGameGraph.addEdge(2, 1, 0);
        energyParityGameGraph.addEdge(2, 2, 0);

        IncompleteMeanpayoffCoBuechiSolver solver = new IncompleteMeanpayoffCoBuechiSolver(energyParityGameGraph);
        assertEquals(solver.getMinWinningRegion(), new HashSet<>(Set.of(0, 1, 2)));
    }

    @Test
    void testIncompleteMeanpayoffCoBuechiSolver() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/bigEnergy.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);
        EnergyParityGameGraph energyParityGameGraph = GraphsUtils.getEnergyParityGameFromEnergyGame(energyGameGraph, 50);

        IncompleteMeanpayoffCoBuechiSolver solver = new IncompleteMeanpayoffCoBuechiSolver(energyParityGameGraph);
        StandardMeanpayoffCoBuechiSolver standardSolver = new StandardMeanpayoffCoBuechiSolver(energyParityGameGraph);
        assertEquals(solver.getMinWinningRegion(), standardSolver.getWinningRegion(Player.MIN));
    }

    @Test
    void testIncompleteMeanpayoffCoBuechiSolverIncomplete() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/EnemeyModule.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }
        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);
        EnergyParityGameGraph energyParityGameGraph = GraphsUtils.getEnergyParityGameFromEnergyGame(energyGameGraph, 50);


        StandardEnergySolver energySolver = new StandardEnergySolver(energyGameGraph);
        IncompleteMeanpayoffCoBuechiSolver solver = new IncompleteMeanpayoffCoBuechiSolver(energyParityGameGraph);
        StandardMeanpayoffCoBuechiSolver standardSolver = new StandardMeanpayoffCoBuechiSolver(energyParityGameGraph);
        HashSet<Integer> winningRegion = solver.getMinWinningRegion();
        HashSet<Integer> standardWinningRegion = standardSolver.getWinningRegion(Player.MIN);
        assertEquals(winningRegion, standardWinningRegion);
    }

    @Test
    void testIncompleteMeanpayoffCoBuechiSolverSound() {
        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/Gamemodule.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }

        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);
        EnergyParityGameGraph energyParityGameGraph = GraphsUtils.getEnergyParityGameFromEnergyGame(energyGameGraph, 50);

        System.out.println("Game translated with size " + energyParityGameGraph.getVertices().size());
        StandardEnergySolver energySolver = new StandardEnergySolver(energyGameGraph);
        System.out.println("Energy solver created");
        IncompleteMeanpayoffCoBuechiSolver solver = new IncompleteMeanpayoffCoBuechiSolver(energyParityGameGraph);
        System.out.println("Solver created");
        StandardMeanpayoffCoBuechiSolver standardSolver = new StandardMeanpayoffCoBuechiSolver(energyParityGameGraph);
        System.out.println("Standard solver created");
        IncompleteMeanpayoffCoBuechiSolver solver2 = new IncompleteMeanpayoffCoBuechiSolver(energyParityGameGraph);
        System.out.println("Permissive Solver created");
        HashSet<Integer> winningRegion = solver.getMinWinningRegion();
        System.out.println("Winning region found");
        HashSet<Integer> permissiveWinningRegion = solver2.getMinWinningRegion();
        System.out.println("Permissive winning region found");
        HashSet<Integer> standardWinningRegion = standardSolver.getWinningRegion(Player.MIN);
        System.out.println("Standard winning region found");
        assertEquals(winningRegion, standardWinningRegion);
        System.out.println("test done");
    }

    @Test
    void testIncrementalComparision() {

        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/Gamemodule.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }

        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        PermissiveQuantitative.checkIncremental(energyGameGraph, 2, 4F);


    }

    @Test
    void testIncrementalComparisionMid() {

        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/MusicAppFeedback.tlsf.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }

        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        PermissiveQuantitative.checkIncremental(energyGameGraph, 5, 0.5F);


    }

    @Test
    void testIncrementalComparisionBig() {

        CharStream input = null;
        try {
            input = CharStreams.fromFileName("src/test/resources/7707game.epg");
        } catch (IOException e) {
            // Handle the exception here
            System.out.println("File not found");
            e.printStackTrace();
        }

        MultiLabelledGameGraph<Integer, Integer> multiGameGraph = (MultiLabelledGameGraph<Integer, Integer>) new GameTranslator().translateMultiLabelledGameGraph(input);
        EnergyGameGraph energyGameGraph = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(multiGameGraph, 0);

        PermissiveQuantitative.checkIncremental(energyGameGraph, 5, 0.5F);


    }
}
