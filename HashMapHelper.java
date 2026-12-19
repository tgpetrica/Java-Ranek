import java.util.HashMap;
import java.util.Map;

public class HashMapHelper {
    public static void main(String[] args) {
        HashMap<String, Integer> note = new HashMap<>();
        //         K        V

        note.put("Ana", 10);
        note.put("Bianca", 9);
        note.put("Camelia", 7);
        note.put("Daniela", 10);

        System.out.println(note);
        System.out.println(note.size());

        note.put("Ana",3);
        System.out.println(note);
        System.out.println(note.size());

        Integer v = note.put("Elena", 10);
        System.out.println(v);
        v = note.put("Elena", 7);
        System.out.println(v);

        System.out.println("Camelia: " + note.get("Camelia"));
        System.out.println("Vlada: " + note.get("Vlada"));

        Integer nota = note.get("Vlada");
        System.out.println(nota); // null pentru ca este Integer (Object) si nu exista pereche K-V pentru cheia "Vlada"
        System.out.println(note.containsKey("Daniela"));
        System.out.println(note.containsValue(10));

        note.replace("Ana", 15);
        System.out.println(note);

        note.replace("Ana", 15, 20); // replace (K, V veche, V noua); modificarea se executa doar daca V veche chiar este valoarea actuala la cheia K
        System.out.println(note);

        note.remove("Ana");
        System.out.println(note);

        System.out.println("Empty?: " + note.isEmpty() + " " + note.size());
        note.clear();
        System.out.println("Empty?: " + note.isEmpty() + " " + note.size());
        System.out.println(note);

        note.put("Ana", 10);
        note.put("Bianca", 9);
        note.put("Camelia", 7);
        note.put("Daniela", 10);

        for (String nume : note.keySet()) {
            System.out.println(nume);
        }

        for (Integer n : note.values()) {
            System.out.println(n);
        }

        for (String nume : note.keySet()) {
            System.out.println(nume + "=" + note.get(nume));
        }

        for (Map.Entry<String, Integer> entry : note.entrySet()) {
            System.out.println(entry.getKey() + "= " + entry.getValue());
        } // este necesara importarea interfetei Map (import java.util.Map;)

        note.forEach((key, value) -> {
            System.out.println(key + "=" + value);
        }); // expresie lambda

        int[] arr = {1,2,3,4,1,2,3,1,2,1,1,3,1,1,2,2,1};
        HashMap<Integer, Integer> frecventa = new HashMap<>();
        for (int element : arr) {
            if(!frecventa.containsKey(element)) {
                frecventa.put(element, 1);
            } else {
                frecventa.put(element, frecventa.get(element) + 1);
            }
        }
        System.out.println(frecventa);
    }
}
