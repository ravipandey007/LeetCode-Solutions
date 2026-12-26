class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // freq of ele:
        HashMap<Integer, Integer> freq = new HashMap<>();
        for(int num : bulbs){
           freq.put(num, freq.getOrDefault(num, 0) + 1); 
        }

        List<Integer> res = new ArrayList<>();
        //
        for(int key : freq.keySet()){
            if(freq.get(key) % 2 != 0){
                res.add(key);
            }
        }
        Collections.sort(res);

        return res;
    }
}