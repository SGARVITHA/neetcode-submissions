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
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals,(a,b)->Integer.compare(a.start,b.start));
        int i=0;
        while(i < intervals.size()-1){
            int end1 = intervals.get(i).end;
            int start2 = intervals.get(i+1).start;
            if(end1 > start2){
                return false;
            }
            i++;
        }
        return true;
    }
}
