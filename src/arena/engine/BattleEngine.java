package arena.engine;

import arena.entities.Combatant;
import arena.entities.Enemy;
import arena.entities.Player;
import arena.ui.GameUI;
import arena.actions.Action;
import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import arena.engine.weather.*;

public class BattleEngine {
    private List<Player> players;
    private List<Enemy> currentEnemies;
    private List<Enemy> backupEnemies;
    private GameUI ui;
    private TurnOrderStrategy turnOrderStrategy;
    private boolean isGameOver;
    private boolean playerWin;
    private int rounds;
    private WeatherStrategy currentWeather;

    public BattleEngine(List<Player> players, List<Enemy> initialEnemies, List<Enemy> backupEnemies, GameUI ui,
            TurnOrderStrategy strategy) {
        this.players = players;
        this.currentEnemies = initialEnemies;
        this.backupEnemies = backupEnemies;
        this.ui = ui;
        this.turnOrderStrategy = strategy;
        this.isGameOver = false;
        this.playerWin = false;
        this.rounds = 0;

        // Randomly pick an arena weather at battle start
        Random rand = new Random();
        int weatherRoll = rand.nextInt(3);
        if (weatherRoll == 0)
            this.currentWeather = new AcidRainWeather();
        else if (weatherRoll == 1)
            this.currentWeather = new HealingBreezeWeather();
        else
            this.currentWeather = new ClearWeather();
    }
    // Helper for use...
    public void logMessage(String message) {
        ui.displayMessage(message);
    }
    // Get all the active entities
    public List<Combatant> getAliveEnemies() {
        List<Combatant> alive = new ArrayList<>();
        for (Enemy e : currentEnemies) {
            if (!e.isDefeated())
                alive.add(e);
        }
        return alive;
    }

    public List<Combatant> getAlivePlayers() {
        List<Combatant> alive = new ArrayList<>();
        for (Player p : players) {
            if (!p.isDefeated())
                alive.add(p);
        }
        return alive;
    }

    public boolean getPlayerWin() {
        return playerWin;
    }

    public int getRounds() {
        return rounds;
    }

    public void startBattle() {
        while (!isGameOver) {
            rounds++;
            logMessage("\n--- Round " + rounds + " ---");
            if (!(currentWeather instanceof ClearWeather)) {
                logMessage("[Weather Condition: " + currentWeather.getName() + " is active]"); // Additional Feat
            }

            List<Combatant> allCombatants = new ArrayList<>();
            allCombatants.addAll(getAlivePlayers());
            allCombatants.addAll(getAliveEnemies());

            turnOrderStrategy.sortTurnOrder(allCombatants); // With DIP

            for (Combatant c : allCombatants) {
                if (c.isDefeated() || isGameOver)
                    continue;

                c.tickEffects();

                if (!c.canAct()) {
                    logMessage(c.getIncapacitatedMessage()); // Stun...
                    continue;
                }

                if (c instanceof Player) {
                    Player p = (Player) c;
                    p.decreaseCooldown();

                    List<Action> actions = p.getAvailableActions();
                    if (actions.isEmpty())
                        continue;

                    Action action = ui.promptAction(p, actions); // Menu Handling given to UI

                    if (!action.requiresTarget()) {
                        action.execute(p, p, this);
                    } else {
                        List<Combatant> aliveEnemies = getAliveEnemies();
                        if (!aliveEnemies.isEmpty()) {
                            Combatant target = ui.promptTarget(p, aliveEnemies);
                            action.execute(p, target, this);
                        }
                    }
                } else if (c instanceof Enemy) {
                    List<Combatant> alivePlayers = getAlivePlayers();
                    if (!alivePlayers.isEmpty()) {
                        Combatant target = alivePlayers.get(0); // Player
                        Action action = c.getAvailableActions().get(0);
                        action.execute(c, target, this);
                    }
                }

                checkWinConditions(); // See whether game should end here...
            }

            // At the end of the round, apply the environment/weather effect
            if (!isGameOver) {
                currentWeather.applyEffect(allCombatants, this);
                checkWinConditions(); // weather might have defeated someone
            }
        }

        displayEndScreen();
    }

    private void checkWinConditions() {
        if (getAlivePlayers().isEmpty()) {
            isGameOver = true;
            playerWin = false;
        } else if (getAliveEnemies().isEmpty()) {
            if (backupEnemies != null && !backupEnemies.isEmpty()) {
                logMessage("\nInitial wave defeated! Backup enemies spawn in!");
                for (Enemy e : backupEnemies) {
                    currentEnemies.add(e);
                }
                backupEnemies.clear();
            } else {
                isGameOver = true;
                playerWin = true;
            }
        }
    }
    // Different message for winning and losing...
    private void displayEndScreen() {
        if (playerWin) {
            logMessage("\nCongratulations, you have defeated all your enemies.");
            logMessage("Statistics: Remaining HP: " + players.get(0).getHp() + " | Total Rounds: " + rounds);
        } else {
            logMessage("\nDefeated. Don't give up, try again!");
            logMessage("Statistics: Enemies remaining: " + getAliveEnemies().size() + " | Total Rounds Survived: "
                    + rounds);
        }
    }
}
