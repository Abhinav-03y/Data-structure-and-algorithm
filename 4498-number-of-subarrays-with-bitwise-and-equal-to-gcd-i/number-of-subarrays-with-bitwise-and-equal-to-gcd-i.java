class Solution {
    int gcd(int a, int b){
        if(b ==0 ){
            return a;
        }
        return gcd(b ,a%b);
    }
    public long countSubarrays(int[] nums) {
        Map<Long ,Long>prev = new HashMap<>();
        long ans =0 ; 

        int []r1 =nums;
        for(int num :r1){
           Map<Long,Long>curr = new HashMap<>();

           long key =((long)  num << 32) | num;
            curr.put(key ,1L);

            for(Map.Entry<Long ,Long> entry : prev.entrySet()){
                long oldkey = entry.getKey();
                long count = entry.getValue();

                int and =(int) (oldkey >> 32);
                int g=(int) oldkey;

                int newAnd=and & num;
                int newGcd = gcd(g,num);

                long newkey =((long) newAnd << 32) | newGcd;

                curr.put(newkey, curr.getOrDefault(newkey  ,0L)+count);
            }
            for(Map.Entry<Long,Long>entry : curr.entrySet()){
                long k = entry.getKey();

                int and =(int )(k >> 32);
                int g =(int ) k;

                if(and == g){
                    ans += entry.getValue();
                }
            }
            prev = curr;
        }
        return ans;
    }
}