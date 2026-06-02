import java.util.ArrayList;

public class HomeWorkMain {
    public static void main(String[] args) {
        ArrayList<Double> list = new ArrayList<>();

        list.add(5.5);
        list.add(0.5);
        list.add(10.5);
        list.add(6.3);
        list.add(8.2);
        list.add(0.0);
        list.add(-0.0);

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(7);
        list1.add(10);
        list1.add(1150);
        list1.add(-8);
        System.out.println(list);
        System.out.println(list1);

        list.add(1, 67.5); //вставляет значение в первый индекс
        System.out.println(list);

        list.sort(null);//сортирует от меньшего к большему
        System.out.println(list);

        HomeWorkDouble comp1 = new HomeWorkDouble();
        list.sort(comp1);
        System.out.println(list);

        HomeWorkInteger comp2 = new HomeWorkInteger();
        list1.sort(comp2);
        System.out.println(list1);
    }
}
