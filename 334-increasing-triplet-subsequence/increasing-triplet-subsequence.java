class Solution {
    static boolean anss = false;
    public static void subsequence(int idx, int arr[], ArrayList<Integer> current
        ,ArrayList<ArrayList<Integer>> ans
    ){

        //Base Case
        if(idx == arr.length){
            if(current.size() == 3){
                if((current.get(0) < current.get(1)) &&
                   (current.get(1) < current.get(2))  
                ){
                  ans.add(new ArrayList<>(current));
                }
            }
            return;
        }

        //Add value in the current
        current.add(arr[idx]);

        subsequence(idx+1, arr, current,ans);

        //Backtracking
        current.remove(current.size()-1);

        subsequence(idx+1, arr, current,ans);
    }

    public boolean increasingTriplet(int[] nums) {
        
        // ArrayList<Integer> list = new ArrayList<>();
        // ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        // subsequence(0,nums, list, ans);

        // return ans.size()>0 ? true : false;

        //Method 2:
        int first = Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;

        for(int num : nums){
            if(num <= first){
                first = num;
            }else if(num <= second){
                second = num;
            }else{
                return true;
            }
        }

        return false;
    
    }
}