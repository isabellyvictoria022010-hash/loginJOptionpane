package loginjoption;

import javax.swing.JOptionPane;


public class LoginJOption {

    public static void main(String[] args) {
        
        String nome;
        String senha;
        
        nome = JOptionPane.showInputDialog("Insira seu nome: ");
        senha = JOptionPane.showInputDialog("Insira sua senha: ");
        
        if("admin".equals(nome) && "1313".equals(senha)){
            JOptionPane.showMessageDialog(null,"Login esta concluido");
        }else{
            JOptionPane.showMessageDialog(null,"Algo esta errado");
        }
    }
}
