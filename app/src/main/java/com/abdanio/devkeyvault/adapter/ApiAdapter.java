package com.abdanio.devkeyvault.adapter;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;

import com.abdanio.devkeyvault.MainActivity;
import com.abdanio.devkeyvault.R;
import com.abdanio.devkeyvault.model.ModelApi;

import java.util.ArrayList;

public class ApiAdapter extends RecyclerView.Adapter<ApiAdapter.ViewHolder> {

    private Context context;
    private ArrayList<ModelApi> listApi;

    public ApiAdapter(Context context, ArrayList<ModelApi> listApi) {
        this.context = context;
        this.listApi = listApi;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_api, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ModelApi model = listApi.get(position);

        // Set Nama dan Kategori
        holder.tvServiceName.setText(model.getServiceName());
        holder.tvCategory.setText(model.getCategory());

        // Fitur Sensor: Membuat tampilan titik-titik (••••)
        String maskedKey = model.getApiKey().replaceAll(".", "•");
        holder.tvApiKey.setText(maskedKey);

        // 1. Fitur Show/Hide: Klik pada box API Key untuk intip kode aslinya
        holder.tvApiKey.setOnClickListener(v -> {
            if (holder.tvApiKey.getText().toString().contains("•")) {
                holder.tvApiKey.setText(model.getApiKey()); // Munculkan asli
            } else {
                holder.tvApiKey.setText(maskedKey); // Sembunyikan lagi
            }
        });

        // 2. Fitur Edit/Delete: Klik pada seluruh Card (selain box API Key)
        holder.itemView.setOnClickListener(v -> {
            CharSequence[] options = {"Edit Data", "Delete Data"};
            AlertDialog.Builder builder = new AlertDialog.Builder(context);
            builder.setTitle("Action for " + model.getServiceName());
            builder.setItems(options, (dialog, which) -> {
                if (which == 0) {
                    // Panggil dialog edit di MainActivity
                    if (context instanceof MainActivity) {
                        ((MainActivity) context).showFormDialog(model);
                    }
                } else {
                    // Panggil fungsi hapus di MainActivity
                    if (context instanceof MainActivity) {
                        ((MainActivity) context).deleteItem(model.getId());
                    }
                }
            });
            builder.show();
        });

        // 3. Fitur Copy: Tahan lama (Long Press) pada Card untuk menyalin API Key asli
        holder.itemView.setOnLongClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("API_KEY", model.getApiKey());
            clipboard.setPrimaryClip(clip);
            Toast.makeText(context, "Original API Key copied!", Toast.LENGTH_SHORT).show();
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return listApi.size();
    }

    // ViewHolder: Menghubungkan variabel Java dengan ID di item_api.xml
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvServiceName, tvCategory, tvApiKey;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvServiceName = itemView.findViewById(R.id.tvServiceName);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvApiKey = itemView.findViewById(R.id.tvApiKey);
        }
    }
}
