package com.example.missensores;

import android.hardware.Sensor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SensorAdapter extends RecyclerView.Adapter<SensorAdapter.ViewHolder> {

    private final List<Sensor> listaSensores;

    public SensorAdapter(List<Sensor> listaSensores) {
        this.listaSensores = listaSensores;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_layout, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Sensor sensor = listaSensores.get(position);

        holder.txtNombre.setText(sensor.getName());
        holder.txtTipo.setText("Tipo: " + sensor.getType());
        holder.txtFabricante.setText("Fabricante: " + sensor.getVendor());
        holder.txtPotencia.setText("Potencia: " + sensor.getPower() + " mA");
    }

    @Override
    public int getItemCount() {
        return listaSensores.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNombre, txtTipo, txtFabricante, txtPotencia;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNombre = itemView.findViewById(R.id.txtNombre);
            txtTipo = itemView.findViewById(R.id.txtTipo);
            txtFabricante = itemView.findViewById(R.id.txtFabricante);
            txtPotencia = itemView.findViewById(R.id.txtPotencia);
        }
    }
}
