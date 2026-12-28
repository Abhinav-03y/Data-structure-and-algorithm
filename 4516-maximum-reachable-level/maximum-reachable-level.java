class Solution {
    int fun (int x ,int fastrate,int slowrate ,int t){
       if(x == 100 ){
       return x;
    }
    int time;
    if(x < 70){
     time = fastrate;
    }else{
    time =slowrate;
    }
if ( t<time){
    return x;
}
        
        return  fun(x+1 , fastrate  ,slowrate , t -time);
    }
    public int maxLevel(int x, int fastrate, int slowrate, int t) {
        return fun( x,fastrate ,slowrate , t);
    }
}