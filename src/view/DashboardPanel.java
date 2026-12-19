
package view;

import model.Employee;
import service.BenchmarkService;
import util.CSVReader;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class DashboardPanel extends JPanel {

    private JTextField inputSizeField;
    private JComboBox<String> orderComboBox;

    private JButton runButton;
    private JButton chartButton;

    private JLabel statusLabel;
    private JLabel datasetLabel;

    private JTable resultTable;
    private DefaultTableModel tableModel;

    private List<Employee> employees;
    private List<BenchmarkService.TestResult> lastResults;

    private BenchmarkService benchmarkService;

    public DashboardPanel() {
        benchmarkService = new BenchmarkService();
        lastResults = new ArrayList<>();

        employees = CSVReader.readEmployees(
                "dataset/employee_data.csv"
        );

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(18, 22, 12, 22));
        setBackground(new Color(245, 247, 250));

        // INPUT PANEL
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 230)),
                BorderFactory.createEmptyBorder(15, 18, 15, 18)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 8, 7, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel inputLabel = new JLabel("Ukuran Data");
        inputLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        inputSizeField = new JTextField();
        inputSizeField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        inputSizeField.setPreferredSize(new Dimension(350, 36));

        JLabel orderLabel = new JLabel("Urutan Sorting");
        orderLabel.setFont(new Font("SansSerif", Font.BOLD, 13));

        orderComboBox = new JComboBox<>(
                new String[]{"Ascending", "Descending"}
        );

        // Tombol benchmark
        runButton = new JButton("Jalankan Benchmark");
        runButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        runButton.setBackground(new Color(45, 100, 180));
        runButton.setForeground(Color.WHITE);
        runButton.setOpaque(true);
        runButton.setContentAreaFilled(true);
        runButton.setBorderPainted(false);
        runButton.setFocusPainted(false);
        runButton.setPreferredSize(new Dimension(190, 38));

        runButton.addActionListener(e -> runBenchmark());

        // Tombol grafik
        chartButton = new JButton("Lihat Grafik");
        chartButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        chartButton.setBackground(new Color(35, 45, 65));
        chartButton.setForeground(Color.WHITE);
        chartButton.setOpaque(true);
        chartButton.setContentAreaFilled(true);
        chartButton.setBorderPainted(false);
        chartButton.setFocusPainted(false);
        chartButton.setEnabled(false);
        chartButton.setPreferredSize(new Dimension(190, 38));

        chartButton.addActionListener(e -> openCharts());

        datasetLabel = new JLabel(
                "Dataset tersedia: " + employees.size() + " karyawan"
        );
        datasetLabel.setForeground(new Color(100, 110, 120));

        // Layout input
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        inputPanel.add(inputLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        inputPanel.add(inputSizeField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0;
        inputPanel.add(orderLabel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        inputPanel.add(orderComboBox, gbc);

        // Dua tombol
        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT, 8, 0)
        );
        buttonPanel.setOpaque(false);

        buttonPanel.add(runButton);
        buttonPanel.add(chartButton);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        inputPanel.add(buttonPanel, gbc);

        gbc.gridy = 3;
        inputPanel.add(datasetLabel, gbc);

        // TABEL HASIL
        String[] columns = {
                "Ukuran Data",
                "Skenario",
                "Algoritma",
                "Waktu (ms)",
                "Perbandingan"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        resultTable = new JTable(tableModel);
        resultTable.setRowHeight(30);
        resultTable.setFont(new Font("SansSerif", Font.PLAIN, 13));

        resultTable.getTableHeader().setFont(
                new Font("SansSerif", Font.BOLD, 13)
        );

        resultTable.getTableHeader().setBackground(
                new Color(230, 235, 242)
        );

        JScrollPane tableScrollPane = new JScrollPane(resultTable);
        tableScrollPane.setBorder(BorderFactory.createTitledBorder(
                "Hasil Benchmark"
        ));

        statusLabel = new JLabel(
                "Masukkan ukuran data untuk memulai."
        );

        statusLabel.setForeground(new Color(75, 85, 95));

        add(inputPanel, BorderLayout.NORTH);
        add(tableScrollPane, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);

        if (employees.isEmpty()) {
            runButton.setEnabled(false);
            statusLabel.setText(
                    "Dataset gagal dimuat. Periksa lokasi file CSV."
            );
        }
    }

    private void runBenchmark() {

        List<Integer> dataSizes;

        try {
            dataSizes = parseDataSizes(inputSizeField.getText());

        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage(),
                    "Input Tidak Valid",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        boolean ascending =
                orderComboBox.getSelectedItem().equals("Ascending");

        runButton.setEnabled(false);
        chartButton.setEnabled(false);

        inputSizeField.setEnabled(false);
        orderComboBox.setEnabled(false);

        tableModel.setRowCount(0);
        lastResults.clear();

        statusLabel.setText("Benchmark sedang berjalan...");

        SwingWorker<List<BenchmarkService.TestResult>, Void> worker =
                new SwingWorker<>() {

            @Override
            protected List<BenchmarkService.TestResult> doInBackground() {
                return benchmarkService.runTests(
                        employees,
                        dataSizes,
                        ascending
                );
            }

            @Override
            protected void done() {
                try {
                    List<BenchmarkService.TestResult> results = get();

                    lastResults = new ArrayList<>(results);

                    for (BenchmarkService.TestResult result : results) {
                        tableModel.addRow(new Object[]{
                                result.getDataSize(),
                                result.getScenario(),
                                result.getAlgorithm(),
                                String.format(
                                        java.util.Locale.US,
                                        "%.4f",
                                        result.getExecutionTime()
                                ),
                                result.getComparisons()
                        });
                    }

                    chartButton.setEnabled(!results.isEmpty());

                    statusLabel.setText(
                            "Benchmark selesai! Total pengujian: "
                                    + results.size()
                    );

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    statusLabel.setText("Benchmark terganggu.");

                } catch (ExecutionException e) {
                    JOptionPane.showMessageDialog(
                            DashboardPanel.this,
                            "Terjadi kesalahan: "
                                    + e.getCause().getMessage(),
                            "Benchmark Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    statusLabel.setText("Benchmark gagal.");

                } finally {
                    runButton.setEnabled(true);
                    inputSizeField.setEnabled(true);
                    orderComboBox.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    private void openCharts() {
        if (lastResults.isEmpty()) {
            return;
        }

        ChartFrame chartFrame = new ChartFrame(lastResults);
        chartFrame.setVisible(true);
    }

    private List<Integer> parseDataSizes(String input) {

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Ukuran data tidak boleh kosong."
            );
        }

        String[] values = input.split(",", -1);
        List<Integer> sizes = new ArrayList<>();

        for (String value : values) {
            try {
                int size = Integer.parseInt(value.trim());

                if (size < 1 || size > 3000) {
                    throw new IllegalArgumentException(
                            "Ukuran data harus antara 1 sampai 3000."
                    );
                }

                if (size > employees.size()) {
                    throw new IllegalArgumentException(
                            "Ukuran data melebihi jumlah data dalam dataset."
                    );
                }

                sizes.add(size);

            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(
                        "Input harus berupa angka dan dipisahkan dengan koma."
                );
            }
        }

        return sizes;
    }
}
