package GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import java.awt.BorderLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.SwingConstants;
import java.awt.Font;

//pacoteque contem uma classe de janela
public class Principal {

	private JFrame frmPrincipal;//inicializando a minha tela pricipal
	private JTextField txtNome;
	private JLabel lbNome;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {//tratamento de erro( bloco de exessão);
					Principal window = new Principal();
					window.frmPrincipal.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Principal() {//clama função para inicializar
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmPrincipal = new JFrame();
		frmPrincipal.setFont(new Font("Arial monospaced for SAP", Font.BOLD, 12));
		frmPrincipal.setTitle("Tela Primeira");
		frmPrincipal.getContentPane().setForeground(new Color(253, 0, 227));
		frmPrincipal.getContentPane().setBackground(new Color(160, 154, 239));
		frmPrincipal.setBounds(100, 100, 446, 292);
		frmPrincipal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmPrincipal.getContentPane().setLayout(null);
		
		JButton btnNewButton = new JButton("Lalalala");
		btnNewButton.setBounds(10, 227, 204, 23);
		frmPrincipal.getContentPane().add(btnNewButton);
		
		txtNome = new JTextField();
		txtNome.setColumns(10);
		txtNome.setBounds(181, 45, 210, 31);
		frmPrincipal.getContentPane().add(txtNome);
		
		JButton btnClick = new JButton("Bebebebebe");
		btnClick.setBackground(new Color(3, 225, 250));
		btnClick.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {//acao do botao
				System.out.println("Botão Clicado!!");
                JOptionPane.showMessageDialog(btnClick,txtNome.getText(), "Nome", 0);
			}
		});
		btnClick.setBounds(220, 227, 204, 23);
		frmPrincipal.getContentPane().add(btnClick);
		
		lbNome = new JLabel("Nome : xxxxx");
		lbNome.setBounds(28, 53, 93, 14);
		frmPrincipal.getContentPane().add(lbNome);
	}
}
