package CompanySpecific.CapitalOne;

public class RemoveDuplicateFromSortedArray {

    public int removeDuplicates(int[] nums) {
        int left = 0;

        for (int right = 1; right < nums.length; right++) {
            if (nums[right] != nums[left]) {
                left++;
                nums[left] = nums[right];
            }
        }
        return left + 1;
    }

}
