/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 */

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import model.Investigator;
import model.Equipment;
import model.Rooms;
import model.Haunting;

public class InvestigatorTest {
    @Test
    void testAddEquipment() {
        Investigator investigator = new Investigator("Chris");
        Equipment equipment = new Equipment("EMF Meter", "Detects EMF", 6);
        investigator.addEquipment(equipment);
        assertEquals(1, investigator.getEquipmentCount());
    }

    @Test 
    void testAddEquipment2() {
        Investigator investigator = new Investigator("Chris");
        Equipment equipment1 = new Equipment("EMF Meter", "Detects EMF", 6);
        Equipment equipment2 = new Equipment("Spirit Box", "Communicates with spirits", 8);
        investigator.addEquipment(equipment1);
        investigator.addEquipment(equipment2);
        assertEquals(2, investigator.getEquipmentCount());
    }

    @Test
    void testAddEquipmentDuplicates() {
        Investigator investigator = new Investigator("Chris");
        Equipment equipment1 = new Equipment("EMF Meter", "Detects EMF", 6);
        Equipment equipment2 = new Equipment("EMF Meter", "Detects EMF", 6);
        investigator.addEquipment(equipment1);
        investigator.addEquipment(equipment2);
        assertEquals(1, investigator.getEquipmentCount());
    }

    @Test 
void testAddEquipmentDuplicates2() {
        Investigator investigator = new Investigator("Chris");
        Equipment equipment1 = new Equipment("EMF Meter", "Detects EMF", 6);
        Equipment equipment2 = new Equipment("Spirit Box", "Communicates with spirits", 8);
        Equipment equipment3 = new Equipment("EMF Meter", "Detects EMF", 6);
        investigator.addEquipment(equipment1);
        investigator.addEquipment(equipment2);
        investigator.addEquipment(equipment3);
        assertEquals(2, investigator.getEquipmentCount());
    }

    @Test
    void testAddEventDiscovered() {
        Investigator investigator = new Investigator("Chris");
        investigator.addEventDiscovered();
        assertEquals(1, investigator.getEventsDiscovered());
    }

    @Test
    void testAddEventDiscovered2() {
        Investigator investigator = new Investigator("Chris");
        investigator.addEventDiscovered();
        investigator.addEventDiscovered();
        investigator.addEventDiscovered();
        assertEquals(3, investigator.getEventsDiscovered());
    }

    @Test 
    void testAddInvestigationAttempts() {
        Investigator.addInvestigationAttempts();
        Investigator.addInvestigationAttempts();
        Investigator.addInvestigationAttempts();
        assertEquals(3, Investigator.getInvestigationAttempts());
    }

    @Test
    void testAddRoomCompleted() {
        Investigator investigator = new Investigator("Chris");
        Rooms room = new Rooms("Library", "A room filled with books", "A quiet room with shelves of books", "The library is haunted by a restless spirit.", new Haunting[0], new Equipment("EMF Meter", "Detects EMF", 6));
        investigator.addRoomCompleted(room);
        assertEquals(1, investigator.getRoomsCompletedCount());
    } //this was auto populated by VS Code AI.

    @Test
    void testUpdateCourage() {
        Investigator investigator = new Investigator("Chris");
        investigator.updateCourage(10);
        assertEquals(100, investigator.getInvestigatorCourage());
    }

    @Test 
    void testUpdateCourageNegative() {
        Investigator investigator = new Investigator("Chris");
        investigator.updateCourage(-20);
        assertEquals(80, investigator.getInvestigatorCourage());
    }

    @Test
    void testUpdateScore() {
        Investigator investigator = new Investigator("Chris");
        investigator.updateScore(10);
        assertEquals(10, investigator.getInvestigatorScore());
    }
}
