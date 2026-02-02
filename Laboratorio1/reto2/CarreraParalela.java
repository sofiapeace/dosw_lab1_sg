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

        OperacionLista minimo = (lista) -> {
            int min = lista.get(0);
            for (int n : lista) {
                if (n < min) {
                    min = n;
                }
            }
            return min;
        };

        int max = maximo.operar(numeros);
        int min = minimo.operar(numeros);
        int cantidad = numeros.size();

        String infoMayor = (max % 2 == 0) ? "Mayor es múltiplo de 2" : "Mayor es divisor de 2";
        String infoCantidad = (cantidad % 2 == 0) ? "Cantidad par" : "Cantidad impar";

        return new Resultados(max, min, cantidad, infoMayor, infoCantidad);
    }

    public static ResultadoFinal analizarDosListas(List<Integer> lista1, List<Integer> lista2) {

        Resultados r1 = analizarLista(lista1);
        Resultados r2 = analizarLista(lista2);

        return new ResultadoFinal(r1, r2);
    }

    public static void main(String[] args) {

        List<Integer> lista1 = new ArrayList<>();
        lista1.add(4);
        lista1.add(7);
        lista1.add(2);
        lista1.add(10);

        List<Integer> lista2 = new ArrayList<>();
        lista2.add(9);
        lista2.add(3);
        lista2.add(5);

        ResultadoFinal resultado = analizarDosListas(lista1, lista2);

        System.out.println(resultado);
    }
}

class Resultados {

    private int maximo;
    private int minimo;
    private int cantidad;
    private String infoMayor;
    private String infoCantidad;

    public Resultados(int maximo, int minimo, int cantidad, String infoMayor, String infoCantidad) {
        this.maximo = maximo;
        this.minimo = minimo;
        this.cantidad = cantidad;
        this.infoMayor = infoMayor;
        this.infoCantidad = infoCantidad;
    }

    @Override
    public String toString() {
        return "Máximo: " + maximo +
               ", Mínimo: " + minimo +
               ", Cantidad: " + cantidad +
               ", " + infoMayor +
               ", " + infoCantidad;
    }
}

class ResultadoFinal {

    private Resultados listaUno;
    private Resultados listaDos;

    public ResultadoFinal(Resultados listaUno, Resultados listaDos) {
        this.listaUno = listaUno;
        this.listaDos = listaDos;
    }

    @Override
    public String toString() {
        return "Resultados Lista 1 -> " + listaUno +
               "\nResultados Lista 2 -> " + listaDos;
    }
}
