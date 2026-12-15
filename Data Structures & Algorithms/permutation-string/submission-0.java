class Solution {
    public boolean checkInclusion(String s1, String s2) {
        Map<Character,Integer> count1 = new HashMap<>();
        for(int i=0; i<s1.length(); i++){
            count1.put(s1.charAt(i),count1.getOrDefault(s1.charAt(i),0)+1);
        }
        int size = count1.size();

        for(int i=0; i<s2.length(); i++){
            Map<Character, Integer> map = new HashMap<>();
            int curr = 0;
            for(int j=i; j<s2.length(); j++){
                map.put(s2.charAt(j),map.getOrDefault(s2.charAt(j),0)+1);
                if(count1.getOrDefault(s2.charAt(j),0)<map.get(s2.charAt(j))){
                    break;
                }
                if(map.get(s2.charAt(j))==count1.getOrDefault(s2.charAt(j),0)){
                    curr++;
                }
                if(curr == size){
                    return true;
                }
            }
        }
        return false;
    }
}
