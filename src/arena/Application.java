package arena;

import arena.entities.*;
import arena.items.*;
import arena.engine.*;
import arena.ui.*;
import java.util.List;
import java.util.ArrayList;
// Entry Point
public class Application {
    public static void main(String[] args) {
        GameUI ui = new ConsoleGameUI();
        ui.showMenu();
        
        ui.displayMessage("\nSelect your Player Class:");
        ui.displayMessage("1. Warrior (HP: 260, ATK: 40, DEF: 20, SPD: 30)");
        ui.displayMessage("2. Wizard (HP: 200, ATK: 50, DEF: 10, SPD: 20)");
        int pChoice = ui.promptInt("Choice: ", 1, 2);
        Player player = (pChoice == 1) ? new Warrior() : new Wizard();
        
        ui.displayMessage("\nSelect your 2 Items:");
        ui.displayMessage("1. Potion (Heal 100HP)");
        ui.displayMessage("2. Power Stone (Trigger special skill without cooldown)");
        ui.displayMessage("3. Smoke Bomb (Invulnerability for 2 turns)");
        
        for (int i = 0; i < 2; i++) {
            int iChoice = ui.promptInt("Select item " + (i+1) + ": ", 1, 3);
            if (iChoice == 1) player.addItem(new Potion());
            else if (iChoice == 2) player.addItem(new PowerStone());
            else if (iChoice == 3) player.addItem(new SmokeBomb());
        }
        
        ui.displayMessage("\nSelect Difficulty Level:");
        ui.displayMessage("1. Easy (Initial Spawn: 3 Goblins)");
        ui.displayMessage("2. Medium (Initial: 1 Goblin, 1 Wolf | Backup: 2 Wolf)");
        ui.displayMessage("3. Hard (Initial: 2 Goblins | Backup: 1 Goblin, 2 Wolf)");
        int diffChoice = ui.promptInt("Choice: ", 1, 3);
        // From Qn Requirement...
        List<Enemy> initial = new ArrayList<>();
        List<Enemy> backup = new ArrayList<>();
        if (diffChoice == 1) {
            initial.add(new Goblin());
            initial.add(new Goblin());
            initial.add(new Goblin());
        } else if (diffChoice == 2) {
            initial.add(new Goblin());
            initial.add(new Wolf());
            backup.add(new Wolf());
            backup.add(new Wolf());
        } else if (diffChoice == 3) {
            initial.add(new Goblin());
            initial.add(new Goblin());
            backup.add(new Goblin());
            backup.add(new Wolf());
            backup.add(new Wolf());
        }
        
        List<Player> players = new ArrayList<>();
        players.add(player);
        // Initialise with all (abstract) dependencies
        BattleEngine engine = new BattleEngine(players, initial, backup, ui, new SpeedBasedTurnOrderStrategy());
        engine.startBattle();
    }
}
