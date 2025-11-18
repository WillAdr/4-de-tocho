package com.example.a4detocho.DobTripCuad;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.a4detocho.R;

public class fragtriple extends Fragment implements View.OnClickListener {

    TextView res;
    EditText numerito;
    Button bottrip, btnb,btns,btnc;
    ImageButton botatras;
    ImageView bulb,charm,squir;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragtriple, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        bottrip = view.findViewById(R.id.triple);
        bottrip.setOnClickListener(this);
        botatras = view.findViewById(R.id.regresar3);
        botatras.setOnClickListener(this);

        btnb = view.findViewById(R.id.btnbulbasaur);
        btnb.setOnClickListener(this);
        btnc = view.findViewById(R.id.btncharmander);
        btnc.setOnClickListener(this);
        btns = view.findViewById(R.id.btnsquirtle);
        btns.setOnClickListener(this);

        bulb = view.findViewById(R.id.imgbaulbasur);
        charm = view.findViewById(R.id.imgcharmander);
        squir = view.findViewById(R.id.imgsquirtle);

        numerito = view.findViewById(R.id.numero3);
        res = view.findViewById(R.id.res3);
    }

    @Override
    public void onClick(View v) {
        // Usar ID en lugar de texto para evitar problemas con ImageButton
        if (v.getId() == R.id.triple) {
            String texto1 = numerito.getText().toString().trim();
            if (texto1.isEmpty()){
                Toast.makeText(getContext(), "Por favor ingresa un número antes",
                        Toast.LENGTH_SHORT).show();
            }
            else {
                int resultado = 0;
                int numero = Integer.parseInt(texto1);
                Clasesita234 objetito = new Clasesita234();
                objetito.setNumero(numero);
                resultado = objetito.triple();
                res.setText("Resultado: "+resultado);
            }
        }
        else if (v.getId() == R.id.regresar3) {
            Navigation.findNavController(v).navigate(R.id.fragprincipal);
        }
        else if (v.getId() == R.id.btnbulbasaur) {
            bulb.setVisibility(View.VISIBLE);
            charm.setVisibility(View.INVISIBLE);
            squir.setVisibility(View.INVISIBLE);
            aplicarAnimacionEscala(bulb);
        }
        else if (v.getId() == R.id.btncharmander) {
            bulb.setVisibility(View.INVISIBLE);
            charm.setVisibility(View.VISIBLE);
            squir.setVisibility(View.INVISIBLE);
            aplicarAnimacionEscala(charm);
        }
        else if (v.getId() == R.id.btnsquirtle) {
            bulb.setVisibility(View.INVISIBLE);
            charm.setVisibility(View.INVISIBLE);
            squir.setVisibility(View.VISIBLE);
            aplicarAnimacionEscala(squir);
        }
    }

    private void aplicarAnimacionEscala(ImageView imagen) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(
                0.5f, 1.0f,
                0.5f, 1.0f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );
        scaleAnimation.setDuration(500);
        imagen.startAnimation(scaleAnimation);
    }
}