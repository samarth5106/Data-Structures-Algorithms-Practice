class Solution {
    public int minDeletion(String s, int k) {
        // Set<Character> set=new HashSet<>();
        // for(int i=0;i<s.length();i++){
        //     set.add(s.charAt(i));
        //     if(set.size()>k){
        //         return s.length()-i;
        //     }
        // }
        // return 0;
   
// keep elements wth high freq, sort based on freq decr
// count distincts
//then km freq valo  ko delete kr denge
//yzzzzzz

HashMap<Character, Integer> mp=new HashMap<>();
for(int i=0;i<s.length();i++){
    mp.put(s.charAt(i),mp.getOrDefault(s.charAt(i),0)+1);

}
ArrayList<Map.Entry<Character, Integer>> list=new ArrayList<>(mp.entrySet());
list.sort((a,b)-> b.getValue().compareTo(a.getValue()));
Map<Character, Integer> sortedmp=new LinkedHashMap<>();
for(Map.Entry<Character, Integer> entry: list){
    sortedmp.put(entry.getKey(),entry.getValue());
}
//traverse in this sortedmp and also count the characters syarting k characters chorr ke baki sb ki freq ko add and return
int count=0,del=0;
for(Map.Entry<Character,Integer> entry:sortedmp.entrySet()){
    if(count<k){
        count++;
        continue;
    }
    del+=entry.getValue();
}
return del;

 }
}

