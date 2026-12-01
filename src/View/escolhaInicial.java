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
import javax.swing.UIManager;
import javax.swing.filechooser.FileNameExtensionFilter;

import Model.CapturaDeTxt;
import Model.methods;

public class escolhaInicial extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;

	public escolhaInicial() {
		UIManager.put("OptionPane.yesButtonText", "Sim");
		UIManager.put("OptionPane.noButtonText", "Não");
		UIManager.put("OptionPane.cancelButtonText", "Cancelar");

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				int ret = JOptionPane.showConfirmDialog(escolhaInicial.this, "Deseja encerrar o programa?");
				if (ret == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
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

		JLabel label = new JLabel("Para que possamos seguir, é necessário um arquivo para análise. Você pode optar por");
		label.setAlignmentX(Component.CENTER_ALIGNMENT);
		label.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		label.setBounds(50, 50, 600, 20);
		panel.add(label);

		JLabel label1 = new JLabel("criar ou selecionar um arquivo (o arquivo precisa ser de inteiros, separados por ';').");
		label1.setAlignmentX(Component.CENTER_ALIGNMENT);
		label1.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		label1.setBounds(50, 80, 600, 20);
		panel.add(label1);

		JButton btnNewButton = new JButton("Criar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				telaCriacaoTxt next = new telaCriacaoTxt();
				next.setVisible(true);
				next.setLocationRelativeTo(null);
				dispose();
			}
		});
		btnNewButton.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btnNewButton.setBounds(80, 150, 245, 50);
		btnNewButton.setBackground(new Color(210, 180, 140));
		panel.add(btnNewButton);

		JButton btnNewButton1 = new JButton("Selecionar");
		btnNewButton1.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btnNewButton1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JFileChooser sel = new JFileChooser();
				FileNameExtensionFilter filtro = new FileNameExtensionFilter("Arquivo de texto .txt", "txt");
				sel.setFileFilter(filtro);
				sel.setDialogTitle("Selecione o arquivo .txt");

				int resposta = sel.showOpenDialog(escolhaInicial.this);

				if (resposta == JFileChooser.APPROVE_OPTION) {
					File file = sel.getSelectedFile();
					String caminho = new File(file.getParentFile(), "Valores Ordenados.txt").getPath();
					String texto = CapturaDeTxt.leitorTxt(file.getPath());

					if (methods.stringToInt(texto) == null) {
						JOptionPane.showMessageDialog(escolhaInicial.this,
								"Arquivo inválido! Selecione novamente ou gere um novo.");
					} else {
						JOptionPane.showMessageDialog(escolhaInicial.this, "Arquivo carregado com sucesso");
						escolhaAlgoritmo next = new escolhaAlgoritmo(texto, caminho, "—");
						next.setLocationRelativeTo(null);
						next.setVisible(true);
						dispose();
					}
				} else if (resposta == JFileChooser.CANCEL_OPTION) {
					JOptionPane.showMessageDialog(escolhaInicial.this, "Cancelado! Selecione a opção novamente");
				}
			}
		});
		btnNewButton1.setBounds(350, 150, 245, 50);
		btnNewButton1.setBackground(new Color(210, 180, 140));
		panel.add(btnNewButton1);
	}
}
