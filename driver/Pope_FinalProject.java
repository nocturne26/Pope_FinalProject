package driver;
/*
 * Chris Pope - cmpope2
 * CIS171 Online
 * Date: 9/30/2026
 * Operating System: Linux Debian
 * IDE: VS Code
 * Program Description(short): Final Project - Veilbreak 
 *
 * Academic Honesty: I attest that this is my original work.
 * I have not used unauthorized source code, either modified or unmodified.
 *
 * Documentation of Resources Used: 
 * ChatGPT: https://chatgpt.com/share/6ac473f8-4350-83ea-87f1-e581ab4e2c40
 * https://docs.oracle.com/javase/8/docs/api/java/lang/String.html
 * https://www.geeksforgeeks.org/java/copy-constructor-in-java/
 * https://medium.com/@AlexanderObregon/advanced-java-classes-and-objects-guide-f9ea437f0839
 * https://www.geeksforgeeks.org/java/file-handling-in-java/
*/

import model.Investigator;
import model.Equipment;
import model.Haunting;
import model.Rooms;
import model.ResidualHaunting;
import model.IntelligentHaunting;
import model.PoltergeistHaunting;

import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;
import java.io.File;
import java.io.FileNotFoundException;

public class Pope_FinalProject {

        /**
         * Displays the game instructions and explains the basic objective
         * of the haunted house investigation.
         */
        public static void displayInstructions() {
                System.out.println("""
                                ------------------------------------------------
                                Welcome to Veilbreak...

                                In this game, you will explore multiple haunted
                                locations and encounter various supernatural events.

                                Your goal is to investigate rooms, collect paranormal
                                equipment, and find all of the hauntings in each
                                location by making selections throughout the game.

                                Hauntings remain hidden unless you have equipment
                                with a level high enough to detect them.

                                Be careful, as some rooms may contain dangerous spirits!

                                Good luck, and have fun!
                                Remember, your fate is in your hands.

                                Enter -1 at any menu to exit the game.
                                ------------------------------------------------
                                """);
        }

        /**
         * Generates a random integer from a provided numberOfHauntings.
         * 
         * @param numberOfHauntings the upper bound for the random integer generation
         * @return a randomly generated integer
         */
        public static int generateEvent(int numberOfHauntings) {
                Random random = new Random();
                return random.nextInt(numberOfHauntings);
        }

        /**
         * Formats the investigator's name by removing leading and trailing
         * spaces and capitalizing the first character.
         * 
         * @param investigatorName the investigator name to format
         * @return the formatted investigator name
         */
        public static String formatInvestigatorName(String investigatorName) {
                return investigatorName.trim().substring(0, 1).toUpperCase()
                                + investigatorName.trim().substring(1).toLowerCase();
        }

        /**
         * Loads equipment into the game.
         * 
         * @param equipment the list of equipment to load
         */
        public static void loadEquipment(ArrayList<Equipment> equipment) {
                File equipmentFile = new File("equipment.txt");

                try {
                Scanner fileIn = new Scanner(equipmentFile);

                while (fileIn.hasNextLine()) {
                        String value = fileIn.nextLine();
                        String[] parts = value.split("--");
                        Equipment currentEquipment = new Equipment(
                                parts[0],
                                parts[1],
                                Integer.parseInt(parts[2])
                        );
                        equipment.add(currentEquipment);
                }
                fileIn.close();
                } catch (FileNotFoundException e) {
                        System.out.println("Equipment file not found.");
                } 
        }

        /**
         * Loads hauntings from a text file into the game.
         * @param haunting the list of hauntings to load
         */
        public static void loadHaunting(ArrayList<Haunting> haunting) {
                File hauntingFile = new File("hauntings.txt");

                try {
                Scanner fileIn = new Scanner(hauntingFile);

                while (fileIn.hasNextLine()) {
                        String value = fileIn.nextLine();
                        String[] parts = value.split("--");
                        String[] attributes = parts[2].split(", ");

                        Haunting currentHaunting;
                                switch (parts[3]) {
                                case "RESIDUAL" -> currentHaunting = new ResidualHaunting(
                                        parts[0],
                                        parts[1],
                                        Integer.parseInt(attributes[0]),
                                        Integer.parseInt(attributes[1]),
                                        Integer.parseInt(attributes[2]),
                                        Integer.parseInt(attributes[3]));

                                case "INTELLIGENT" -> currentHaunting = new IntelligentHaunting(
                                        parts[0],
                                        parts[1],
                                        Integer.parseInt(attributes[0]),
                                        Integer.parseInt(attributes[1]),
                                        Integer.parseInt(attributes[2]),
                                        Integer.parseInt(attributes[3]));

                                case "POLTERGEIST" -> currentHaunting = new PoltergeistHaunting(
                                        parts[0],
                                        parts[1],
                                        Integer.parseInt(attributes[0]),
                                        Integer.parseInt(attributes[1]),
                                        Integer.parseInt(attributes[2]),
                                        Integer.parseInt(attributes[3]));

                                default -> throw new IllegalArgumentException("Invalid haunting type: " + parts[3]);
                                }
                        
                        haunting.add(currentHaunting);
                }
                fileIn.close();
                } catch (FileNotFoundException e) {
                        System.out.println("Haunting file not found.");
                } 
        }

        /**
         * Loads haunted locations from a text file.
         * @param locationList the list of locations to load
         */
        public static void loadLocations(ArrayList<String[]> locationList) {
                File locationFile = new File("locations.txt");

                try {
                Scanner fileIn = new Scanner(locationFile);

                while (fileIn.hasNextLine()) {
                        String value = fileIn.nextLine();
                        String[] parts = value.split("--");
                        locationList.add(parts);
                }
                fileIn.close();
                } catch (FileNotFoundException e) {
                        System.out.println("Locations file not found.");
                } 
        }

        /**
         * Loads rooms and assigns their locations, hauntings, and equipment.
         * @param roomList the list of rooms to load
         * @param locationList the list of haunted locations
         * @param hauntingList the list of available hauntings
         * @param equipmentList the list of available equipment
         */
        public static void loadRooms(ArrayList<Rooms> roomList, ArrayList<String[]> locationList, ArrayList<Haunting> hauntingList, ArrayList<Equipment> equipmentList) {
                File roomsFile = new File("rooms.txt");

                try {
                        Scanner fileIn = new Scanner(roomsFile);

                        while (fileIn.hasNextLine()) {
                                String value = fileIn.nextLine();
                                String[] parts = value.split("--");
                                String[] hauntingIndices = parts[3].split(",");
                                
                                int locationIndex = Integer.parseInt(parts[0]);

                                String locationName = locationList.get(locationIndex)[0];
                                String locationDescription = locationList.get(locationIndex)[1]; 
                                
                                String roomName = parts[1];
                                String roomDescription = parts[2];

                                Haunting[] hauntingEvent = new Haunting[hauntingIndices.length];
                                for (int i = 0; i < hauntingIndices.length; i++) {
                                        int hauntingIndex = Integer.parseInt(hauntingIndices[i]);
                                        hauntingEvent[i] = hauntingList.get(hauntingIndex).copy();
                                }                                      

                                int equipmentIndex = Integer.parseInt(parts[4]);
                                Equipment hiddenEquipment = new Equipment(equipmentList.get(equipmentIndex));

                                Rooms currentRoom = new Rooms(locationName, locationDescription, roomName, roomDescription, hauntingEvent, hiddenEquipment);
                                roomList.add(currentRoom);
                        } 
                        fileIn.close();
                } catch (FileNotFoundException e) {
                        System.out.println("Rooms file not found.");
                }
        }

        /**
         * Checks whether all rooms in a haunted location have been completed.
         * @param locationRooms the rooms belonging to the selected location
         * @return true if all rooms have been completed
         */
        public static boolean checkLocationCompletion(ArrayList<Rooms> locationRooms) {
                if (locationRooms.isEmpty()) {
                        return false;
                }

                for (Rooms room : locationRooms) {
                        if (!room.isCompleted()) {
                                return false;
                        }
                }

                return true;
        }

        /**
         * Validates that the user enters an integer.
         * @param itsukki the Scanner used to read user input
         * @return the validated integer
         */
        public static int readInteger(Scanner itsukki) {
                while (!itsukki.hasNextInt()) {
                        System.out.println("Invalid input. Please enter a number.");
                        itsukki.next();
                }

                return itsukki.nextInt();
        }
        public static void main(String[] args) {

                ArrayList<String[]> locationList = new ArrayList<>();
                ArrayList<Equipment> equipmentList = new ArrayList<>();
                ArrayList<Haunting> hauntingList = new ArrayList<>();
                ArrayList<Rooms> roomList = new ArrayList<>();

                loadEquipment(equipmentList);
                loadHaunting(hauntingList);
                loadLocations(locationList);
                loadRooms(roomList, locationList, hauntingList, equipmentList);

                Scanner itsukki = new Scanner(System.in);

                int choice = 0;
                int locationChoice = 0;
                int roomChoice = 0;
                final int GAME_INACTIVE = -1;
                final int LOCATION_INACTIVE = 0;
                final int ROOM_INACTIVE = -2;

                displayInstructions();

                System.out.println("Investigator, please enter your first name: ");
                String investigatorName = itsukki.nextLine().trim(); 

                while (investigatorName.isEmpty() || !investigatorName.matches("[A-Za-z]+")) {
                        System.out.println("Please enter a first name containing only letters:");
                        investigatorName = itsukki.nextLine().trim();
                }

                investigatorName = formatInvestigatorName(investigatorName);

                Investigator investigator = new Investigator(investigatorName);

                while (choice != GAME_INACTIVE && investigator.getInvestigatorCourage() > 0 && investigator.getRoomsCompletedCount() < roomList.size()) {
                        System.out.println("\nInvestigator " + investigator.getName()
                                        + ", your current courage level is: " + investigator.getInvestigatorCourage()
                                        + " and your current score is: " + investigator.getInvestigatorScore());
                        System.out.println("Please select a haunted location to investigate (1-" + locationList.size() + ") or enter -1 to exit:");

                        for (int i = 0; i < locationList.size(); i++) {
                            String locationName = locationList.get(i)[0];
                                ArrayList<Rooms> locationRooms = new ArrayList<>();

                                for (Rooms room : roomList) {
                                        if (room.getLocation().equals(locationName)) {
                                                locationRooms.add(room);
                                        }
                                }

                                System.out.println((i + 1) + ". " + locationName
                                        + (checkLocationCompletion(locationRooms) ? " [COMPLETED]" : ""));
                        }

                        locationChoice = readInteger(itsukki);

                        if (locationChoice == GAME_INACTIVE) {
                                choice = GAME_INACTIVE;

                        } else if (locationChoice < 1 || locationChoice > locationList.size()) {
                                System.out.println("Please enter a valid choice between 1-" + locationList.size() + ".");

                        } else {
                                String selectedLocation = locationList.get(locationChoice - 1)[0];

                                System.out.println("You have chosen " + selectedLocation + ".");
                                System.out.println("------------------------------");
                                System.out.println(locationList.get(locationChoice - 1)[1]);
                                System.out.println("------------------------------");
                               
                                ArrayList<Rooms> selectedLocationRooms = new ArrayList<>();

                                for (Rooms room : roomList) {
                                        if (room.getLocation().equals(selectedLocation)) {
                                                selectedLocationRooms.add(room);
                                        }
                                }

                                if (checkLocationCompletion(selectedLocationRooms)) {
                                        System.out.println("You have already fully investigated this location.");
                                        locationChoice = LOCATION_INACTIVE;
                                        }

                                while (choice != GAME_INACTIVE && locationChoice != LOCATION_INACTIVE && investigator.getInvestigatorCourage() > 0) {
                                        System.out.println("Choose a room to investigate. Choose 0 to leave this haunted location or -1 to exit the game.");

                                        for (int i = 0; i < selectedLocationRooms.size(); i++) {
                                                System.out.println((i + 1) + ". " + selectedLocationRooms.get(i).getRoomName()
                                                        + (selectedLocationRooms.get(i).isCompleted() ? " [COMPLETED]" : ""));
                                        }

                                        roomChoice = readInteger(itsukki);

                                        if (roomChoice == GAME_INACTIVE) {
                                                choice = GAME_INACTIVE;

                                        } else if (roomChoice == 0) {
                                                locationChoice = LOCATION_INACTIVE;

                                        } else if (roomChoice < 0 || roomChoice > selectedLocationRooms.size()) {
                                                System.out.println("Please enter a valid choice between 0-" + selectedLocationRooms.size());

                                        } else {
                                                System.out.println();
                                                System.out.println(investigatorName + ", you have chosen " + selectedLocationRooms.get(roomChoice - 1).getRoomName() + ".");
                                                System.out.println();
                                                System.out.println(selectedLocationRooms.get(roomChoice - 1).getRoomDescription());
                                                System.out.println("------------------------------");

                                                Rooms selectedRoom = selectedLocationRooms.get(roomChoice - 1);

                                                if (selectedRoom.isCompleted()) {
                                                        System.out.println("You have already fully investigated this room.");
                                                        roomChoice = ROOM_INACTIVE;
                                                        }

                                                while (choice != GAME_INACTIVE && roomChoice != ROOM_INACTIVE && investigator.getInvestigatorCourage() > 0) {
                                                        if (!selectedRoom.isCompleted()) {
                                                                System.out.println(
                                                                                """
                                                                        Please choose from the following options:
                                                                        1. Search for equipment
                                                                        2. Investigate hauntings
                                                                        3. Leave room
                                                                        -1. Exit game
                                                                                """);

                                                                int roomAction = readInteger(itsukki);

                                                                if (roomAction == GAME_INACTIVE) {
                                                                        choice = GAME_INACTIVE;
                                                                        
                                                                } else if (roomAction < 1 || roomAction > 3) {
                                                                        System.out.println("Enter a valid choice between 1-3");

                                                                } else if (roomAction == 1 && selectedRoom.isEquipmentFound()) {
                                                                        System.out.println("You have already collected the equipment in this room.");
                                                                        System.out.println();

                                                                } else if (roomAction == 1 && !selectedRoom.isEquipmentFound()) {
                                                                        Equipment foundEquipment = selectedRoom.getHiddenEquipment();

                                                                        System.out.println("------------------------------");
                                                                        System.out.println("What did you find? " + foundEquipment.getName());
                                                                        System.out.println("Equipment level: " + foundEquipment.getEquipmentLevel());
                                                                        System.out.println("What does it do?");  
                                                                        System.out.println(foundEquipment.getDescription());
                                                                        System.out.println();

                                                                        investigator.addEquipment(foundEquipment);
                                                                        foundEquipment.setAvailable(true);
                                                                        selectedRoom.setIsEquipmentFound(true);

                                                                } else if (roomAction == 2) {
                                                                        if (investigator.getEquipmentCount() < 1) {
                                                                                System.out.println("""
                                                                                        You do not have any equipment available.
                                                                                        To find equipment, enter rooms and
                                                                                        select search for equipment""");
                                                                                System.out.println();

                                                                        } else if (investigator.getInvestigatorCourage() > 0) {
                                                                                System.out.println("You have chosen to investigate " + selectedRoom.getRoomName() + ".");
                                                                                System.out.println("What equipment do you want to use to investigate? Enter -1 to exit the game.");

                                                                                for (int i = 0; i < investigator.getEquipmentCount(); i++) {
                                                                                        System.out.println((i + 1) + ". " + investigator.getEquipment().get(i).getName());
                                                                                }
                                                                                
                                                                                System.out.println();

                                                                                int invEquipmentChoice = readInteger(itsukki);

                                                                                if (invEquipmentChoice == GAME_INACTIVE) {
                                                                                        choice = GAME_INACTIVE;
                                                                                        
                                                                                } else if (invEquipmentChoice < 1 || invEquipmentChoice > investigator.getEquipmentCount()) {
                                                                                        System.out.println("Please choose a number between 1 and " + investigator.getEquipmentCount());

                                                                                } else {                                                                                                
                                                                                        Equipment selectedEquipment = investigator.getEquipment().get(invEquipmentChoice - 1);
                                                                                        System.out.println("You have chosen to use " + selectedEquipment.getName());
                                                                                        System.out.println(selectedEquipment.getDescription());
                                                                                        System.out.println("Good Luck!");
                                                                                        System.out.println();

                                                                                        ArrayList<Haunting> undiscoveredHauntings = new ArrayList<>();

                                                                                        for (Haunting haunting : selectedRoom.getHauntingEvent()) {
                                                                                                if (!haunting.isDiscovered()) {
                                                                                                        undiscoveredHauntings.add(haunting);
                                                                                                }
                                                                                        }

                                                                                        if (undiscoveredHauntings.isEmpty()) {
                                                                                                System.out.println("You have discovered all hauntings in this room.");
                                                                                                System.out.println("Search for any remaining equipment.");
                                                                                                continue;
                                                                                        }
                                                                                        
                                                                                        Investigator.addInvestigationAttempts();
                                                                                        int randomEvent = generateEvent(undiscoveredHauntings.size());
                                                                                        Haunting selectedHaunting = undiscoveredHauntings.get(randomEvent);

                                                                                        if (selectedHaunting.isDiscovered()) {
                                                                                                System.out.println("You have already discovered this haunting.");
                                                                                                System.out.println();
                                                                                        } else if (selectedEquipment.getEquipmentLevel() < selectedHaunting.getRequiredEquipmentLevel()) {
                                                                                                System.out.println("Your equipment is not strong enough for this haunting. Go investigate other rooms to find more equipment.");
                                                                                                System.out.println();
                                                                                        } else {
                                                                                                selectedHaunting.setDiscovered(true);
                                                                                                investigator.updateScore(selectedHaunting.getScoreValue());
                                                                                                investigator.updateCourage(selectedHaunting.getCourageEffect());
                                                                                                investigator.addEventDiscovered();
                                                                                                
                                                                                                System.out.println(selectedHaunting.getName());
                                                                                                System.out.println(selectedHaunting.getDescription());
                                                                                                System.out.println(selectedHaunting.getInvestigationMessage());
                                                                                                System.out.println("Your courage was affected! " + selectedHaunting.getCourageEffect());
                                                                                                System.out.println("Player Score: " + investigator.getInvestigatorScore());
                                                                                                System.out.println("-----------------------------");                                                                        
                                                                                        }
                                                                                }

                                                                        } else {
                                                                        

                                                                        }

                                                                } else {
                                                                        System.out.println(
                                                                                        "You have chosen to leave the room. Please choose another room or enter -1 to leave the game.");
                                                                        roomChoice = ROOM_INACTIVE;
                                                                }
                                                                if (choice != GAME_INACTIVE && investigator.getInvestigatorCourage() > 0 && !selectedRoom.isCompleted() && selectedRoom.checkRoomCompletion()) {
                                                                        selectedRoom.setIsCompleted(true);
                                                                        investigator.addRoomCompleted(selectedRoom);

                                                                        investigator.updateCourage(25);
                                                                        System.out.println("Room completion reward: +25 courage!");

                                                                        System.out.println("Congratulations! You have fully investigated " 
                                                                                + selectedRoom.getRoomName() + ".");
                                                                        System.out.println("Rooms completed: " 
                                                                                + investigator.getRoomsCompletedCount());

                                                                        roomChoice = ROOM_INACTIVE;
                                                                        
                                                                        if (checkLocationCompletion(selectedLocationRooms)) {
                                                                                System.out.println("Congratulations! You have fully investigated "
                                                                                        + selectedLocation + ".");

                                                                                investigator.updateCourage(50);
                                                                                System.out.println("Location completion reward: +50 courage!");

                                                                                locationChoice = LOCATION_INACTIVE;
                                                                        }
                                                                }

                                                        }
                                                }
                                        }

                                }

                        }

                }

                if (investigator.getInvestigatorCourage() <= 0) {
                        System.out.println("The darkness has consumed your courage.");
                        System.out.println("Your investigation ends here. Game over.");
                } else if (!roomList.isEmpty() && investigator.getRoomsCompletedCount() == roomList.size()) {
                        System.out.println("Congratulations, Investigator " + investigator.getName() + "!");
                        System.out.println("You have uncovered every haunting and survived every location.");
                        System.out.println("The veil has been broken.");
                        System.out.println("YOU WIN!");
                } else if (choice == GAME_INACTIVE) {
                        System.out.println("You have chosen to end the game.");
                }
                        
                        System.out.println("Here are your game statistics...");
                        System.out.println("Equipment located: " + investigator.getEquipmentCount());
                        System.out.println("Hauntings endured: " + investigator.getEventsDiscovered());
                        System.out.println("Investigation attempts: " + Investigator.getInvestigationAttempts());
                        System.out.println("Rooms completed: " + investigator.getRoomsCompletedCount());
                        System.out.println("Remaining courage: " + investigator.getInvestigatorCourage());
                        System.out.println("Player score: " + investigator.getInvestigatorScore());
                
                itsukki.close();
        
        }

}