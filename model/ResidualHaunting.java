/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

public class ResidualHaunting extends Haunting {
    
    public ResidualHaunting() {
        super();
    }
    
    public ResidualHaunting(Haunting original) {
        super(original);
    }

    public ResidualHaunting(String name, String description, int hauntingLevel, int requiredEquipmentLevel, int scoreValue, int courageEffect) {
        super(name, description, hauntingLevel, requiredEquipmentLevel, scoreValue, courageEffect);
    }

    /**
     * Returns a message describing a residual haunting.
     * @return the residual haunting investigation message
     */
    @Override
    public String getInvestigationMessage() {
        return  "You appear to be witnessing an echo of the past. Whatever is here seems unaware of your presence.";
    }

        /**
     * Creates a copy of the residual haunting.
     * @return a new residual haunting object
     */
    @Override
    public Haunting copy() {
        return new ResidualHaunting(this);
    }

    @Override
    public String toString() {
        return "ResidualHaunting []";
    }

    
    
}
