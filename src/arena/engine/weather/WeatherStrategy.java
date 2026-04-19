package arena.engine.weather;

import arena.entities.Combatant;
import arena.engine.BattleEngine;
import java.util.List;

public interface WeatherStrategy {
    void applyEffect(List<Combatant> combatants, BattleEngine engine);
    String getName();
}
