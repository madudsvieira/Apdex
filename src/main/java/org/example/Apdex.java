package org.example;

public class Apdex{

    public float calc(float satisfatorias, float toleraveis, float totalAmostra){
        return(satisfatorias+(toleraveis/2))/totalAmostra;
    }

}
