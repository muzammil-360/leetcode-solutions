class Solution {
    public int minMovesToCaptureTheQueen(int a, int b, int c, int d, int e, int f) {
        if( (a==e && !(a==c && (d-b)*(d-f)<0) || (b==f && !(b==d && (c-a)*(c-e)<0)) )){return 1;}
        if(Math.abs(c-e)==Math.abs(d-f) && !( Math.abs(a-c)==Math.abs(b-d) && (a-c)*(a-e)<0 && (b-d)*(b-f)<0 )){return 1;}
        return 2;
    }
}