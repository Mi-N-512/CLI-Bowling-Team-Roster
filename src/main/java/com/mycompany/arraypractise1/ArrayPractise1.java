/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraypractise1;

import java.util.Scanner;

/**
 *
 * @author Contributor
 */
public class ArrayPractise1 {

    public static void main(String[] args) {
        String name;
        BowlingTeam bowlTeam = new BowlingTeam();
        int x;
        final int NUM_TEAMS_MEMBERS =4;
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter team name >>  ");
        name = input.nextLine();
        bowlTeam.setTeamname(name);
        
        for (int i = 0; i < NUM_TEAMS_MEMBERS; i++) {
            System.out.println("Enter teams member's names >>   ");
            name = input.nextLine();
            bowlTeam.setMembers(i, name);
        }
        
        System.out.println("\nMemebers of Team"+bowlTeam.getTeamname());
        for (int i = 0; i < NUM_TEAMS_MEMBERS; i++) {
            System.out.println(bowlTeam.getMembers(i)+" ");
        }
    }
    
   
        
    
}
