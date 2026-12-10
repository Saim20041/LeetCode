class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int curr = 1;
        int distribution[] = new int[num_people];
        while(candies > 0){
            int index = (curr-1) % num_people;
            if(candies <= curr){
                distribution[index]+=candies;
                break;
            }
            distribution[index]+=curr;
            candies-=curr;
            curr++;

        }
        return distribution;
    }
}