class Solution {
    public int[] getConcatenation(int[] nums) {

     if (nums.length == 0){
        return new int[0];
     }

     int [] array = new int [nums.length * 2];

     for (int i= 0 ; i < nums.length;i++ ){
          array[i]  = nums[i];
          array[i+nums.length] = nums[i];

     }
        return array;
    }
}