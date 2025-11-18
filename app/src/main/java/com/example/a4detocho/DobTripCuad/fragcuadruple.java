package com.example.a4detocho.DobTripCuad;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import com.example.a4detocho.R;

public class fragcuadruple extends Fragment implements View.OnClickListener {
    TextView res;
    EditText numerito;
    Button botcuad, btnasada;
    ImageButton botatras;
    ImageView imgFantasticos;

    // Array de recursos de imágenes
    private int[] imagenes = {
            R.drawable.art1,
            R.drawable.art2,
            R.drawable.art3,
            R.drawable.art4,
            R.drawable.art5
    };
    private int imagenActual = 0; // Índice de la imagen actual

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragcuadruple, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        botcuad = view.findViewById(R.id.cuadruple);
        botcuad.setOnClickListener(this);

        // Cambiar a ImageButton
        botatras = view.findViewById(R.id.regresar4);
        botatras.setOnClickListener(this);

        btnasada = view.findViewById(R.id.btnasada);
        btnasada.setOnClickListener(this);

        numerito = view.findViewById(R.id.numero4);
        res = view.findViewById(R.id.res4);
        imgFantasticos = view.findViewById(R.id.imgFantasticos);
    }

    @Override
    public void onClick(View v) {
        if (v.getId() == R.id.cuadruple) {
            // Lógica para cuadruplicar
            String texto1 = numerito.getText().toString().trim();
            if (texto1.isEmpty()) {
                Toast.makeText(getContext(), "Primero ingresa un número", Toast.LENGTH_SHORT).show();
            } else {
                try {
                    Clasesita234 objetito = new Clasesita234();
                    int resultado = 0;
                    int numero = Integer.parseInt(texto1);
                    objetito.setNumero(numero);
                    resultado = objetito.cuadruple();
                    res.setText("Resultado: " + resultado);
                } catch (NumberFormatException e) {
                    Toast.makeText(getContext(), "Ingresa un número válido", Toast.LENGTH_SHORT).show();
                }
            }
        }
        else if (v.getId() == R.id.regresar4) {
            // Navegar de regreso
            Navigation.findNavController(v).navigate(R.id.fragprincipal);
        }
        else if (v.getId() == R.id.btnasada) {
            // Cambiar imagen
            cambiarImagen();
        }
    }

    private void cambiarImagen() {
        // Avanzar al siguiente índice
        imagenActual = (imagenActual + 1) % imagenes.length;

        // Cambiar la imagen
        imgFantasticos.setImageResource(imagenes[imagenActual]);

        // Mostrar mensaje con el número de imagen
        int numeroImagen = imagenActual + 1;
        Toast.makeText(getContext(), "Imagen " + numeroImagen + " de " + imagenes.length, Toast.LENGTH_SHORT).show();

        // El TextView "res" NO se modifica, mantiene su texto original "Galeria:"
    }
}