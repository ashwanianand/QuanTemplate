/*
 * This file is a part of the energy-games-solver project
 *
 * Created by Ashwani Anand on 23/03/21
 */

package com.energygamessolver;

import java.util.HashMap;
import java.util.HashSet;

import org.javatuples.Pair;

/**
 * This class extends the Graph class and adds a HashMap to store the ownership of each vertex.
 * It also adds methods to get the owner of a vertex and the in and out neighbors of a vertex.
 */

public class GameGraph extends Graph{
    private final HashMap<Integer, Player> ownership;

    public GameGraph(int numVertices, HashMap<Integer, Player> ownership) {
        super(numVertices);
        if (!isMapTotal(numVertices, ownership)) {
            throw new IllegalArgumentException("Ownership map is not total. Ensure that all vertices have an owner.");
        }
        this.ownership = new HashMap<>(ownership);
    }

    private Boolean isMapTotal(int numVertices, HashMap<Integer, Player> ownership) {
        for (int i = 0; i < numVertices; i++) {
            if (!ownership.containsKey(i)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Adds a vertex to the graph with a given owner.
     * @param p
     *         the owner of the vertex
     *
     * <p>Adds another vertex and modifies the ownership HashMap</p>
     */
    public void addVertex(Player p) {
        numVertices++;
        ownership.put(numVertices, p);
    }

    /**
     * Returns the owner of a vertex.
     * @param v
     *         a vertex in the graph
     * @return the owner of the vertex
     * <br><br>
     * Throws an IllegalArgumentException if the vertex is out of bounds.
     */
    public Player getOwner(int v) {
        if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            return ownership.get(v);
        }
    }

    /**
     * Returns the out neighbors of a vertex.
     * @param i
     *         a vertex in the graph
     * @return a HashSet of Pairs representing the out neighbors of the vertex and the weight of the edge
     * <br><br>
     * Throws an IllegalArgumentException if the vertex is out of bounds.
     */
    public HashSet<Pair<Integer, Integer>> outNeighbors(int i) {
        if (i < 0 || i > numVertices) {
            throw new IllegalArgumentException("Vertex i is out of bounds");
        } else {
            return outNeighbors.get(i);
        }
    }

    /**
     * Returns the in neighbors of a vertex.
     * @param i
     *         a vertex in the graph
     * @return a HashSet of Pairs representing the in neighbors of the vertex and the weight of the edge
     * <br><br>
     * Throws an IllegalArgumentException if the vertex is out of bounds.
     */
    public HashSet<Pair<Integer, Integer>> inNeighbors(int i) {
        if (i < 0 || i > numVertices) {
            throw new IllegalArgumentException("Vertex i is out of bounds");
        } else {
            return inNeighbors.get(i);
        }
    }
}
