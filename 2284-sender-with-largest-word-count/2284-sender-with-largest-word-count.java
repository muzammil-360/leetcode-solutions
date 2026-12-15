class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<senders.length;i++){
            map.put(senders[i],map.getOrDefault(senders[i],0)+length(messages[i]));
        }
        int val=0;
        for(String str:map.keySet()){
            val=Math.max(val,map.get(str));
        }
        StringBuilder sb=new StringBuilder();
        for(String str:map.keySet()){
            if(map.get(str)==val){
                if(sb.length()==0 || str.compareTo(sb.toString())>0){
                sb=new StringBuilder(str);
            }
            }
        }
        return sb.toString();
    }
    public int length(String s){
        int cnt=0;
        for(char ch:s.toCharArray()){
            if(ch==' '){cnt++;}
        }
        return cnt+1;
    }
}