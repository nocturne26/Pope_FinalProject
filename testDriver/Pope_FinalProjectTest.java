package testDriver;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import driver.Pope_FinalProject;
import model.Rooms;
import model.Equipment;
import model.Haunting;
import model.ResidualHaunting;
import model.IntelligentHaunting;
import model.PoltergeistHaunting;

import java.util.ArrayList;
import java.util.Scanner;

public class Pope_FinalProjectTest {
    @Test
    void testCheckLocationCompletion() {
        ArrayList<Rooms> locationRooms = new ArrayList<>();

        Rooms room1 = new Rooms();
        Rooms room2 = new Rooms();

        room1.setIsCompleted(true);
        room2.setIsCompleted(true);

        locationRooms.add(room1);
        locationRooms.add(room2);

        assertTrue(Pope_FinalProject.checkLocationCompletion(locationRooms));
    }

    @Test
    void testFormatInvestigatorName() {
        String input = "   john doe   ";
        String expected = "John doe";
        assertEquals(expected, Pope_FinalProject.formatInvestigatorName(input));
    }

    @Test
    void testGenerateEvent() {
        int numberOfHauntings = 5;
        int result = Pope_FinalProject.generateEvent(numberOfHauntings);
        assertTrue(result >= 0 && result < numberOfHauntings);
    }

    @Test
    void testLoadEquipment() {
        ArrayList<Equipment> equipmentList = new ArrayList<>();

        Pope_FinalProject.loadEquipment(equipmentList);

        assertEquals(10, equipmentList.size());
    }

    @Test
    void testLoadEquipment2() {
        ArrayList<Equipment> equipmentList = new ArrayList<>();

        Pope_FinalProject.loadEquipment(equipmentList);

        assertEquals("Light-Up Cat Ball", equipmentList.get(0).getName());
        assertEquals(1, equipmentList.get(0).getEquipmentLevel());
        assertFalse(equipmentList.get(0).isAvailable());
    }

    @Test
    void testLoadHaunting() {
        ArrayList<Haunting> hauntingList = new ArrayList<>();

        Pope_FinalProject.loadHaunting(hauntingList);

        assertEquals(25, hauntingList.size());
    }

    @Test
    void testLoadHaunting2() {
        ArrayList<Haunting> hauntingList = new ArrayList<>();

        Pope_FinalProject.loadHaunting(hauntingList);

        assertEquals("A Tap in the Silence", hauntingList.get(0).getName());
        assertEquals(
                "The room has been silent for several minutes. A single tap breaks the quiet from somewhere behind you. You turn, but nothing is there.",
                hauntingList.get(0).getDescription());
    }

    @Test
    void testLoadLocations() {
        ArrayList<String[]> locationList = new ArrayList<>();

        Pope_FinalProject.loadLocations(locationList);

        assertEquals(5, locationList.size());
    }

    @Test
    void testLoadLocations2() {
        ArrayList<String[]> locationList = new ArrayList<>();

        Pope_FinalProject.loadLocations(locationList);

        assertEquals("Stanley Hotel", locationList.get(0)[0]);
    }

    @Test
    void testLoadRooms() {
        ArrayList<Rooms> roomList = new ArrayList<>();
        ArrayList<String[]> locationList = new ArrayList<>();
        ArrayList<Haunting> hauntingList = new ArrayList<>();
        ArrayList<Equipment> equipmentList = new ArrayList<>();

        Pope_FinalProject.loadEquipment(equipmentList);
        Pope_FinalProject.loadHaunting(hauntingList);
        Pope_FinalProject.loadLocations(locationList);

        Pope_FinalProject.loadRooms(roomList, locationList,
                hauntingList, equipmentList);

        assertEquals(20, roomList.size());
    }

    @Test
    void testReadInteger() {
        Scanner itsukki = new Scanner("5");

        assertEquals(5, Pope_FinalProject.readInteger(itsukki));

        itsukki.close();
    }

    @Test
    void testReadInteger2() {
        Scanner itsukki = new Scanner("December 10");

        assertEquals(10, Pope_FinalProject.readInteger(itsukki));

        itsukki.close();
    }

    @Test
    void testHauntingPolymorphism() {
        Haunting haunting1 = new ResidualHaunting();
        Haunting haunting2 = new IntelligentHaunting();
        Haunting haunting3 = new PoltergeistHaunting();

        assertNotEquals(haunting1.getInvestigationMessage(),
                haunting2.getInvestigationMessage());

        assertNotEquals(haunting2.getInvestigationMessage(),
                haunting3.getInvestigationMessage());

        assertNotEquals(haunting1.getInvestigationMessage(),
                haunting3.getInvestigationMessage());
    }

    @Test
    void testHauntingCopy() {
        Haunting original = new ResidualHaunting();
        original.setDiscovered(true);

        Haunting copy = original.copy();

        assertTrue(copy instanceof ResidualHaunting);
        assertNotSame(original, copy);
        assertFalse(copy.isDiscovered());
        assertTrue(original.isDiscovered());
    }

    @Test
    void testLoadRoomsPolymorphism() {
        ArrayList<Rooms> roomList = new ArrayList<>();
        ArrayList<String[]> locationList = new ArrayList<>();
        ArrayList<Haunting> hauntingList = new ArrayList<>();
        ArrayList<Equipment> equipmentList = new ArrayList<>();

        Pope_FinalProject.loadEquipment(equipmentList);
        Pope_FinalProject.loadHaunting(hauntingList);
        Pope_FinalProject.loadLocations(locationList);

        Pope_FinalProject.loadRooms(roomList, locationList,
                hauntingList, equipmentList);

        Haunting haunting = roomList.get(0).getHauntingEvent()[0];

        assertTrue(haunting instanceof ResidualHaunting);
        assertNotSame(hauntingList.get(0), haunting);
    }
}
