import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Solution solution = new Solution();

        List<Integer> list = new ArrayList<>();
        list.add(-6);
        list.add(2);
        list.add(5);
        list.add(-2);
        list.add(-7);
        list.add(-1);
        list.add(3);

        System.out.println(solution.countPairs(list, -2));
    }
}