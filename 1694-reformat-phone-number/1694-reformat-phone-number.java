class Solution {
    public String reformatNumber(String number) {
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<number.length();i++){
            if(number.charAt(i)>='0' && number.charAt(i)<='9'){
                sb.append(number.charAt(i));
            }
        }
        if(sb.length()<=3){return sb.toString();}
        String str="";
        int i=0;
        while(sb.length()-i>4 && i<sb.length()){
            String s=sb.substring(i,i+3);
            if(str.length()==0){str+=s;}
            else{
                str+="-"+s;
            }
            i=i+3;
        }
        String st=sb.substring(i);
        if(st.length()==1){
            str+=st;
        }
        if(st.length()==2){
            str+="-"+st;
        }
        if(st.length()==3){
            str+="-"+st;
        }
        if(st.length()==4){
            if(str.length()==0){
                str+=st.substring(0,2);
                str+="-"+st.substring(2);
                }
            else{
                str+="-"+st.substring(0,2);
                str+="-"+st.substring(2);
            }
        }
        return str;
    }
}