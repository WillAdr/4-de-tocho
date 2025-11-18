package com.example.a4detocho.DobTripCuad;

import android.graphics.Color;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.example.a4detocho.R;

public class fragdoble extends Fragment implements View.OnClickListener {

    TextView res, resultado;
    EditText numerito;
    Button botdob, btncon, btncal;
    ImageButton botatras;
    LinearLayout layoutPrincipal;
    ImageView imgCoches;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragdoble, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        botdob = view.findViewById(R.id.doble);
        botdob.setOnClickListener(this);

        botatras = view.findViewById(R.id.regresar2);
        botatras.setOnClickListener(this);

        btncon = view.findViewById(R.id.btncongelar);
        btncon.setOnClickListener(this);
        btncal = view.findViewById(R.id.btncalentar);
        btncal.setOnClickListener(this);

        layoutPrincipal = view.findViewById(R.id.layoutPrincipal);
        numerito = view.findViewById(R.id.numero2);
        res = view.findViewById(R.id.res2);
        resultado = view.findViewById(R.id.resultado); // TextView para el resultado
        imgCoches = view.findViewById(R.id.imgCoches);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.doble) {
            // Lógica para doble
            String texto1 = numerito.getText().toString().trim();
            if (texto1.isEmpty()) {
                Toast.makeText(getContext(), "Por favor ingresa un número antes", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    Clasesita234 objetito = new Clasesita234();
                    int resultadoCalculo = 0;
                    int numero = Integer.parseInt(texto1);
                    objetito.setNumero(numero);
                    resultadoCalculo = objetito.doble();
                    resultado.setText("Resultado: " + resultadoCalculo);
                } catch (NumberFormatException e) {
                    Toast.makeText(getContext(), "Ingresa un número válido", Toast.LENGTH_SHORT).show();
                }
            }
        }
        else if (v.getId() == R.id.regresar2) {
            Navigation.findNavController(v).navigate(R.id.fragprincipal);
        }
        else if (v.getId() == R.id.btncalentar) {
            layoutPrincipal.setBackgroundColor(Color.parseColor("#FF9800"));
            imgCoches.setImageResource(R.drawable.cars);
            Toast.makeText(getContext(), "¡Supra mk4 seleccionado!", Toast.LENGTH_LONG).show();
            aplicarRotacionImagen();
        }
        else if (v.getId() == R.id.btncongelar) {
            layoutPrincipal.setBackgroundColor(Color.parseColor("#4CAF50"));
            imgCoches.setImageResource(R.drawable.care);
            Toast.makeText(getContext(), "¡Eclipse Mitsubishi seleccionado!", Toast.LENGTH_LONG).show();
            aplicarRotacionImagen();
        }
    }

    private void aplicarRotacionImagen() {
        RotateAnimation rotateAnimation = new RotateAnimation(
                0, 360,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
        );

        rotateAnimation.setDuration(1000);
        rotateAnimation.setFillAfter(false);
        imgCoches.startAnimation(rotateAnimation);
    }
}