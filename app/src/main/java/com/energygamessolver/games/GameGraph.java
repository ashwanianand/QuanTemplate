/*
 * This file is a part of the energy-games-solver project
 *
 * Created by Ashwani Anand
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;

import static com.utils.GraphsUtils.isMapTotal;

/**
 * This class extends the Graph class and adds a HashMap to store the ownership of each vertex.
 * It also adds methods to get the owner of a vertex and the in and out neighbors of a vertex.
 * <p>
 * If numVertices is k, the vertices in the graph are 0, 1, 2, ..., k.
 * Empty graphs are allowed, and numVertices is set to -1 in that case.
 * @see Graph
 */

public class GameGraph extends Graph{
    private final HashMap<Integer, Player> ownership;


    /**
     * Constructor for the GameGraph class
     * Creates an empty graph with 0 vertices.
     */
    public GameGraph() {
        super();
        ownership = new HashMap<>();
    }

    public GameGraph(GameGraph gameGraph) {
        super(gameGraph);
        ownership = new HashMap<>(gameGraph.ownership);
    }

    /**
     * Constructor for the GameGraph class
     * @param numVertices
     *          the number of vertices in the graph
     * @param ownership
     *          a HashMap with the owner of each vertex
     * Creates an edge free graph with **numVertices + 1** many vertices.
     * Vertex enumeration starts from 0.
     * Returns an IllegalArgumentException if the ownership map is not total.
     */
    public GameGraph(Integer numVertices, HashMap<Integer, Player> ownership) {
        super(numVertices);
        Pair<Boolean, Integer> isTotal = isMapTotal(numVertices, ownership);
        if (!isTotal.getValue0() && numVertices != 0) {
            throw new IllegalArgumentException("Ownership map is not total. Ensure that all vertices have an owner. " +
                    "Ownership information missing for vertex " + isTotal.getValue1());
        } else {
            this.ownership = new HashMap<>(ownership);
        }
    }

    /**
     * Constructor for the GameGraph class
     * @param numVertices
     *          the number of vertices in the graph
     * @param ownership
     *          a HashMap with the owner of each vertex
     * @param edges
     *         a list of edges in the graph in the form of a triplet (source, target, weight)
     * Creates an edge free graph with **numVertices + 1** many vertices.
     * Vertex enumeration starts from 0.
     * Returns an IllegalArgumentException if the ownership map is not total.
     */
    public GameGraph(Integer numVertices,
                     HashMap<Integer, Player> ownership,
                     ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(numVertices, edges);
        Pair<Boolean, Integer> isTotal = isMapTotal(numVertices, ownership);
        if (!isTotal.getValue0()) {
            throw new IllegalArgumentException("Ownership map is not total. Ensure that all vertices have an owner. " +
                    "Ownership information missing for vertex " + isTotal.getValue1());
        } else {
            this.ownership = new HashMap<>(ownership);
        }
    }

    /**
     * Adds a vertex to the graph with a given owner.
     * @param p
     *         the owner of the vertex
     *
     * <p>Adds another vertex and modifies the ownership HashMap</p>
     */
    public void addVertex(Player p) {
        super.addVertex();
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
    public Player getOwner(Integer v) {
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
    public HashMap<Integer, Integer> outNeighbors(Integer i) {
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
    public HashMap<Integer, Integer> inNeighbors(Integer i) {
        if (i < 0 || i > numVertices) {
            throw new IllegalArgumentException("Vertex i is out of bounds");
        } else {
            return inNeighbors.get(i);
        }
    }

    /**
     * Returns the vertices owned by a player.
     * @param player
     *         the player
     * @return an ArrayList of vertices owned by the player
     */
    public ArrayList<Integer> getVerticesOwnedByPlayer(Player player) {
        ArrayList<Integer> verticesOwnedByPlayer = new ArrayList<>();
        ownership.forEach((vertex, owner) -> {
            if (owner.equals(player)) {
                verticesOwnedByPlayer.add(vertex);
            }
        });
        return verticesOwnedByPlayer;
    }

    public String toString() {
        return super.toString();
    }
}
