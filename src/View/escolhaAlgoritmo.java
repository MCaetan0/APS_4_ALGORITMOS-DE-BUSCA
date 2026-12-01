package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.Locale;
import java.util.function.Consumer;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.LineBorder;

import Model.GeradorDeTxt;
import Model.methods;

// frame de escolha do algoritmo para ordenacao
public class escolhaAlgoritmo extends JFrame {

	private static final long serialVersionUID = 1L;

	private JPanel contentPane;
	private final int[] dadosOriginais;
	private final String caminho;
	private final JLabel tempoDeOrdBox;
	private final JButton btQuickSort;
	private final JButton btBubbleSort;
	private final JButton btInsertionSort;
	private final JButton btHeapSort;
	private final JButton btnFinalizar;
	private final JButton btnNovoArquivo;
	private volatile boolean executando;

	public escolhaAlgoritmo(String texto, String caminho, String tempoDeExecucao) {
		this.caminho = caminho;
		this.dadosOriginais = methods.stringToInt(texto);

		UIManager.put("OptionPane.yesButtonText", "Sim");
		UIManager.put("OptionPane.noButtonText", "NÃ£o");
		UIManager.put("OptionPane.cancelButtonText", "Cancelar");

		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				int ret = JOptionPane.showConfirmDialog(escolhaAlgoritmo.this, "Deseja encerrar o programa?");
				if (ret == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
			}
		});

		setTitle("SAPA");
		setLocationRelativeTo(null);
		setResizable(false);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		setBounds(0, 0, 700, 325);
		contentPane = new JPanel();
		contentPane.setLayout(new BorderLayout(0, 0));
		setContentPane(contentPane);

		JPanel panel = new JPanel();
		panel.setBorder(null);
		panel.setLayout(null);
		panel.setBackground(new Color(255, 248, 220));
		contentPane.add(panel, BorderLayout.CENTER);

		JLabel label = new JLabel("Selecione o mÃ©todo que deseja aplicar para ordenaÃ§Ã£o:");
		label.setAlignmentX(Component.CENTER_ALIGNMENT);
		label.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		label.setBounds(140, 20, 420, 20);
		panel.add(label);

		JPanel tempoDeOrdPanel = new JPanel();
		tempoDeOrdPanel.setBorder(new LineBorder(new Color(0, 0, 0)));
		tempoDeOrdPanel.setLayout(null);
		tempoDeOrdPanel.setBounds(246, 61, 193, 121);
		panel.add(tempoDeOrdPanel);

		JLabel tempoDeOrdText = new JLabel("Tempo de ordenaÃ§Ã£o:");
		tempoDeOrdText.setBorder(new LineBorder(new Color(0, 0, 0)));
		tempoDeOrdText.setFont(new Font("Times New Roman", Font.PLAIN, 13));
		tempoDeOrdText.setBackground(new Color(210, 180, 140));
		tempoDeOrdText.setOpaque(true);
		tempoDeOrdText.setHorizontalAlignment(SwingConstants.CENTER);
		tempoDeOrdText.setHorizontalTextPosition(SwingConstants.CENTER);
		tempoDeOrdText.setBounds(0, 0, 193, 62);
		tempoDeOrdPanel.add(tempoDeOrdText);

		tempoDeOrdBox = new JLabel(tempoDeExecucao);
		tempoDeOrdBox.setHorizontalTextPosition(SwingConstants.CENTER);
		tempoDeOrdBox.setFont(new Font("Times New Roman", Font.BOLD, 16));
		tempoDeOrdBox.setHorizontalAlignment(SwingConstants.CENTER);
		tempoDeOrdBox.setBounds(0, 62, 193, 59);
		tempoDeOrdPanel.add(tempoDeOrdBox);

		btQuickSort = new JButton("QuickSort");
		btQuickSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				executarOrdenacao("QuickSort", methods::quick_sort);
			}
		});
		btQuickSort.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btQuickSort.setBounds(29, 61, 193, 55);
		btQuickSort.setBackground(new Color(255, 228, 181));
		panel.add(btQuickSort);

		btBubbleSort = new JButton("BubbleSort");
		btBubbleSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				executarOrdenacao("BubbleSort", methods::bubble_sort);
			}
		});
		btBubbleSort.setBounds(29, 127, 193, 55);
		btBubbleSort.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btBubbleSort.setBackground(new Color(255, 228, 181));
		panel.add(btBubbleSort);

		btInsertionSort = new JButton("InsertionSort");
		btInsertionSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				executarOrdenacao("InsertionSort", methods::insertion_sort);
			}
		});
		btInsertionSort.setBackground(new Color(255, 228, 181));
		btInsertionSort.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btInsertionSort.setBounds(464, 61, 193, 55);
		panel.add(btInsertionSort);

		btHeapSort = new JButton("HeapSort");
		btHeapSort.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				executarOrdenacao("HeapSort", methods::heap_sort);
			}
		});
		btHeapSort.setBackground(new Color(255, 228, 181));
		btHeapSort.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		btHeapSort.setBounds(464, 127, 193, 55);
		panel.add(btHeapSort);

		JLabel obs = new JLabel("ApÃ³s a ordenaÃ§Ã£o, serÃ¡ gerado um novo arquivo no local de origem; o arquivo base serÃ¡ mantido!");
		obs.setForeground(new Color(0, 0, 128));
		obs.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 12));
		obs.setBounds(29, 205, 640, 20);
		panel.add(obs);

		btnFinalizar = new JButton("Finalizar");
		btnFinalizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				JOptionPane.showMessageDialog(escolhaAlgoritmo.this, "Obrigado por utilizar a aplica\u00E7\u00E3o!");
				System.exit(0);
			}
		});
		btnFinalizar.setBackground(new Color(210, 180, 140));
		btnFinalizar.setBounds(464, 236, 195, 32);
		btnFinalizar.setFont(new Font("Times New Roman", Font.PLAIN, 11));
		panel.add(btnFinalizar);

		btnNovoArquivo = new JButton("Usar novo arquivo para teste");
		btnNovoArquivo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				escolhaInicial next = new escolhaInicial();
				next.setVisible(true);
				next.setLocationRelativeTo(null);
				dispose();
			}
		});
		btnNovoArquivo.setBackground(new Color(210, 180, 140));
		btnNovoArquivo.setBounds(29, 236, 205, 32);
		btnNovoArquivo.setFont(new Font("Times New Roman", Font.PLAIN, 11));
		panel.add(btnNovoArquivo);
	}

	private void executarOrdenacao(String nomeAlgoritmo, Consumer<int[]> algoritmo) {
		if (executando) {
			return;
		}
		if (dadosOriginais == null || dadosOriginais.length == 0) {
			JOptionPane.showMessageDialog(this, "NÃ£o hÃ¡ dados vÃ¡lidos para ordenar.");
			return;
		}

		executando = true;
		setBotoesHabilitados(false);
		tempoDeOrdBox.setText("Carregando...");

		Thread t = new Thread(new Runnable() {
			@Override
			public void run() {
				int[] copia = methods.copiar(dadosOriginais);
				long inicio = System.nanoTime();
				algoritmo.accept(copia);
				long nanos = System.nanoTime() - inicio;
				GeradorDeTxt.geradorTxt(caminho, methods.intToString(copia));

				final String tempoFormatado = formatarTempo(nanos);
				SwingUtilities.invokeLater(new Runnable() {
					@Override
					public void run() {
						tempoDeOrdBox.setText(tempoFormatado);
						tempoDeOrdBox.setToolTipText(nomeAlgoritmo + ": " + tempoFormatado);
						setBotoesHabilitados(true);
						executando = false;
						JOptionPane.showMessageDialog(escolhaAlgoritmo.this,
								nomeAlgoritmo + " concluÃ­do.\nTempo: " + tempoFormatado
										+ "\nArquivo gerado:\n" + caminho);
					}
				});
			}
		}, "ordenacao-" + nomeAlgoritmo);
		t.start();
	}

	private static String formatarTempo(long nanos) {
		double ms = nanos / 1_000_000.0;
		if (ms < 0.001) {
			return String.format(Locale.US, "%.0f ns", (double) nanos);
		}
		if (ms < 1.0) {
			return String.format(Locale.US, "%.3f ms", ms);
		}
		return String.format(Locale.US, "%.3f ms", ms);
	}

	private void setBotoesHabilitados(boolean habilitado) {
		btQuickSort.setEnabled(habilitado);
		btBubbleSort.setEnabled(habilitado);
		btInsertionSort.setEnabled(habilitado);
		btHeapSort.setEnabled(habilitado);
		btnFinalizar.setEnabled(habilitado);
		btnNovoArquivo.setEnabled(habilitado);
	}
}
