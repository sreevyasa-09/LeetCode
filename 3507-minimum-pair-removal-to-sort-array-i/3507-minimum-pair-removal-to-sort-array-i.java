class Solution {
    public int minimumPairRemoval(int[] nums) {

        ArrayList<Integer> list = new ArrayList<>();
        for(int x: nums){
            list.add(x);
        }

        int count = 0;

        while(true){
        boolean sorted = true;
        for(int i = 0; i < list.size() - 1; i++){
            if(list.get(i) > list.get(i+1)){
                sorted = false;
                break;
            }
        }
        if(sorted) break;

        int min = Integer.MAX_VALUE;
        int index = 0;
        for(int i = 0; i < list.size()-1; i++){
            int sum = list.get(i) + list.get(i + 1);

            if(sum < min){
                min = sum;
                index = i;
            }
        }

        list.set(index, min);
        list.remove(index+1);

        count++;
    }
    return count;
    }
}