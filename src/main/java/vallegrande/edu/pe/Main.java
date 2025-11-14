package vallegrande.edu.pe;

import vallegrande.edu.pe.View.FrmPrincipal;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrmPrincipal frm = new FrmPrincipal();
            frm.setVisible(true);
        });
    }
}