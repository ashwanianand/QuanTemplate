/*
 * EnergyGameGraph
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/18/24.
 */

package com.energygamessolver.games;

import com.energygamessolver.Player;
import com.energygamessolver.games.graphs.EdgeLabelledGameGraph;
import lombok.Builder;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class EnergyGameGraph extends EdgeLabelledGameGraph<Integer, Integer> {
    public EnergyGameGraph() {
        super();
    }

    public EnergyGameGraph(EnergyGameGraph graph) {
        super(graph);
    }

    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Player> ownership) {
        super(vertices, ownership);
    }

    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, HashMap<Integer, Integer>> outgoingEdges,
                           HashMap<Integer, HashMap<Integer, Integer>> incomingEdges,
                           HashMap<Integer, Player> ownership) {
        super(vertices, outgoingEdges, incomingEdges, ownership);
    }

    @Builder(builderMethodName = "builderWithEdgesList")
    public EnergyGameGraph(HashSet<Integer> vertices,
                           HashMap<Integer, Player> ownership,
                           ArrayList<Triplet<Integer, Integer, Integer>> edges) {
        super(vertices, ownership, edges);
    }

    public Integer getEnergy(Integer source, Integer target) {
        return super.getEdgeLabel(source, target);
    }

    public void setEnergy(Integer source, Integer target, Integer energy) {
        super.setEdgeLabel(source, target, energy);
    }

    public Integer getMaximumEnergy() {
        Integer max = null;
        for (Integer vertex : vertices) {
            for (Integer target : outgoingEdges.get(vertex).keySet()) {
                Integer label = getEdgeLabel(vertex, target);
                if (max == null || label.compareTo(max) > 0) {
                    max = label;
                }
            }
        }
        return max;
    }

    public Integer getMaximumAbsoluteEnergy() {
        int maxAbsoluteEnergy = 0;
        for (Integer vertex : vertices) {
            for (Integer target : outgoingEdges.get(vertex).keySet()) {
                int absEnergy = Math.abs(getEnergy(vertex, target));
                if (absEnergy > maxAbsoluteEnergy) {
                    maxAbsoluteEnergy = absEnergy;
                }
            }
        }
        return maxAbsoluteEnergy;
    }
}
