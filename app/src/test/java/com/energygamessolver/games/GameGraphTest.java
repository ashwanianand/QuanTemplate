
package com.energygamessolver.games;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.energygamessolver.Player;
import org.javatuples.Triplet;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameGraphTest {

    @Test
    void testGameGraphConstructor() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        GameGraph graph = new GameGraph(1, ownership);
        assertNotNull(graph, "graph should be created");
    }

    @Test
    void testNegativeGameGraphConstructor() {
        assertThrows(IllegalArgumentException.class, () -> {
            GameGraph graph = new GameGraph(-4, new HashMap<>());
        });
    }

    @Test
    void testGraphAddEdge() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        GameGraph graph = new GameGraph(1, ownership);

        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 0, 2);

        HashMap<Integer, Integer> expectedNeighbors = new HashMap<>();
        expectedNeighbors.put(1, 1);

        assertEquals(graph.outNeighbors(0), expectedNeighbors,
        "out neighbors of 0 should be 1 with weight 1");
    }

    @Test
    void testGameGraphOwnershipNotTotal() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        ownership.put(2, Player.MAX);
        assertThrows(IllegalArgumentException.class, () -> {
            GameGraph graph = new GameGraph(4, ownership);
        });
    }

    @Test 
    void testGameGraphWithOwnershipConstructor() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        ownership.put(2, Player.MAX);
        ownership.put(3, Player.MIN);
        GameGraph graph = new GameGraph(3, ownership);
        assertNotNull(graph, "graph should be created");
    }

    @Test
    void testGameGraphAddVertex() {
        GameGraph graph = new GameGraph();
        assertNotNull(graph, "empty graph should be created");

        graph.addVertex(Player.MAX);
        graph.addVertex(Player.MIN);

        assertEquals(graph.getOwner(0), Player.MAX, "owner of 0 should be MAX");
        assertEquals(graph.getOwner(1), Player.MIN, "owner of 1 should be MIN");
    }

    @Test
    void testInAndOutNeighbors() {
        GameGraph graph = new GameGraph();
        graph.addVertex(Player.MAX);
        graph.addVertex(Player.MIN);
        graph.addEdge(0, 1, -1);
        graph.addEdge(1, 0, -2);

        HashMap<Integer, Integer> expectedOutNeighbors0 = new HashMap<>();
        expectedOutNeighbors0.put(1, -1);

        HashMap<Integer, Integer> expectedOutNeighbors1 = new HashMap<>();
        expectedOutNeighbors1.put(0, -2);

        HashMap<Integer, Integer> expectedInNeighbors0 = new HashMap<>();
        expectedInNeighbors0.put(1, -2);

        HashMap<Integer, Integer> expectedInNeighbors1 = new HashMap<>();
        expectedInNeighbors1.put(0, -1);

        assertEquals(graph.outNeighbors(0), expectedOutNeighbors0,
                "out neighbors of 0 should be 1 with weight -1");

        assertEquals(graph.outNeighbors(1), expectedOutNeighbors1,
                "out neighbors of 1 should be 0 with weight -2");

        assertEquals(graph.inNeighbors(0), expectedInNeighbors0,
                "in neighbors of 0 should be 1 with weight -2");

        assertEquals(graph.inNeighbors(1), expectedInNeighbors1,
                "in neighbors of 1 should be 0 with weight -1");
    }

    @Test
    void testEnergyGameGraphConstructor() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        EnergyGameGraph graph = new EnergyGameGraph(1, ownership);
        graph.addEdge(0, 1, 1);

        assertEquals(graph.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");

        graph.modifyEnergy(0, 1, -2);
        assertEquals(graph.getEnergy(0, 1), -2, "energy of edge 0->1 should be -2");

        assertThrows(IllegalArgumentException.class, () -> {
            graph.modifyEnergy(0, 2, 1);
        });
    }

    @Test
    void testEnergyGameGraphConstructorWithEdges() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        ArrayList<Triplet<Integer, Integer, Integer>> edges = new ArrayList<>(List.of(
            new Triplet<>(0, 1, 1),
            new Triplet<>(1, 0, 2)
        ));
        EnergyGameGraph graph = new EnergyGameGraph(1, ownership, edges);

        assertEquals(graph.getEnergy(0, 1), 1, "energy of edge 0->1 should be 1");
        assertEquals(graph.getEnergy(1, 0), 2, "energy of edge 1->0 should be 2");
    }


    @Test
    void testParityReductionInParityGameGraph() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        ownership.put(2, Player.MAX);
        ParityGameGraph graph = new ParityGameGraph(2, ownership);
        graph.addEdge(0, 1, 0);
        graph.addEdge(1, 0, 8);

        graph.reduceParity();

        assertEquals(graph.getPriority(0, 1), 0, "priority of edge 0->1 should be 0");
        assertEquals(graph.getPriority(1, 0), 0, "priority of edge 1->0 should be 0");

        graph.addEdge(2, 1, 7);

        graph.reduceParity();
        assertEquals(graph.getPriority(2, 1), 1, "priority of edge 2->1 should be 1");

        graph.addEdge(1, 2, 3);
        graph.addEdge(0, 2, 1);
        graph.addEdge(2, 0, 2);

        graph.reduceParity();
        assertEquals(graph.getPriority(1, 2), 3, "priority of edge 1->2 should be 1");
        assertEquals(graph.getPriority(0, 2), 1, "priority of edge 0->2 should be 0");
        assertEquals(graph.getPriority(2, 0), 2, "priority of edge 2->0 should be 0");

    }
}
