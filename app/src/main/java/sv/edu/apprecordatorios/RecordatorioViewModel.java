package sv.edu.apprecordatorios;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import java.util.List;
public class RecordatorioViewModel extends AndroidViewModel {
    private RecordatorioDao dao;
    private LiveData<List<Recordatorio>> todosRecordatorios;
    public RecordatorioViewModel(Application application) {
        super(application);
        dao = AppDatabase.getInstance(application).recordatorioDao();
        todosRecordatorios = dao.getAll();
    }
    public LiveData<List<Recordatorio>> getTodosRecordatorios() {
        return todosRecordatorios;
    }
    public void insertar(Recordatorio recordatorio) {
        new Thread(() -> dao.insert(recordatorio)).start();
    }
    public void eliminar(Recordatorio recordatorio) {
        new Thread(() -> dao.delete(recordatorio)).start();
    }
}