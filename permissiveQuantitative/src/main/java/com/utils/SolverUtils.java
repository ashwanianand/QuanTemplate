/*
 * SolverUtils
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 30/08/2024.
 */

package com.utils;

import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyGameGraph;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.energygamessolver.templates.CoLive;
import com.energygamessolver.templates.Unsafe;
import org.javatuples.Pair;
import org.javatuples.Triplet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashMap;
import java.util.HashSet;

/**
 * Utility class providing solver algorithms and graph analysis operations for game graphs.
 * <p>
 * This class offers a comprehensive set of static methods for:
 * <ul>
 *   <li>Graph statistics and reporting (vertices, edges, weights)</li>
 *   <li>Safety game solving algorithms</li>
 *   <li>Co-Buchi game solving algorithms</li>
 *   <li>Controllable predecessor and attractor computations</li>
 *   <li>Subgraph extraction and manipulation</li>
 * </ul>
 * All methods are static. The class uses SLF4J for logging graph statistics.
 * </p>
 * 
 * @author ashwani
 * @since 1.0
 */
public class SolverUtils {

    private static final Logger log = LoggerFactory.getLogger(SolverUtils.class);


    /**
     * Reports basic statistics about an energy game graph.
     * Logs the number of vertices, edges from MIN player, and maximum absolute energy value.
     * 
     * @param energyGameGraph the energy game graph to analyze
     * @return a triplet containing (number of vertices, number of MIN player edges, max absolute weight)
     */
    public static Triplet<Integer, Integer, Integer> reportGraph(EnergyGameGraph energyGameGraph) {
        Integer numVertices = energyGameGraph.getVertices().size();
        Integer numEdges = 0;
        Integer maxWeight = energyGameGraph.getMaximumAbsoluteEnergy();
        for (Integer vertex : energyGameGraph.getVertices()) {
            if (energyGameGraph.getOwner(vertex) == Player.MIN) {
                numEdges += energyGameGraph.getOutNeighbors(vertex).size();
            }
        }
        log.info("vertices: {}", numVertices);
        log.info("edges: {}", numEdges);
        log.info("maxWeight: {}", maxWeight);
        return new Triplet<>(numVertices, numEdges, maxWeight);
    }

    /**
     * Reports detailed statistics about an energy game graph as a map.
     * Provides more granular information including MIN player statistics.
     * 
     * @param energyGameGraph the energy game graph to analyze
     * @return a map with keys: "vertices", "edges", "maxWeight", "minEdges", "minDegree"
     */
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

    /**
     * Solves a safety game to find the winning region and unsafe edges.
     * Computes the maximal set of vertices from which the player can ensure staying within the safety set.
     * 
     * @param energyParityGameGraph the game graph to solve
     * @param player the player for whom to compute the winning region
     * @param safety the initial set of safe vertices
     * @return a pair containing (winning region, unsafe edges leading out of the winning region)
     */
    public static Pair<HashSet<Integer>, Unsafe<Integer>> solveSafety(EnergyParityGameGraph energyParityGameGraph, Player player, HashSet<Integer> safety) {
        HashSet<Integer> winningRegion = new HashSet<>(safety);
        HashSet<Integer> newWinningRegion = new HashSet<>();
        while (!newWinningRegion.containsAll(winningRegion)) {
            for (Integer vertex : winningRegion) {
                if (energyParityGameGraph.getOwner(vertex) == player) {
                    if (oneEdgeToSet(energyParityGameGraph.getOutNeighborsSet(vertex), winningRegion)) {
                        newWinningRegion.add(vertex);
                    }
                } else {
                    if (allEdgeToSet(energyParityGameGraph.getOutNeighborsSet(vertex), winningRegion)) {
                        newWinningRegion.add(vertex);
                    }
                }
            }
            winningRegion = new HashSet<>(newWinningRegion);
        }

        Unsafe<Integer> unsafe = new Unsafe<>();
        for (Integer vertex : winningRegion) {
            for (Integer neighbor : energyParityGameGraph.getOutNeighborsSet(vertex)) {
                if (!winningRegion.contains(neighbor)) {
                    unsafe.addEdge(vertex, neighbor);
                }
            }
        }

        return new Pair<>(winningRegion, unsafe);
    }

    /**
     * Computes the controllable predecessor set for a given region.
     * Returns vertices from which the player can force the game into the region in one step.
     * 
     * @param energyParityGameGraph the game graph
     * @param player the player for whom to compute the controllable predecessor
     * @param region the target region
     * @return the set of vertices from which player can force entry into the region
     */
    public static HashSet<Integer> computeCPre(EnergyParityGameGraph energyParityGameGraph, Player player, HashSet<Integer> region) {
        HashSet<Integer> cPre = new HashSet<>();
        for (Integer vertex : energyParityGameGraph.getVertices()) {
            if (energyParityGameGraph.getOwner(vertex) == player) {
                if (oneEdgeToSet(energyParityGameGraph.getOutNeighborsSet(vertex), region)) {
                    cPre.add(vertex);
                }
            } else {
                if (allEdgeToSet(energyParityGameGraph.getOutNeighborsSet(vertex), region)) {
                    cPre.add(vertex);
                }
            }
        }
        return cPre;
    }

    /**
     * Computes the controllable predecessor set including the original region.
     * 
     * @param energyParityGameGraph the game graph
     * @param player the player for whom to compute the controllable predecessor
     * @param region the target region
     * @return the union of the region and its controllable predecessor
     */
    public static HashSet<Integer> computeCPreIncludingSet(EnergyParityGameGraph energyParityGameGraph, Player player, HashSet<Integer> region) {
        HashSet<Integer> cPreIncludingSet = new HashSet<>(region);
        cPreIncludingSet.addAll(computeCPre(energyParityGameGraph, player, region));
        return cPreIncludingSet;
    }

    /**
     * Computes the attractor set for a given region.
     * Returns all vertices from which the player can force the game into the region eventually.
     * 
     * @param energyParityGameGraph the game graph
     * @param player the player for whom to compute the attractor
     * @param region the target region
     * @return the maximal set of vertices from which player can attract to the region
     */
    public static HashSet<Integer> computeAttractor(EnergyParityGameGraph energyParityGameGraph, Player player, HashSet<Integer> region) {
        HashSet<Integer> attractor = new HashSet<>();
        HashSet<Integer> newAttractor = new HashSet<>(region);
        while (!attractor.containsAll(newAttractor)) {
            attractor.addAll(newAttractor);
            HashSet<Integer> cPre = computeCPre(energyParityGameGraph, player, attractor);
            newAttractor = new HashSet<>(attractor);
            newAttractor.addAll(cPre);
        }
        return attractor;
    }


    /**
     * Solves a Co-Buchi game and extracts templates.
     * Computes the winning region for the MIN player, along with unsafe and co-live edges.
     * 
     * @param energyParityGameGraph the game graph to solve (priorities 0 and 1 represent Co-Buchi objective)
     * @return a triplet containing (winning region, unsafe edges, co-live edges)
     */
    public static Triplet<HashSet<Integer>, Unsafe<Integer>, CoLive<Integer>> solveCoBuechi(EnergyParityGameGraph energyParityGameGraph) {
        Unsafe<Integer> unsafe = new Unsafe<>();
        CoLive<Integer> coLive = new CoLive<>();
        HashSet<Integer> winningRegion = getCoBuechiWinningRegion(energyParityGameGraph, Player.MIN);
        for (Integer vertex : winningRegion) {
            for (Integer neighbor : energyParityGameGraph.getOutNeighborsSet(vertex)) {
                if (!winningRegion.contains(neighbor)) {
                    unsafe.addEdge(vertex, neighbor);
                }
            }
        }

        EnergyParityGameGraph subgraph = subgraphNew(energyParityGameGraph, winningRegion);

        while(!subgraph.getVertices().isEmpty()) {
            HashSet<Integer> safetyInSubgraph = solveSafety(subgraph, Player.MIN, subgraph.getVerticesWithPriority(0)).getValue0();
            for (Integer vertex : safetyInSubgraph) {
                for (Integer neighbor : subgraph.getOutNeighborsSet(vertex)) {
                    if (!safetyInSubgraph.contains(neighbor)) {
                        coLive.addEdge(vertex, neighbor);
                    }
                }
            }
            HashSet<Integer> cPre = computeCPre(subgraph, Player.MIN, safetyInSubgraph);
            while (!safetyInSubgraph.containsAll(cPre)) {
                for (Integer vertex : cPre) {
                    for (Integer neighbor : subgraph.getOutNeighborsSet(vertex)) {
                        if (!safetyInSubgraph.contains(neighbor)) {
                            coLive.addEdge(vertex, neighbor);
                        }
                    }
                }
                safetyInSubgraph.addAll(cPre);
                cPre = computeCPreIncludingSet(subgraph, Player.MIN, safetyInSubgraph);
            }
            subgraph = subgraphNew(subgraph, GraphsUtils.complementOfSet(subgraph.getVertices(), safetyInSubgraph));
        }

        return new Triplet<>(winningRegion, unsafe, coLive);
    }


    /**
     * Computes the winning region for a Co-Buchi game recursively.
     * 
     * @param energyParityGameGraph the game graph (priorities 0 and 1 for Co-Buchi)
     * @param player the player for whom to compute the winning region
     * @return the winning region for the specified player
     */
    public static HashSet<Integer> getCoBuechiWinningRegion(EnergyParityGameGraph energyParityGameGraph, Player player) {

        HashSet<Integer> verticesWithPriorityOne = energyParityGameGraph.getVerticesWithPriority(1);
        HashSet<Integer> winningRegion = new HashSet<>();
        HashSet<Integer> oneAttractor = computeAttractor(energyParityGameGraph, Player.MAX, verticesWithPriorityOne);
        HashSet<Integer> complementOfOneAttractor = GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), oneAttractor);
        if (!complementOfOneAttractor.isEmpty()) {
            EnergyParityGameGraph subgraph = subgraphNew(energyParityGameGraph, complementOfOneAttractor);
            HashSet<Integer> safetyInSubgraph = solveSafety(subgraph, Player.MIN, subgraph.getVerticesWithPriority(0)).getValue0();
            HashSet<Integer> attractorOfSafetyWinningRegion = computeAttractor(energyParityGameGraph, Player.MIN, safetyInSubgraph);
            winningRegion.addAll(attractorOfSafetyWinningRegion);
            HashSet<Integer> complementOfAttractorOfSafetyWinningRegion = GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), attractorOfSafetyWinningRegion);
            if (!complementOfAttractorOfSafetyWinningRegion.isEmpty()) {
                subgraph = subgraphNew(energyParityGameGraph, complementOfAttractorOfSafetyWinningRegion);
                winningRegion.addAll(getCoBuechiWinningRegion(subgraph, Player.MIN));
            }
        }

        if (player == Player.MIN) {
            return winningRegion;
        } else {
            return GraphsUtils.complementOfSet(energyParityGameGraph.getVertices(), winningRegion);
        }
    }



    /**
     * Checks if all edges from a vertex lead to vertices in a given set.
     * 
     * @param edges the set of outgoing neighbors
     * @param set the target set to check
     * @return true if all edges lead to vertices in the set, false otherwise
     */
    public static boolean allEdgeToSet(HashSet<Integer> edges, HashSet<Integer> set) {
        for (Integer vertex : edges) {
            if (!set.contains(vertex)) {
                return false;
            }
        }
        return true;
    }

    /**
     * Checks if at least one edge from a vertex leads to a vertex in a given set.
     * 
     * @param edges the set of outgoing neighbors
     * @param set the target set to check
     * @return true if at least one edge leads to a vertex in the set, false otherwise
     */
    public static boolean oneEdgeToSet(HashSet<Integer> edges, HashSet<Integer> set) {
        for (Integer vertex : edges) {
            if (set.contains(vertex)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a subgraph containing only the specified vertices.
     * All vertices not in the given set are removed from the graph.
     * 
     * @param energyParityGameGraph the original game graph
     * @param vertices the set of vertices to keep in the subgraph
     * @return a new game graph containing only the specified vertices and their edges
     */
    public static EnergyParityGameGraph subgraphNew(EnergyParityGameGraph energyParityGameGraph, HashSet<Integer> vertices) {
        EnergyParityGameGraph newGraph = new EnergyParityGameGraph(energyParityGameGraph);
        HashSet<Integer> verticesToRemove = GraphsUtils.complementOfSet(newGraph.getVertices(), vertices);
        for (Integer vertex : verticesToRemove) {
            newGraph.removeVertex(vertex);
        }
        return newGraph;
    }

}
