package org.example;

public class Calculculadora {
    private double num1;
    private double num2;

    public Calculculadora(){

    }

    public Calculculadora (double num1,double num2){
        this.num1= num1;
        this.num2=num2;
    }

    public double sumar(){
        return num1+num2;
    }
    
    public double restar(){return num1-num2;}
    
    public double multiplicar(){
        return num1*num2;
    }
    public double division(){
        return num1/num2;
    }

}
