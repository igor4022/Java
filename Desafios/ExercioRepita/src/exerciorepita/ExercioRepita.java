/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package exerciorepita;

import javax.swing.JOptionPane;

/**
 *
 * @author tic80
 */
public class ExercioRepita {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        int num, res = 0;
        
        do {
            num = Integer.parseInt(JOptionPane.showInputDialog(null, "Informe um número (O valor 0 interompe)"));
            
            res += num;
        } while (num != 0);
        JOptionPane.showMessageDialog(null, "<html>Resultado final <br> ----------- Somatório vale</html>" + res);
    }
    
}
