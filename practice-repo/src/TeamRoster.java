// ============================================================
// Ontario Tech University | Student Learning Support (SLS)
// Teaching and Learning Centre · Coding and Programming
// ------------------------------------------------------------
// File:        TeamRoster.java
// Topic:       Git and GitHub (C&P Primers)
// Course:      CSCI 2020U
// Description: A tiny team-roster program that you commit, undo,
//              branch, push and (as two "teammates") merge, to
//              practise the whole Git and GitHub workflow.
// Author:      Benjamin D. Fedoruk
// Contact:     Benjamin.Fedoruk@ontariotechu.ca
// Created:     2026-12-22
// License:     SPDX-License-Identifier: MIT  (see LICENSE)
//
// This is a learning resource, not an assignment solution.
// Do not submit it, or adapt it and submit it, as your own work.
// ============================================================

import java.util.ArrayList;
import java.util.List;

// This program is deliberately small. Today isn't about the Java.
// It's about tracking changes to code: yours, and your teammates'.
//
// Compile and run it from the top of the repo with:
//
//     javac -d out src/TeamRoster.java
//     java -cp out TeamRoster
//
// Run it after every change and every merge. If it still compiles
// and prints the roster, you haven't broken anything.

public class TeamRoster {

    // The roster is just a list of names.
    private final List<String> players = new ArrayList<>();

    // Add one player to the end of the roster.
    public void addPlayer(String name) {
        players.add(name);
    }

    // Print the roster with a heading.
    //
    // Keep an eye on the heading line below. Later in the workshop,
    // two teammates will both change it at the same time, and Git
    // will ask you to decide between them: a merge conflict.
    public void printRoster() {
        System.out.println("Team Roster");
        for (String name : players) {
            System.out.println("- " + name);
        }
    }

    public static void main(String[] args) {
        TeamRoster roster = new TeamRoster();
        roster.addPlayer("Priya");
        roster.addPlayer("Marcus");
        roster.addPlayer("Jun");
        roster.printRoster();
    }
}
