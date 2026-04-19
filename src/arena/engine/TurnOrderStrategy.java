package arena.engine;

import arena.entities.Combatant;
import java.util.List;

public interface TurnOrderStrategy {
    void sortTurnOrder(List<Combatant> combatants);
}
