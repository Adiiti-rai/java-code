import java.util.*;
public class AditiHash {
    public static void main(String[] args){
        HashMap<String,Integer> map= new HashMap<>();
        map.put("Aditi",90);
        map.put("Anshu",95);
        map.put("Arya",100);
        System.out.println(map);
        System.out.println(map.containsKey("Aditi"));
        System.out.println(map.get("Anshu"));
        System.out.println(map.keySet());
        System.out.println(map.entrySet());
        System.out.println(map.getOrDefault("Ankit",60));
        System.out.println(map.entrySet());

    }
}
