package com.example.a4detocho.CalculadorAbajo;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.example.a4detocho.Inicio.MainActivity;
import com.example.a4detocho.R;
public class Calculadorita extends AppCompatActivity implements View.OnClickListener {
    Button volver;
    EditText edit1, edit2;
    FrameLayout contenedor;
    FragmentCalculadora objcalculadora;
    //Animacion del cohete con imagen,boton, animador y duracion
    Button btncohete;
    ImageView cohete;
    ObjectAnimator animatorcohete;
    long animationduration = 1000;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_calculadorita);

        edit1 = findViewById(R.id.text1);
        edit2 = findViewById(R.id.text2);
        contenedor = findViewById(R.id.contenedorFragmentos);

        volver = findViewById(R.id.volverc);
        volver.setOnClickListener(this);

        cohete = findViewById(R.id.cohete);

        btncohete = findViewById(R.id.volar);
        btncohete.setOnClickListener(this);

        objcalculadora = new FragmentCalculadora();
        getSupportFragmentManager().beginTransaction().add(R.id.contenedorFragmentos
                ,objcalculadora).commit();
    }

    @Override
    public void onClick(View v) {
        String cadenita = ((Button)v).getText().toString();
        if(cadenita.equals("Volver al menu")){
            Intent intentito;
            intentito = new Intent(this, MainActivity.class);
            startActivity(intentito);
        }
        else if (cadenita.equals("Despegar")) {
            animatorcohete = ObjectAnimator.ofFloat(cohete,
                    "y",-800f);

            animatorcohete.setDuration(animationduration);
            AnimatorSet animatorSetY = new AnimatorSet();
            animatorSetY.play(animatorcohete);
            animatorSetY.start();
            Toast.makeText(this, "Buen viaje👌", Toast.LENGTH_SHORT).show();
        }
    }
    }