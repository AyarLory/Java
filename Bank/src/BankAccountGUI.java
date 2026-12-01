import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class BankAccountGUI extends JFrame {
    public static void main(String[] args){
        Indirizzo indirizzo = new Indirizzo("Via A. Amatruda", 3, "Roccapiemonte", 84086);
        Cliente cliente = new Cliente("Davide Adinolfi", indirizzo);

        BankAccount account;

        try{
            account = new BankAccount(1500.0, cliente);
        }
        catch (SaldoNegativoException e){
            JOptionPane.showMessageDialog(null, "Impossibile creare il conto!");
            return;

        }
        JFrame frame = new JFrame("BankAccount - Operazioni");
        JLabel label = new JLabel("Amount:");
        JTextField amount = new JTextField("500", 8);
        JButton withdraw = new JButton("Withdraw");
        JButton deposit = new JButton("Deposit");
        JPanel panel = new JPanel();
        panel.add(label);
        panel.add(amount);
        panel.add(withdraw);
        panel.add(deposit);

        frame.add(panel);
        frame.setSize(400,1000);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocation(200,200);
        frame.setVisible(true);

        JFrame balanceFrame = new JFrame("BankAccount - Saldo");
        JTextArea balanceArea = new JTextArea();
        balanceArea.setEditable(false);

        JScrollPane scroll = new JScrollPane(balanceArea);

        balanceFrame.add(scroll);

        balanceFrame.setSize(350,250);
        balanceFrame.setLocation(620,200);
        balanceFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        balanceFrame.setVisible(true);

        balanceArea.setText(String.valueOf(account.getBalance()));

        class DepositListener implements ActionListener{
            public void actionPerformed(ActionEvent event){
                try{
                    double valore = Double.parseDouble(amount.getText());
                    if(valore <= 0){
                        JOptionPane.showMessageDialog(frame, "Inserire un importo positivo!");
                        return;
                    }
                    account.deposit(valore);
                    balanceArea.setText(String.valueOf(account.getBalance()));
                }
                catch (NumberFormatException e){
                    JOptionPane.showMessageDialog(frame, "Importo non conforme");
                }
                catch (SaldoVersatoException e){
                    JOptionPane.showMessageDialog(frame, "Errore durante il deposito!");
                }
            }
        }
        class WithdrawListener implements ActionListener{
            public void actionPerformed(ActionEvent event){
                try{
                    double valore = Double.parseDouble(amount.getText());
                    if (valore <= 0){
                        JOptionPane.showMessageDialog(frame, "Inserire un importo positivo!");
                        return;
                    }
                    account.withdraw(valore);
                    balanceArea.setText(String.valueOf(account.getBalance()));
                }
                catch(NumberFormatException e){
                    JOptionPane.showMessageDialog(frame, "Importo non conforme");
                }
                catch(SaldoPrelevatoException e){
                    JOptionPane.showMessageDialog(frame, "Saldo insufficiente o importo non valido!");
                }
            }
        }
        DepositListener depositListener = new DepositListener();
        WithdrawListener withdrawListener = new WithdrawListener();

        deposit.addActionListener(depositListener);
        withdraw.addActionListener(withdrawListener);
    }
}
