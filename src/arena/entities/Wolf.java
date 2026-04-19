package arena.entities;

import arena.actions.Action;
import java.util.List;
import java.util.ArrayList;

public class Wolf extends Enemy {
    public Wolf() {
        super("Wolf", 40, 45, 5, 35);
    }

    @Override
    public List<Action> getAvailableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new arena.actions.BasicAttackAction());
        return actions;
    }
}
