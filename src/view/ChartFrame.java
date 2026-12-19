
package view;

import service.BenchmarkService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ChartFrame extends JFrame {

    private ChartPanel executionChart;
    private ChartPanel comparisonChart;

    private JComboBox<String> scenarioComboBox;

    public ChartFrame(
            List<BenchmarkService.TestResult> results) {

        setTitle("Benchmark Visualization");
        setSize(1200, 850);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        initComponents(results);
    }

    private void initComponents(
            List<BenchmarkService.TestResult> results) {

        setLayout(new BorderLayout(10, 10));

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(35, 45, 65));
        header.setBorder(
                BorderFactory.createEmptyBorder(15, 20, 15, 20)
        );

        JLabel title = new JLabel("Benchmark Visualization");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 21));

        JLabel subtitle = new JLabel(
                "Insertion Sort vs Merge Sort"
        );
        subtitle.setForeground(new Color(205, 215, 230));

        JPanel titleContainer = new JPanel();
        titleContainer.setLayout(
                new BoxLayout(titleContainer, BoxLayout.Y_AXIS)
        );
        titleContainer.setOpaque(false);
        titleContainer.add(title);
        titleContainer.add(Box.createVerticalStrut(4));
        titleContainer.add(subtitle);

        header.add(titleContainer, BorderLayout.WEST);

        // Filter skenario
        JPanel filterPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filterPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 5, 15)
        );

        scenarioComboBox = new JComboBox<>(new String[]{
                "Best Case",
                "Average Case",
                "Worst Case"
        });

        filterPanel.add(new JLabel("Pilih Skenario:"));
        filterPanel.add(scenarioComboBox);

        // Grafik pertama
        executionChart = new ChartPanel(
                "Execution Time Comparison",
                true
        );

        // Grafik kedua
        comparisonChart = new ChartPanel(
                "Comparison Count Comparison",
                false
        );

        executionChart.setResults(results);
        comparisonChart.setResults(results);

        // Kedua grafik mengikuti filter yang sama
        scenarioComboBox.addActionListener(e -> {
            String scenario =
                    (String) scenarioComboBox.getSelectedItem();

            executionChart.setScenario(scenario);
            comparisonChart.setScenario(scenario);
        });

        JPanel chartsPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        chartsPanel.setBackground(new Color(245, 247, 250));
        chartsPanel.setBorder(
                BorderFactory.createEmptyBorder(5, 15, 15, 15)
        );

        chartsPanel.add(executionChart);
        chartsPanel.add(comparisonChart);

        JScrollPane scrollPane = new JScrollPane(chartsPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(20);
        scrollPane.setBorder(null);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(header, BorderLayout.NORTH);
        topPanel.add(filterPanel, BorderLayout.SOUTH);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
}

