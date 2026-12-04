class Solution {
    public int[] maximumBeauty(int[][] items, int[] queries) {
        Arrays.sort(items,(a,b)->a[0]-b[0]);
        int[]ans=new int [queries.length];
         for (int i = 1; i < items.length; i++) {
            items[i][1] = Math.max(items[i][1], items[i-1][1]);
        }
        for(int i=0;i<queries.length;i++){
            ans[i]=bSearch(items,queries[i]);
        }
        return ans;
    }
    public int bSearch(int[][]items,int key){
        int i=0;
        int j=items.length-1;
        int val=0;
        while(i<=j){
            int mid=i+(j-i)/2;
            if(items[mid][0]<=key){
                val=items[mid][1];
                i=mid+1;
            }
            else{
                j=mid-1;
            }
        }
        return val;
    }
}