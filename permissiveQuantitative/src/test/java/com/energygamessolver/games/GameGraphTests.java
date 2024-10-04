
package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.templates.CoLive;
import com.energygamessolver.templates.Group;
import com.energygamessolver.templates.LiveGroup;
import com.utils.GraphsUtils;
import org.javatuples.Pair;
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

        EnergyGameGraph energyGameGraphA = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0);
        assertEquals(energyGameGraphA.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
        assertEquals(energyGameGraphA.getEnergy(1, 0), 2, "energy of edge 1->0 should be 2");

        EnergyGameGraph energyGameGraphB = GraphsUtils.getEnergyGameGraphFromMultiLabelledGameGraph(energyParityGameGraph, 0);
        assertEquals(energyGameGraphB.getOutNeighbors(0), energyGameGraphA.getOutNeighbors(0),
                "out neighbors of 0 should be same");
    }

    @Test
    void testEnergyGames() {
        EnergyGameGraph energyGameGraph = EnergyGameGraph.builderWithEdgesList()
                .vertices(new HashSet<>(List.of(0, 1, 2)))
                .ownership(new HashMap<>(Map.of(0, Player.MIN, 1, Player.MAX, 2, Player.MAX)))
                .edges(new ArrayList<>(List.of(new Triplet<>(0, 1, -1),
                        new Triplet<>(0, 2, -1),
                        new Triplet<>(1, 0, 2),
                        new Triplet<>(1, 1, 0),
                        new Triplet<>(2, 0, 2),
                        new Triplet<>(2, 2, -3))))
                .build();
        assertEquals(energyGameGraph.getMaximumEnergy(), 2, "maximum energy should be 2");
        assertEquals(energyGameGraph.getMaximumAbsoluteEnergy(), 3, "maximum absolute energy should be 3");
        assertEquals(energyGameGraph.getEnergy(0, 1), -1, "energy of edge 0->1 should be -1");

        energyGameGraph.setEnergy(0, 1, 1);
        assertEquals(energyGameGraph.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
    }

    @Test
    void testParityGames() {
        ParityGameGraph parityGameGraph = new ParityGameGraph();
        parityGameGraph.addVertex(0, 0, Player.MAX);
        parityGameGraph.addVertex(1, 1, Player.MIN);
        parityGameGraph.addVertex(2, 0, Player.MAX);
        parityGameGraph.addEdge(0, 1);
        parityGameGraph.addEdge(1, 0);
        parityGameGraph.addEdge(1, 1);

        assertEquals(parityGameGraph.getPriority(0), 0, "priority of 0 should be 0");
        assertEquals(parityGameGraph.getOwner(0), Player.MAX, "owner of 0 should be MAX");

        parityGameGraph.setPriority(0, 1);
        assertEquals(parityGameGraph.getPriority(0), 1, "priority of 0 should be 1");

        assertEquals(parityGameGraph.getMaximumPriority(), 1, "maximum priority should be 1");
        parityGameGraph.setPriority(2, 2);
        assertEquals(parityGameGraph.getMaximumPriority(), 2, "maximum priority should be 2");

        parityGameGraph.reduceParity();
        assertEquals(parityGameGraph.getPriority(0), 1, "priority of 0 should be 1");
        assertEquals(parityGameGraph.getPriority(1), 1, "priority of 1 should be 1");
        assertEquals(parityGameGraph.getPriority(2), 2, "priority of 2 should be 2");

        parityGameGraph.setPriority(2, 8);
        parityGameGraph.reduceParity();
        assertEquals(parityGameGraph.getPriority(2), 2, "priority of 2 should be 2");

        parityGameGraph.setPriority(0, 3);
        parityGameGraph.reduceParity();
        assertEquals(parityGameGraph.getPriority(0), 3, "priority of 0 should be 3");
        assertEquals(parityGameGraph.getPriority(1), 1, "priority of 1 should be 1");
        assertEquals(parityGameGraph.getPriority(2), 2, "priority of 2 should be 2");
    }

    @Test
    void testTemplates() {
        CoLive<Integer> coLive = new CoLive<>();
        coLive.addEdge(0, 1);
        coLive.addEdge(0, 2);
        coLive.addEdge(1, 0);
        coLive.addEdge(1, 1);
        coLive.addEdge(2, 0);
        coLive.addEdge(2, 2);

        assertEquals(coLive.getOutgoingEdges(0), new HashSet<>(List.of(1, 2)),
                "outgoing edges of 0 should be 1, 2");
        assertEquals(coLive.getOutgoingEdges(1), new HashSet<>(List.of(0, 1)),
                "outgoing edges of 1 should be 0, 1");
        assertEquals(coLive.getOutgoingEdges(2), new HashSet<>(List.of(0, 2)),
                "outgoing edges of 2 should be 0, 2");

        Group<Integer> group = new Group<>();
        group.addEdge(0, 1);
        group.addEdge(0, 2);
        group.addEdge(1, 0);
        group.addEdge(1, 1);
        group.addEdge(2, 0);
        group.addEdge(2, 2);

        assertEquals(group.getOutgoingEdges(0), new HashSet<>(List.of(1, 2)),
                "outgoing edges of 0 should be 1, 2");
        assertEquals(group.getOutgoingEdges(1), new HashSet<>(List.of(0, 1)),
                "outgoing edges of 1 should be 0, 1");
        assertEquals(group.getOutgoingEdges(2), new HashSet<>(List.of(0, 2)),
                "outgoing edges of 2 should be 0, 2");

        LiveGroup<Integer> liveGroup = new LiveGroup<>();
        liveGroup.addGroup(new Group<>(new ArrayList<>(List.of(new Pair<>(0, 1), new Pair<>(0, 2)))));
        liveGroup.addGroup(new Group<>(new ArrayList<>(List.of(new Pair<>(1, 0), new Pair<>(1, 1)))));
        liveGroup.addGroup(new Group<>(new ArrayList<>(List.of(new Pair<>(2, 0), new Pair<>(2, 2)))));

        assertEquals(liveGroup.getLiveGroups().size(), 3, "live groups should have 3 groups");

        liveGroup.addEdgeToGroup(0, 1, 1);
        Group<Integer> group1 = liveGroup.getLiveGroups().get(1);
        liveGroup.addEdgeToGroup(group1, 1, 2);

        assertEquals(liveGroup.getLiveGroups().get(0).getOutgoingEdges(1), new HashSet<>(List.of(1)),
                "outgoing edges of 1 in group 0 should be 1");
        assertEquals(liveGroup.getLiveGroups().get(1).getOutgoingEdges(1), new HashSet<>(List.of(0, 1, 2)),
                "outgoing edges of 1 in group 1 should be 0");
    }

    @Test
    void tempTest() {
//        assertEquals(~0, 1, "0 should be 1");
//        assertEquals(~1, -1, "1 should be -1");
//        assertEquals(~2, 1, "2 should be 1");
    }
}
