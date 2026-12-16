package CompanySpecific.CapitalOne;

class MoveZeroes {
    public void moveZeroes(int[] nums) {
        int pos = 0;

        for (int num : nums) {
            if (num != 0) {
                nums[pos++] = num;
            }
        }

        while (pos < nums.length) {
            nums[pos++] = 0;
        }
    }

}