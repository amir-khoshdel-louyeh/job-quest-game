package model.player;

import utils.GameBalance;

// Tracks jobs completed and the job bonus (+1 per 10 jobs, max +30%).
// Used by model.player.Player (sole owner); read via Player/PlayerController/JobRewardService.
final class JobRecord {
    private static final int MAX_JOB_BONUS = GameBalance.MAX_JOB_BONUS;

    private int totalJobsCompleted = 0;
    private int jobBonus = 0;

    // ----- Construction -----
    JobRecord() {
    }

    // ----- Getter -----
    int getTotalJobsCompleted() {
        return totalJobsCompleted;
    }

    int getJobBonus() {
        return jobBonus;
    }

    // ----- Setter -----
    private void setTotalJobsCompleted(int total) {
        if (total < 0) {
            total = 0;
        }
        this.totalJobsCompleted = total;
    }

    private void setJobBonus(int jobBonus) {
        if (jobBonus < 0) {
            jobBonus = 0;
        }
        if (jobBonus > MAX_JOB_BONUS) {
            jobBonus = MAX_JOB_BONUS;
        }
        this.jobBonus = jobBonus;
    }

    // ----- Commands -----
    void addCompletedJob() {
        setTotalJobsCompleted(this.totalJobsCompleted + 1);
        if (this.totalJobsCompleted % 10 == 0) {
            grantJobBonusIncrement();
        }
    }

    void grantStartingBonus() {
        if (this.jobBonus == 0) {
            setJobBonus(1);
        }
    }

    // ----- Private helpers -----
    private void grantJobBonusIncrement() {
        setJobBonus(this.jobBonus + 1);
    }

}
