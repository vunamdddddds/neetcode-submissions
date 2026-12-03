public class Solution {

    public String encode(List<String> strs) {
        StringBuilder res =new StringBuilder();
        for(String str : strs){
        res.append(str.length()).append('#').append(str);
        }
        return res.toString();
    }
//3#abc
    public List<String> decode(String str) {
List<String> res= new ArrayList<>();
int i=0;
while(i<str.length()){
    StringBuilder cur = new StringBuilder();
while(str.charAt(i)!='#'){
cur.append(str.charAt(i));
    i++;
}
i++;
int number = Integer.parseInt(cur.toString());
res.add(str.substring(i,i+number));
i+=number;
}

return res;

    }
}