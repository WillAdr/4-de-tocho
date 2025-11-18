package com.example.a4detocho.DobTripCuad;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;

import com.example.a4detocho.Inicio.MainActivity;
import com.example.a4detocho.R;

public class fragprincipal extends Fragment implements View.OnClickListener {

    ObjectAnimator animCarro1;
    ObjectAnimator animCarro2;

    boolean carro1Rapido = true;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_fragprincipal, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        Button botdoble = view.findViewById(R.id.btndoble);
        botdoble.setOnClickListener(this);
        Button bottriple = view.findViewById(R.id.btntriple);
        bottriple.setOnClickListener(this);
        Button botcuad = view.findViewById(R.id.btncuad);
        botcuad.setOnClickListener(this);
        Button volver = view.findViewById(R.id.volverp);
        volver.setOnClickListener(this);

        ImageView carro1 = view.findViewById(R.id.carro1);
        ImageView carro2 = view.findViewById(R.id.carro2);

        animCarro1 = ObjectAnimator.ofFloat(carro1, "x", 500f);
        animCarro2 = ObjectAnimator.ofFloat(carro2, "x", 500f);

        alternarVelocidades();

        AnimatorSet set = new AnimatorSet();
        set.playTogether(animCarro1, animCarro2);

        set.addListener(new AnimatorListenerAdapter() {
            @Override
            public void onAnimationEnd(Animator animation) {

                alternarVelocidades();

                animation.start();
            }
        });

        set.start();
    }

    private void alternarVelocidades() {
        if (carro1Rapido) {
            animCarro1.setDuration(800);  // rápido
            animCarro2.setDuration(1500); // lento
        } else {
            animCarro1.setDuration(1500); // lento
            animCarro2.setDuration(800);  // rápido
        }
        carro1Rapido = !carro1Rapido; // alterna el estado
    }

    @Override
    public void onClick(View v) {
        String cadenita = ((Button) v).getText().toString();
        if (cadenita.equals("Doble")) {
            Navigation.findNavController(v).navigate(R.id.fragdoble);
        } else if (cadenita.equals("Triple")) {
            Navigation.findNavController(v).navigate(R.id.fragtriple);
        } else if (cadenita.equals("Cuadruple")) {
            Navigation.findNavController(v).navigate(R.id.fragcuadruple);
        } else if (cadenita.equals("Volver al menu")) {
            Intent intentito = new Intent(v.getContext(), MainActivity.class);
            startActivity(intentito);
        }
    }
}
