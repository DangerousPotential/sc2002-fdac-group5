package arena.ui;

import arena.entities.Combatant;
import arena.actions.Action;
import arena.items.Item;
import java.util.List;

public interface GameUI {
    void displayMessage(String message);
    void showMenu();
    int promptInt(String prompt, int min, int max);
    Action promptAction(Combatant player, List<Action> availableActions);
    Combatant promptTarget(Combatant player, List<Combatant> possibleTargets);
    Item selectItem(List<Item> inventory);
}
