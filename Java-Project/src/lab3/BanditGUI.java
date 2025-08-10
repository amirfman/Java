package lab3;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class BanditGUI {
    private BanditModel model;
    private PlayThread playThread;

    private JFrame frame;
    private JLabel moneyLabel;
    private JLabel roundsLabel;
    private PlotBarPanel barPanel;
    private PlotPanel plotPanel;
    private JToggleButton autoPlayButton;

    public BanditGUI(BanditModel model) {
        this.model = model;
        this.playThread = new PlayThread(model, this);
        playThread.start();

        createAndShowGUI();
    }

    private void createAndShowGUI() {
        frame = new JFrame("Multi-Armed Bandit GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // Control panel
        JPanel controlPanel = new JPanel(new GridLayout(1, 3));


        JPanel strategyPanel = new JPanel(new FlowLayout());
        JRadioButton randomButton = new JRadioButton("Random");
        JRadioButton greedyButton = new JRadioButton("Epsilon-Greedy");
        ButtonGroup strategyGroup = new ButtonGroup();
        strategyGroup.add(randomButton);
        strategyGroup.add(greedyButton);

        JSpinner epsilonSpinner = new JSpinner(new SpinnerNumberModel(0.15, 0.0, 1.0, 0.05));
        epsilonSpinner.setEnabled(false);

        randomButton.addActionListener(e -> {
            model.setUseGreedy(false);
            epsilonSpinner.setEnabled(false);
        });

        greedyButton.addActionListener(e -> {
            model.setUseGreedy(true);
            epsilonSpinner.setEnabled(true);
            model.setEpsilon((Double)epsilonSpinner.getValue());
        });

        strategyPanel.add(randomButton);
        strategyPanel.add(greedyButton);
        strategyPanel.add(new JLabel("Epsilon:"));
        strategyPanel.add(epsilonSpinner);

        // Play buttons
        JPanel playPanel = new JPanel(new FlowLayout());
        JButton play1Button = new JButton("Play 1x");
        JButton play10Button = new JButton("Play 10x");
        JButton play100Button = new JButton("Play 100x");

        play1Button.addActionListener(e -> {
            model.playRound();
            update();
        });

        play10Button.addActionListener(e -> {
            model.playRounds(10);
            update();
        });

        play100Button.addActionListener(e -> {
            model.playRounds(100);
            update();
        });

        playPanel.add(play1Button);
        playPanel.add(play10Button);
        playPanel.add(play100Button);

        // Auto play and reset
        JPanel autoPanel = new JPanel(new FlowLayout());
        autoPlayButton = new JToggleButton("Auto Play");
        JButton resetButton = new JButton("Reset");

        autoPlayButton.addActionListener(e -> {
            playThread.setRunning(autoPlayButton.isSelected());
        });

        resetButton.addActionListener(e -> {
            model.reset();
            update();
        });

        autoPanel.add(autoPlayButton);
        autoPanel.add(resetButton);

        controlPanel.add(strategyPanel);
        controlPanel.add(playPanel);
        controlPanel.add(autoPanel);

        // Info panel
        JPanel infoPanel = new JPanel(new FlowLayout());
        moneyLabel = new JLabel("Money: 10.00");
        roundsLabel = new JLabel("Rounds: 0");
        infoPanel.add(moneyLabel);
        infoPanel.add(roundsLabel);

        // Plot panels
        barPanel = new PlotBarPanel(model);
        plotPanel = new PlotPanel(model);

        JPanel plotContainer = new JPanel(new GridLayout(2, 1));
        plotContainer.add(barPanel);
        plotContainer.add(plotPanel);

        frame.add(controlPanel, BorderLayout.NORTH);
        frame.add(infoPanel, BorderLayout.CENTER);
        frame.add(plotContainer, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }

    public void update() {
        moneyLabel.setText(String.format("Money: %.2f", model.getMoney()));
        roundsLabel.setText(String.format("Rounds: %d", model.getRoundsPlayed()));
        barPanel.repaint();
        plotPanel.repaint();
    }
}