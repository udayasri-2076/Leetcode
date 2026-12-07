class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left=1;
        int right=0;

        for(int i=0;i<piles.length;i++){
            if(piles[i]>right){
                right=piles[i];
            }
        }

        while(left<right){
            int mid=left+(right-left)/2;
            int hrs=0;

            for(int i=0;i<piles.length;i++){
                  hrs+= (piles[i] + mid - 1) / mid;
            }
            if(hrs<=h){
                right=mid;
            }
            else{
                left=mid+1;
            }
        }
        return left;
    }
}