/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

public class Haunting    {
    
    private String name, description;
    private int hauntingLevel, requiredEquipmentLevel, scoreValue, courageEffect;
    private boolean isDiscovered;

    public Haunting() {
        this.name = "";
        this.description = "";
        this.hauntingLevel = 0;
        this.requiredEquipmentLevel = 0;
        this.scoreValue = 0;
        this.courageEffect = 0;
        this.isDiscovered = false;
    }
    
    // This was created after moving everything to text files. Was having issues with Haunting not being found in 
    // Rooms when it was created in the text file. This constructor allows for Haunting to
    // be created from another Haunting object, which is how it is being done in the text file.
    public Haunting(Haunting original) {
        this.name = original.name;
        this.description = original.description;
        this.hauntingLevel = original.hauntingLevel;
        this.requiredEquipmentLevel = original.requiredEquipmentLevel;
        this.scoreValue = original.scoreValue;
        this.courageEffect = original.courageEffect;
        this.isDiscovered = false;
    }

    public Haunting(String name, String description, int hauntingLevel, int requiredEquipmentLevel, int scoreValue, int courageEffect) {
        this.name = name;
        this.description = description;
        this.hauntingLevel = hauntingLevel;
        this.requiredEquipmentLevel = requiredEquipmentLevel;
        this.scoreValue = scoreValue;
        this.courageEffect = courageEffect;
        this.isDiscovered = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getHauntingLevel() {
        return hauntingLevel;
    }

    public int getRequiredEquipmentLevel() {
        return requiredEquipmentLevel;
    }

    public int getScoreValue() {
        return scoreValue;
    }

    public int getCourageEffect() {
        return courageEffect;
    }

    public boolean isDiscovered() {
        return isDiscovered;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setHauntingLevel(int hauntingLevel) {
        this.hauntingLevel = hauntingLevel;
    }

    public void setRequiredEquipmentLevel(int requiredEquipmentLevel) {
        this.requiredEquipmentLevel = requiredEquipmentLevel;
    }

    public void setScoreValue(int scoreValue) {
        this.scoreValue = scoreValue;
    }

    public void setCourageEffect(int courageEffect) {
        this.courageEffect = courageEffect;
    }

    public void setDiscovered(boolean isDiscovered) {
        this.isDiscovered = isDiscovered;
    }

    public String getInvestigationMessage() {
        return "You have encountered a haunting.";
    }

    /**
     * Creates an independent copy of the haunting.
     * @return a new haunting object
     */
    public Haunting copy() {
        return new Haunting(this);
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((description == null) ? 0 : description.hashCode());
        result = prime * result + hauntingLevel;
        result = prime * result + requiredEquipmentLevel;
        result = prime * result + scoreValue;
        result = prime * result + courageEffect;
        result = prime * result + (isDiscovered ? 1231 : 1237);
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
        Haunting other = (Haunting) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (description == null) {
            if (other.description != null)
                return false;
        } else if (!description.equals(other.description))
            return false;
        if (hauntingLevel != other.hauntingLevel)
            return false;
        if (requiredEquipmentLevel != other.requiredEquipmentLevel)
            return false;
        if (scoreValue != other.scoreValue)
            return false;
        if (courageEffect != other.courageEffect)
            return false;
        if (isDiscovered != other.isDiscovered)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Haunting [name=" + name + ", description=" + description + ", hauntingLevel=" + hauntingLevel
                + ", requiredEquipmentLevel=" + requiredEquipmentLevel + ", scoreValue=" + scoreValue
                + ", courageEffect=" + courageEffect + ", isDiscovered=" + isDiscovered + "]";
    }

}