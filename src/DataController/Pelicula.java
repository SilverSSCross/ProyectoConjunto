package DataController;

import lombok.Data;

@Data
public class Pelicula {
    private Integer id;
    private String titulo;
    private String agno;
    private String director;
    private String descripcion;
    private String genero;
    private String imgUrl;
    private Integer ownerID;

    public Pelicula(Integer id, String titulo, String agno, String director, String descripcion, String genero, String imgUrl, Integer ownerID) {
        setId(id);
        setTitulo(titulo);
        setAgno(agno);
        setDirector(director);
        setDescripcion(descripcion);
        setGenero(genero);
        setImgUrl(imgUrl);
        setOwnerID(ownerID);
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAgno() {
        return agno;
    }

    public void setAgno(String agno) {
        this.agno = agno;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getImgUrl() {
        return imgUrl;
    }

    public void setImgUrl(String imgUrl) {
        this.imgUrl = imgUrl;
    }

    public Integer getOwnerID() {
        return ownerID;
    }

    public void setOwnerID(Integer ownerID) {
        this.ownerID = ownerID;
    }

}
