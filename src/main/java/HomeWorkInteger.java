
    import java.util.Comparator;

    public class HomeWorkInteger implements Comparator<Integer> {


        @Override
        public int compare(Integer i1, Integer i2) {

            return i1.compareTo(i2);
        }

        public static void main(String[] args) {
            HomeWorkInteger Comparator = new HomeWorkInteger();
            int res = Comparator.compare(7, 10);
            System.out.println(res);
        }

    }


