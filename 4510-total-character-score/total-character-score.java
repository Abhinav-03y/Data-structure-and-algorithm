class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        HashMap<Character,Integer>  map=new HashMap<>();
        for(char ch:word.toCharArray()){
            map.merge(ch,1,Integer::sum);
        }
        int ans=0;
        for(int i=0;  i<chars.length();i++){
            char ch=chars.charAt(i);
            if(map.containsKey(ch) ){
                ans+=Math.min(map.get(ch), limits[i]);
            }
        }
        return ans;
    }
}