package Collections2;

import java.util.HashMap;
import java.util.Map;

public class MyHashMapDemo {
    public static void main(String[] args) {
        Map<String,Integer> map=new HashMap<>();
        map.put("one",1);
        map.put("two",2);
        map.put("three",3);
        map.put("four",40);
        map.put("four",40);  //overwritten  once ,same value repeated
        map.put(null,50);

        System.out.println(map.get("four"));
        if(map.containsKey(null)) {
            System.out.println(map.get(null));
        }

        for(String data: map.keySet())
        {
            System.out.println("key: "+data+"<--> value: "+map.get(data));
        }


        for(Integer value:map.values())
        {
            System.out.println("Value: "+value);
        }

        for(Map.Entry<String,Integer> entry: map.entrySet()){
            System.out.println("key: "+entry.getKey() +" value: "+ entry.getValue());
        }

        map.forEach((key,value)->{
            System.out.println("key: "+key);
            System.out.println("value: "+value);
        });
        
    }
}
