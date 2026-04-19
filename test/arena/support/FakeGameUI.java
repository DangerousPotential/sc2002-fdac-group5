package arena.support;

import arena.actions.Action;
import arena.entities.Combatant;
import arena.items.Item;
import arena.ui.GameUI;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

/**
 * Script-driven GameUI used in tests. We queue up actions/targets that
 * should be returned in order by promptAction / promptTarget.
 *
 * If the queue is empty, we fall back to the first available action/target
 * so tests don't blow up just because someone didn't script enough turns.
 */
public class FakeGameUI implements GameUI {

    public final java.util.List<String> log = new java.util.ArrayList<>();
    private final Deque<Class<? extends Action>> scriptedActions = new ArrayDeque<>();
    private final Deque<Integer> scriptedTargetIdx = new ArrayDeque<>();

    public void queueAction(Class<? extends Action> type) { scriptedActions.add(type); }
    public void queueTarget(int idx) { scriptedTargetIdx.add(idx); }

    @Override
    public void displayMessage(String message) { log.add(message); }

    @Override
    public void showMenu() { /* nothing */ }

    @Override
    public int promptInt(String prompt, int min, int max) { return min; }

    @Override
    public Action promptAction(Combatant player, List<Action> availableActions) {
        if (!scriptedActions.isEmpty()) {
            Class<? extends Action> want = scriptedActions.poll();
            for (Action a : availableActions) {
                if (want.isInstance(a)) return a;
            }
        }
        return availableActions.get(0);
    }

    @Override
    public Combatant promptTarget(Combatant player, List<Combatant> possibleTargets) {
        if (!scriptedTargetIdx.isEmpty()) {
            int idx = scriptedTargetIdx.poll();
            if (idx >= 0 && idx < possibleTargets.size()) return possibleTargets.get(idx);
        }
        return possibleTargets.get(0);
    }

    @Override
    public Item selectItem(List<Item> inventory) {
        return inventory.isEmpty() ? null : inventory.get(0);
    }
}
