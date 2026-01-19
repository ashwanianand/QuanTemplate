/*
 * StandardEnergySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/5/24.
 *
 * The algorithm is based on the Algorithm 4.2 in the book "Games on Graphs" by Fijalkow et al.
 */

package com.energygamessolver.solvers;

import com.energygamessolver.PermissiveEnergyStrategy;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.MemorylessStrategy;
import com.energygamessolver.Player;
import com.energygamessolver.ProgressMeasure;
import com.energygamessolver.templates.Unsafe;
import lombok.Getter;
import lombok.extern.java.Log;
import org.javatuples.Pair;
import org.javatuples.Triplet;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Objects;


/**
 * StandardEnergySolver
 * <p>
 *     This class implements the standard energy solver for energy games.
 *     The algorithm is based on the Algorithm 4.2 in the book "Games on Graphs" by Fijalkow et al.
 *     The solver associates a non-negative integer value with each vertex in the game graph, initialized to 0.
 *     The solver then iteratively updates the value of each vertex based on the values of its outgoing edges.
 *     Once the fixpoint is reach, the solver outputs a memoryless strategy for the player.
 * </p>
 *      The class is initialized with an energy game graph and the solver can be run for a player.
 *      Even though solver requires which player to solve for,
 *      there is no computation required to solve for the other player,
 *      since it would just check whether there is a vertex for which the computation is needed
 *      (it is not needed, if the progress measure is computed once already).
 */
@Log
public class StandardEnergySolver {
    protected final EnergyGameGraph energyGameGraph;
    @Getter
    protected MemorylessStrategy<Integer> energyStrategy;
    @Getter
    protected ProgressMeasure<Integer> progressMeasure;
    private boolean solved = false;

    protected final ArrayList<Integer> incorrectVertices;
    protected final HashMap<Integer, Integer> incorrectEdgesFromVertexCount;
    protected final HashMap<Integer, ArrayList<Integer>> incorrectEdgesFromVertexList;

    /**
     * Constructor for the StandardEnergySolver class.
     * Takes an energy game graph as input and initializes the solver.
     *
     * @param energyGameGraph
     *         the energy game graph for which the solver is to be run
     */
    public StandardEnergySolver(EnergyGameGraph energyGameGraph) {
        this.energyGameGraph = energyGameGraph;
        this.incorrectVertices = new ArrayList<>();
        this.incorrectEdgesFromVertexCount = new HashMap<>();
        this.incorrectEdgesFromVertexList = new HashMap<>();
    }

    public StandardEnergySolver(EnergyGameGraph energyGameGraph, ProgressMeasure<Integer> progressMeasure) {
        this.energyGameGraph = energyGameGraph;
        this.incorrectVertices = new ArrayList<>();
        this.incorrectEdgesFromVertexCount = new HashMap<>();
        this.incorrectEdgesFromVertexList = new HashMap<>();
        this.progressMeasure = progressMeasure;
        solved = true;
    }

    /**
     * Method to solve the energy game for a given player.
     * This method implements the Main() function in the algorithm.
     * @param player
     *        the player for which the strategy is to be output
     * @return
     *       a memoryless strategy for the player
     */
    public HashSet<Integer> solveForPlayer(Player player) {

        // Initialize all the variables
        initialize(player);

        // Main loop of the algorithm
        // while there is a vertex which has been assigned a wrong value
        // by the progress measure
        while (!incorrectVertices.isEmpty()) {
            // Pick the first incorrect vertex
            Integer incorrectVertex = incorrectVertices.get(0);

            // Update the progress measure for the vertex
            // and get the new outgoing vertex
            Integer newOutgoingVertex = updateProgressMeasure(incorrectVertex);

            // Update the strategy with the new outgoing vertex
            updateStrategy(incorrectVertex, newOutgoingVertex);

            // Update the incorrect vertices
            // Remove the vertex from the list of incorrect vertices
            // Add the vertices that have an edge to the updated
            // vertex to the incorrect vertices list, if they need value recomputation.
            updateIncorrectVertices(incorrectVertex);
        }

        // Make the strategy well-defined based on the progress measure
//        makeStrategyWellDefined();
        solved = true;

        return getWinningRegion(player);
    }

    /**
     * Method to initialize the solver.
     * This method implements the Init() function in the algorithm.
     * @param player
     *       the player for which the solver needs to output the strategy
     */
    protected void initialize(Player player) {

        HashSet<Integer> verticesInGraph = energyGameGraph.getVertices();
        HashSet<Integer> verticesOwnedByPlayer = energyGameGraph.getVerticesOwnedBy(player);

        if (!solved) {
            // Initialize the progress measure and the strategy
            progressMeasure = new ProgressMeasure<>(verticesInGraph,
                    (energyGameGraph.getMaximumAbsoluteEnergy() * energyGameGraph.getVertices().size()) + 1);
            energyStrategy = new MemorylessStrategy<>(verticesInGraph, player, verticesOwnedByPlayer);
        }


        // Find the initial set of vertices that need value recomputation
        for (Integer vertex : verticesInGraph) {
            ArrayList<Integer> incorrectEdges = findIncorrectEdges(vertex);
            incorrectEdgesFromVertexCount.put(vertex, incorrectEdges.size());
            incorrectEdgesFromVertexList.put(vertex, incorrectEdges);
            markVertexIncorrect(vertex, incorrectEdges);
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
     * Method to mark a vertex as incorrect, i.e., add to the list of incorrect vertices.
     * @see #isVertexCorrect(Integer, ArrayList)
     * <p>
     * However, this method does not check the incorrectness condition based on the edges,
     * it *assumes* that the vertex is indeed incorrect.
     * </p>
     * @param vertex
     *      the vertex to be marked as incorrect
     */
    protected void markVertexIncorrect(Integer vertex) {
        incorrectVertices.add(vertex);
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

    /**
     * A method to check whether a vertex is correct based on the list of incorrect edges.
     * A min vertex is incorrect if all its outgoing edges are incorrect.
     * A max vertex is incorrect if any of its outgoing edges are incorrect.
     * @param vertex
     *      the vertex to be checked
     * @param incorrectEdges
     *     the list of incorrect edges from the vertex
     * @return true if the vertex is correct, false otherwise
     */
    protected Boolean isVertexCorrect(Integer vertex, ArrayList<Integer> incorrectEdges) {
        if (energyGameGraph.getOwner(vertex) == Player.MIN) {
            if (incorrectEdges.isEmpty()) {
                return true;
            }
            return incorrectEdges.size() != energyGameGraph.getOutNeighbors(vertex).size();
        } else {
            return incorrectEdges.isEmpty();
        }
    }

    /**
     * Method to check whether an edge is correct.
     * An edge is incorrect if the value of the source vertex is not equal to the value of the edge.
     * @see #calculateValueForEdge(Integer, Integer) for the calculation of the value of the edge.
     * @param sourceVertex
     *    the source vertex of the edge
     * @param targetVertex
     *   the target vertex of the edge
     * @return true if the edge is correct, false otherwise
     */
    protected Boolean isEdgeCorrect(Integer sourceVertex, Integer targetVertex) {
        return progressMeasure.getValueForVertex(sourceVertex) >=
                calculateValueForEdge(sourceVertex, targetVertex);
//        return Objects.equals(progressMeasure.getValueForVertex(sourceVertex),
//                calculateValueForEdge(sourceVertex, targetVertex));
    }

    /**
     * Method to find the list of incorrect edges from a vertex.
     * An edge is incorrect if the value of the source vertex is not equal to the value of the edge.
     * @param vertex
     *    the vertex for which the list of incorrect edges is to be found
     * @return the list of incorrect edges from the vertex
     */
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

    /**
     * This method implements the Treat() function in the algorithm.
     * It updates the progress measure for a vertex with the correct value
     * and returns the new outgoing vertex, that results in the new value.
     * @param vertex
     *   the vertex for which the progress measure is to be updated
     * @return
     *  the new outgoing vertex for the vertex
     */
    protected Integer updateProgressMeasure(Integer vertex) {
        // Assume that the vertex is incorrect
        Pair<Integer, Integer> newValue = calculateValueForVertex(vertex);
        progressMeasure.updateProgressMeasure(vertex, newValue.getValue0());
        return newValue.getValue1();
    }

    /**
     * Method to calculate the value for a vertex.
     * For a min vertex, the value of the vertex is the minimum of the values of the outgoing edges.
     * For a max vertex, the value of the vertex is the maximum of the values of the outgoing edges.
     * @see #calculateValueForEdge(Integer, Integer) for the calculation of the value of the edge.
     *
     * @param vertex
     *      the vertex for which the value is to be calculated
     * @return
     *     a Pair of Integer and Integer:
     *     the first element is the new value of the vertex, and
     *     the second element is the new outgoing vertex for the vertex
     */
    private Pair<Integer, Integer> calculateValueForVertex(Integer vertex) {

        Integer newValue = null;
        Integer newOutgoingVertex = null;

        if (energyStrategy.getOutgoingVertex(vertex) != null) {
            Integer outgoingVertex = energyStrategy.getOutgoingVertex(vertex);
            if (energyGameGraph.getOutNeighbors(vertex).containsKey(outgoingVertex)) {
                newValue = calculateValueForEdge(vertex, outgoingVertex);
                newOutgoingVertex = outgoingVertex;
            } else {
                newValue = progressMeasure.getINFINITY();
            }
        }

        if (energyGameGraph.getOwner(vertex) == Player.MAX) {
            // updated value of vertex = max{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmax{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = calculateValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge > newValue) {
                    newValue = valueForEdge;
                    newOutgoingVertex = outgoingVertex;
                }
            }
        } else {
            // updated value of vertex = min{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            // new edge = argmin{calculateValueForEdge(value of target vertex v, weight on edge w) | (vertex, v) is an edge}
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                Integer valueForEdge = calculateValueForEdge(vertex, outgoingVertex);
                if (newValue == null || valueForEdge < newValue) {
                    newValue = valueForEdge;
                    newOutgoingVertex = outgoingVertex;
                }
            }
        }
        return new Pair<>(newValue, newOutgoingVertex);
    }

    /**
     * Method to calculate the value for an edge.
     * For an edge (u, v, w), where u is the source vertex,
     * v is the target vertex, and w is the weight of the edge,
     * the value of the edge is max{value of target vertex v - weight on edge w, 0}.
     * The value is limited to INFINITY by taking the minimum of the value and INFINITY.
     * This is to ensure termination of the computation.
     * @param sourceVertex
     *      the source vertex of the edge
     * @param targetVertex
     *      the target vertex of the edge
     * @return
     *     the value of the edge
     */
    protected Integer calculateValueForEdge(Integer sourceVertex, Integer targetVertex) {
        // delta(value of target vertex v, weight on edge w) = max(v - w, 0)
        // Limit the value to INFINITY by taking the minimum of the value and INFINITY.
        Integer valueForTarget = progressMeasure.getValueForVertex(targetVertex);
        if (Objects.equals(valueForTarget, progressMeasure.getINFINITY())) {
            return progressMeasure.getINFINITY();
        }

        return Math.min(
                Math.max(progressMeasure.getValueForVertex(targetVertex) - energyGameGraph.getEnergy(sourceVertex, targetVertex),
                        0),
                progressMeasure.getINFINITY());
    }

    /**
     * Method to update the strategy for a vertex with a new outgoing vertex.
     * @param vertex
     *      the vertex for which the strategy is to be updated
     * @param outgoingVertex
     *      the new outgoing vertex for the vertex
     */
    protected void updateStrategy(Integer vertex, Integer outgoingVertex) {
        energyStrategy.updateStrategy(vertex, outgoingVertex);
    }

    /**
     * Method to make the strategy well-defined based on the progress measure.
     * If the strategy is not well-defined, i.e., there is a vertex for which the strategy
     * does not define an outgoing edge, the method finds an optimal outgoing vertex
     */
    public void makeStrategyWellDefined() {
        Pair<Boolean, ArrayList<Integer>> isStrategyWellDefined = energyStrategy.isStrategyWellDefined();
        if (!isStrategyWellDefined.getValue0()) {
            for (Integer vertex : isStrategyWellDefined.getValue1()) {
                Integer newOutgoingVertex = findOptimalOutgoingVertex(vertex);
                // If the new outgoing vertex is -1, then there is no outgoing vertex that can taken from the vertex
                if (newOutgoingVertex != -1) {
                    updateStrategy(vertex, newOutgoingVertex);
                }
            }
        }
    }

    /**
     * Method to find an optimal outgoing vertex for a vertex.
     * An outgoing vertex is optimal if the value of the vertex is equal to the value of the edge.
     * @param vertex
     *      the vertex for which the optimal outgoing vertex is to be found
     * @return
     *      the optimal outgoing vertex for the vertex
     */
    protected Integer findOptimalOutgoingVertex(Integer vertex) {
        // Find any outgoing vertex that makes value of the vertex equal to the value of the edge to the outgoing vertex
        for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
            if (Objects.equals(progressMeasure.getValueForVertex(vertex),
                    calculateValueForEdge(vertex, outgoingVertex))) {
                return outgoingVertex;
            }
        }
        return -1;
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
            if (progressMeasure.getValueForVertex(vertex) < progressMeasure.getINFINITY()) {
                minWinningRegion.add(vertex);
            } else {
                maxWinningRegion.add(vertex);
            }

        }
        return player == Player.MIN ? minWinningRegion : maxWinningRegion;
    }


    public PermissiveEnergyStrategy<Integer> getPermissiveEnergyStrategy() {
        PermissiveEnergyStrategy<Integer> permissiveEnergyStrategy = new PermissiveEnergyStrategy<>(energyGameGraph.getVertices(),
                Player.MIN,
                energyGameGraph.getVerticesOwnedBy(Player.MIN));
        permissiveEnergyStrategy.computePermissiveEnergyStrategy(getActivationEnergyOfEdges(), progressMeasure.getINFINITY());

        return permissiveEnergyStrategy;
    }

    private HashMap<Integer, HashMap<Integer, Integer>> getActivationEnergyOfEdges() {
        HashMap<Integer, HashMap<Integer, Integer>> activationEnergyOfEdges = new HashMap<>();
        for (Integer vertex : energyGameGraph.getVertices()) {
            HashMap<Integer, Integer> activationEnergy = new HashMap<>();
            for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                activationEnergy.put(outgoingVertex, calculateValueForEdge(vertex, outgoingVertex));
            }
            activationEnergyOfEdges.put(vertex, activationEnergy);
        }
        return activationEnergyOfEdges;
    }

    public Unsafe<Integer> getUnsafe(Player player) {
        Unsafe<Integer> unsafe = new Unsafe<>();

        solveForPlayer(player);

        for (Integer vertex : energyGameGraph.getVerticesOwnedBy(player)) {
            if (progressMeasure.getValueForVertex(vertex) < progressMeasure.getINFINITY()) {
                for (Integer outgoingVertex : energyGameGraph.getOutNeighbors(vertex).keySet()) {
                    if (calculateValueForEdge(vertex, outgoingVertex) >= progressMeasure.getINFINITY()) {
                        unsafe.addEdge(vertex, outgoingVertex);
                    }
                }
            }
        }
        return unsafe;
    }

    public void subgraph(HashSet<Integer> vertices) {
        energyGameGraph.subgraph(vertices);
    }
}
