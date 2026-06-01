import java.util.*;

public class MainJavaCollections {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();
        list.add(5);
        list.add(34.23);
        list.add("hello");
        list.add(true);
        System.out.println(list);

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("money");
        list1.add("happy");
        list1.add("Hi");
        list1.add("bye");
        System.out.println(list1);



    }
}
/*
       JCF - Java Collections Framework


       1.List
       ArrayList   80% использования
     0  1  2   3   4
ar->[9][5][-1][66][4]

        LinkedList   используют когда не ясно сколько элементов в массиве(динамический)
         0     1      2      3     4   условная нумерация
        [9]-->[5]-->[-1]-->[66]-->[4]
       head                       tale

      2.Sets
         HashSet                 LinkedHashSet                            TreeSet
 как он хочет              как мыхотим расставить элементы                 сортирует

       3. Map     коллекция пар ключ/значение
          HashMap                      LinkedHashMap                          TreeMap





 */