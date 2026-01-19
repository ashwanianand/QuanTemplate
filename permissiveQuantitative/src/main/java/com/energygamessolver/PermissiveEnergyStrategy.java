/*
 * PermissiveEnergyStrategy
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/11/24.
 */

package com.energygamessolver;


import com.google.common.collect.Range;
import com.google.common.collect.RangeMap;
import com.google.common.collect.TreeRangeMap;
import org.javatuples.Pair;


import java.util.*;

public class PermissiveEnergyStrategy<VER> extends Strategy<VER> {

    // @see RangeMap
    // A good guide here: https://www.baeldung.com/guava-rangemap
    // Documentation: https://javadoc.scijava.org/Guava/com/google/common/collect/TreeRangeMap.html#putCoalescing(com.google.common.collect.Range,V)
    private final HashMap<VER, RangeMap<Integer, HashSet<VER>>> permissiveEnergyStrategy = new HashMap<>();


    public PermissiveEnergyStrategy(HashSet<VER> vertices,
                                    Player player,
                                    HashSet<VER> verticesOwnedByPlayer) {
        super(vertices, player, verticesOwnedByPlayer);
        initializePermissiveEnergyStrategy(vertices);
    }

    public void initializePermissiveEnergyStrategy(HashSet<VER> vertices) {
        for (VER vertex: vertices) {
            RangeMap<Integer, HashSet<VER>> valueForEdges = TreeRangeMap.create();
            valueForEdges.put(Range.atLeast(0), new HashSet<>());
            permissiveEnergyStrategy.put(vertex, valueForEdges);
        }
    }

    public HashSet<VER> getEdgesWithMinActivationEnergy(VER vertex) {
        RangeMap<Integer, HashSet<VER>> vertexRangeMap = permissiveEnergyStrategy.get(vertex);


        for (Map.Entry<Range<Integer>, HashSet<VER>> entry : vertexRangeMap.asMapOfRanges().entrySet()) {
            if (!entry.getValue().isEmpty()) {
                HashSet<VER>  lowestRangeSet = entry.getValue();
                return new HashSet<>(lowestRangeSet);
            }
        }

        return new HashSet<>();

    }


    public void computePermissiveEnergyStrategy(HashMap<VER, HashMap<VER, Integer>> activationEnergyOfEdges,
                                                Integer infinity) {
        for (Map.Entry<VER, HashMap<VER, Integer>> edgeValueEntry : activationEnergyOfEdges.entrySet()) {
            // create a sorted arraylist of activation energies of all edges from sourceVertex that are not infinity

            ArrayList<Integer> allActivationEnergies = new ArrayList<>(List.of(0, infinity));
            allActivationEnergies.addAll(edgeValueEntry.getValue().values());
            ArrayList<Integer> allActivationEnergiesSorted = new ArrayList<>(allActivationEnergies
                    .stream().distinct().sorted().toList());

            RangeMap<Integer, HashSet<VER>> energyRange = permissiveEnergyStrategy.get(edgeValueEntry.getKey());
            // why -2? and mention that at least 2 elements are there, 0 and infinity.
            // -2 because the very last element is infinity, and we do not want another range starting from infinity
            for (int i = 0; i < allActivationEnergiesSorted.size() - 2; i++) {
                Integer lowerBound = allActivationEnergiesSorted.get(i);
                Integer upperBound = allActivationEnergiesSorted.get(i + 1);
                energyRange.put(Range.closedOpen(lowerBound, upperBound), new HashSet<>());
            }


            for (VER targetVertex : edgeValueEntry.getValue().keySet()) {
                Integer energy = edgeValueEntry.getValue().get(targetVertex);
                // The following part is a bit tricky. It finds the best strategy for both players at a node.
                if ((player == Player.MIN && verticesOwnedByPlayer.contains(edgeValueEntry.getKey()))
                        || (player == Player.MAX && !verticesOwnedByPlayer.contains(edgeValueEntry.getKey()))) {
                    if (energy < infinity) {
                        energyRange.get(energy).add(targetVertex);
                    }
                } else {
                    if (Objects.equals(energy, infinity)) {
                        energyRange.get(energy).add(targetVertex);
                    }
                }

            }

            for (int i = 1; i <= allActivationEnergiesSorted.size() - 1; i++) {
                energyRange.get(allActivationEnergiesSorted.get(i)).addAll(energyRange.get(allActivationEnergiesSorted.get(i - 1)));
            }
        }
    }

//    public void setActivationEnergy(Integer sourceVertex, Integer targetVertex, Integer energy) {
//        if (!activationEnergy.containsKey(sourceVertex)) {
//            activationEnergy.put(sourceVertex, new HashMap<>());
//        }
//        activationEnergy.get(sourceVertex).put(targetVertex, energy);
//    }

    public String toString() {
        StringBuilder permissiveEnergyStrategyString = new StringBuilder();
        for (Map.Entry<VER, RangeMap<Integer, HashSet<VER>>> strategyForVertex : permissiveEnergyStrategy.entrySet()) {
            permissiveEnergyStrategyString.append("Vertex ").append(strategyForVertex.getKey()).append(": ").append(strategyForVertex.getValue()).append("\n");
        }

        return permissiveEnergyStrategyString.toString();
    }


    public Pair<Boolean, ArrayList<VER>> isStrategyWellDefined() {
        return null;
    }

    public boolean isSameAs(PermissiveEnergyStrategy<VER> other) {
        return Objects.equals(this.permissiveEnergyStrategy.toString(), other.permissiveEnergyStrategy.toString());
    }

}
