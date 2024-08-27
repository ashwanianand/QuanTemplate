
package com.energygamessolver;

import java.util.HashMap;
import java.util.HashSet;

import org.javatuples.Pair;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameGraphTest {

    @Test
    void testGameGraphConstructor() {
        HashMap<Integer, Player> ownership = new HashMap<>();
        ownership.put(0, Player.MAX);
        ownership.put(1, Player.MIN);
        GameGraph graph = new GameGraph(2, ownership);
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
        GameGraph graph = new GameGraph(2, ownership);

        graph.addEdge(0, 1, 1);
        graph.addEdge(1, 0, 2);

        HashSet<Pair<Integer, Integer>> expectedNeighbors = new HashSet<>();
        expectedNeighbors.add(new Pair<>(1, 1));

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
        GameGraph graph = new GameGraph(4, ownership);
        assertNotNull(graph, "graph should be created");
    }

    @Test
    void testGameGraphAddVertex() {
        GameGraph graph = new GameGraph(0, new HashMap<>());
        assertNotNull(graph, "empty graph should be created");

        graph.addVertex(Player.MAX);
        graph.addVertex(Player.MIN);

        assertEquals(graph.getOwner(0), Player.MAX, "owner of 0 should be MAX");
        assertEquals(graph.getOwner(1), Player.MIN, "owner of 1 should be MIN");
    }

    @Test
    void testInAndOutNeighbors() {
        GameGraph graph = new GameGraph(0, new HashMap<>());
        graph.addVertex(Player.MAX);
        graph.addVertex(Player.MIN);
        graph.addEdge(0, 1, -1);
        graph.addEdge(1, 0, -2);

        HashSet<Pair<Integer, Integer>> expectedOutNeighbors0 = new HashSet<>();
        expectedOutNeighbors0.add(new Pair<>(1, -1));

        HashSet<Pair<Integer, Integer>> expectedOutNeighbors1 = new HashSet<>();
        expectedOutNeighbors1.add(new Pair<>(0, -2));

        HashSet<Pair<Integer, Integer>> expectedInNeighbors0 = new HashSet<>();
        expectedInNeighbors0.add(new Pair<>(1, -2));

        HashSet<Pair<Integer, Integer>> expectedInNeighbors1 = new HashSet<>();
        expectedInNeighbors1.add(new Pair<>(0, -1));

        assertEquals(graph.outNeighbors(0), expectedOutNeighbors0,
                "out neighbors of 0 should be 1 with weight -1");

        assertEquals(graph.outNeighbors(1), expectedOutNeighbors1,
                "out neighbors of 1 should be 0 with weight -2");

        assertEquals(graph.inNeighbors(0), expectedInNeighbors0,
                "in neighbors of 0 should be 1 with weight -2");

        assertEquals(graph.inNeighbors(1), expectedInNeighbors1,
                "in neighbors of 1 should be 0 with weight -1");
    }
}
