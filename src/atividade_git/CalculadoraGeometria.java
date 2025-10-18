// CalculadoraGeometria.java
package atividade_git;

public class CalculadoraGeometria {

    public static double calcularAreaQuadrado(double lado) {
// Fórmula da área: lado * lado
        return lado * lado;
    }

    public static void main(String[] args) {
        double lado1 = 5.0;
        System.out.println("Area do quadrado de lado " + lado1 + ": " + calcularAreaQuadrado(lado1)); // 25.0
    }
}

