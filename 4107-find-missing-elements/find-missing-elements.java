class Solution {
    public List<Integer> findMissingElements(int[] nums) {
        List<Integer>output = new ArrayList<>();
        int n = nums.length;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        
        Set<Integer>set = new HashSet<>();
        for(int num : nums){
            set.add(num);
            min = Math.min(min,num);
            max = Math.max(max,num);
    }
    List<Integer>list = new ArrayList<>();
     for(int i=min ; i<=max ; i++){
        if(!set.contains(i)){
            list.add(i);
        }
     }
     return list;
    }
}