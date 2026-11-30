package DSA;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class practice {
  public static void main(String[] args) {
    int[] arr={1,2,3,4,4,4,5,6,8,8 };
    
    Map<Integer,Integer> map=new TreeMap<>();
    map.put(14,102);
    map.put(1,10);
    map.put(2,10);
    map.put(10,10);
    map.put(16,10);
    map.remove(1);

    System.out.println(map);
    System.out.println(map.containsKey(10));
    System.out.println(map.size());
    System.out.println(map.get(10));

    for(Map.Entry<Integer,Integer> entry:map.entrySet()){
      System.out.println(entry.getKey()+" :"+entry.getValue());
    }


    
  }  
}
