class Solution {
    public int[] getNoZeroIntegers(int n) {
        int a=0;
        int b=0;
        for(int i=1;i<=n;i++){
            a=i;
            b=n-i;
            String str1=String.valueOf(a);
            String str2=String.valueOf(b);
            boolean flag=true;
            int l=0;
            while(l<str1.length()){
                if(str1.charAt(l)=='0'){flag=false;}
                l++;
            }
            int m=0;
            while(m<str2.length()){
                if(str2.charAt(m)=='0'){flag=false;}
                m++;
            }
            if(flag==true){break;}
        }
        return new int[]{a,b};
    }
}