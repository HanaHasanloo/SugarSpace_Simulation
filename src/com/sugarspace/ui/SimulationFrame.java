package com.sugarspace.ui;

import com.sugarspace.engine.ITickEngine;
import com.sugarspace.world.IWorld;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;


public class SimulationFrame extends JFrame implements ITickListener {

    // Variables declaration - do not modify--------
    private JButton btnContinue;
    private JButton btnStart;
    private JButton btnStop;
    private JPanel jPanel1;
    private JLabel lblAgents;
    private JLabel lblTick;

    private final IWorld world;
    private final ITickEngine engine;
    private final ISimulationClock clock;
    // End of variables declaration------------------

    public SimulationFrame(ITickEngine engine, IWorld world) {
        this(engine, world, new SimulationConfig(500, 600,
                "D:\\sugar_wealth.txt", "D:\\spice_wealth.txt"));
    }

    public SimulationFrame(ITickEngine engine, IWorld world, ISimulationConfig config) {

        initComponents();

        this.world = world;
        this.engine = engine;
        this.clock = new SimulationClock(engine, world, config, this);

        jPanel1.setLayout(new BorderLayout());
        jPanel1.add(new WorldPanel(world), BorderLayout.CENTER);
        jPanel1.revalidate();

        setupKeyBindings();
        refreshLabels(engine.getCurrentTick());
    }

    //---ITickListener implementation---------------------------------------
    @Override
    public void onTick(int currentTick) {

        jPanel1.repaint();
        refreshLabels(currentTick);
    }

    @Override
    public void onSimulationFinished() {
        System.out.println("Simulation finished!");
    }

    //---Helper Methods------------------------------------------------------
    private void refreshLabels(int currentTick) {

        lblTick.setText("Tick: " + currentTick);
        lblAgents.setText("Alive Agents: " + world.getHabitants().getAgentNum());
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new JPanel();
        btnStart = new JButton();
        btnStop = new JButton();
        btnContinue = new JButton();
        lblTick = new JLabel();
        lblAgents = new JLabel();

        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        GroupLayout jPanel1Layout = new GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
                jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGap(0, 791, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
                jPanel1Layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGap(0, 0, Short.MAX_VALUE)
        );

        btnStart.setBackground(new Color(120, 42, 236));
        btnStart.setText("Start");
        btnStart.setBorder(null);
        btnStart.addActionListener(this::btnStartActionPerformed);

        btnStop.setBackground(new Color(123, 70, 206));
        btnStop.setText("Stop");
        btnStop.setBorder(null);
        btnStop.addActionListener(this::btnStopActionPerformed);

        btnContinue.setBackground(new Color(181, 133, 231));
        btnContinue.setText("Continue");
        btnContinue.setBorder(null);
        btnContinue.addActionListener(this::btnContinueActionPerformed);


        lblTick.setBackground(new Color(255, 255, 255));
        lblTick.setText("Tick:");

        lblAgents.setText("Agent Alive:");

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel1, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE)
                                .addGap(143, 143, 143)
                                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                                        .addComponent(btnStart, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnStop, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnContinue, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblAgents, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblTick, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(143, 143, 143))
        );
        layout.setVerticalGroup(
                layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel1, GroupLayout.DEFAULT_SIZE,GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addComponent(btnStart, GroupLayout.PREFERRED_SIZE, 27, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnStop)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnContinue)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTick, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblAgents)
                                .addContainerGap(450, Short.MAX_VALUE))
        );

        layout.linkSize(SwingConstants.VERTICAL, new Component[]{btnContinue, btnStart, btnStop, lblAgents, lblTick});

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void setupKeyBindings(){
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("ENTER"), "Start");
        actionMap.put("Start", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                btnStartActionPerformed(e);
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("S"), "Stop");
        actionMap.put("Stop", new AbstractAction(){
            @Override
            public void actionPerformed(ActionEvent e) {
                btnStopActionPerformed(e);
            }
        });

        inputMap.put(KeyStroke.getKeyStroke("C"), "Continue");
        actionMap.put("Continue", new AbstractAction(){
            @Override
            public void actionPerformed(ActionEvent e) {
                btnContinueActionPerformed(e);
            }
        });
    }

    private void btnStartActionPerformed(ActionEvent evt) {

        clock.stop();

        jPanel1.removeAll();
        jPanel1.setLayout(new BorderLayout());

        jPanel1.add(new WorldPanel(world), BorderLayout.CENTER);
        jPanel1.revalidate();
        jPanel1.repaint();

        refreshLabels(engine.getCurrentTick());

        clock.start();
    }

    private void btnStopActionPerformed(ActionEvent evt) {
        clock.stop();
    }

    private void btnContinueActionPerformed(ActionEvent evt) {
        clock.start();
    }
}

