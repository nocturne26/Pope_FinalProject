/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

package model;

public class PoltergeistHaunting extends Haunting {
    
    public PoltergeistHaunting() {
        super();
    }
    
    public PoltergeistHaunting(Haunting original) {
        super(original);
    }

    public PoltergeistHaunting(String name, String description, int hauntingLevel, int requiredEquipmentLevel, int scoreValue, int courageEffect) {
        super(name, description, hauntingLevel, requiredEquipmentLevel, scoreValue, courageEffect);
    }

    /**
     * Returns a message describing a poltergeist haunting.
     * @return the poltergeist haunting investigation message
     */
    @Override
    public String getInvestigationMessage() {
        return "You are being harassed by a mischievous poltergeist. Objects are flying around and the environment is chaotic.";
    }

        /**
     * Creates a copy of the poltergeist haunting.
     * @return a new poltergeist haunting object
     */
    @Override
    public Haunting copy() {
        return new PoltergeistHaunting(this);
    }

    @Override
    public String toString() {
        return "PoltergeistHaunting []";
    }


    
}
