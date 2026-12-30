class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        int right = max(piles);
        int possibleans = -1;
        while(left <= right){
            int mid = left +(right - left) / 2;
            if(caneatbanana(mid ,piles, h)){
                right = mid - 1;
                possibleans = mid;
            }
            else{
                left = mid + 1;
            }
        }
        return possibleans;
    }
    public int max(int[] piles){
        int max = piles[0];
        for(int i=0; i<piles.length; i++){
            max = Math.max(max, piles[i]);
        }
        return max;
    }
    public boolean caneatbanana(int bps, int[] piles, int maxhours){
        long hourstaken = 0;
        for(int pile: piles){
            // long hours =(long)pile / bps;
            // hourstaken+= hours ;
            // if(pile % bps !=0) hourstaken += 1L;
            hourstaken += Math.ceil((double)pile /bps);
        }
        if(hourstaken <= maxhours){
            return true;
        }
        return false;
    }
}