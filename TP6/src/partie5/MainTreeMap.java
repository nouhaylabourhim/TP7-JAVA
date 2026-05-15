package partie5;
import java.util.*;
public class MainTreeMap {
	
	 public static void main(String[] args) {
	        TreeMap<Integer, String> map = new TreeMap<>();

	        // Ajouter
	        map.put(101, "Mohammed");
	        map.put(50, "Nouhayla");
	        map.put(150, "Omar");

	        // Tri automatique
	        System.out.println(map);

	        // Premier et dernier
	        System.out.println("Premier : " + map.firstEntry());
	        System.out.println("Dernier : " + map.lastEntry());

	        // Superieure a 100
	        System.out.println(map.tailMap(100));
	    }

}
