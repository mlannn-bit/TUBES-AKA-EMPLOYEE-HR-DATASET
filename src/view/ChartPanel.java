
package view;

import service.BenchmarkService;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.TreeSet;

public class ChartPanel extends JPanel {

    private List<BenchmarkService.TestResult> results;
    private String scenario;
    private final boolean showTime;
    private final String chartTitle;

    public ChartPanel(String chartTitle, boolean showTime) {
        this.chartTitle = chartTitle;
        this.showTime = showTime;
        this.scenario = "Best Case";
        this.results = new ArrayList<>();

        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(900, 350));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    }

    public void setResults(List<BenchmarkService.TestResult> results) {
        this.results = new ArrayList<>(results);
        repaint();
    }

    public void setScenario(String scenario) {
        this.scenario = scenario;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        List<BenchmarkService.TestResult> filtered = results.stream()
                .filter(r -> r.getScenario().equals(scenario))
                .sorted(Comparator.comparingInt(
                        BenchmarkService.TestResult::getDataSize
                ))
                .toList();

        int left = 85;
        int right = getWidth() - 40;
        int top = 65;
        int bottom = getHeight() - 65;

        g2.setColor(new Color(35, 45, 65));
        g2.setFont(new Font("SansSerif", Font.BOLD, 17));
        g2.drawString(chartTitle, left, 30);

        if (filtered.isEmpty()) {
            g2.setColor(Color.GRAY);
            g2.setFont(new Font("SansSerif", Font.PLAIN, 14));
            g2.drawString(
                    "Belum ada hasil benchmark.",
                    left,
                    getHeight() / 2
            );
            g2.dispose();
            return;
        }

        double maxValue = filtered.stream()
                .mapToDouble(r -> showTime
                        ? r.getExecutionTime()
                        : r.getComparisons())
                .max()
                .orElse(1);

        if (maxValue <= 0) {
            maxValue = 1;
        }

        // Grid dan label sumbu Y
        g2.setFont(new Font("SansSerif", Font.PLAIN, 11));

        for (int i = 0; i <= 5; i++) {
            int y = bottom - i * (bottom - top) / 5;

            g2.setColor(new Color(225, 230, 235));
            g2.drawLine(left, y, right, y);

            double value = maxValue * i / 5.0;

            String label = showTime
                    ? String.format("%.2f", value)
                    : String.format("%.0f", value);

            g2.setColor(Color.DARK_GRAY);

            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(
                    label,
                    left - fm.stringWidth(label) - 10,
                    y + 4
            );
        }

        // Sumbu
        g2.setColor(Color.DARK_GRAY);
        g2.drawLine(left, top, left, bottom);
        g2.drawLine(left, bottom, right, bottom);

        // Ukuran data
        TreeSet<Integer> sizeSet = new TreeSet<>();

        for (BenchmarkService.TestResult result : filtered) {
            sizeSet.add(result.getDataSize());
        }

        List<Integer> sizes = new ArrayList<>(sizeSet);

        for (int i = 0; i < sizes.size(); i++) {
            int x = getXPosition(i, sizes.size(), left, right);

            String label = String.valueOf(sizes.get(i));
            FontMetrics fm = g2.getFontMetrics();

            g2.drawString(
                    label,
                    x - fm.stringWidth(label) / 2,
                    bottom + 20
            );
        }

        // Label sumbu X
        g2.setFont(new Font("SansSerif", Font.BOLD, 12));
        g2.drawString(
                "Ukuran Data (n)",
                (left + right) / 2 - 45,
                getHeight() - 15
        );

        // Garis algoritma
        drawAlgorithm(
                g2, filtered, sizes,
                "Insertion Sort",
                new Color(220, 75, 75),
                maxValue, left, right, top, bottom
        );

        drawAlgorithm(
                g2, filtered, sizes,
                "Merge Sort",
                new Color(45, 115, 190),
                maxValue, left, right, top, bottom
        );

        // Legenda
        drawLegend(g2, left + 180, 48,
                "Insertion Sort", new Color(220, 75, 75));

        drawLegend(g2, left + 340, 48,
                "Merge Sort", new Color(45, 115, 190));

        g2.dispose();
    }

    private void drawAlgorithm(
            Graphics2D g2,
            List<BenchmarkService.TestResult> data,
            List<Integer> sizes,
            String algorithm,
            Color color,
            double maxValue,
            int left,
            int right,
            int top,
            int bottom) {

        g2.setColor(color);
        g2.setStroke(new BasicStroke(2.5f));

        int previousX = -1;
        int previousY = -1;

        for (int i = 0; i < sizes.size(); i++) {

            int size = sizes.get(i);

            BenchmarkService.TestResult result = data.stream()
                    .filter(r -> r.getDataSize() == size
                            && r.getAlgorithm().equals(algorithm))
                    .findFirst()
                    .orElse(null);

            if (result == null) {
                continue;
            }

            double value = showTime
                    ? result.getExecutionTime()
                    : result.getComparisons();

            int x = getXPosition(i, sizes.size(), left, right);

            int y = bottom - (int) (
                    value / maxValue * (bottom - top)
            );

            if (previousX != -1) {
                g2.drawLine(previousX, previousY, x, y);
            }

            g2.fillOval(x - 5, y - 5, 10, 10);

            previousX = x;
            previousY = y;
        }
    }

    private int getXPosition(
            int index, int total, int left, int right) {

        if (total <= 1) {
            return (left + right) / 2;
        }

        return left + index * (right - left) / (total - 1);
    }

    private void drawLegend(
            Graphics2D g2,
            int x,
            int y,
            String label,
            Color color) {

        g2.setColor(color);
        g2.fillOval(x, y - 9, 10, 10);

        g2.setColor(Color.DARK_GRAY);
        g2.drawString(label, x + 15, y);
    }
}
