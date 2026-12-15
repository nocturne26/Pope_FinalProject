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
import model.Rooms;
import model.Equipment;
import model.Haunting;

public class RoomsTest {
    @Test
    void testCheckRoomCompletion() {
        Haunting haunting = new Haunting();
        haunting.setDiscovered(true);

        Haunting[] hauntings = new Haunting[1];
        hauntings[0] = haunting;

        Rooms room = new Rooms("Hotel", "Haunted hotel",
                "Library", "Haunted library",
                hauntings, new Equipment());

        room.setIsEquipmentFound(true);

        assertTrue(room.checkRoomCompletion());
    }

    @Test 
    void testCheckRoomCompletion2() {
        Haunting haunting1 = new Haunting();
        haunting1.setDiscovered(true);

        Haunting haunting2 = new Haunting();
        haunting2.setDiscovered(false);

        Haunting[] hauntings = new Haunting[2];
        hauntings[0] = haunting1;
        hauntings[1] = haunting2;

        Rooms room = new Rooms("Hotel", "Haunted hotel",
                "Library", "Haunted library",
                hauntings, new Equipment());

        room.setIsEquipmentFound(true);

        assertFalse(room.checkRoomCompletion());
    }

    @Test
    void testCheckRoomCompletion3() {
        Haunting haunting = new Haunting();
        haunting.setDiscovered(true);

        Haunting[] hauntings = new Haunting[1];
        hauntings[0] = haunting;

        Rooms room = new Rooms("Hotel", "Haunted hotel",
                "Library", "Haunted library",
                hauntings, new Equipment());

        room.setIsEquipmentFound(false);

        assertFalse(room.checkRoomCompletion());
    }
}
