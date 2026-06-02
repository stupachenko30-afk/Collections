import java.util.Comparator;

public class HomeWorkDouble implements Comparator <Double>{


    @Override
    public int compare(Double d1, Double d2) {
        //return d1.compareTo(d2);
        return Double.compare(d2,d1);
    }

    public static void main(String[] args) {
        HomeWorkDouble Comparator = new HomeWorkDouble();
        int res = Comparator.compare(5.5, 6.3);
        System.out.println(res);
    }

}
