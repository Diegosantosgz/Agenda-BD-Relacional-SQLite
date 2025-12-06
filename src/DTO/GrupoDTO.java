package DTO;

public class GrupoDTO {

    private int id;
    private String nombreGrupo;

    public GrupoDTO(String nombreGrupo) {

        this.nombreGrupo = nombreGrupo;
    }

    public GrupoDTO(int id, String nombreGrupo) {
        this.id = id;
        this.nombreGrupo = nombreGrupo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreGrupo() {
        return nombreGrupo;
    }

    public void setNombreGrupo(String nombreGrupo) {
        this.nombreGrupo = nombreGrupo;
    }

    @Override
    public String toString() {

        return id + "\t" + nombreGrupo;
    }

}
