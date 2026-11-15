package model.goals;

import model.AbstractIdentified;
import utils.ProgressMath;
import utils.Require;

// An unlockable goal with a reward.
// Checked against AchievementStats; read via AchievementProvider/AchievementService.
// Final: the stat extractor is part of its construction, not an extension point.
public final class Achievement extends AbstractIdentified {
    private final String id;
    private final String name;
    private final String description;
    private final int rewardMoney;
    private final int requiredValue;
    private final java.util.function.ToIntFunction<AchievementStats> valueExtractor;

    // ----- Construction -----
    // Builds an achievement; valueExtractor reads the current value from stats.
    public Achievement(String id, String name, String description, int rewardMoney,
                       int requiredValue,
                       java.util.function.ToIntFunction<AchievementStats> valueExtractor) {
        String validId = Require.notNull(id, "id");
        if (validId.trim().equals("")) {
            throw new IllegalArgumentException("id required");
        }
        if (requiredValue <= 0) {
            throw new IllegalArgumentException("requiredValue must be > 0");
        }
        if (valueExtractor == null) {
            throw new IllegalArgumentException("valueExtractor required");
        }
        this.id = validId;
        this.name = name;
        this.description = description;
        this.rewardMoney = rewardMoney;
        this.requiredValue = requiredValue;
        this.valueExtractor = valueExtractor;
    }

    // ----- Getter -----
    @Override
    public String getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getRewardMoney() { return rewardMoney; }
    private int getRequiredValue() { return requiredValue; }

    // ----- Queries -----
    public boolean isUnlocked(AchievementStats stats) {
        if (stats == null) {
            return false;
        }
        return stats.hasAchievement(id);
    }

    private int getCurrentValue(AchievementStats stats) {
        return valueExtractor.applyAsInt(stats);
    }

    // True when the current value reaches the requirement.
    public boolean checkRequirement(AchievementStats stats) {
        if (stats == null) {
            return false;
        }
        return getCurrentValue(stats) >= getRequiredValue();
    }

    // Progress from 0 to 100.
    public int getProgress(AchievementStats stats) {
        if (stats == null) {
            return 0;
        }
        return ProgressMath.percent(getCurrentValue(stats), getRequiredValue());
    }

    public String toString() {
        return name + " - " + description;
    }
}
