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
import lombok.Getter;

import java.util.ArrayList;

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

        return null;
    }

    public void initialize(Player player) {

        ArrayList<Integer> verticesOwnedByPlayer = energyParityGameGraph.getVerticesOwnedByPlayer(player);
        Integer numVertices = energyParityGameGraph.getNumVertices();

        // Initialize the strategy
        strategy = new MemorylessStrategy(numVertices, player, verticesOwnedByPlayer);
    }



}
