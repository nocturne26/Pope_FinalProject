/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

public class IntelligentHaunting extends Haunting {
    
    public IntelligentHaunting() {
        super();
    }
    
    public IntelligentHaunting(Haunting original) {
        super(original);
    }

    public IntelligentHaunting(String name, String description, int hauntingLevel, int requiredEquipmentLevel, int scoreValue, int courageEffect) {
        super(name, description, hauntingLevel, requiredEquipmentLevel, scoreValue, courageEffect);
    }

    /**
     * Returns a message describing an intelligent haunting.
     * @return the intelligent haunting investigation message
     */
    @Override
    public String getInvestigationMessage() {
        return "You are being observed by an intelligent presence. It seems to be aware of your actions.";
    }

    /**
     * Creates a copy of the intelligent haunting.
     * @return a new intelligent haunting object
     */
    @Override
    public Haunting copy() {
        return new IntelligentHaunting(this);
    }

    @Override
    public String toString() {
        return "IntelligentHaunting []";
    }

    
    
}
