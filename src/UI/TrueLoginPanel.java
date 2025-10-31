package UI;

import LoginController.UsuarioDataService;
import objetos.Usuario;

import javax.swing.*;
import java.util.Arrays;

public class TrueLoginPanel extends JFrame {
    private JTextField loginText;
    private JPasswordField passwordField1;
    private JButton acceptButton;
    private JButton cancelButton;
    private JPanel principalPanel;

    //Otros datos
    private final UsuarioDataService usuarioDataService = new UsuarioDataService();

    public TrueLoginPanel() {
        usuarioDataService.allUsuarios();
        setTitle("Inicio de Sesion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setContentPane(principalPanel);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setResizable(false);
        acceptButton.addActionListener(e -> {

            //Comprobacion de datos
            char[] passChars = passwordField1.getPassword();
            String pass = new String(passChars);
            boolean decision= login(loginText.getText(), pass);
            Arrays.fill(passChars, ' ');

            //Apertura del panel y pasar el usuario
            if (decision){
                Usuario usu=usuarioDataService.buscarUsuario(loginText.getText());
                TrueDataPanel trueDataPanel = new TrueDataPanel(usu);
                trueDataPanel.setVisible(true);
                this.dispose();
            } else{
                JOptionPane.showMessageDialog(this,
                        "Usuario o contraseña incorrectos",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } );
        cancelButton.addActionListener(e -> {System.exit(0);});
    }

    //Intermediario para la comprobacion
    public boolean login(String login, String password) {
       return usuarioDataService.iniciarSesion(login, password);
    }
}
