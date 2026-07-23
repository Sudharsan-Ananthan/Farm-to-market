import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

class Main{
    public static void main(String args[]){
        List<Integer> num = Arrays.asList(1,35,6,78,4);

        Consumer<Integer> con = new Consumer<Integer>() {
            @Override
            public void accept(Integer integer) {
                System.out.println(integer);
            }
        };

        num.forEach(con);
    }
}