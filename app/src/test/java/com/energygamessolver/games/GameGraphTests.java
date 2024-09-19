
package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.utils.GraphsUtils;
import org.javatuples.Triplet;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class GameGraphTests {

    @Test
    void testEnergyGameGraphConstructor() {
        EnergyGameGraph energyGameGraph = EnergyGameGraph.builderWithEdgesList()
                .vertices(new HashSet<>(List.of(0, 1, 2)))
                .ownership(new HashMap<>(Map.of(0, Player.MIN, 1, Player.MAX, 2, Player.MAX)))
                .edges(new ArrayList<>(List.of(new Triplet<>(0, 1, -1),
                        new Triplet<>(0, 2, -1),
                        new Triplet<>(1, 0, 2),
                        new Triplet<>(1, 1, 0),
                        new Triplet<>(2, 0, 2),
                        new Triplet<>(2, 2, -1))))
                .build();
        assertNotNull(energyGameGraph, "graph should be created");
    }

    @Test
    void testGraphAddEdge() {
        EnergyGameGraph energyGameGraph = EnergyGameGraph.builderWithEdgesList()
                .vertices(new HashSet<>(List.of(0, 1, 2)))
                .ownership(new HashMap<>(Map.of(0, Player.MIN, 1, Player.MAX, 2, Player.MAX)))
                .edges(new ArrayList<>(List.of(new Triplet<>(0, 1, -1),
                        new Triplet<>(1, 0, 2),
                        new Triplet<>(1, 1, 0),
                        new Triplet<>(2, 0, 2),
                        new Triplet<>(2, 2, -1))))
                .build();

        energyGameGraph.addEdge(1, 1, 1);
        energyGameGraph.addEdge(0, 2, 2);
        HashMap<Integer, Integer> expectedNeighbors0 = new HashMap<>(Map.of(1, -1, 2, 2));
        HashMap<Integer, Integer> expectedNeighbors1 = new HashMap<>(Map.of(1, 1, 0, 2));

        assertEquals(energyGameGraph.getOutNeighbors(0), expectedNeighbors0,
                "out neighbors of 0 should be same");
        assertEquals(energyGameGraph.getOutNeighbors(1), expectedNeighbors1,
                "out neighbors of 1 should be same");
    }
//
//    @Test
//    void testGameGraphOwnershipNotTotal() {
//        HashMap<Integer, Player> ownership = new HashMap<>();
//        ownership.put(0, Player.MAX);
//        ownership.put(1, Player.MIN);
//        ownership.put(2, Player.MAX);
//        assertThrows(IllegalArgumentException.class, () -> {
//            SimpleGameGraph graph = new SimpleGameGraph(4, ownership);
//        });
//    }
//
//    @Test
//    void testGameGraphWithOwnershipConstructor() {
//        HashMap<Integer, Player> ownership = new HashMap<>();
//        ownership.put(0, Player.MAX);
//        ownership.put(1, Player.MIN);
//        ownership.put(2, Player.MAX);
//        ownership.put(3, Player.MIN);
//        SimpleGameGraph graph = new SimpleGameGraph(3, ownership);
//        assertNotNull(graph, "graph should be created");
//    }
//
//    @Test
//    void testGameGraphAddVertex() {
//        SimpleGameGraph graph = new SimpleGameGraph();
//        assertNotNull(graph, "empty graph should be created");
//
//        graph.addVertex(Player.MAX);
//        graph.addVertex(Player.MIN);
//
//        assertEquals(graph.getOwner(0), Player.MAX, "owner of 0 should be MAX");
//        assertEquals(graph.getOwner(1), Player.MIN, "owner of 1 should be MIN");
//    }
//
//    @Test
//    void testInAndOutNeighbors() {
//        SimpleGameGraph graph = new SimpleGameGraph();
//        graph.addVertex(Player.MAX);
//        graph.addVertex(Player.MIN);
//        graph.addEdge(0, 1, -1);
//        graph.addEdge(1, 0, -2);
//
//        HashMap<Integer, Integer> expectedOutNeighbors0 = new HashMap<>();
//        expectedOutNeighbors0.put(1, -1);
//
//        HashMap<Integer, Integer> expectedOutNeighbors1 = new HashMap<>();
//        expectedOutNeighbors1.put(0, -2);
//
//        HashMap<Integer, Integer> expectedInNeighbors0 = new HashMap<>();
//        expectedInNeighbors0.put(1, -2);
//
//        HashMap<Integer, Integer> expectedInNeighbors1 = new HashMap<>();
//        expectedInNeighbors1.put(0, -1);
//
//        assertEquals(graph.outNeighbors(0), expectedOutNeighbors0,
//                "out neighbors of 0 should be 1 with weight -1");
//
//        assertEquals(graph.outNeighbors(1), expectedOutNeighbors1,
//                "out neighbors of 1 should be 0 with weight -2");
//
//        assertEquals(graph.inNeighbors(0), expectedInNeighbors0,
//                "in neighbors of 0 should be 1 with weight -2");
//
//        assertEquals(graph.inNeighbors(1), expectedInNeighbors1,
//                "in neighbors of 1 should be 0 with weight -1");
//    }
//
//    @Test
//    void testEnergyGameGraphConstructor() {
//        HashMap<Integer, Player> ownership = new HashMap<>();
//        ownership.put(0, Player.MAX);
//        ownership.put(1, Player.MIN);
//        EnergySimpleGameGraph graph = new EnergySimpleGameGraph(1, ownership);
//        graph.addEdge(0, 1, 1);
//
//        assertEquals(graph.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
//
//        graph.modifyEnergy(0, 1, -2);
//        assertEquals(graph.getEnergy(0, 1), -2, "energy of edge 0->1 should be -2");
//
//        assertThrows(IllegalArgumentException.class, () -> {
//            graph.modifyEnergy(0, 2, 1);
//        });
//    }
//
//    @Test
//    void testEnergyGameGraphConstructorWithEdges() {
//        HashMap<Integer, Player> ownership = new HashMap<>();
//        ownership.put(0, Player.MAX);
//        ownership.put(1, Player.MIN);
//        ArrayList<Triplet<Integer, Integer, Integer>> edges = new ArrayList<>(List.of(
//            new Triplet<>(0, 1, 1),
//            new Triplet<>(1, 0, 2)
//        ));
//        EnergySimpleGameGraph graph = new EnergySimpleGameGraph(1, ownership, edges);
//
//        assertEquals(graph.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
//        assertEquals(graph.getEnergy(1, 0), 2, "energy of edge 1->0 should be 2");
//    }

    @Test
    void testEnergyParityToEnergy() {
        EnergyParityGameGraph energyParityGameGraph = new EnergyParityGameGraph();
        energyParityGameGraph.addVertex(0, 0, Player.MAX);
        energyParityGameGraph.addVertex(1, 1, Player.MIN);
        energyParityGameGraph.addEdge(0, 1, 1);
        energyParityGameGraph.addEdge(1, 0, 2);

        EnergyGameGraph energyGameGraphA = GraphsUtils.getEnergyGameGraphFromEnergyParityGameGraph(energyParityGameGraph);
        assertEquals(energyGameGraphA.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
        assertEquals(energyGameGraphA.getEnergy(1, 0), 2, "energy of edge 1->0 should be 2");

        EnergyGameGraph energyGameGraphB = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0);
        assertEquals(energyGameGraphB.getOutNeighbors(0), energyGameGraphA.getOutNeighbors(0),
                "out neighbors of 0 should be same");
    }

    @Test
    void tempTest() {
//        assertEquals(~0, 1, "0 should be 1");
//        assertEquals(~1, -1, "1 should be -1");
//        assertEquals(~2, 1, "2 should be 1");
    }
}
