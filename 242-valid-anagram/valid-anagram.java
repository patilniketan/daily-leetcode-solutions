class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length())
            return false;
        HashMap<Character, Integer>h=new HashMap<>();
        for(char c:s.toCharArray()){
            h.put(c, h.getOrDefault(c, 0)+1);
        }
        for(char o:t.toCharArray()){
            if(!h.containsKey(o)){
                return false;
            }
            h.put(o, h.get(o)-1);
            if(h.get(o) == 0)
                h.remove(o);
        }
        return h.isEmpty();
    }
}