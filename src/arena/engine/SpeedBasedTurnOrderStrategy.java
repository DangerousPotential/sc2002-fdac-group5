package arena.engine;

import arena.entities.Combatant;
import java.util.List;
import java.util.Comparator;

public class SpeedBasedTurnOrderStrategy implements TurnOrderStrategy {
    @Override
    public void sortTurnOrder(List<Combatant> combatants) {
        // Sort descending by speed (Similar to Lab)
        combatants.sort(new Comparator<Combatant>() {
            @Override
            public int compare(Combatant c1, Combatant c2) {
                return Integer.compare(c2.getSpeed(), c1.getSpeed());
            }
        });
    }
}
