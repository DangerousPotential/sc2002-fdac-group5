package arena.entities;

import arena.actions.Action;
import java.util.List;
import java.util.ArrayList;

public class Wizard extends Player {
    public Wizard() {
        super("Wizard", 200, 50, 10, 20);
    }

    @Override
    public List<Action> getAvailableActions() {
        List<Action> actions = new ArrayList<>();
        actions.add(new arena.actions.BasicAttackAction());
        actions.add(new arena.actions.DefendAction());
        if (getSkillCooldown() <= 0) {
            actions.add(new arena.actions.ArcaneBlastAction());
        }
        for (arena.items.Item item : getInventory()) {
            actions.add(new arena.actions.UseItemAction(item));
        }
        actions.add(new arena.actions.RestAction());
        return actions;
    }
}
