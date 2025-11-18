package com.example.a4detocho.Inicio;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.ListView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.example.a4detocho.Animaciones.Animaciones;
import com.example.a4detocho.CalculadorAbajo.Calculadorita;
import com.example.a4detocho.DobTripCuad.MainDobleTripleCuad;
import com.example.a4detocho.R;
import java.util.ArrayList;
public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    ListView listita;
    ArrayList<String> retornaditos = new ArrayList<>();
    Listita elementos;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        elementos = new Listita();
        retornaditos = elementos.regresa();
        listita = findViewById(R.id.lista);
        listita = findViewById(R.id.lista);
        listita.setOnItemClickListener(this);
        ArrayAdapter adaptadito = new ArrayAdapter<>(this, android.R.layout.
                simple_spinner_dropdown_item,retornaditos);
        listita.setAdapter(adaptadito);
    }
    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        String cadenita = (String) parent.getItemAtPosition(position);
        Intent intentito;
        if (cadenita.equals("Animaciones")) {
            intentito = new Intent(this, Animaciones.class);
        } else if (cadenita.equals("Fragmentos calculadora")) {
            intentito = new Intent(this, Calculadorita.class);
        } else if (cadenita.equals("Fragmentos doble,triple,cuadruple")) {
            intentito = new Intent(this, MainDobleTripleCuad.class);
        } else {
            return;
        }
        startActivity(intentito);
    }
}