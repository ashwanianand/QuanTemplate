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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;

@Getter @Log
public class PermissiveEnergySolver extends StandardEnergySolver{

    private static final Logger logger = LoggerFactory.getLogger(PermissiveEnergySolver.class);
    
    private PermissiveProgressMeasure<Integer> permissiveProgressMeasure;
    private PermissiveEnergyStrategy<Integer> permissiveEnergyStrategy;
    private boolean solved = false;

    public PermissiveEnergySolver(EnergyGameGraph energyGameGraph) {
        super(energyGameGraph);
    }

    public HashSet<Integer> solveForPlayer(Player player) {

        logger.debug("Game size: {}", energyGameGraph.getVertices().size());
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

            // Initialize the progress measure and the strategy
//            progressMeasure = new ProgressMeasure<>(vertices,
//                    (energyGameGraph.getMaximumAbsoluteEnergy() * energyGameGraph.getVertices().size()) + 1);
//            energyStrategy = new MemorylessStrategy<>(vertices, player, verticesOwnedByPlayer);


            permissiveProgressMeasure = new PermissiveProgressMeasure<>(vertices,
                    outNeighbors,
                    (energyGameGraph.getMaximumAbsoluteEnergy() * energyGameGraph.getVertices().size()) + 1);
//            System.out.println("INFINITY: " + permissiveProgressMeasure.getINFINITY());
            permissiveEnergyStrategy = new PermissiveEnergyStrategy<>(vertices, player, verticesOwnedByPlayer);
        }

        // Find the initial set of vertices that need value recomputation
        for (Integer vertex : vertices) {
            ArrayList<Integer> incorrectEdges = findIncorrectEdges(vertex);
            incorrectEdgesFromVertexCount.put(vertex, incorrectEdges.size());
            incorrectEdgesFromVertexList.put(vertex, incorrectEdges);
            markVertexIncorrect(vertex, incorrectEdges);
        }
    }


    protected ArrayList<Integer> findIncorrectEdges(Integer vertex) {
        ArrayList<Integer> incorrectEdges = new ArrayList<>();
        ArrayList<Integer> outgoingVertices = new ArrayList<>(energyGameGraph.getOutNeighbors(vertex).keySet());
        // If there are no outgoing edges from the vertex, it has no incorrect edges
        if (outgoingVertices.isEmpty()) {
//            progressMeasure.updateProgressMeasure(vertex, permissiveProgressMeasure.getINFINITY());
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
        return permissiveProgressMeasure.getValuesForVertex(sourceVertex).get(targetVertex)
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
        Integer valueForTarget = calculateCurrentValueForVertex(targetVertex);

        if (Objects.equals(valueForTarget, permissiveProgressMeasure.getINFINITY())) {
            return permissiveProgressMeasure.getINFINITY();
        }

        return Math.min(
                Math.max(valueForTarget // TODO: may replace with calculateValueForVertex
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

    /**
     * Method to update the list of incorrect vertices after a vertex has been corrected.
     * First remove the vertex from the list of incorrect vertices.
     * If there is a vertex that needs recomputation because of the corrected vertex,
     * add it to the list of incorrect vertices.
     * @param vertex
     *       the vertex that has been corrected
     */
    protected void updateIncorrectVertices(Integer vertex) {
        // Remove the vertex from the list of incorrect vertices
        incorrectVertices.remove(vertex);
        // Set the number of incorrect outgoing edges from the vertex to 0
        incorrectEdgesFromVertexCount.put(vertex, 0);
        // Clear the list of incorrect vertices from the vertex
        incorrectEdgesFromVertexList.get(vertex).clear();

        // Check if any incoming vertex needs value recomputation
        for (Integer incomingVertex : energyGameGraph.getInNeighbors(vertex).keySet()) {
            // if the incoming vertex needs recomputation
            if (!isEdgeCorrect(incomingVertex, vertex)) {
                // Increase the count of incorrect outgoing edges from the incoming vertex
                incorrectEdgesFromVertexCount.put(incomingVertex,
                        incorrectEdgesFromVertexCount.get(incomingVertex) + 1);
                // Add the edge to the list of incorrect vertices from the incoming vertex
                incorrectEdgesFromVertexList.get(incomingVertex).add(vertex);
                // Mark the incoming vertex as incorrect
                markVertexIncorrect(incomingVertex, incorrectEdgesFromVertexList.get(incomingVertex));
            }
        }
    }

    /**
     * Method to get the winning region for a player.
     * Computes the winning region for the player based on the progress measure.
     * If a vertex has value less than INFINITY, it is in the winning region of the MIN player.
     * Otherwise, it is in the winning region of the MAX player.
     * @param player
     *     the player for which the winning region is to be found
     * @return
     *    the list of vertices in the graph that are in the winning region of the player
     */
    public HashSet<Integer> getWinningRegion(Player player) {
        HashSet<Integer> minWinningRegion = new HashSet<>();
        HashSet<Integer> maxWinningRegion = new HashSet<>();
        for (Integer vertex : energyGameGraph.getVertices()) {
            HashMap<Integer, Integer> valuesForEdges = permissiveProgressMeasure.getValuesForVertex(vertex);
            if (valuesForEdges.isEmpty()) {
                maxWinningRegion.add(vertex);
            } else {
                Integer value = 0;
                if (energyGameGraph.getOwner(vertex) == Player.MIN) {
                    value = valuesForEdges.values().stream().min(Integer::compareTo).get();
                } else {
                    value = valuesForEdges.values().stream().max(Integer::compareTo).get();
                }

                if (value < permissiveProgressMeasure.getINFINITY()) {
                    minWinningRegion.add(vertex);
                } else {
                    maxWinningRegion.add(vertex);
                }

            }
//            if (permissiveProgressMeasure.getValueForVertex(vertex) < permissiveProgressMeasure.getINFINITY()) {
//                minWinningRegion.add(vertex);
//            } else {
//                maxWinningRegion.add(vertex);
//            }

        }
        return player == Player.MIN ? minWinningRegion : maxWinningRegion;
    }




}
