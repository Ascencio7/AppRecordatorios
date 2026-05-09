package sv.edu.apprecordatorios;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
@Dao
public interface RecordatorioDao {

    @Insert
    void insert(Recordatorio recordatorio);

    @Delete
    void delete(Recordatorio recordatorio);

    @Query("SELECT * FROM recordatorios ORDER BY id DESC")
    LiveData<List<Recordatorio>>getAll();
}