class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        List<Integer> list = new ArrayList<>();
        for(int num: nums1){
            list.add(num);
        }
        List<Integer> res = new ArrayList<>();
        for(int num: nums2){
            if(list.contains(num)){
                res.add(num);
                list.remove(Integer.valueOf(num));
            }
        }
        int i = 0;
        int[] result = new int[res.size()];
        for(int num: res){
            result[i++] = num;
        }
        return result;
    }
}