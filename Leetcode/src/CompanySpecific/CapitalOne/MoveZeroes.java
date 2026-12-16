package CompanySpecific.CapitalOne;

import java.util.ArrayList;
import java.util.List;

public class MoveZeroes {
    public void moveZeroes(int[] nums) {
        List<Integer> list = new ArrayList<>();
        for (int num : nums) {
            if (num != 0) list.add(num);
        }

        for (int i = 0; i < nums.length; i++) {
            nums[i] = i < list.size() ? list.get(i) : 0;
        }
    }

    public static void main(String[] args) {
        MoveZeroes moveZeroes = new MoveZeroes();
        moveZeroes.moveZeroes(new int[]{0,1,0,3,12});
    }
}


//0,1,0,3,12