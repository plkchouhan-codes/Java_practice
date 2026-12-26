package NPTEL;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class jcf {
    void main(){
        List<Integer> list=new ArrayList<>();
        list.add(3);
        list.add(2);
        list.add(5);
        list.add(1);
        list.add(4);
        System.out.println("After add :"+list);
        list.remove(2);// take inedx value
        System.out.println("After remove :"+list);
       // Collection.Sort(list);
//        list.isEmpty();
//        System.out.println("After empty check :"+list);
        list.indexOf(1);
        System.out.println("Index value of 1 :"+list);
    }
}
