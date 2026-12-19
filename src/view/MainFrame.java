
package view;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private DashboardPanel dashboardPanel;

    public MainFrame() {
        setTitle("Employee HR Dataset - Algorithm Benchmark");
        setSize(1200, 850);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setMinimumSize(new Dimension(1000, 700));

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        // Header aplikasi
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(35, 45, 65));

        headerPanel.setBorder(
                BorderFactory.createEmptyBorder(12, 25, 12, 25)
        );

        JLabel titleLabel = new JLabel(
                "Employee HR Dataset Benchmark"
        );

        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(
                new Font("SansSerif", Font.BOLD, 21)
        );

        JLabel subtitleLabel = new JLabel(
                "Insertion Sort vs Merge Sort"
        );

        subtitleLabel.setForeground(
                new Color(200, 210, 225)
        );

        subtitleLabel.setFont(
                new Font("SansSerif", Font.PLAIN, 12)
        );

        JPanel titleContainer = new JPanel();

        titleContainer.setLayout(
                new BoxLayout(titleContainer, BoxLayout.Y_AXIS)
        );

        titleContainer.setOpaque(false);

        titleContainer.add(titleLabel);
        titleContainer.add(Box.createVerticalStrut(3));
        titleContainer.add(subtitleLabel);

        headerPanel.add(titleContainer, BorderLayout.WEST);

        // Dashboard utama
        dashboardPanel = new DashboardPanel();

        add(headerPanel, BorderLayout.NORTH);
        add(dashboardPanel, BorderLayout.CENTER);
    }
}
