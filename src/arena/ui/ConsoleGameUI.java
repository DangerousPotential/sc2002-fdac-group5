package arena.ui;

import arena.entities.Combatant;
import arena.actions.Action;
import arena.items.Item;
import java.util.List;
import java.util.Scanner;

public class ConsoleGameUI implements GameUI {
    private Scanner scanner;

    public ConsoleGameUI() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public void displayMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showMenu() {
        System.out.println("Welcome to the Turn-Based Combat Arena!");
    }

    @Override
    public int promptInt(String prompt, int min, int max) { // logic to ensure option is valid
        int choice = -1;
        while (true) {
            System.out.print(prompt);
            try {
                choice = Integer.parseInt(scanner.nextLine());
                if (choice >= min && choice <= max) {
                    return choice;
                } else {
                    System.out.println("Invalid choice. Please select between " + min + " and " + max + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    @Override
    public Action promptAction(Combatant player, List<Action> availableActions) { // logic for them to choose action
        System.out.println("\nSelect an action for " + player.getName() + " (HP: " + player.getHp() + "/" + player.getMaxHp() + "):");
        for (int i = 0; i < availableActions.size(); i++) {
            System.out.println((i + 1) + ". " + availableActions.get(i).getName());
        }
        int choice = promptInt("Choice: ", 1, availableActions.size());
        return availableActions.get(choice - 1);
    }

    @Override
    public Combatant promptTarget(Combatant player, List<Combatant> possibleTargets) { // logic for them to choose target
        System.out.println("Select a target:");
        for (int i = 0; i < possibleTargets.size(); i++) {
            Combatant target = possibleTargets.get(i);
            System.out.println((i + 1) + ". " + target.getName() + " (HP: " + target.getHp() + "/" + target.getMaxHp() + ")");
        }
        int choice = promptInt("Choice: ", 1, possibleTargets.size());
        return possibleTargets.get(choice - 1);
    }

    @Override
    public Item selectItem(List<Item> inventory) { // logic for them to choose item
        if (inventory.isEmpty()) {
            System.out.println("Inventory is empty.");
            return null;
        }
        System.out.println("Select an item:");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i).getName());
        }
        int choice = promptInt("Choice: ", 1, inventory.size());
        return inventory.get(choice - 1);
    }
}
