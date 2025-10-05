/*
============================================================================
FILE : SimulationHeadsorTails.java
AUTHOR : Merkel Andre' D. Sepe
DESCRIPTION : Code that shows the amount heads or tails to be shown after 2 million times
COPYRIGHT : 09/23/2025
REVISION HISTORY
Date: By: Description:

============================================================================
*/
package ControlStructures;

import java.util.Random;

	public class SimulationHeadsorTails {
	    public static void main(String[] args) {
	        Random rand = new Random();
	        int heads = 0, tails = 0;

	        for (int i = 0; i < 2000000; i++) {
	            if (rand.nextInt(2) == 0)
	                heads++;
	            else
	                tails++;
	        }

	        System.out.println("Heads: " + heads);
	        System.out.println("Tails: " + tails);
	    }
	}

