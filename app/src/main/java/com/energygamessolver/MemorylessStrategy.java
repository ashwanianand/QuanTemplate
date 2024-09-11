/*
 * MemorylessStrategy
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/5/24.
 */

package com.energygamessolver;

import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.logging.Logger;
import java.util.stream.IntStream;

/**
 * MemorylessStrategy
 * <p>
 *     This class extends the class Strategy and represents a memoryless strategy in a game graph.
 *     A memoryless strategy is a strategy where the outgoing edge
 *     from a vertex is determined only by the vertex itself.
 * </p>
 * <p>
 *     A memoryless strategy is a map from vertices to vertices.
 */
public class MemorylessStrategy extends Strategy {
    protected HashMap<Integer, Integer> strategy;
    private static final Logger logger = Logger.getLogger(MemorylessStrategy.class.getName());

    /**
     * Constructor for the MemorylessStrategy class
     * @param numVertices
     *              total number of vertices in the game graph
     * @param player
     *              the player for which the strategy is defined
     * @param verticesOwnedByPlayer
     *              the vertices owned by the player
     */
    public MemorylessStrategy(Integer numVertices, Player player, ArrayList<Integer> verticesOwnedByPlayer) {
        super(numVertices, player, verticesOwnedByPlayer);
        // Initialize the strategy HashMap
        this.strategy = new HashMap<>();
        IntStream.range(0, numVertices + 1).forEach(vertex -> {
            this.updateStrategy(vertex, null);
        });
    }

    /**
     * Method to get the outgoing vertex for a given vertex as per the strategy
     * @param vertex
     *              the vertex for which the outgoing vertex is to be determined
     * @return the outgoing vertex for the given vertex
     */
    public Integer getOutgoingVertex(Integer vertex) {
        if (!strategy.containsKey(vertex)) {
            logger.severe("Strategy not defined for vertex " + vertex);
            return -1;
        }
        return strategy.get(vertex);
    }

    /**
     * Method to check if the strategy is well-defined
     * @return a Pair of Boolean and ArrayList of Integers
     *         The Boolean value is true if the strategy is well-defined, false otherwise.
     *         The ArrayList contains the vertices for which the strategy does not assign a valid outgoing vertex.
     */
    public Pair<Boolean, ArrayList<Integer>> isStrategyWellDefined() {
        ArrayList<Integer> unassignedVertices = new ArrayList<>();
        for (Integer vertex : verticesOwnedByPlayer) {
            if (!strategy.containsKey(vertex) || strategy.get(vertex) == null) {
                unassignedVertices.add(vertex);
            } else if (strategy.get(vertex) < 0 || strategy.get(vertex) > numVertices) {
                unassignedVertices.add(vertex);
            }
        }
        if (!unassignedVertices.isEmpty()) {
            return new Pair<>(false, unassignedVertices);
        }
        return new Pair<>(true, new ArrayList<>());
    }

    /**
     * Method to update the strategy for a given vertex
     * @param vertex
     *              the vertex for which the strategy is to be updated
     * @param outgoingVertex
     *              the vertex where the strategy should point to
     */
    public void updateStrategy(Integer vertex, Integer outgoingVertex) {
        try {
            strategy.put(vertex, outgoingVertex);
        } catch (Exception StrategyUpdateException) {
            logger.severe("Error in updating strategy for vertex " + vertex);
        }
    }

    /**
     * Method to get the strategy as a string
     * @return a string representation of the strategy
     */
    public String toString() {
        StringBuilder strategyString = new StringBuilder();
        for (Integer vertex : verticesOwnedByPlayer) {
            strategyString.append("Vertex ").append(vertex).append(" -> Vertex ").append(strategy.get(vertex)).append("\n");
        }
        return strategyString.toString();
    }
}
