import demo.Scanne;

import  java.util.*;
public class Main {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(80);

        list.add(1 ,50);
        list.add(2,55);
        list.sort(null);
        List<String> list2 = new ArrayList<>();
        list2.add("banana");
        list2.add("apple");
        list2.add("orange");
        list2.add("pear");
        list2.sort(null);
        for(int x: list) {
            System.out.println(x);
        }
        for(String y: list2) {
            System.out.println(y);
        }

//
//        list.remove(1);
//        System.out.println(list);






//        System.out.println(list.get(2));
//        System.out.println(list.size());
//
//        for (int i = 0; i < list.size(); i++) {
//            System.out.println(list.get(i));
//        }
//        for (int x: list) {
//            System.out.println(x);
//        }
//        System.out.println(list.contains(1));
//        System.out.println(list.contains(50));
    }
}
