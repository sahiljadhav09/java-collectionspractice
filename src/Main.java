import demo.Scanne;

import  java.util.*;
static class Student {
    private String name;

    private double gpa;

    public Student(String name, double gpa) {
        this.name = name;
        this.gpa = gpa;
    }


    public String getName() {return name;  }
    public double getGpa() {return gpa;  }
}
public class Main {
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        students.add(new Student("sahil", 3.9));
        students.add(new Student("nikhil", 4.9));
        students.add(new Student("dubya", 3.5));
        students.add(new Student("deepali", 3.2));
        students.sort((a, b) -> {
            if (a.getGpa() < b.getGpa()) {
                return -1;
            }
            else if (a.getGpa() > b.getGpa()) {
                return 1;
            }
            else  {
                return 0;
            }
        });










        //        ArrayList<Integer> list = new ArrayList<>();
//        list.add(1);
//        list.add(5);
//        list.add(80);
//
//        list.add(1 ,50);
//        list.add(2,55);
//        list.sort(null);
//        List<String> list2 = new ArrayList<>();
//        list2.add("banana");
//        list2.add("apple");
//        list2.add("orange");
//        list2.add("pear");
//        list2.sort((o1, o2)   );
//        list2.sort((a,b) -> b.length() - a.length());
//        for(int x: list) {
//            System.out.println(x);
//        }
//        for(String y: list2) {
//            System.out.println(y);
//        }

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
