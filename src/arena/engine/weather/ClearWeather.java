package arena.engine.weather;

import arena.entities.Combatant;
import arena.engine.BattleEngine;
import java.util.List;

public class ClearWeather implements WeatherStrategy {
    @Override
    public void applyEffect(List<Combatant> combatants, BattleEngine engine) {
        // Clear weather does nothing (Simulate Normal Conditions)
    }

    @Override
    public String getName() {
        return "Clear Skies";
    }
}
