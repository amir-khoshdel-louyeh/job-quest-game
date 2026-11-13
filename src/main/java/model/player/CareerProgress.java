package model.player;

import utils.GameBalance;
import utils.ProgressMath;
import utils.Require;

// Tracks level, experience, and reputation.
// Used by model.player.Player (sole owner); read via PlayerView.
final class CareerProgress {
    private static final int MAX_LEVEL = GameBalance.MAX_LEVEL;
    private static final int MAX_REPUTATION = GameBalance.MAX_REPUTATION;

    private int level = 1;
    private int experience = 0;
    private int reputation = 0;

    // ----- Construction -----
    CareerProgress() {
    }

    // ----- Getter -----
    int getLevel() {
        return level;
    }

    int getExperience() {
        return experience;
    }

    int getReputation() {
        return reputation;
    }

    // ----- Setter -----
    private void setLevel(int newLevel) {
        if (newLevel < 1) { newLevel = 1;}
        if (newLevel > MAX_LEVEL) { newLevel = MAX_LEVEL;}
        this.level = newLevel;
    }

    private void setReputation(int newRep) {
        if (newRep < 0) {
            newRep = 0;
        }
        if (newRep > MAX_REPUTATION) {
            newRep = MAX_REPUTATION;
        }
        this.reputation = newRep;
    }

    private void setExperience(int newExp) {
        if (newExp < 0) {
            newExp = 0;
        }
        this.experience = newExp;
    }

    // ----- Commands -----
    // Adds XP and levels up as many times as the amount allows.
    boolean addExperience(int amount) {
        Require.notNegative(amount, "amount");
        if (amount == 0) {
            return false;
        }
        setExperience(experience + amount);
        boolean leveledUp = false;
        while (level < MAX_LEVEL && experience >= getRequiredExperienceForNextLevel()) {
            int need = getRequiredExperienceForNextLevel();
            setExperience(experience - need);
            setLevel(level + 1);
            leveledUp = true;
        }
        return leveledUp;
    }

    void gainReputation(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setReputation(reputation + amount);
        }
    }

    void loseReputation(int amount) {
        Require.notNegative(amount, "amount");
        if (amount > 0) {
            setReputation(reputation - amount);
        }
    }

    // ----- Queries -----
    int getRequiredExperienceForNextLevel() {
        return level * 200;
    }

    int getExperiencePercentage() {
        return ProgressMath.percent(experience, getRequiredExperienceForNextLevel());
    }

}
