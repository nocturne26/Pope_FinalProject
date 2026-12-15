/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

public class Equipment {
    private String name, description;
    private int equipmentLevel;
    private boolean isAvailable;
    
    
    public Equipment() {
        this.name = "";
        this.description = "";
        this.equipmentLevel = 0;
        this.isAvailable = false;
    }

    // This was created after moving everything to text files. Was having issues with Equipment not being found in 
    // Rooms when it was created in the text file. This constructor allows for Equipment to be created 
    // from another Equipment object, which is how it is being done in the text file.
    public Equipment(Equipment original) {
        this.name = original.name;
        this.description = original.description;
        this.equipmentLevel = original.equipmentLevel;
        this.isAvailable = false;
    }

    public Equipment(String name, String description, int equipmentLevel) {
        this.name = name;
        this.description = description;
        this.equipmentLevel = equipmentLevel;
        this.isAvailable = false;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getEquipmentLevel() {
        return equipmentLevel;
    }

    public void setEquipmentLevel(int equipmentLevel) {
        this.equipmentLevel = equipmentLevel;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((description == null) ? 0 : description.hashCode());
        result = prime * result + equipmentLevel;
        result = prime * result + (isAvailable ? 1231 : 1237);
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
        Equipment other = (Equipment) obj;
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
        if (equipmentLevel != other.equipmentLevel)
            return false;
        if (isAvailable != other.isAvailable)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Equipment [name=" + name + ", description=" + description + ", equipmentLevel=" + equipmentLevel
                + ", isAvailable=" + isAvailable + "]";
    } 

}
