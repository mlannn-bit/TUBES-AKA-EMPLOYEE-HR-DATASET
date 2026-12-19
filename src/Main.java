
import view.MainFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            try {
                UIManager.setLookAndFeel(
                        UIManager.getSystemLookAndFeelClassName()
                );

            } catch (Exception e) {
                System.out.println(
                        "Gagal mengatur tampilan aplikasi."
                );
            }

            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
