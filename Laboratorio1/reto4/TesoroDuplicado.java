import java.util.*;
import java.util.stream.Collectors;

public class TesoroDuplicado {
    public static void main(String[] args) {
      
        List<Map.Entry<String, Integer>> listaHashMap = List.of(
                Map.entry("oro", 5),
                Map.entry("plata", 3),
                Map.entry("oro", 7),
                Map.entry("diamante", 10)
        );

        List<Map.Entry<String, Integer>> listaHashTable = List.of(
                Map.entry("plata", 8),
                Map.entry("rubí", 4),
                Map.entry("oro", 12),
                Map.entry("esmeralda", 6)
        );

        Map<String, Integer> hashMap = crearHashMap(listaHashMap);
        Map<String, Integer> hashTable = crearHashTable(listaHashTable);

        Map<String, Integer> resultadoFinal = combinarMapas(hashMap, hashTable);

        imprimirMapa(resultadoFinal);
    }

    public static Map<String, Integer> crearHashMap(List<Map.Entry<String, Integer>> lista) {
        Map<String, Integer> mapa = new HashMap<>();

        for (Map.Entry<String, Integer> entry : lista) {
            mapa.putIfAbsent(entry.getKey(), entry.getValue());
        }

        return mapa;
    }

    public static Map<String, Integer> crearHashTable(List<Map.Entry<String, Integer>> lista) {
        Map<String, Integer> tabla = new Hashtable<>();

        for (Map.Entry<String, Integer> entry : lista) {
            tabla.putIfAbsent(entry.getKey(), entry.getValue());
        }

        return tabla;
    }

    public static Map<String, Integer> combinarMapas(
            Map<String, Integer> hashMap,
            Map<String, Integer> hashTable) {

        return Stream.concat(
                        hashMap.entrySet().stream(),
                        hashTable.entrySet().stream()
                )
                .collect(Collectors.toMap(
                        entry -> entry.getKey().toUpperCase(),
                        Map.Entry::getValue,
                        (valorHashMap, valorHashTable) -> valorHashTable,
                        TreeMap::new
                ));
    }

    public static void imprimirMapa(Map<String, Integer> mapa) {
        mapa.forEach((clave, valor) ->
                System.out.println("Clave: " + clave + " | Valor: " + valor)
        );
    }
}




