import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class tela {
    private JPanel panel1;
    private JTextField campoValor;
    private JRadioButton radioCDB;
    private JRadioButton radioLCI;
    private JRadioButton radioTesouro;
    private JButton calcularButton;
    private JSpinner mesesSpiner;
    private JLabel labelValor;
    private JLabel labelInvest;

    public tela() {

        ButtonGroup grupo = new ButtonGroup();
        grupo.add(radioCDB);
        grupo.add(radioLCI);
        grupo.add(radioTesouro);

        calcularButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String valorCampo = campoValor.getText();

                int meses = (int) mesesSpiner.getValue(); //Valores dos meses no spiner

                if (valorCampo.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Digite um valor!");
                    return;
                }

                double valor = Double.parseDouble(valorCampo);

                String escolhido = "";

                if (radioCDB.isSelected()) escolhido = "CDB";
                if (radioLCI.isSelected()) escolhido = "LCI/LCA";
                if (radioTesouro.isSelected()) escolhido = "Tesouro Direto";

                if (escolhido.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Selecione um investimento!");
                    return;
                }

                double taxaCDB = 0.01;     // 1%
                double taxaLCI = 0.011;    // 1.1%
                double taxaTesouro = 0.01; // 1%

                double taxaMensal = 0;

                if (escolhido.equals("CDB")) taxaMensal = taxaCDB;
                if (escolhido.equals("LCI/LCA")) taxaMensal = taxaLCI;
                if (escolhido.equals("Tesouro Direto")) taxaMensal = taxaTesouro;

                //  juros compostos
                double montante = valor * Math.pow(1 + taxaMensal, meses);
                double rendimento = montante - valor;

                JOptionPane.showMessageDialog(null,
                        "Investimento: " + escolhido +
                                "\nValor aplicado: R$ " + valor +
                                "\nMeses: " + meses +
                                "\nTaxa mensal: " + (taxaMensal * 100) + "%" +
                                "\n\nRendimento: R$ " + String.format("%.2f", rendimento) +
                                "\nTotal acumulado: R$ " + String.format("%.2f", montante)
                );

            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Tela");
        frame.setContentPane(new tela().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
