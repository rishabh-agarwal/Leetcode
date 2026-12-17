package CompanySpecific.CapitalOne.q1;


import java.util.HashMap;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++){
            int diff = target - nums[i];
            if(map.containsKey(nums[i])){
                return new int[]{map.get(nums[i]), i};
            }
            map.put(diff, i);
        }

        return new int[]{};

    }

    public static void main(String[] args) {
        TwoSum twoSum =  new TwoSum();
        twoSum.twoSum(new int[]{2,7,11,15}, 9);
    }
}
