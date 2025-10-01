import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // == Ejemplo de Map con Objetos ===

        //Declarar el mapa
        List<Cliente> clienteList = new ArrayList<>();
        Map<String, Object> mapa = new HashMap<>();
        mapa.put("Lista", clienteList);
        mapa.put("id", 1);
        mapa.put("mensaje", "Lista encontrada");
        mapa.put("sucess", true);

        Map<Integer, Cliente> clientes = new HashMap<>();

        // Insertar elementos
        clientes.put(101, new Cliente(101, "Carlos", 20));
        clientes.put(102, new Cliente(102, "Ana", 34));
        clientes.put(103, new Cliente(103, "Pedro", 19));
        clientes.put(104, new Cliente(104, "Lucía", 41));

        System.out.println("Mapa original: " + clientes);

        //Acceder a un valor
        Cliente cliente102 = clientes.get(102);
        System.out.println("\nCliente con clave 102: " + cliente102);

        //Verificar existencia
        System.out.println("¿Existe la clave 105? " + clientes.containsKey(105));

        //Eliminar un registro
        clientes.remove(103);
        System.out.println("\nMapa después de eliminar clave 103: " + clientes);

        // === Iteraciones ===

        //Iterar con for tradicional (sobre keySet)
        System.out.println("\nIteración con for tradicional:");
        for (Integer id : clientes.keySet()){
            Cliente c = clientes.get(id);
            System.out.println("ID: " + id + " -> " + c);
        }

        //Iterar con while e Iterator
        System.out.println("\nIteración con while + Iterator:");
        Iterator<Map.Entry<Integer, Cliente>> it = clientes.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, Cliente> entry = it.next();
            System.out.println("ID: " + entry.getKey() + " -> " + entry.getValue());
        }

        //Iterar con forEach y lambda
        System.out.println("\nIteración con forEach (lambda):");
        clientes.forEach((id, cliente) ->
                System.out.println("ID: " + id + " -> Nombre: " + cliente.getNombre() + ", Edad: " + cliente.getEdad())
        );

        //Uso de Streams (filtrar mayores de 30 años)
        System.out.println("\nFiltrar con Streams (clientes mayores de 30 años):");
        clientes.entrySet().stream()
                .filter(entry -> entry.getValue().getEdad() > 30)
                .forEach(entry -> System.out.println(entry.getValue()));

        //Transformar con Streams (lista de nombres en mayúsculas)
        System.out.println("\nTransformar valores con Streams (nombres en mayúsculas):");
        var nombresMayus = clientes.values().stream()
                .map(c -> c.getNombre().toUpperCase())
                //.collect(Collectors.toList());
                .toList();
        System.out.println("Nombres en mayúsculas: " + nombresMayus);

    }
}