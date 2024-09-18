/*
 * MemorylessStrategy
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/5/24.
 */

package com.energygamessolver;

import lombok.ToString;
import lombok.extern.java.Log;
import org.javatuples.Pair;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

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
@Log @ToString
public class MemorylessStrategy<VER> extends Strategy<VER> {
    protected HashMap<VER, VER> strategy;

    public MemorylessStrategy(HashSet<VER> vertices,
                              Player player,
                              HashSet<VER> verticesOwnedByPlayer) {
        super(vertices, player, verticesOwnedByPlayer);
        // Initialize the strategy HashMap
        this.strategy = new HashMap<>();

        for (VER vertex : vertices) {
            this.updateStrategy(vertex, null);
        }
    }

    public VER getOutgoingVertex(VER vertex) {
        if (!strategy.containsKey(vertex)) {
            log.severe("Strategy not defined for vertex " + vertex);
            return null;
        }
        return strategy.get(vertex);
    }

    public Pair<Boolean, ArrayList<VER>> isStrategyWellDefined() {
        ArrayList<VER> unassignedVertices = new ArrayList<>();
        for (VER vertex : verticesOwnedByPlayer) {
            if (!strategy.containsKey(vertex) || strategy.get(vertex) == null) {
                unassignedVertices.add(vertex);
            } else if (!vertices.contains(strategy.get(vertex))) {
                unassignedVertices.add(vertex);
            }
        }
        if (!unassignedVertices.isEmpty()) {
            return new Pair<>(false, unassignedVertices);
        }
        return new Pair<>(true, new ArrayList<>());
    }

    public void updateStrategy(VER source, VER target) {
        try {
            strategy.put(source, target);
        } catch (Exception StrategyUpdateException) {
            log.severe("Error in updating strategy for vertex " + source);
        }
    }
}
