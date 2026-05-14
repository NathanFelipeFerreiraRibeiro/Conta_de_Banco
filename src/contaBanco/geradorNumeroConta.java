package contaBanco;

import java.util.Random;

public class geradorNumeroConta {
    private static final Random numeros = new Random();

    public static String gerarNumeroConta() {
        int numero = numeros.nextInt(1000000);
        return String.format("%06d", numero);
    }
}
