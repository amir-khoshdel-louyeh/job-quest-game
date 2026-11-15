package view;

import controller.contract.GameStarter;
import provider.contract.ProfessionCatalog;
import view.contract.MiniGameLauncher;
import view.theme.AppTheme;
import utils.Require;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// The app window: starts maximized with standard exit button (X).
// F11 toggles the maximized/windowed layout; ESC asks before exiting.
public class MainFrame extends JFrame {
    // All three collaborators are contracts; main.Main wires the concretes.
    private final ProfessionCatalog professionOptions;
    private final GameStarter gameStarter;
    private final MiniGameLauncher workGame;
    // Restored when F11 leaves the maximized state.
    private Rectangle windowedBounds;

    public MainFrame(ProfessionCatalog professionOptions, GameStarter gameStarter,
                     MiniGameLauncher workGame) {
        this.professionOptions = Require.notNull(professionOptions, "professionOptions");
        this.gameStarter = Require.notNull(gameStarter, "gameStarter");
        this.workGame = Require.notNull(workGame, "workGame");
        AppTheme.initialize();
        
        setTitle("Job Quest - Professional Career Simulation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        this.windowedBounds = defaultWindowedBounds();
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setSize(Toolkit.getDefaultToolkit().getScreenSize());

        
        setFocusable(true);
        requestFocusInWindow();
        installKeyBindings();
        // Icon is cosmetic: skip it silently when the resource is absent.
        java.net.URL iconUrl = getClass().getResource("/images/icon.png");
        if (iconUrl != null) {
            setIconImage(Toolkit.getDefaultToolkit().getImage(iconUrl));
        }
        getContentPane().setBackground(AppTheme.BACKGROUND_COLOR);
        
        // Show start panel - pick a career, no login needed
        showStartPanel();
        
        setVisible(true);
    }

    // Builds the start screen with the shared career catalog.
    final void showStartPanel() {
        showPanel(new StartPanel(this, professionOptions, gameStarter, workGame));
    }
    
    final void showPanel(JPanel panel) {
        SwingUtilities.invokeLater(() -> {
            setContentPane(panel);
            revalidate();
            repaint();
        });
    }

    // ----- Window keys -----
    // Root-pane bindings survive content-pane swaps, so they are installed once.
    private void installKeyBindings() {
        InputMap input = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actions = getRootPane().getActionMap();

        input.put(KeyStroke.getKeyStroke(KeyEvent.VK_F11, 0), "toggleWindowedMode");
        actions.put("toggleWindowedMode", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                toggleWindowedMode();
            }
        });

        input.put(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0), "confirmExit");
        actions.put("confirmExit", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                confirmExit();
            }
        });
    }

    // Leaves the maximized state with the saved bounds, or maximizes again.
    private void toggleWindowedMode() {
        if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
            setExtendedState(JFrame.NORMAL);
            setBounds(windowedBounds);
        } else {
            windowedBounds = getBounds();
            setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
    }

    // ESC is destructive, so it asks first; the X button keeps its usual behaviour.
    private void confirmExit() {
        int choice = JOptionPane.showConfirmDialog(this,
                "Exit Job Quest?", "Exit", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (choice == JOptionPane.YES_OPTION) {
            dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING));
        }
    }

    private static Rectangle defaultWindowedBounds() {
        Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        int width = Math.min(1200, screen.width - 80);
        int height = Math.min(800, screen.height - 80);
        return new Rectangle((screen.width - width) / 2, (screen.height - height) / 2,
                width, height);
    }
}
