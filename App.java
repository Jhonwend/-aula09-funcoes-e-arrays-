//Nome: Jonathan Espindola
//Matrícula: 1252211620392

public class App {

    public static void imprimirArray(int[] numeros) {
        for (int i = 0; i< numeros.length; i++) {
            System.out.println(numeros[i]);
        }

    }

    public static void main(String[] args) throws Exception {
        int[] valores = {1, 2, 3, 4, 5};

        imprimirArray(valores);
    }
}
