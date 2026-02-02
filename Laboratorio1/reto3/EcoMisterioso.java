import java.util.stream.IntStream;
import java.util.function.Supplier;

public class EcoMisterioso {

    public static String repetirConBuilder(String mensaje) {
        StringBuilder builder = new StringBuilder();

        IntStream.range(0, 3).forEach(i -> {
            builder.append(mensaje);
            if (i < 2) {
                builder.append(" ");
            }
        });

        return builder.toString();
    }

    public static String invertirConBuffer(String mensaje) {
        StringBuffer buffer = new StringBuffer(mensaje);
        return buffer.reverse().toString();
    }

    public static String ecoMisterioso(String mensaje) {
        String repetido = repetirConBuilder(mensaje);
        return invertirConBuffer(repetido);
    }

    public static void main(String[] args) {

        Supplier<String> eco = () -> ecoMisterioso("hola");

        String resultado = eco.get();
        System.out.println(resultado);
    }
}
