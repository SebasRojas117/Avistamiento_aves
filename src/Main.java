import Views.AvistamientoView;

public class Main {

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new AvistamientoView().setVisible(true);
        });
    }

}