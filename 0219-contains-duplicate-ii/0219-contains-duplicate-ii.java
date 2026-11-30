class Solution {
    public boolean containsNearbyDuplicate(int[] nums, int k) {

        HashSet<Integer>set=new HashSet<>();
        int i=0;
        int j=Math.min(k+1,nums.length);
        for(int z=i;z<j;z++){
            if(set.contains(nums[z]))return true;
            set.add(nums[z]);
        }
        while(j<nums.length){
            set.remove(nums[i]);
            if(set.contains(nums[j]))return true;
             set.add(nums[j]);
            i++;
            j++;
        }
        return false;
    }
}