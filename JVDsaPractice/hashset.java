
//HashSet Data structure: o(n)
import java.util.HashSet;
import java.util.Iterator;
public class hashset{
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        //inserting elements
        set.add(1);
        set.add(2);
        set.add(1);
        set.add(3);
        set.add(4);

        //searching element
        if(set.contains(3)){
            System.out.println("yes exists");
        }
        else{
            System.out.println("doesn't exists");
        }
        //delete
        set.remove(3);

        //size
        System.out.println(set.size());

        //Iterator function: to iterate elements(*import)
        Iterator it = set.iterator();
        System.out.println(it.next());

        System.out.println(set);
    }
}