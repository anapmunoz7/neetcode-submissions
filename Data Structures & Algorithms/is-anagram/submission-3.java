class Solution {
    public boolean isAnagram(String s, String t) {

        if(s.length() != t.length()) {
            return false;
        }
        
        //creation of two hashmaps
        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        //indices to iterate through both Strings
        int i = 0;
        int j = 0;

        while(i < s.length()) {
            
            //SMap
            //if char isnt in map1
            if(!map1.containsKey(s.charAt(i))) {
                map1.put(s.charAt(i), 1);
            } else {
                //if char has already shown up in map 1
                map1.put(s.charAt(i), map1.get(s.charAt(i)) + 1);
            }

            //TMap
            //if char isnt in map2
            if(!map2.containsKey(t.charAt(j))) {
                map2.put(t.charAt(j), 1);
            } else {
                map2.put(t.charAt(j), map2.get(t.charAt(j)) + 1);
            }
            i++;
            j++;
        }

        if (map1.equals(map2)) {
            return true;
        } 
        return false;
    }
}
