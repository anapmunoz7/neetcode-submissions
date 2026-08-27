class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> sortedKeyDict = new HashMap<>();
        for(String word : strs){
            char[] w = word.toCharArray();
            Arrays.sort(w);
            String sorted_word = new String(w);
            List<String> temp = new ArrayList<String>();
            if(sortedKeyDict.containsKey(sorted_word)){
                temp = sortedKeyDict.get(sorted_word);
            }
            temp.add(word);
            sortedKeyDict.put(sorted_word,temp);
        }
        List<List<String>> solution = new ArrayList<>();
        for(String key: sortedKeyDict.keySet()){
            solution.add(sortedKeyDict.get(key));
        }
        return solution;
    }
}
