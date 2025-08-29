import java.util.HashMap;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public int[] two_sum(int[] nums , int target ){
        HashMap<Integer ,Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++ ){
            int dem = target - nums[i] ;
            if(map.containsKey(dem)){
                return new int []{map.get(dem),i};
            }
            map.put(nums[i],i);
        }
        return new int[]{-1,-1};
    }
    public static void main(String[] args) {
        int[] number = {2,7,11,15};
        int[] number1 = {3,2,4};
        int[] number2 = {3,3};
        Main two_sum = new Main();
        int[] Example1 = two_sum.two_sum(number ,9);
        int[] Example2 = two_sum.two_sum(number1 ,6);
        int[] Example3 = two_sum.two_sum(number2 ,6);
        System.out.println("Example_1: "+Example1[0]+","+Example1[1]);
        System.out.println("Example_2: "+Example2[0]+","+Example2[1]);
        System.out.println("Example_3: "+Example3[0]+","+Example3[1]);

    }
}