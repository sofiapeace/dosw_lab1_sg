import java.util.List;
import java.util.ArrayList;

public class CarreraParalela {

    @FunctionalInterface
    interface OperacionLista {
        int operar(List<Integer> numeros);
    }

    public static Resultados analizarLista(List<Integer> numeros) {

        OperacionLista maximo = (lista) -> {
            int max = lista.get(0);
            for (int n : lista) {
                if (n > max) {
                    max = n;
                }
            }
            return max;
        };

        int max = maximo.operar(numeros);
        int cantidad = numeros.size();