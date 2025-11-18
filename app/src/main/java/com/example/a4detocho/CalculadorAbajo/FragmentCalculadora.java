package com.example.a4detocho.CalculadorAbajo;
import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.a4detocho.R;
public class FragmentCalculadora extends Fragment implements View.OnClickListener {
    Button botons,botonr,botonm,botond;
    TextView res;
    EditText edit1, edit2;
    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View vistita =inflater.inflate(R.layout.fragment_calculadora, container, false);

        botons = vistita.findViewById(R.id.btns);
        botonr = vistita.findViewById(R.id.btnr);
        botonm = vistita.findViewById(R.id.btnm);
        botond = vistita.findViewById(R.id.btnd);
        res = vistita.findViewById(R.id.resultado);
        //conexion con la actividad para extraer las variables
        edit1 = getActivity().findViewById(R.id.text1);
        edit2 = getActivity().findViewById(R.id.text2);

        botons.setOnClickListener(this);
        botonr.setOnClickListener(this);
        botonm.setOnClickListener(this);
        botond.setOnClickListener(this);
        return vistita;

    }

    @Override
    public void onClick(View v) {
        String cadenita = ((Button)v).getText().toString();
        Operaciones objetito = new Operaciones();

        //Convertir a string y quitar espacios para verificar que no este vacio
        String texto1 = edit1.getText().toString().trim();
        String texto2 = edit2.getText().toString().trim();

        if (texto1.isEmpty() || texto2.isEmpty()) {
            Toast.makeText(getContext(), "Por favor, ingrese ambos numeros"
                    , Toast.LENGTH_SHORT).show();
        }
        else{
            if (cadenita.equals("+") || cadenita.equals("-") || cadenita.equals("*")
                    || cadenita.equals("/")){

            //conversiones a int
            int n1 = Integer.parseInt(texto1);
            int n2 = Integer.parseInt(texto2);

            objetito.setNum1(n1);
            objetito.setNum2(n2);
            int resultado = 0;

            if(cadenita.equals("+")){
                resultado = objetito.suma();
            } else if (cadenita.equals("-")) {
                resultado = objetito.resta();
            }else if (cadenita.equals("*")) {
                resultado = objetito.multi();
            }else if (cadenita.equals("/")) {
                resultado = objetito.divi();
            }
            res.setText("Resultado: "+ resultado);
        }
    }
    }
}