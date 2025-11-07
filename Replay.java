import java.util.HashMap;
import java.util.Map;

public class Replay {
    public static void main(String[] args) {
    int[] arr= {1,2,3,4,5,2,3,3,8,1};

    HashMap<Integer,Integer> count = new HashMap<>();

    for(int num :arr){
        count.put(num,count.getOrDefault(num, 0) +1);
    }
    System.out.println("Number that occur multiple times");
    for(Map.Entry<Integer, Integer> entry: count.entrySet()){

        if(entry.getValue() > 1){
            System.out.println(entry.getKey() + "->"+ entry.getValue()+ "times");
        }
    }

    }
    }