/*
 * StandardEnergyParitySolver
 *
 * This file is a part of the project com.energygamessolver.
 * Created by ashwani on 9/16/24.
 */

package com.energygamessolver.solvers;


import com.energygamessolver.MemorylessStrategy;
import com.energygamessolver.Player;
import com.energygamessolver.games.EnergyParityGameGraph;
import com.utils.GraphsUtils;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class StandardEnergyParitySolver  {
    protected final EnergyParityGameGraph energyParityGameGraph;
    @Getter
    protected MemorylessStrategy strategy;

    public StandardEnergyParitySolver(EnergyParityGameGraph energyParityGameGraph) {
        this.energyParityGameGraph = energyParityGameGraph;
    }

    public ArrayList<Integer> solveForPlayer(Player player) {
        initialize(player);
        energyParityGameGraph.reduceParity();
        Integer maxPriority = energyParityGameGraph.getMaxPriority();

        if (maxPriority % 2 == 0) { // If the max priority is even
            ArrayList<Integer> winningRegion = GraphsUtils.allVerticesUntil(energyParityGameGraph.getNumVertices());
            boolean changed = true;
            while (changed) {
                changed = false;

            }








        } else { // If the max priority is odd






        }


        return null;
    }

    public void initialize(Player player) {
        ArrayList<Integer> verticesOwnedByPlayer = energyParityGameGraph.getVerticesOwnedByPlayer(player);
        Integer numVertices = energyParityGameGraph.getNumVertices();

        // Initialize the strategy
        strategy = new MemorylessStrategy(numVertices, player, verticesOwnedByPlayer);
    }



}
