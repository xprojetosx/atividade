package atividade_git;

/**
 *
 * @author andre
 */
// VerificadorVoto.java
public class Atividade_git {

    public static String podeVotar(int idade) {
        if (idade >= 16) {
            return "Pode votar.";
        } else {
            return "Não pode votar.";
        }
    }

    public static void main(String[] args) {
        System.out.println("Idade 18: " + podeVotar(18)); // Deve retornar "Pode votar."
        System.out.println("Idade 15: " + podeVotar(15)); // Deve retornar "Não pode votar."
    }
}
