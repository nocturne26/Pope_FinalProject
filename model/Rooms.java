/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

import java.util.Arrays;

public class Rooms {

    private String location, locationDescription, roomName, roomDescription;
    private Haunting[] hauntingEvent;
    private Equipment hiddenEquipment;
    private boolean isCompleted, isEquipmentFound;

    public Rooms() {
        this.location = "";
        this.locationDescription = "";
        this.roomName = "";
        this.roomDescription = "";
        this.hauntingEvent = new Haunting[10];
        this.hiddenEquipment = new Equipment();
        this.isCompleted = false;
        this.isEquipmentFound = false;
    }

    public Rooms(String location, String locationDescription, String roomName, String roomDescription,
            Haunting[] hauntingEvent, Equipment hiddenEquipment) {
        this.location = location;
        this.locationDescription = locationDescription;
        this.roomName = roomName;
        this.roomDescription = roomDescription;
        this.hauntingEvent = hauntingEvent;
        this.hiddenEquipment = hiddenEquipment;
        this.isCompleted = false;
        this.isEquipmentFound = false;
    }

    public String getLocation() {
        return location;
    }

    public String getLocationDescription() {
        return locationDescription;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getRoomDescription() {
        return roomDescription;
    }

    public Haunting[] getHauntingEvent() {
        return hauntingEvent;
    }

    public Equipment getHiddenEquipment() {
        return hiddenEquipment;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public boolean isEquipmentFound() {
        return isEquipmentFound;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public void setLocationDescription(String locationDescription) {
        this.locationDescription = locationDescription;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void setRoomDescription(String roomDescription) {
        this.roomDescription = roomDescription;
    }

    public void setIsCompleted(boolean isCompleted) {
        this.isCompleted = isCompleted;
    }

    public void setIsEquipmentFound(boolean isEquipmentFound) {
        this.isEquipmentFound = isEquipmentFound;
    }

    /**
     * Checks whether the room's equipment has been collected
     * and all hauntings have been discovered.
     * 
     * @return true if all room completion requirements are met
     */
    public boolean checkRoomCompletion() {
        if (!isEquipmentFound) {
            return false;
        }

        for (Haunting haunting : hauntingEvent) {
            if (haunting == null || !haunting.isDiscovered()) {
                return false;
            }
        }

        return true;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((location == null) ? 0 : location.hashCode());
        result = prime * result + ((locationDescription == null) ? 0 : locationDescription.hashCode());
        result = prime * result + ((roomName == null) ? 0 : roomName.hashCode());
        result = prime * result + ((roomDescription == null) ? 0 : roomDescription.hashCode());
        result = prime * result + Arrays.hashCode(hauntingEvent);
        result = prime * result + ((hiddenEquipment == null) ? 0 : hiddenEquipment.hashCode());
        result = prime * result + (isCompleted ? 1231 : 1237);
        result = prime * result + (isEquipmentFound ? 1231 : 1237);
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
        Rooms other = (Rooms) obj;
        if (location == null) {
            if (other.location != null)
                return false;
        } else if (!location.equals(other.location))
            return false;
        if (locationDescription == null) {
            if (other.locationDescription != null)
                return false;
        } else if (!locationDescription.equals(other.locationDescription))
            return false;
        if (roomName == null) {
            if (other.roomName != null)
                return false;
        } else if (!roomName.equals(other.roomName))
            return false;
        if (roomDescription == null) {
            if (other.roomDescription != null)
                return false;
        } else if (!roomDescription.equals(other.roomDescription))
            return false;
        if (!Arrays.equals(hauntingEvent, other.hauntingEvent))
            return false;
        if (hiddenEquipment == null) {
            if (other.hiddenEquipment != null)
                return false;
        } else if (!hiddenEquipment.equals(other.hiddenEquipment))
            return false;
        if (isCompleted != other.isCompleted)
            return false;
        if (isEquipmentFound != other.isEquipmentFound)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Rooms [location=" + location + ", locationDescription=" + locationDescription + "roomName=" + roomName
                + ", roomDescription=" + roomDescription + ", hiddenEquipment=" + hiddenEquipment
                + ", isCompleted=" + isCompleted + ", isEquipmentFound=" + isEquipmentFound + "]";
    }

}
