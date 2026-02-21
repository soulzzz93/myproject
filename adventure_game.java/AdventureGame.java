import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;





// This is a simple text-based adventure game where the player navigates through rooms, solves educational challenges, and finds a treasure.
// The game includes rooms with different challenges, and the player must answer correctly to proceed.

public class AdventureGame
{

    // The game has 10 rooms, each with a unique challenge. The player can move between rooms and must solve challenges to progress.
    // The player can also collect a key in one of the rooms to unlock the treasure room.

    static String currentRoom = "Start Room";
    static int wrongAnswers = 0;
    static final int MAX_WRONG = 3;
    static boolean hasKey = false;
    static Scanner scanner = new Scanner(System.in);
    static Map<String, Map<String, String>> rooms = new HashMap<>();
    static Map<String, String> roomDescriptions = new HashMap<>();
    static Set<String> visitedRooms = new HashSet<>();

    public static void main(String[] args) 
    {

        setupRooms();
        setupDescriptions();
        playGame();
    }

    // This method sets up the rooms and their connections.
    // Each room is a key in the map, and its value is another map that contains the directions and the connected rooms.

    static void setupRooms() 
    {


        rooms.put("Start Room", Map.of("north", "Hallway"));
        rooms.put("Hallway", Map.of("south", "Start Room", "north", "Math Room", "east", "Science Room", "west", "Library"));
        rooms.put("Math Room", Map.of("south", "Hallway", "north", "English Room"));
        rooms.put("English Room", Map.of("south", "Math Room", "north", "Key Room"));
        rooms.put("Key Room", Map.of("south", "English Room"));
        rooms.put("Library", Map.of("east", "Hallway", "north", "Puzzle Room"));
        rooms.put("Puzzle Room", Map.of("south", "Library"));
        rooms.put("Science Room", Map.of("west", "Hallway", "north", "Locked Room"));
        rooms.put("Locked Room", Map.of("south", "Science Room", "north", "Treasure Room"));
        rooms.put("Treasure Room", Map.of("south", "Locked Room"));
    }

    // This method sets up the descriptions for each room.
    // The descriptions provide context and hints for the player as they navigate through the game.
    // Each room has a unique description that adds to the game's narrative.

    static void setupDescriptions() 
    {

        roomDescriptions.put("Start Room", "You're at the beginning of your adventure. go north.");
        roomDescriptions.put("Hallway", "You are in a long hallway with doors in every direction. type go north or east or west to explore new areas");
        roomDescriptions.put("Math Room", "A math problem has emerged, solve it !");
        roomDescriptions.put("English Room", "You must fix a grammar error to proceed.");
        roomDescriptions.put("Library", "You are in a library filled with books. go north for a challenge.");
        roomDescriptions.put("Key Room", "There is a shining key here!");
        roomDescriptions.put("Puzzle Room", "A mysterious puzzle appears on the wall...");
        roomDescriptions.put("Science Room", "Science time! Answer the question to continue.");
        roomDescriptions.put("Locked Room", "This door is locked. if you have a key go north to enter this room.");
        roomDescriptions.put("Treasure Room", "This is it! The final treasure is here...");
    }
    
    // These methods represent the challenges in each room.

    static boolean mathChallenge() 
    {

        System.out.print("Solve this: What is 12 + 15? ");
        String answer = scanner.nextLine().trim();
        return answer.equals("27");
    }

    static boolean englishChallenge() 
    {

        System.out.print("Correct the sentence: 'They was happy.'\n> ");
        String answer = scanner.nextLine().trim().toLowerCase();
        return answer.equals("they were happy");
    }

    static boolean scienceChallenge() 
    {

        System.out.print("What planet is known as the Red Planet? ");
        String answer = scanner.nextLine().trim().toLowerCase();
        return answer.equals("mars");
    }

    static boolean puzzleChallenge() 
    {

        System.out.print("What comes next in the sequence: 2, 4, 8, 16, ? ");
        String answer = scanner.nextLine().trim();
        return answer.equals("32");
    }

    // This method handles the main game loop, where the player navigates through rooms and solves challenges.
    static void playGame() 
    {
        System.out.println("Welcome to the Adventure Game!");
        System.out.println("Explore 10 rooms, solve educational challenges, and find the treasure to win the game!\n");

        while (true) {
            System.out.println("\nYou are in " + currentRoom);
            System.out.println(roomDescriptions.get(currentRoom));
            
        // Check if the current room has a challenge

            switch (currentRoom) {
                case "Math Room" -> 
                {

                    if(visitedRooms.contains("Math Room")) 
                    {

                        System.out.println("You have already completed this challenge.\n go south to go back to the hallway to discover new places from there.");
                    } else {

                        if (!mathChallenge())
                        {

                            wrongAnswers++;
                            System.out.println("Incorrect! press enter to try again.");
                        }
                         else 
                        {

                            System.out.println("Correct! type in go north.");
                            visitedRooms.add("Math Room");
                        }
                    }
                }
                case "English Room" -> 
                {

                    if(visitedRooms.contains("English Room")) 
                    {

                        System.out.println("You have already completed this challenge.\n go to the hallway from there you can go to new places.");
                    } 
                    else 
                    {

                        if (!englishChallenge()) 
                        {

                        wrongAnswers++;
                        System.out.println("Incorrect! press enter to try again.");
                    } 
                    else 
                    {

                        System.out.println("Correct! there is a mistery item up north...");
                        visitedRooms.add("English Room");
                    }
                  }
                }
                case "Science Room" -> 
                {

                    if(visitedRooms.contains("Science Room")) 
                    {

                        System.out.println("You have already completed this challenge.\n find the key, it is up north after the english room!.");
                    } 
                else {
                    if (!scienceChallenge()) 
                    {

                        wrongAnswers++;
                        System.out.println("Incorrect! press enter to Try again.");
                    } 
                    else 
                    {
                        
                        System.out.println("Correct!you can go up north to discover a new place...");
                        visitedRooms.add("Science Room");
                    }
                }
             }
                case "Puzzle Room" -> 
                {
                    if(visitedRooms.contains("Puzzle Room")) 
                    {

                        System.out.println("You have already completed this challenge.\n go back to the hallway from there you can go to new areas.");
                    } 
                    else 
                    {

                        if (!puzzleChallenge()) 
                        {

                            wrongAnswers++;
                            System.out.println("Incorrect! press enter to Try again.");
                        } 
                        else 
                        {

                            System.out.println("Correct! nothing is up north go back to the hallway to explore different directions.");
                            visitedRooms.add("Puzzle Room");
                        }
                    }
                }
                case "Key Room" -> {
                    if (!hasKey) {
                        System.out.println("You picked up a key. You can use it to unlock the treasure room,\n it is located east from the hallway, and all the way up north!.");
                        hasKey = true;
                    }
                }
                case "Treasure Room" -> {
                    if (hasKey) {
                        System.out.println("\nYou opened the treasure chest with the key!");
                        System.out.println(" Congratulations! You won the game! ");
                        return;
                    } else {
                        System.out.println("The chest is locked. You need a key from another room! go find it");
                    }
                }
            }
            
            // Check for game over condition
            if (wrongAnswers >= MAX_WRONG) {
                System.out.println("\nToo many incorrect answers. Game Over.");
                return;
            }
            

            System.out.print("Enter a command (e.g., go north, go east, etc..go): ");
            String command = scanner.nextLine().toLowerCase().trim();

            if (command.startsWith("go ")) {
                String direction = command.substring(3);
                if (rooms.get(currentRoom).containsKey(direction)) {
                    currentRoom = rooms.get(currentRoom).get(direction);
                } else {
                    System.out.println("You can't go that way.");
                }
            } else {
                System.out.println("Invalid command. Try: 'go north', 'go east', etc.");
            }
        }
            }
        }
    
