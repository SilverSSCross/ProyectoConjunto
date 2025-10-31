package UI;

import DataController.PeliculaDataService;
import objetos.Pelicula;
import objetos.Usuario;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class TrueDataPanel extends JFrame {
    private JTable table1;
    private JPanel panel1;
    private JComboBox<String> comboBox1;
    private DefaultTableModel modelo_tabla;

    //No se si lo voy a usar
    private Usuario usuario;
    //Obtengo los metodos para poner la tabla
    private PeliculaDataService peliculaService=new PeliculaDataService();


    public TrueDataPanel(Usuario soleUsuario) {
        this.usuario=soleUsuario;
        peliculaService.allPeliculas();
        setTitle("Tabla de datos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Crear el JMenuBar
        setJMenuBar(createMenuBar());

        //Se mete la tabla
        cargarPeliculas();

        setSize(800,600);
        setLocationRelativeTo(null);
        setContentPane(panel1);

    }
    //Funciones de la tabla
    //Crear la tabla
    public void cargarPeliculas(){

        table1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table1.setRowSelectionAllowed(true);
        table1.setColumnSelectionAllowed(false);
        table1.setCellSelectionEnabled(false);

        String[]columna={"ID", "Nombre", "Año", "Director", "Descripcion", "Genero"};
        modelo_tabla =new DefaultTableModel(columna,0);
        table1.setModel(modelo_tabla);
        //Añadir datos
        for(Pelicula p: peliculaService.filtrarPorId(usuario.getId())){
            modelo_tabla.addRow(new Object[]{
                    p.getId(),
                    p.getTitulo(),
                    p.getAgno(),
                    p.getDirector(),
                    p.getDescripcion(),
                    p.getGenero()
            });
        }
        //Añado configuraciones adicionales de la tabla

    }



    //Funciones MenuBar
    //Crear MenuBar
    private JMenuBar createMenuBar(){
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("Ajustes");
        JMenuItem addItem = new JMenuItem("Añadir Pelicula");
        JMenuItem removeItem = new JMenuItem("Borrar pelicula");
        JMenuItem exitItem = new JMenuItem("Salir");

        fileMenu.add(addItem);
        fileMenu.add(removeItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);

        addItem.addActionListener(e -> add_pelicula(usuario));
        removeItem.addActionListener(e -> eliminarPelicula());
        exitItem.addActionListener(e ->{System.exit(0);} );

        return menuBar;
    }


    //Eliminar pelicula seleccionada
    public void eliminarPelicula(){
        int selected_row=table1.getSelectedRow();
        if(selected_row==-1){
            JOptionPane.showMessageDialog(this,
                    "Por favor, selecciona una película para eliminar",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
        }

        // Obtenemos ID de la pelicula
        int idPelicula = (int) modelo_tabla.getValueAt(selected_row, 0);
        String nombrePelicula = (String) modelo_tabla.getValueAt(selected_row, 1);

        // Confirmacion
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Estás seguro de eliminar la película '" + nombrePelicula + "'?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirmacion == JOptionPane.YES_OPTION) {
            // Eliminamos del csv
            boolean eliminado = peliculaService.eliminarPelicula(idPelicula);

            if (eliminado) {
                // Eliminar de la tabla
                modelo_tabla.removeRow(selected_row);

                JOptionPane.showMessageDialog(this,
                        "Película eliminada correctamente",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this,
                        "Error al eliminar la película",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    //Añadir pelicula
        public void add_pelicula(Usuario user) {
        TrueAddPelicula trueAddPelicula = new TrueAddPelicula(user);
        trueAddPelicula.setVisible(true);
        dispose();
    }

}
