package com.example.missensores;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerSensores;
    private Button btnActualizar;
    private SensorManager gestorSensores;
    private SensorAdapter adaptador;
    private List<Sensor> listaSensores;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerSensores = findViewById(R.id.recyclerSensores);
        btnActualizar = findViewById(R.id.btnActualizar);

        gestorSensores = (SensorManager) getSystemService(SENSOR_SERVICE);

        // Configurar el RecyclerView
        // Mostrar 2 tarjetas por fila
        recyclerSensores.setLayoutManager(new GridLayoutManager(this, 2));

        listaSensores = new ArrayList<>();

        adaptador = new SensorAdapter(listaSensores);
        recyclerSensores.setAdapter(adaptador);

        CargarSensores();

        btnActualizar.setOnClickListener(v -> CargarSensores());
    }

    private void CargarSensores() {
        listaSensores.clear();
        listaSensores.addAll(gestorSensores.getSensorList(Sensor.TYPE_ALL));
        adaptador.notifyDataSetChanged();
    }
}
