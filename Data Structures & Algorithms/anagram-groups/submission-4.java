class Solution {
   public List<List<String>> groupAnagrams(String[] strs) {
      Map <String, List<String>> res= new HashMap<>();
      for(String s : strs){
int[] count=new int[26];
char[]chartoArray=s.toCharArray();
for(char s1:chartoArray)
{
count[s1-'a']++;
}
String countkey=Arrays.toString(count);
if(!res.containsKey(countkey)){
    res.put(countkey,new ArrayList<>());
}
res.get(countkey).add(s);

      }

    return new ArrayList<>(res.values());

        
    }

}
