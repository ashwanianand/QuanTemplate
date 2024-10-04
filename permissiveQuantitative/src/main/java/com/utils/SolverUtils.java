/*
 * SolverUtils
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 30/08/2024.
 */

package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import org.javatuples.Triplet;

import java.util.HashMap;

public class SolverUtils {


    public static Triplet<Integer, Integer, Integer> reportGraph(EnergyGameGraph energyGameGraph) {
        Integer numVertices = energyGameGraph.getVertices().size();
        Integer numEdges = 0;
        Integer maxWeight = energyGameGraph.getMaximumAbsoluteEnergy();
        for (Integer vertex : energyGameGraph.getVertices()) {
            if (energyGameGraph.getOwner(vertex) == Player.MIN) {
                numEdges += energyGameGraph.getOutNeighbors(vertex).size();
            }
        }
        System.out.println("vertices: " + numVertices);
        System.out.println("edges: " + numEdges);
        System.out.println("maxWeight: " + maxWeight);
        return new Triplet<>(numVertices, numEdges, maxWeight);
    }

    public static HashMap<String, Integer> reportGraphMap(EnergyGameGraph energyGameGraph) {
        Integer numVertices = energyGameGraph.getVertices().size();
        Integer numEdges = 0;
        Integer maxWeight = energyGameGraph.getMaximumAbsoluteEnergy();
        Integer minEdges = 0;
        Integer minDegree = null;
        for (Integer vertex : energyGameGraph.getVertices()) {
            numEdges += energyGameGraph.getOutNeighbors(vertex).size();
            if (energyGameGraph.getOwner(vertex) == Player.MIN) {
                Integer degreeOfVertex = energyGameGraph.getOutNeighbors(vertex).size();
                minEdges += degreeOfVertex;
                if (minDegree == null || degreeOfVertex < minDegree) {
                    minDegree = degreeOfVertex;
                }
            }
        }
        HashMap<String, Integer> map = new HashMap<>();
        map.put("vertices", numVertices);
        map.put("edges", numEdges);
        map.put("maxWeight", maxWeight);
        map.put("minEdges", minEdges);
        map.put("minDegree", minDegree);

        return map;
    }


}
