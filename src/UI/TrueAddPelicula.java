package UI;

import DataController.PeliculaDataService;
import objetos.Pelicula;
import objetos.Usuario;

import javax.swing.*;

public class TrueAddPelicula extends JFrame {
    private JTextField idField;
    private JTextField nombreField;
    private JTextField agnoField;
    private JTextField directorField;
    private JTextField descripcionField;
    private JTextField generoField;
    private JButton agnadirButton;
    private JButton cancelarButton;
    private JTextField urlField;
    private JPanel panelPrinci;

    //
    private final Usuario usuario;
    //Instancio PeliculaDataService para tomar el dato del usuario
    private PeliculaDataService peliculaService=new PeliculaDataService();


    public TrueAddPelicula(Usuario user) {
        usuario=user;
        setTitle("Add Pelicula");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000,600);
        setLocationRelativeTo(null);
        setContentPane(panelPrinci);

        //Que añada el objeto a la lista y al csv
        agnadirButton.addActionListener(e -> {
            boolean comprobacion=peliculaService.addPelicula(createPelicula());
            dispose();
            if(comprobacion){
                JOptionPane.showMessageDialog(this,
                        "Película añadida correctamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al añadir la película",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
            new TrueDataPanel(usuario).setVisible(true);
        });

        //Funcion facil de escribir (Ni le hago un metodo)
        cancelarButton.addActionListener(e -> {dispose();});
    }

    //Se crea el objeto de pelicula
    public Pelicula createPelicula() {
        return  new Pelicula(
                Integer.parseInt(idField.getText()),
                nombreField.getText().trim(),
                agnoField.getText().trim(),
                directorField.getText().trim(),
                descripcionField.getText().trim(),
                generoField.getText().trim(),
                urlField.getText().trim(),
                usuario.getId()
        );
    }
}
