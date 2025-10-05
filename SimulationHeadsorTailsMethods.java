/*
============================================================================
FILE : SimulationHeadsorTailsMethods.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that shows the amount of heads or tails after simulation
COPYRIGHT : 09/30/2025
REVISION HISTORY
Date:        By:                Description:
09/30/2025   M.A.D. Sepe        Refactored into methods with getter/setter

============================================================================
*/
package Methods;

import java.util.Random;

public class SimulationHeadsorTailsMethods {
    private int flips;   // number of flips
    private int heads;   // result: heads count
    private int tails;   // result: tails count

    // Setter
    public void setFlips(int flips) {
        this.flips = flips;
        runSimulation(flips);
    }

    // Getter for flips
    public int getFlips() {
        return flips;
    }

    // Getter for heads
    public int getHeads() {
        return heads;
    }

    // Getter for tails
    public int getTails() {
        return tails;
    }

    // Method to run simulation
    private void runSimulation(int flips) {
        Random rand = new Random();
        heads = 0;
        tails = 0;

        for (int i = 0; i < flips; i++) {
            if (rand.nextInt(2) == 0)
                heads++;
            else
                tails++;
        }
    }

    // Main method
    public static void main(String[] args) {
        SimulationHeadsorTailsMethods simulation = new SimulationHeadsorTailsMethods();

        simulation.setFlips(2000000); // run with 2 million flips

        System.out.println("Number of flips: " + simulation.getFlips());
        System.out.println("Heads: " + simulation.getHeads());
        System.out.println("Tails: " + simulation.getTails());
    }
}
