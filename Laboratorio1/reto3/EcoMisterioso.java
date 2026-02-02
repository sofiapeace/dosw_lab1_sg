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
