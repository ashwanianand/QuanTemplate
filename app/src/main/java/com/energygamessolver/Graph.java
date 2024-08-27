/*
 * This file is a part of the energy-games-solver project
 *
 * Created by Ashwani Anand on 23/03/21
 */

package com.energygamessolver;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.javatuples.Pair;


/**
 * @see GameGraph
 * This class is used to represent a game graph
 * The vertices are represented by integers, max of which is numVertices.
 * Then the out-neighbors and in-neighbors of each vertex are stored in a HashMap,
 * where the key is the vertex and the value is a set of pairs of 
 * the neighbor and the weight of the edge.
 * 
 */
public abstract class Graph {
    protected int numVertices; // number of vertices in the graph
    protected HashMap<Integer, HashSet<Pair<Integer, Integer>>> outNeighbors; // out neighbors of each vertex,
                                                                                // with the weight of the edge
    protected HashMap<Integer, HashSet<Pair<Integer, Integer>>> inNeighbors; // in neighbors of each vertex
                                                                                // with the weight of the edge
    /**
     * Constructor for the Graph class
     * @param numVertices
     *          the number of vertices in the graph
     * Creates an edge free graph with **numVertices - 1** vertices.
     * Vertex enumeration starts from 0.
     */
    protected Graph(int numVertices) {
        if (numVertices < 0) {
            throw new IllegalArgumentException("Number of vertices cannot be negative");
        }
        this.numVertices = numVertices-1;
        this.outNeighbors = new HashMap<>();
        this.inNeighbors = new HashMap<>();
    }

    /**
     * Adds an edge to the graph
     * @param u
     *          the source vertex
     * @param v
     *          the destination vertex
     * @param w
     *          the weight of the edge
     * <br><br>
     * Throws an IllegalArgumentException if the source or destination vertex is out of bounds.
     */
    public void addEdge(int u, int v, int w) {
        if (u < 0 || u > numVertices) {
            throw new IllegalArgumentException("Vertex u is out of bounds");
            
        } else if (v < 0 || v > numVertices) {
            throw new IllegalArgumentException("Vertex v is out of bounds");
        } else {
            if (!outNeighbors.containsKey(u)) {
                outNeighbors.put(u, new HashSet<>(Set.of(new Pair<>(v, w))));
            } else {
                HashSet<Pair<Integer, Integer>> neighbors = outNeighbors.get(u);
                neighbors.add(new Pair<>(v,w));
                outNeighbors.put(u, neighbors);
            }

            if (!inNeighbors.containsKey(v)) {
                inNeighbors.put(v, new HashSet<>(Set.of(new Pair<>(u, w))));
            } else {
                HashSet<Pair<Integer, Integer>> neighbors = inNeighbors.get(v);
                neighbors.add(new Pair<>(u,w));
                inNeighbors.put(v, neighbors);
            }
        }
    }

    /**
     * Empty finalizer to prevent finalizer attacks on the constructor as they might throw exceptions
     * and may lead to partial construction of the object. This partial construction may lead to undefined behavior,
     * if it is finalized by a subclass.
     */
    @Override
    protected final void finalize() throws Throwable {
        // No finalization required
    }
}
