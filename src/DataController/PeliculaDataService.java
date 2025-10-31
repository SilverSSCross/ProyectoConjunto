package DataController;

import objetos.Pelicula;

import javax.swing.table.DefaultTableModel;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PeliculaDataService implements PeliculaData {
    private final List<Pelicula> peliculas=new ArrayList<>();

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    @Override
    public void allPeliculas() {
        //Inicializo los parametros necesarios para formar
        String linea;
        String[] datos_pelicula;
        try(BufferedReader br=new BufferedReader(new FileReader(new File("file/peliculas.csv")))) {
            while((linea=br.readLine())!=null){
                datos_pelicula=linea.split(",");

                //Se limpian los datos de cualquier espacio innecesario
                for(int i=0;i<datos_pelicula.length;i++){
                    datos_pelicula[i]=datos_pelicula[i].trim();
                }
                //Se crea la pelicula y se añade a la lista
                Pelicula p=new Pelicula(
                        Integer.parseInt(datos_pelicula[0]),
                        datos_pelicula[1],
                        datos_pelicula[2],
                        datos_pelicula[3],
                        datos_pelicula[4],
                        datos_pelicula[5],
                        datos_pelicula[6],
                        Integer.parseInt(datos_pelicula[7])
                );

                peliculas.add(p);

            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Seleccionar peliculas por ID
    public List<Pelicula> filtrarPorId(Integer id){
        List<Pelicula> peliculas=new ArrayList<>();
        for(Pelicula p:this.peliculas){
            if(id.equals(p.getOwnerID())){
                peliculas.add(p);
            }
        }
        return peliculas;
    }

    //Eliminar pelicula
    public boolean eliminarPelicula(Integer id){
        List<String> peliculasRestantes=new ArrayList<>();

        try(BufferedReader br=new BufferedReader(new FileReader(new File("file/peliculas.csv")))){
            //Valor que va a ser la linea completa
            String linea;
            while((linea=br.readLine())!=null){

                //Separamos
                String[] datos_pelicula=linea.split(",");

                //Limpio los datos de espacios innecesarios
                for(int i=0;i<datos_pelicula.length;i++){
                    datos_pelicula[i]=datos_pelicula[i].trim();
                }

                //Miramos que la linea no coincide con el ID de la pelicula eliminada
                if(id!=(Integer.parseInt(datos_pelicula[0]))){
                    peliculasRestantes.add(linea);
                }
            }

            //Se reescribe el archivo sin la linea/pelicula que falta
            try(BufferedWriter bw=new BufferedWriter(new FileWriter(new File("file/peliculas.csv")))) {
                for(String lane:peliculasRestantes){
                    bw.write(lane);
                    bw.newLine();
                }
            }

            //Se actualiza la lista que hay cargada
            peliculas.removeIf(peliculas -> peliculas.getId().equals(id));

            return true;
        }catch (IOException e) {
            return false;
        }
    }

    public boolean addPelicula(Pelicula p){
        peliculas.add(p);
        String linea=p.getId()+","+p.getTitulo()+","+p.getAgno()+","+p.getDirector()+","+p.getDescripcion()+","+p.getGenero()+","+p.getImgUrl()+","+p.getOwnerID();
        // Append (añadir al final) en lugar de sobrescribir
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("file/peliculas.csv", true))) {
            bw.write(linea);
            bw.newLine();
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
