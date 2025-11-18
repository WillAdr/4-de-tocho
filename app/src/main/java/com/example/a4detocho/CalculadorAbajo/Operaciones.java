package com.example.a4detocho.CalculadorAbajo;

public class Operaciones
{
    private int num1,num2;

    public void setNum1(int num1) {
        this.num1 = num1;
    }

    public void setNum2(int num2) {
        this.num2 = num2;
    }

    public int suma(){
        return num1 + num2;
    }
    public int resta(){
        return num1 - num2;
    }
    public int multi(){
        return num1 * num2;
    }
    public int divi(){
        return num1 / num2;
    }
}
