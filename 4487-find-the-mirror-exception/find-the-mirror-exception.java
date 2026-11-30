class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set=new HashSet<>();
        for(int num: nums)set.add(num);

        for(int num : nums){
            int original=num;
            int reverseD=0;
            while(num>0){
                int rem=num%10;
                reverseD=reverseD*10+rem;
                num=num/10;
            }
            if(!set.contains(reverseD))return original;
        }
        return -1;
    }
}