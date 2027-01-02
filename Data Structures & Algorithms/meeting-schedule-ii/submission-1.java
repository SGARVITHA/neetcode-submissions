/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    public int minMeetingRooms(List<Interval> intervals) {
        if (intervals == null || intervals.isEmpty()) {
            return 0;
        }
        int[] start = new int[intervals.size()];
        int[] end = new int[intervals.size()];
        for(int i=0;i<intervals.size();i++){
            Interval cur = intervals.get(i);
            start[i] = cur.start;
            end[i] = cur.end;
        }
        Arrays.sort(start);
        Arrays.sort(end);
        int s = 0;
        int e = 0;
        int count = 0;
        int maxroom = 0;
        while(s < intervals.size() && e < intervals.size()){
            if(start[s] < end[e]){
                s++;
                count++;
            }
            else{
            e++;
            count--;
            }
            maxroom = Math.max(count,maxroom);
        }
        return maxroom;
    }
}
