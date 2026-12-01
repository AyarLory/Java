import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EtchedBorder;
import javax.swing.border.TitledBorder;

public class BankAccountGUI2 extends JFrame {
    public static void main(String[] args){
        Indirizzo indirizzo = new Indirizzo("Via A. Amatruda", 3, "Roccapiemonte", 84086);
        Cliente cliente = new Cliente("Davide Adinolfi", indirizzo);

        BankAccount account;

        try{
            account = new BankAccount(700.0, cliente);
        }
        catch (SaldoNegativoException e){
            JOptionPane.showMessageDialog(null, "Impossibile creare il conto!");
            return;

        }
        JFrame frame = new JFrame("BankAccount");
        JTextArea balanceArea = new JTextArea(20, 30);
        balanceArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(balanceArea);
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        balanceArea.setText("CurrentBalance: "+ String.valueOf(account.getBalance()));
        JLabel importo = new JLabel("Importo: ");
        JTextField amount = new JTextField("",8);
        JRadioButton deposito = new JRadioButton("deposito");
        JRadioButton prelievo = new JRadioButton("prelievo", true);
        ButtonGroup gruppo = new ButtonGroup();
        gruppo.add(deposito);
        gruppo.add(prelievo);
        JPanel sceltaPanel = new JPanel();
        sceltaPanel.add(deposito);
        sceltaPanel.add(prelievo);
        sceltaPanel.setBorder(new TitledBorder(new EtchedBorder(), "Scelta"));
        JButton esegui = new JButton("esegui");
        JPanel panel = new JPanel();
        panel.add(importo);
        panel.add(amount);
        panel.add(sceltaPanel);
        panel.add(esegui);
        frame.setLayout(new BorderLayout());
        frame.add(balanceArea, BorderLayout.NORTH);
        frame.add(scroll);
        frame.add(panel, BorderLayout.SOUTH);
        frame.setSize(1000, 500);
        frame.setVisible(true);

        class Listener implements ActionListener{
            public void actionPerformed(ActionEvent event){
                if(deposito.isSelected()){
                try{
                    double valore = Double.parseDouble(amount.getText());
                        if(valore <= 0){
                            JOptionPane.showMessageDialog(frame, "Inserire un importo positivo");
                            return;
                        }

                        account.deposit(valore);
                        balanceArea.append("\nCurrentBalance: " + String.valueOf(account.getBalance()));
                    }
                catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(frame, "Importo non conforme");
                }
                catch (SaldoVersatoException e){
                    JOptionPane.showMessageDialog(frame, "Errore durante il deposito!");
                }
                }
                else if(prelievo.isSelected()){
                    try{
                        double valore = Double.parseDouble(amount.getText());
                        if(valore <= 0){
                            JOptionPane.showMessageDialog(frame, "Inserire un importo positivo");
                            return;
                        }

                        account.withdraw(valore);
                        balanceArea.append("\nCurrentBalance: " + String.valueOf(account.getBalance()));
                    }
                    catch (NumberFormatException e){
                        JOptionPane.showMessageDialog(frame, "Importo non conforme");
                    }
                    catch (SaldoPrelevatoException e){
                        JOptionPane.showMessageDialog(frame, "Saldo non sufficiente o importo non conforme");
                    }

                }
            }
        }
        Listener listener = new Listener();
        esegui.addActionListener(listener);
    }
}
