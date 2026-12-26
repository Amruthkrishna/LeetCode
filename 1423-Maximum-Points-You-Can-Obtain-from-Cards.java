class Solution {
    public int maxScore(int[] cardPoints, int k) {

        int leftSum = 0,rightSum = 0,rightIdx = cardPoints.length-1;
        int maxSum = 0;


        for(int i=0;i<k;i++){
            leftSum+=cardPoints[i];
            maxSum = Math.max(maxSum,leftSum);
        }

        if(k==cardPoints.length){
            return maxSum;
        }
        
        for(int i = k-1;i>=0;i--){
            leftSum-=cardPoints[i];
            rightSum+=cardPoints[rightIdx--];

            maxSum = Math.max(maxSum,leftSum+rightSum);
        }
        return maxSum;
    }
}