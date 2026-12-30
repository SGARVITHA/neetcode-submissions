class Solution {
    public boolean isSubsequence(String s, String t) {
    ArrayList<Character> b = new ArrayList<>(s.length());
    for (char c : s.toCharArray()) {
        b.add(c);
    }
        return checksub(0,0,b,t);
    }
    public boolean checksub(int n,int m,ArrayList<Character> b,String t){
    if(b.isEmpty()){
        return true;
    }
   for(int i=0;i<b.size();i++){
    int rin=t.indexOf(b.get(i),n);
    if(rin!=-1){
        n=rin+1;
        m++;
    }
    if(m==b.size()){
        return true;
    }

   }
   return false;
    }
}