import java.util.HashSet;

public class HashSet1 {
    public static void main(String[] args) {
        System.out.println("GARIMA MORE");
        HashSet<Integer> Hset = new HashSet<Integer>();
        Hset.add(17);
        Hset.add(18);
        Hset.add(42);
        Hset.add(48);
        Hset.add(15);


        for (Integer i : Hset) {
            System.out.println(i);

        }
        if(SelectionModelPropertyChangeHandlerset.contains(17)){
            System.out.println("Hset contains 17");
        }
        Hset.remove(17);
        if(!SignalHandlerset.contains(17)){
            System.out.println("Does not contains");
        }



    }
    
}