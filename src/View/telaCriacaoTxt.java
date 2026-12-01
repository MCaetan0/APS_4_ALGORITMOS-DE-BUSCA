package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;

import Model.CapturaDeTxt;
import Model.GeradorDeTxt;

public class telaCriacaoTxt extends JFrame {

	private static final long serialVersionUID = 1L;
	private static final String TEXTO_LOCAL_PADRAO = "Selecione o local para salvar o arquivo";

	private JPanel contentPane;
	private JTextField valor1;
	private JTextField valor2;

	public telaCriacaoTxt() {
		UIManager.put("OptionPane.yesButtonText", "Sim");
		UIManager.put("OptionPane.noButtonText", "Não");
		UIManager.put("OptionPane.cancelButtonText", "Cancelar");

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				int ret = JOptionPane.showConfirmDialog(telaCriacaoTxt.this, "Deseja encerrar o programa?");
				if (ret == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		setTitle("SAPA");
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(0, 0, 700, 258);
		contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setBorder(null);
		panel.setLayout(null);
		panel.setBackground(new Color(255, 248, 220));
		contentPane.add(panel, BorderLayout.CENTER);

		JLabel localDeSalvamento = new JLabel(TEXTO_LOCAL_PADRAO);
		localDeSalvamento.setBackground(new Color(255, 255, 255));
		localDeSalvamento.setOpaque(true);
		localDeSalvamento.setBorder(new LineBorder(new Color(0, 0, 0)));
		localDeSalvamento.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		localDeSalvamento.setHorizontalTextPosition(SwingConstants.CENTER);
		localDeSalvamento.setHorizontalAlignment(SwingConstants.LEFT);
		localDeSalvamento.setBounds(25, 175, 387, 33);
		panel.add(localDeSalvamento);

		JLabel lblInformeDoisValores = new JLabel(
				"Informe dois valores inteiros: o tamanho limite dos inteiros e quantos inteiros, respectivamente:");
		lblInformeDoisValores.setAlignmentX(Component.CENTER_ALIGNMENT);
		lblInformeDoisValores.setFont(new Font("Times New Roman", Font.ITALIC, 14));
		lblInformeDoisValores.setBounds(25, 36, 650, 20);
		panel.add(lblInformeDoisValores);

		valor1 = new JTextField();
		valor1.setHorizontalAlignment(SwingConstants.CENTER);
		valor1.setBounds(152, 77, 111, 33);
		panel.add(valor1);
		valor1.setColumns(10);

		valor2 = new JTextField();
		valor2.setHorizontalAlignment(SwingConstants.CENTER);
		valor2.setBounds(152, 121, 111, 33);
		panel.add(valor2);
		valor2.setColumns(10);

		JLabel log = new JLabel("");
		log.setBackground(new Color(211, 211, 211));
		log.setOpaque(true);
		log.setBorder(new LineBorder(new Color(0, 0, 0)));
		log.setFont(new Font("Times New Roman", Font.PLAIN, 14));
		log.setHorizontalTextPosition(SwingConstants.CENTER);
		log.setHorizontalAlignment(SwingConstants.CENTER);
		log.setBounds(321, 98, 284, 33);
		panel.add(log);

		JButton destino = new JButton("...");
		destino.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser sel = new JFileChooser();
				sel.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
				sel.setDialogTitle("Selecione o destino");

				int resposta = sel.showOpenDialog(telaCriacaoTxt.this);

				if (resposta == JFileChooser.APPROVE_OPTION) {
					File file = sel.getSelectedFile();
					localDeSalvamento.setText(file.getPath() + File.separator);
					JOptionPane.showMessageDialog(telaCriacaoTxt.this, "Local selecionado");
				} else if (resposta == JFileChooser.CANCEL_OPTION) {
					JOptionPane.showMessageDialog(telaCriacaoTxt.this, "Cancelado");
				}
			}
		});
		destino.setBackground(new Color(210, 180, 140));
		destino.setFont(new Font("Times New Roman", Font.BOLD, 12));
		destino.setBounds(422, 175, 63, 33);
		panel.add(destino);

		JButton gerar = new JButton("Gerar Arquivo");
		gerar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (TEXTO_LOCAL_PADRAO.equals(localDeSalvamento.getText())) {
					log.setText("Local de salvamento não selecionado!");
					return;
				}

				if (valor1.getText().trim().isEmpty() || valor2.getText().trim().isEmpty()) {
					log.setText("Valores incorretos, informe novamente!");
					return;
				}

				final int limite;
				final int quantidade;
				try {
					limite = Integer.parseInt(valor1.getText().trim());
					quantidade = Integer.parseInt(valor2.getText().trim());
				} catch (NumberFormatException ex) {
					log.setText("Valores incorretos, informe novamente!");
					return;
				}

				if (limite <= 0 || quantidade <= 0) {
					log.setText("Valores incorretos, informe novamente!");
					return;
				}

				gerar.setEnabled(false);
				destino.setEnabled(false);
				log.setText("Gerando arquivo...");

				Thread t = new Thread(new Runnable() {
					@Override
					public void run() {
						File file1 = new File(localDeSalvamento.getText(), "Valores aleatorios.txt");
						GeradorDeTxt.geradorTxt(file1.getPath(), limite, quantidade);
						String aux = CapturaDeTxt.leitorTxt(file1.getPath());
						String caminhoOrdenado = new File(file1.getParentFile(), "Valores Ordenados.txt").getPath();

						SwingUtilities.invokeLater(new Runnable() {
							@Override
							public void run() {
								log.setText("Arquivo gerado!");
								escolhaAlgoritmo next = new escolhaAlgoritmo(aux, caminhoOrdenado, "—");
								next.setVisible(true);
								next.setLocationRelativeTo(null);
								dispose();
							}
						});
					}
				}, "gerar-arquivo");
				t.start();
			}
		});
		gerar.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		gerar.setBounds(495, 175, 164, 33);
		gerar.setBackground(new Color(210, 180, 140));
		panel.add(gerar);
	}
}
