// leetcode 187 Reapeated dna sequence 
class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashSet<String> set= new HashSet<>();
        HashMap<String,Integer> map = new HashMap<>();
        StringBuilder sb = new StringBuilder();
        if(s.length()<10) return new ArrayList<>();
        for(int i=0;i<10;i++){
            sb.append(s.charAt(i));
            
        }
        map.put(sb.toString(),0);
        //int j=0;
        for(int i=10;i<s.length();i++){
            sb.deleteCharAt(0);
            sb.append(s.charAt(i));
            
            if(map.containsKey(sb.toString())){
              set.add(sb.toString());
            }
            else map.put(sb.toString(),i);
           
        }
        return  new ArrayList<>(set);
    }
}