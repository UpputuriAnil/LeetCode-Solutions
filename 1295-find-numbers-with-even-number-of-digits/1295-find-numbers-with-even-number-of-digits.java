class Solution {
    public int findNumbers(int[] nums) {
//         int count = 0;
//         for(int num : nums){
//              if(iseven(num)){
//                 count++;
//                  }
//             }
//             return count;
//  }
//  static boolean iseven(int num){
//     int noOfDigits = digits(num);
//     if(noOfDigits % 2 == 0){
//         return true;
//     }
//     return false;
//  }
  
//  static int digits(int num){
//     int count = 0;
//     while(num > 0){
//         count++;
//         num /= 10;
//     }
//     return count;

int count = 0;
for (int n :nums){
    if(String.valueOf(n).length() % 2 == 0){
        count++;
    }
}
return count;
 }
}