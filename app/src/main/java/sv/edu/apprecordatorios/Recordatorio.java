package sv.edu.apprecordatorios;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "recordatorios")
public class Recordatorio {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String texto;
    private String prioridad;

    public Recordatorio(String texto, String prioridad) {
        this.texto = texto;
        this.prioridad = prioridad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }
}
