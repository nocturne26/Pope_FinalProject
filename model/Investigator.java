/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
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
                System.out.println("You already have this equipment in your inventory.");           
                return;
            }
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
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + investigatorCourage;
        result = prime * result + investigatorScore;
        result = prime * result + eventsDiscovered;
        result = prime * result + ((equipment == null) ? 0 : equipment.hashCode());
        result = prime * result + ((roomsCompleted == null) ? 0 : roomsCompleted.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Investigator other = (Investigator) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (investigatorCourage != other.investigatorCourage)
            return false;
        if (investigatorScore != other.investigatorScore)
            return false;
        if (eventsDiscovered != other.eventsDiscovered)
            return false;
        if (equipment == null) {
            if (other.equipment != null)
                return false;
        } else if (!equipment.equals(other.equipment))
            return false;
        if (roomsCompleted == null) {
            if (other.roomsCompleted != null)
                return false;
        } else if (!roomsCompleted.equals(other.roomsCompleted))
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Investigator [name=" + name + ", investigatorCourage=" + investigatorCourage + ", investigatorScore="
                + investigatorScore + ", eventsDiscovered=" + eventsDiscovered + ", equipment=" + equipment
                + ", roomsCompleted=" + roomsCompleted + "]";
    }

}