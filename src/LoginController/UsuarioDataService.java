package LoginController;

import objetos.Usuario;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDataService implements UsuarioData {
    private List<Usuario> usuarios=new ArrayList<>();

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    @Override
    public void allUsuarios() {
        //Inicializo los parametros necesarios para formar
        String linea;
        String[] datos_pelicula;
        try(BufferedReader br=new BufferedReader(new FileReader(new File("file/usuarios.csv")))) {
            while((linea=br.readLine())!=null){
                datos_pelicula=linea.split(",");

                //Se limpian los datos de cualquier espacio innecesario
                for(int i=0;i<datos_pelicula.length;i++){
                    datos_pelicula[i]=datos_pelicula[i].trim();
                }
                //Se crea la pelicula y se añade a la lista
                Usuario u=new Usuario(
                        Integer.parseInt(datos_pelicula[0]),
                        datos_pelicula[1],
                        datos_pelicula[2]
                );

                usuarios.add(u);

            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean iniciarSesion(String usuario, String pass) {
        for (Usuario u : getUsuarios()) {
            if (usuario.equals(u.getEmail()) && pass.equals(u.getPassword())) {
                return true;
            }
        }
        return false;
    }

    public Usuario buscarUsuario(String usuario){
        for (Usuario u : getUsuarios()) {
            if (usuario.equals(u.getEmail())) {
                return u;
            }
        }
        return null;
    }

}
