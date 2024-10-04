/*
 * PermissiveEnergySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.*;
import com.energygamessolver.games.EnergyGameGraph;
import lombok.Getter;
import lombok.extern.java.Log;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

@Getter @Log
public class PermissiveEnergySolver extends StandardEnergySolver{

    private PermissiveProgressMeasure<Integer> permissiveProgressMeasure;
    private PermissiveEnergyStrategy<Integer> permissiveEnergyStrategy;
    private boolean solved = false;

    public PermissiveEnergySolver(EnergyGameGraph energyGameGraph) {
        super(energyGameGraph);
    }

    public HashSet<Integer> solveForPlayer(Player player) {

        // Initialize all the variables
        initialize(player);


        while (!incorrectVertices.isEmpty()) {
            // Pick the first incorrect vertex
            Integer incorrectVertex = incorrectVertices.get(0);

            // Update the progress measures for the vertex
            updateProgressMeasures(incorrectVertex);

            // Update the incorrect vertices
            // Remove the vertex from the list of incorrect vertices
            // Add the vertices that have an edge to the updated
            // vertex to the incorrect vertices list, if they need value recomputation.
            updateIncorrectVertices(incorrectVertex);
        }

        HashMap<Integer, HashMap<Integer, Integer>> activationEnergyOfEdges = new HashMap<>();
        for (Integer vertex : energyGameGraph.getVertices()) {
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                activationEnergyOfEdges.putIfAbsent(vertex, new HashMap<>());
                activationEnergyOfEdges.get(vertex)
                        .put(outgoingVertex, permissiveProgressMeasure.getValueForEdge(vertex, outgoingVertex));
//                activationEnergyOfEdges.put(vertex, new HashMap<>());
            }
        }

        permissiveEnergyStrategy.computePermissiveEnergyStrategy(activationEnergyOfEdges,
                permissiveProgressMeasure.getINFINITY());
        solved = true;
        return getWinningRegion(player);
    }


    protected void initialize(Player player) {
        HashSet<Integer> verticesOwnedByPlayer = energyGameGraph.getVerticesOwnedBy(player);
        HashSet<Integer> vertices = energyGameGraph.getVertices();
        HashMap<Integer, HashSet<Integer>> outNeighbors = new HashMap<>();
        for (Integer vertex : vertices) {
            outNeighbors.put(vertex, new HashSet<>(energyGameGraph.getOutNeighbors(vertex).keySet()));
        }

        if (!solved) {
            // Initialize the progress measure and the strategy
            permissiveProgressMeasure = new PermissiveProgressMeasure<>(vertices,
                    outNeighbors,
                    (energyGameGraph.getMaximumAbsoluteEnergy() * energyGameGraph.getVertices().size()) + 1);
            permissiveEnergyStrategy = new PermissiveEnergyStrategy<>(vertices, player, verticesOwnedByPlayer);
        }

        super.initialize(player);
    }


    protected ArrayList<Integer> findIncorrectEdges(Integer vertex) {
        ArrayList<Integer> incorrectEdges = new ArrayList<>();
        ArrayList<Integer> outgoingVertices = new ArrayList<>(energyGameGraph.getOutNeighbors(vertex).keySet());
        // If there are no outgoing edges from the vertex, it has no incorrect edges
        if (outgoingVertices.isEmpty()) {
            progressMeasure.updateProgressMeasure(vertex, progressMeasure.getINFINITY());
            return incorrectEdges;
        }

        // For every outgoing edge check if the edge is correct
        for (Integer outgoingVertex : outgoingVertices) {
            if (!isEdgeCorrect(vertex, outgoingVertex)) {
                incorrectEdges.add(outgoingVertex);
            }
        }
        return incorrectEdges;
    }

    protected Boolean isEdgeCorrect(Integer sourceVertex, Integer targetVertex) {
//        return Objects.equals(permissiveProgressMeasure.getValueForVertex(sourceVertex).get(targetVertex),
//                calculateValueForEdge(sourceVertex, targetVertex));
        return permissiveProgressMeasure.getValueForVertex(sourceVertex).get(targetVertex)
                >= calculateValueForEdge(sourceVertex, targetVertex);
    }

    private Integer calculateCorrectValueForVertex(Integer vertex) {

        Integer newValue = null;

        if (energyGameGraph.getOwner(vertex) == Player.MAX) {
            // updated value of vertex =
            //          max{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmax{calculateValueForEdge(value of target vertex v, weight on edge w)
            //              | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = calculateValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge > newValue) {
                    newValue = valueForEdge;
                }
            }
        } else {
            // updated value of vertex =
            //          min{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmin{calculateValueForEdge(value of target vertex v, weight on edge w)
            //              | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = calculateValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge < newValue) {
                    newValue = valueForEdge;
                }
            }
        }
        return newValue;
    }

    private Integer calculateCurrentValueForVertex(Integer vertex) {

        Integer newValue = null;

        if (energyGameGraph.getOwner(vertex) == Player.MAX) {
            // updated value of vertex =
            //          max{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmax{calculateValueForEdge(value of target vertex v, weight on edge w)
            //              | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = permissiveProgressMeasure.getValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge > newValue) {
                    newValue = valueForEdge;
                }
            }
        } else {
            // updated value of vertex =
            //          min{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmin{calculateValueForEdge(value of target vertex v, weight on edge w)
            //              | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = permissiveProgressMeasure.getValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge < newValue) {
                    newValue = valueForEdge;
                }
            }
        }
        return newValue;
    }

    protected Integer calculateValueForEdge(Integer sourceVertex, Integer targetVertex) {
        // delta(value of target vertex v, weight on edge w) = max(v - w, 0)
        // Limit the value to INFINITY by taking the minimum of the value and INFINITY.
        return Math.min(
                Math.max(calculateCurrentValueForVertex(targetVertex) // TODO: may replace with calculateValueForVertex
                                                                // or progressMeasure.getValueForVertex
                                - energyGameGraph.getEnergy(sourceVertex, targetVertex),
                        0),
                permissiveProgressMeasure.getINFINITY());
    }


    /**
     * Method to mark a vertex as incorrect based on the list of incorrect edges.
     * @see #isVertexCorrect(Integer, ArrayList)
     * @param vertex
     *     the vertex to be marked as incorrect
     * @param incorrectEdges
     *    the list of incorrect edges from the vertex
     */
    protected void markVertexIncorrect(Integer vertex, ArrayList<Integer> incorrectEdges) {
        // Check whether the vertex is incorrect based on the list of incorrect edges
        if (!isVertexCorrect(vertex, incorrectEdges)) {
            markVertexIncorrect(vertex);
        }
    }
    protected Boolean isVertexCorrect(Integer vertex, ArrayList<Integer> incorrectEdges) {
        return incorrectEdges.isEmpty();
    }

    private void updateProgressMeasures(Integer vertex) {
        ArrayList<Integer> incorrectEdges = findIncorrectEdges(vertex);
        for (Integer incorrectEdge: incorrectEdges) { // calls calculateValueForEdge which is also called below
            while (!isEdgeCorrect(vertex, incorrectEdge)) {
                permissiveProgressMeasure.updateProgressMeasure(vertex,
                        incorrectEdge,
                        calculateValueForEdge(vertex, incorrectEdge));
            }
        }
//        progressMeasure.updateProgressMeasure(vertex, calculateCorrectValueForVertex(vertex));
    }

    public void updateMeasuresForMinEdgeDeletion(Integer sourceVertex, Integer targetVertex) {
        if (energyGameGraph.getOwner(sourceVertex) == Player.MIN) {
            permissiveProgressMeasure.updateProgressMeasure(sourceVertex, targetVertex, permissiveProgressMeasure.getINFINITY());
        } else {
            log.warning("Cannot update progress measure for edge deletion for MAX player");
        }
    }




}
