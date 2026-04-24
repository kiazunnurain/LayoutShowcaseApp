import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

public class LayoutShowcase extends JFrame implements ActionListener {
    
    // Panels with different layouts
    private JPanel panelA;
    private JPanel panelB;
    private JPanel mainCardPanel;
    private CardLayout cardLayout;
    
    // Buttons
    private JButton switchToPanelAButton, switchToPanelBButton;
    
    // Colors
    private final Color PRIMARY_COLOR = new Color(41, 128, 185);
    private final Color ORANGE_COLOR = new Color(230, 126, 34);
    private final Color GREEN_COLOR = new Color(46, 204, 113);
    private final Color BG_COLOR = new Color(236, 240, 241);
    private final Color PANEL_A_COLOR = new Color(255, 248, 225);
    private final Color PANEL_B_COLOR = new Color(225, 240, 255);
    
    public LayoutShowcase() {
        setTitle("Layout Showcase");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 500);
        setLocationRelativeTo(null);
        
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(BG_COLOR);
        
        cardLayout = new CardLayout();
        mainCardPanel = new JPanel(cardLayout);
        mainCardPanel.setBackground(BG_COLOR);
        
        panelA = createPanelWithBorderLayout();
        panelB = createPanelWithGridLayout();
        
        mainCardPanel.add(panelA, "BorderLayout Panel");
        mainCardPanel.add(panelB, "GridLayout Panel");
        
        JPanel headerPanel = createHeaderPanel();
        JPanel buttonPanel = createButtonPanel();
        
        add(headerPanel, BorderLayout.NORTH);
        add(mainCardPanel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
        
        setVisible(true);
    }
    
    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setOpaque(false);
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 15, 15));
        
        JLabel titleLabel = new JLabel("LAYOUT MANAGER DEMONSTRATION", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Dialog", Font.BOLD, 20));
        titleLabel.setForeground(PRIMARY_COLOR);
        
        JLabel subtitleLabel = new JLabel("Compare BorderLayout vs GridLayout", SwingConstants.CENTER);
        subtitleLabel.setFont(new Font("Dialog", Font.PLAIN, 12));
        subtitleLabel.setForeground(Color.GRAY);
        
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 0, 5));
        textPanel.setOpaque(false);
        textPanel.add(titleLabel);
        textPanel.add(subtitleLabel);
        
        headerPanel.add(textPanel, BorderLayout.CENTER);
        
        return headerPanel;
    }
    
    private JPanel createPanelWithBorderLayout() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBackground(PANEL_A_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(ORANGE_COLOR, 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
        
        // North Region
        JPanel northPanel = new JPanel();
        northPanel.setBackground(new Color(230, 126, 34));
        northPanel.setPreferredSize(new Dimension(0, 50));
        JLabel northLabel = new JLabel("NORTH REGION - Top Area", SwingConstants.CENTER);
        northLabel.setForeground(Color.WHITE);
        northLabel.setFont(new Font("Dialog", Font.BOLD, 12));
        northPanel.add(northLabel);
        
        // South Region
        JPanel southPanel = new JPanel();
        southPanel.setBackground(new Color(46, 204, 113));
        southPanel.setPreferredSize(new Dimension(0, 50));
        JLabel southLabel = new JLabel("SOUTH REGION - Bottom Area", SwingConstants.CENTER);
        southLabel.setForeground(Color.WHITE);
        southLabel.setFont(new Font("Dialog", Font.BOLD, 12));
        southPanel.add(southLabel);
        
        // East Region
        JPanel eastPanel = new JPanel();
        eastPanel.setBackground(new Color(52, 152, 219));
        eastPanel.setPreferredSize(new Dimension(100, 0));
        JLabel eastLabel = new JLabel("EAST REGION", SwingConstants.CENTER);
        eastLabel.setForeground(Color.WHITE);
        eastLabel.setFont(new Font("Dialog", Font.BOLD, 12));
        eastPanel.add(eastLabel);
        
        // West Region
        JPanel westPanel = new JPanel();
        westPanel.setBackground(new Color(155, 89, 182));
        westPanel.setPreferredSize(new Dimension(100, 0));
        JLabel westLabel = new JLabel("WEST REGION", SwingConstants.CENTER);
        westLabel.setForeground(Color.WHITE);
        westLabel.setFont(new Font("Dialog", Font.BOLD, 12));
        westPanel.add(westLabel);
        
        // Center Region
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        centerPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        JLabel centerTitle = new JLabel("CENTER REGION - Main Content", SwingConstants.CENTER);
        centerTitle.setFont(new Font("Dialog", Font.BOLD, 14));

        gbc.gridx = 0;
        gbc.gridy = 0;
        centerPanel.add(centerTitle, gbc);
        
        panel.add(northPanel, BorderLayout.NORTH);
        panel.add(southPanel, BorderLayout.SOUTH);
        panel.add(eastPanel, BorderLayout.EAST);
        panel.add(westPanel, BorderLayout.WEST);
        panel.add(centerPanel, BorderLayout.CENTER);
        
        return panel;
    }
    
    private JPanel createPanelWithGridLayout() {
        JPanel panel = new JPanel(new GridLayout(3, 2, 15, 15));
        panel.setBackground(PANEL_B_COLOR);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(PRIMARY_COLOR, 2),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));
        
        // Component 1
        JPanel card1 = new JPanel(new BorderLayout());
        card1.setBackground(new Color(255, 255, 255));
        card1.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
        JLabel label1 = new JLabel("Full Name", SwingConstants.CENTER);
        label1.setFont(new Font("Dialog", Font.BOLD, 12));
        card1.add(label1, BorderLayout.CENTER);
        
        // Component 2
        JTextField field1 = new JTextField("John Doe");
        field1.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Component 3
        JPanel card2 = new JPanel(new BorderLayout());
        card2.setBackground(new Color(255, 255, 255));
        card2.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
        JLabel label2 = new JLabel("Email Address", SwingConstants.CENTER);
        label2.setFont(new Font("Dialog", Font.BOLD, 12));
        card2.add(label2, BorderLayout.CENTER);
        
        // Component 4
        JTextField field2 = new JTextField("user@example.com");
        field2.setHorizontalAlignment(SwingConstants.CENTER);
        
        // Component 5
        JPanel card3 = new JPanel(new BorderLayout());
        card3.setBackground(new Color(255, 255, 255));
        card3.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
        JLabel label3 = new JLabel("Phone Number", SwingConstants.CENTER);
        label3.setFont(new Font("Dialog", Font.BOLD, 12));
        card3.add(label3, BorderLayout.CENTER);
        
        // Component 6
        JTextField field3 = new JTextField("+62 812-3456-7890");
        field3.setHorizontalAlignment(SwingConstants.CENTER);
        
        panel.add(card1);
        panel.add(field1);
        panel.add(card2);
        panel.add(field2);
        panel.add(card3);
        panel.add(field3);
        
        return panel;
    }
    
    private JPanel createButtonPanel() {
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        buttonPanel.setBackground(BG_COLOR);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        
        // BUTTON 1 - WARNA ORANGE
        switchToPanelAButton = new JButton("SHOW PANEL A | BORDERLAYOUT");
        switchToPanelAButton.setBackground(ORANGE_COLOR);
        switchToPanelAButton.setForeground(Color.WHITE);
        switchToPanelAButton.setFont(new Font("Dialog", Font.BOLD, 13));
        switchToPanelAButton.setFocusPainted(false);
        switchToPanelAButton.setOpaque(true);
        switchToPanelAButton.setBorderPainted(false);
        switchToPanelAButton.setPreferredSize(new Dimension(290, 40));
        switchToPanelAButton.addActionListener(this);
        
        // BUTTON 2 - WARNA BIRU
        switchToPanelBButton = new JButton("SHOW PANEL B | GRIDLAYOUT");
        switchToPanelBButton.setBackground(PRIMARY_COLOR);
        switchToPanelBButton.setForeground(Color.WHITE);
        switchToPanelBButton.setFont(new Font("Dialog", Font.BOLD, 13));
        switchToPanelBButton.setFocusPainted(false);
        switchToPanelBButton.setOpaque(true);
        switchToPanelBButton.setBorderPainted(false);
        switchToPanelBButton.setPreferredSize(new Dimension(290, 40));
        switchToPanelBButton.addActionListener(this);
        
        buttonPanel.add(switchToPanelAButton);
        buttonPanel.add(switchToPanelBButton);
        
        return buttonPanel;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == switchToPanelAButton) {
            cardLayout.show(mainCardPanel, "BorderLayout Panel");
            System.out.println("Switched to BorderLayout Panel");
        } else if (e.getSource() == switchToPanelBButton) {
            cardLayout.show(mainCardPanel, "GridLayout Panel");
            System.out.println("Switched to GridLayout Panel");
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new LayoutShowcase();
        });
    }
}