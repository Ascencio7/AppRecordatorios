package sv.edu.apprecordatorios;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {
    private EditText etRecordatorio;
    private Spinner spinnerPrioridad;
    private Button btnAgregar;
    private Switch switchTheme;
    private RecyclerView rvRecordatorios;
    private RecordatorioAdapter adapter;
    private RecordatorioViewModel viewModel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeHelper.applyTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etRecordatorio = findViewById(R.id.etRecordatorio);
        spinnerPrioridad = findViewById(R.id.spinnerPrioridad);
        btnAgregar = findViewById(R.id.btnAgregar);
        switchTheme = findViewById(R.id.switchTheme);
        rvRecordatorios = findViewById(R.id.rvRecordatorios);
        boolean isDark = getSharedPreferences("app_prefs",
                MODE_PRIVATE).getBoolean("dark_mode", false);
        switchTheme.setChecked(isDark);
        adapter = new RecordatorioAdapter();
        rvRecordatorios.setLayoutManager(new LinearLayoutManager(this));
        rvRecordatorios.setAdapter(adapter);
        viewModel = new ViewModelProvider(this).get(RecordatorioViewModel.class);
        viewModel.getTodosRecordatorios().observe(this, recordatorios -> {
            adapter.submitList(recordatorios);
        });
        // Configurar click de eliminar
        adapter.setOnDeleteClickListener(recordatorio -> {
            viewModel.eliminar(recordatorio);
            Toast.makeText(this, "Recordatorio eliminado",
                    Toast.LENGTH_SHORT).show();
        });
        // Botón de agregar
        btnAgregar.setOnClickListener(v -> {
            String texto = etRecordatorio.getText().toString().trim();
            String prioridad = spinnerPrioridad.getSelectedItem().toString();
            if (!texto.isEmpty()) {
                Recordatorio recordatorio = new Recordatorio(texto, prioridad);
                viewModel.insertar(recordatorio);
                etRecordatorio.setText("");
                Toast.makeText(this, "Recordatorio agregado",
                        Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Escribe un recordatorio",
                        Toast.LENGTH_SHORT).show();
            }
        });
        // Switch tema oscuro
        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ThemeHelper.saveTheme(this, isChecked);
            recreate();
        });
    }
}