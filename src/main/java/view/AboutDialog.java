package view;

import view.theme.AppTheme;
import javax.swing.*;
import java.awt.*;

// The help screen: one short tab — how to play, nothing more.
class AboutDialog extends JDialog {

    AboutDialog(JFrame parent) {
        super(parent, "About Job Quest", true);
        setSize(520, 620);
        setLocationRelativeTo(parent);
        setResizable(false);

        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(AppTheme.BACKGROUND_COLOR);

        JLabel title = new JLabel("Job Quest — Career Simulation", SwingConstants.CENTER);
        title.setFont(AppTheme.FONT_TITLE);
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        add(title, BorderLayout.NORTH);

        String content = """
            <html>
            <body style='font-family: Segoe UI; padding: 12px;'>
            <h3>How to play</h3>
            <ul>
                <li>Pick a career on the start screen: <b>Doctor</b> ($500), <b>Programmer</b> ($300), <b>Logo Designer</b> ($200), or <b>Typist</b> ($200).</li>
                <li>Click the buildings on the <b>World Map</b> or use the top navigation bar to open screens.</li>
                <li>Do jobs from the <b>Workshop</b>. Each job costs energy (1,000–25,000) and starts a 3-question quiz. Score 50+ to pass.</li>
                <li>Quiz score = 80% accuracy + 20% speed against a 90-second par time.</li>
                <li>A <b>✓</b> marks the correct quiz answer. You can skip questions, and unanswered ones count as skipped when time expires.</li>
                <li>Learn up to 6 skills at the <b>School</b> to unlock higher-paying jobs. Later skills require accumulated playtime (0–110 min).</li>
                <li>Restore health at the <b>Hospital</b> and energy at the <b>Market</b> (24 services total; mixed items appear in both).</li>
                <li>Track active missions, 21 achievements, and detailed session stats in <b>Progress</b>.</li>
                <li>Progress, money, and resources live in memory only and reset when you start a <b>New Game</b> or exit.</li>
            </ul>
            <h3>Pay, XP, and progression formulas</h3>
            <ul>
                <li><b>Final pay</b> = base pay × (1 + level bonus + reputation bonus + job bonus) × quiz multiplier.</li>
                <li><b>Quiz multiplier</b> = 0.5 + (score / 100), scaling pay from 0.5× to 1.5×.</li>
                <li><b>Level bonus:</b> +5% per level (capped at +500%, max Level 100). Next level requires <b>level × 200 XP</b>.</li>
                <li><b>Reputation bonus:</b> +0.5% per point (0–100 scale, capped at +50%). Reputation also sets your title (<i>Newbie</i> to <i>Legendary</i>).</li>
                <li><b>Job bonus:</b> starts at 1 point (+2%) and gains +1 point every 10 completed jobs, capped at 15 points (+30%).</li>
                <li><b>XP earned:</b> 25 + (base pay / 8) (minimum 10 XP). Leveling up completely refills both health and energy.</li>
                <li><b>Passing quiz:</b> grants pay, XP, and reputation (scaled by base pay band and quiz score).</li>
                <li><b>Failed quiz (&lt; 50):</b> still spends the job's energy and deducts 1 or 2 reputation points.</li>
            </ul>
            <h3>Challenges &amp; Achievements</h3>
            <ul>
                <li><b>7 Story Challenges:</b> track completed jobs, total money earned, or skills learned, rewarding money, XP, and <b>+2 reputation</b> each.</li>
                <li><b>21 Achievements:</b> unlock automatically based on total earnings, current balance, completed jobs, and learned skills for extra cash rewards.</li>
            </ul>
            <h3>Resources &amp; survival</h3>
            <ul>
                <li><b>Energy</b> starts at 100,000 and drops by 1 every <b>second</b>.</li>
                <li><b>Health</b> starts at 100 and drops by 1 every <b>60 seconds</b>.</li>
                <li><b>Critical thresholds:</b> below 30 health, energy drain doubles (2 per tick); below 25,000 energy, health drain triples (3 per tick).</li>
                <li><b>Sickness:</b> once every 15 minutes, there is a 10% chance of getting sick, removing 5–10 health.</li>
                <li><b>Knockout penalty:</b> hitting 0 health or energy incurs a $200 fine (when affordable) and blocks all jobs for <b>5 minutes</b>.</li>
            </ul>
            <h3>Shortcuts &amp; Controls</h3>
            <ul>
                <li><b>F11</b> toggle fullscreen/windowed &nbsp;|&nbsp; <b>ESC</b> exit game (with confirmation)</li>
            </ul>
            <p style='color:#666;'>By Amir Khoshdel Louyeh — Java 17, Swing, Maven.</p>
            </body>
            </html>
            """;
        JEditorPane text = new JEditorPane("text/html", content);
        text.setEditable(false);
        text.setCaretPosition(0);
        add(new JScrollPane(text), BorderLayout.CENTER);

        JButton closeButton = AppTheme.createPrimaryButton("Close");
        closeButton.addActionListener(e -> dispose());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottom.setBackground(AppTheme.BACKGROUND_COLOR);
        bottom.add(closeButton);
        add(bottom, BorderLayout.SOUTH);
    }
}
