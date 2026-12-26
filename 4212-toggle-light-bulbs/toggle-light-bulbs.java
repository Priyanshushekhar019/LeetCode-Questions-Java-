class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int a:bulbs){
            mp.put(a,mp.getOrDefault(a,0)+1);
        }
        for(Map.Entry<Integer,Integer>entry:mp.entrySet()){
            if(entry.getValue()%2==1){
                ans.add(entry.getKey());
            }
        }
        Collections.sort(ans);
        return ans;
    }
}