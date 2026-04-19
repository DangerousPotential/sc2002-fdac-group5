package arena.entities;

import arena.actions.Action;
import java.util.List;
import java.util.ArrayList;

public class Goblin extends Enemy {
    public Goblin() {
        super("Goblin", 55, 35, 15, 25);
    }

    @Override
    public List<Action> getAvailableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new arena.actions.BasicAttackAction());
        return actions;
    }
}
