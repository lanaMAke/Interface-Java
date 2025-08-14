package projeto;

import java.awt.EventQueue;

import javax.swing.JFrame;
import java.awt.Font;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Window.Type;
import org.eclipse.wb.swing.FocusTraversalOnArray;
import java.awt.Component;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class AtividadeTela {

	private JFrame Principal;
	private JTextField txtValJuros;
	private JTextField txtAno;
	private JLabel IbNumAnos;
	private JLabel IbDeposito;
	private JLabel IbTotal;
	private JTextField txtDeposito;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {//executar
					AtividadeTela window = new AtividadeTela();
					window.Principal.setVisible(true);
					
					
				} catch (Exception e) {// caso der erro, joga pra cá e executa o que colocar aqui
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public AtividadeTela() {
		initialize();// executar tudo 
		
		this.Principal.setTitle("Teste");
		
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		Principal = new JFrame();
		Principal.setResizable(false);
		Principal.getContentPane().setBackground(new Color(0, 128, 192));
		Principal.setBackground(new Color(0, 0, 160));
		Principal.setForeground(new Color(0, 0, 160));
		Principal.setTitle("Poupex");
		Principal.setFont(new Font("Arial Black", Font.BOLD, 12));
		Principal.setBounds(100, 100, 450, 300);
		Principal.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		Principal.getContentPane().setLayout(null);
		
		
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.setBackground(new Color(192, 192, 192));
		btnNewButton.setForeground(new Color(0, 128, 192));
		btnNewButton.setFont(new Font("Verdana", Font.BOLD, 16));
		
        btnNewButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double juros = Double.parseDouble(txtValJuros.getText().trim());
                    int anos = Integer.parseInt(txtAno.getText().trim());
                    double deposito = Double.parseDouble(txtDeposito.getText().trim());

                    // cálculo
                    juros = juros / 100; // porcentagem para decimal
                    int meses = anos * 12;
                    double total = 0;

                    for (int i = 0; i < meses; i++) {
                        total = (total + deposito) * (1 + juros);
                    }

                    // Exibe o resultado no JLabel
                    IbTotal.setText(String.format("Total poupado R$:                      %.2f", total));
                    

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(Principal, 
                        "Por favor, insira valores numéricos válidos.", 
                        "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
			
		  
		btnNewButton.setBounds(251, 213, 173, 37);
		Principal.getContentPane().add(btnNewButton);
		
		
		
	
		
		//Receber valor dos juros;
		txtValJuros = new JTextField();
		txtValJuros.setBounds(251, 8, 173, 44);
		Principal.getContentPane().add(txtValJuros);
		txtValJuros.setColumns(10);
		
		
		//Receber valor dos Anos ;
		txtAno = new JTextField();
		txtAno.setColumns(10);
		txtAno.setBounds(251, 56, 173, 44);
		Principal.getContentPane().add(txtAno);
		
		
		txtDeposito = new JTextField();
		txtDeposito.setBackground(new Color(255, 255, 255));
		txtDeposito.setColumns(10);
		txtDeposito.setBounds(251, 104, 173, 44);
		Principal.getContentPane().add(txtDeposito);
		
		
		JLabel lbJuros = new JLabel("Juros ao mês %:");
		lbJuros.setForeground(new Color(255, 255, 255));
		lbJuros.setFont(new Font("Verdana", Font.BOLD, 16));
		lbJuros.setBounds(10, 14, 203, 31);
		Principal.getContentPane().add(lbJuros);
		
		IbNumAnos = new JLabel("Num. de anos:");
		IbNumAnos.setForeground(new Color(255, 255, 255));
		IbNumAnos.setFont(new Font("Verdana", Font.BOLD, 16));
		IbNumAnos.setBounds(10, 68, 173, 32);
		Principal.getContentPane().add(IbNumAnos);
		
		IbDeposito = new JLabel("Depósito mensal R$:");
		IbDeposito.setForeground(new Color(255, 255, 255));
		IbDeposito.setFont(new Font("Verdana", Font.BOLD, 16));
		IbDeposito.setBounds(10, 122, 203, 26);
		Principal.getContentPane().add(IbDeposito);
		
		IbTotal = new JLabel("Total poupado R$:");
		IbTotal.setForeground(new Color(255, 255, 255));
		IbTotal.setFont(new Font("Verdana", Font.BOLD, 16));
		IbTotal.setBounds(10, 170, 414, 21);
		Principal.getContentPane().add(IbTotal);
		
		JButton btnNewButton_1 = new JButton("Clique");
		btnNewButton_1.setBounds(46, 223, 137, 27);
		Principal.getContentPane().add(btnNewButton_1);
		
		btnNewButton_1.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) { // Corrigido "actionPerfomed" para "actionPerformed"
		        double num1, num2, soma;

		        // Corrigido "JOptionpane" para "JOptionPane" e "showImputDialog" para "showInputDialog"
		        num1 = Double.parseDouble(JOptionPane.showInputDialog("Digite num1: "));
		        num2 = Double.parseDouble(JOptionPane.showInputDialog("Digite num2: "));

		        soma = num1 + num2;

		        // Corrigido "JOpitionPane" para "JOptionPane"
		        JOptionPane.showMessageDialog(null, "Resultado: " + soma, "Soma", JOptionPane.INFORMATION_MESSAGE);
		    }
		});

		
		Principal.setFocusTraversalPolicy(new FocusTraversalOnArray(new Component[]{Principal.getContentPane(), btnNewButton, txtValJuros, txtAno, txtDeposito, lbJuros, IbNumAnos, IbDeposito, IbTotal, btnNewButton_1}));
	}
}
