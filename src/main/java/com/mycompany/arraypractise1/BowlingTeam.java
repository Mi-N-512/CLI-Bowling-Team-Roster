/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraypractise1;

/**
 *
 * @author Contributor
 */
public class BowlingTeam {
     String teamname = "";
    String[] members = new String[4];

    public String getTeamname() {
        return teamname;
    }

    public void setTeamname(String team) {
        teamname = team;
    }

    public String getMembers(int number) {
           return members[number]; 
    }

    public void setMembers(int number , String name) {
      members[number] = name; 
    }
}
