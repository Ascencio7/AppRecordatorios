package sv.edu.apprecordatorios;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class RecordatorioAdapter extends
        RecyclerView.Adapter<RecordatorioAdapter.ViewHolder> {
    private List<Recordatorio> recordatorios = new ArrayList<>();
    private OnDeleteClickListener deleteClickListener;
    public interface OnDeleteClickListener {
        void onDeleteClick(Recordatorio recordatorio);
    }
    public void setOnDeleteClickListener(OnDeleteClickListener listener) {
        this.deleteClickListener = listener;
    }
    public void submitList(List<Recordatorio> lista) {
        recordatorios = lista;
        notifyDataSetChanged();
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int
            viewType) {
        View view =
                LayoutInflater.from(parent.getContext()).inflate(R.layout.item_recordatorio, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position)
    {
        Recordatorio recordatorio = recordatorios.get(position);
        holder.tvTexto.setText(recordatorio.getTexto());
        holder.tvPrioridad.setText("[" + recordatorio.getPrioridad() + "]");
        holder.btnEliminar.setOnClickListener(v -> {
            if (deleteClickListener != null) {
                deleteClickListener.onDeleteClick(recordatorio);
            }
        });
    }
    @Override
    public int getItemCount() {
        return recordatorios.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTexto, tvPrioridad;
        Button btnEliminar;
        ViewHolder(View itemView) {
            super(itemView);
            tvTexto = itemView.findViewById(R.id.tvTexto);
            tvPrioridad = itemView.findViewById(R.id.tvPrioridad);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}