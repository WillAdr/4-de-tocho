package com.example.a4detocho.Inicio;
import java.util.ArrayList;
public class Listita
{
    private ArrayList<String> cadenitas;
    public Listita() {
        cadenitas = new ArrayList<>();
        cadenitas.add("Animaciones");
        cadenitas.add("Fragmentos calculadora");
        cadenitas.add("Fragmentos doble,triple,cuadruple");
        this.cadenitas = cadenitas;
    }

    public ArrayList<String> regresa() {
        return cadenitas;
    }
}