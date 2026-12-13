/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 *
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified or unmodified.
 *
 * Documentation of Resources Used: 
 * ChatGPT: https://chatgpt.com/share/6ac473f8-4350-83ea-87f1-e581ab4e2c40
 */

package model;

import java.util.ArrayList;

public class Investigator {
    private String name;
    private int investigatorCourage, investigatorScore, eventsDiscovered;
    private ArrayList<Equipment> equipment;
    private ArrayList<Rooms> roomsCompleted;
    private static int investigationAttempts = 0;
    
    public Investigator() {
        this.name = "";
        this.investigatorCourage = 100;
        this.investigatorScore = 0;
        this.eventsDiscovered = 0;
        this.equipment = new ArrayList<>();
        this.roomsCompleted = new ArrayList<>();
    }

    public Investigator(String name) {
        this.name = name;
        this.investigatorCourage = 100;
        this.investigatorScore = 0;
        this.eventsDiscovered = 0;
        this.equipment = new ArrayList<>();
        this.roomsCompleted = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getInvestigatorCourage() {
        return investigatorCourage;
    }

    public int getInvestigatorScore() {
        return investigatorScore;
    }

    public int getEventsDiscovered() {
        return eventsDiscovered;
    }


    public int getEquipmentCount() {
        return equipment.size();
    }

    public int getRoomsCompletedCount() {
        return roomsCompleted.size();
    }

    public ArrayList<Equipment> getEquipment() {
        return equipment;
    }

    public ArrayList<Rooms> getRoomsCompleted() {
        return roomsCompleted;
    }

    public static int getInvestigationAttempts() {
        return investigationAttempts;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public void setInvestigatorCourage(int investigatorCourage) {
        this.investigatorCourage = investigatorCourage;
    }

    public void setInvestigatorScore(int investigatorScore) {
        this.investigatorScore = investigatorScore;
    }

    public void setEventsDiscovered(int eventsDiscovered) {
        this.eventsDiscovered = eventsDiscovered;
    }

    public void setEquipment(ArrayList<Equipment> equipment) {
        this.equipment = equipment;
    }

    public void setRoomsCompleted(ArrayList<Rooms> roomsCompleted) {
        this.roomsCompleted = roomsCompleted;
    }

    /**
     * Updates the investigator's courage, keeping it between 0 and 100.
     * @param courageEffect the amount to add to or subtract from courage
     */
    public void updateCourage(int courageEffect) {
        this.investigatorCourage += courageEffect;

        if (investigatorCourage > 100) {
            investigatorCourage = 100;
        }

        if (investigatorCourage < 0) {
            investigatorCourage = 0;
        }
    }

    /**
     * Updates the investigator's score.
     * @param scoreValue the amount to add to the score
     */
    public void updateScore(int scoreValue) {
        this.investigatorScore += scoreValue;
    }
    
    /**
     * Adds equipment to the investigator's inventory if not already owned.
     * @param foundEquipment the equipment found during a search
     */
    public void addEquipment(Equipment foundEquipment) {
        for (int i = 0; i < equipment.size(); i++) {
            if (equipment.get(i).getName().equals(foundEquipment.getName())) {
                System.out.println("You already have this equipment in your inventory.");            }
        }

        equipment.add(foundEquipment);
    }

    /**
     * adds an event that was discovered, no parameters needed
     * counts events
     */
    public void addEventDiscovered() {
    eventsDiscovered ++;
    }

    /**
     * adds an investigation attempt, no parameters needed
     * counts attempts
     */
    public static void addInvestigationAttempts() {
    investigationAttempts ++;
    }


    /**
     * Adds a completed room to the investigator's list of completed rooms.
     * @param completedRoom the room that has been completed
     */
    public void addRoomCompleted(Rooms completedRoom) {
        roomsCompleted.add(completedRoom);
    }

    /**
     * Returns the investigator's information.
     * @return a string representation of the investigator
     */
    @Override
    public String toString() {
        return "Investigator [name=" + name + ", investigatorCourage=" + investigatorCourage + ", investigatorScore="
                + investigatorScore + ", eventsDiscovered=" + eventsDiscovered + ", equipment=" + equipment
                + ", roomsCompleted=" + roomsCompleted + "]";
    }

}