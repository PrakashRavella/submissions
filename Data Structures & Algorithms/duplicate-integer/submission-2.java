class Solution {
    public boolean hasDuplicate(int[] nums) {

      if(nums.length == 0){
        return false;
      }

      HashSet<Integer> hashset = new HashSet<>();

     for (int i=0; i < nums.length; i++) {
        if (hashset.contains(nums[i])){
          return true;
        }
        hashset.add(nums[i]);

     }
        return false;
    }
}