package View;

import javax.swing.SwingUtilities;

// classe para inicializacao do app
public class aberturaApp {
	public static void main(String[] args) {
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				telaInicial a = new telaInicial();
				a.setLocationRelativeTo(null);
				a.setVisible(true);
			}
		});
	}
}
