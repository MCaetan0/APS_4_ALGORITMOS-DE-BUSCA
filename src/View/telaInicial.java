package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.UIManager;

public class telaInicial extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;

	public telaInicial() {
		UIManager.put("OptionPane.yesButtonText", "Sim");
		UIManager.put("OptionPane.noButtonText", "Não");
		UIManager.put("OptionPane.cancelButtonText", "Cancelar");

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				confirmarSaida();
			}
		});

		setTitle("SAPA");
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(0, 0, 700, 280);
		contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setBorder(null);
		panel.setLayout(null);
		panel.setBackground(new Color(255, 248, 220));
		contentPane.add(panel, BorderLayout.CENTER);

		JLabel label = new JLabel("Bem-vindo ao sistema para análise de performance de algoritmos de ordenação de dados");
		label.setAlignmentX(Component.CENTER_ALIGNMENT);
		label.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		label.setBounds(30, 50, 640, 20);
		panel.add(label);

		JButton iniciar = new JButton("Iniciar");
		iniciar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				escolhaInicial next = new escolhaInicial();
				next.setVisible(true);
				next.setLocationRelativeTo(null);
				dispose();
			}
		});
		iniciar.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		iniciar.setBackground(new Color(210, 180, 140));
		iniciar.setBounds(80, 150, 245, 50);
		panel.add(iniciar);

		JButton sair = new JButton("Sair");
		sair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				confirmarSaida();
			}
		});
		sair.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		sair.setBackground(new Color(210, 180, 140));
		sair.setBounds(350, 150, 245, 50);
		panel.add(sair);
	}

	private void confirmarSaida() {
		int ret = JOptionPane.showConfirmDialog(telaInicial.this, "Deseja encerrar o programa?");
		if (ret == JOptionPane.YES_OPTION) {
			System.exit(0);
		}
	}
}
