package com.example.cuentacuy;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.cuentacuy.api.CuyAPI;
import com.example.cuentacuy.model.Cuy;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class MainActivity extends AppCompatActivity {

    private EditText etCodigo, etRaza, etEstadoSalud;
    private Button btnRegistrar;
    private ListView lvCuyes;

    private Retrofit retrofit;
    private CuyAPI cuyAPI;
    private ArrayAdapter<String> adapter;
    private List<String> listaCuyes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCodigo = findViewById(R.id.etCodigo);
        etRaza = findViewById(R.id.etRaza);
        etEstadoSalud = findViewById(R.id.etEstadoSalud);
        btnRegistrar = findViewById(R.id.btnRegistrar);
        lvCuyes = findViewById(R.id.lvCuyes);

        listaCuyes = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaCuyes);
        lvCuyes.setAdapter(adapter);

        retrofit = new Retrofit.Builder()
                .baseUrl(BuildConfig.FIREBASE_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        cuyAPI = retrofit.create(CuyAPI.class);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                registrarCuy();
            }
        });

        listarCuyes();
    }

    private void listarCuyes() {
        Call<Map<String, Cuy>> call = cuyAPI.find();
        call.enqueue(new Callback<Map<String, Cuy>>() {
            @Override
            public void onResponse(Call<Map<String, Cuy>> call, Response<Map<String, Cuy>> response) {
                listaCuyes.clear();
                if (response.isSuccessful() && response.body() != null) {
                    Map<String, Cuy> cuyMap = response.body();
                    for (Map.Entry<String, Cuy> entry : cuyMap.entrySet()) {
                        Cuy cuy = entry.getValue();
                        listaCuyes.add(cuy.getInformacion());
                    }
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onFailure(Call<Map<String, Cuy>> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error al listar cuyes", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void registrarCuy() {
        String codigo = etCodigo.getText().toString().trim();
        String raza = etRaza.getText().toString().trim();
        String estado = etEstadoSalud.getText().toString().trim();

        if (codigo.isEmpty() || raza.isEmpty() || estado.isEmpty()) {
            Toast.makeText(this, "Todos los campos son obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        Cuy cuy = new Cuy();
        cuy.setCodigoCuy(codigo);
        cuy.setRaza(raza);
        cuy.setEstadoSalud(estado);

        Call<Cuy> call = cuyAPI.addCuy(cuy);
        call.enqueue(new Callback<Cuy>() {
            @Override
            public void onResponse(Call<Cuy> call, Response<Cuy> response) {
                Toast.makeText(MainActivity.this, "Cuy registrado", Toast.LENGTH_SHORT).show();
                etCodigo.setText("");
                etRaza.setText("");
                etEstadoSalud.setText("");
                listarCuyes();
            }

            @Override
            public void onFailure(Call<Cuy> call, Throwable t) {
                Toast.makeText(MainActivity.this, "Error al registrar cuy", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
