// 7 ms | 46.3 MB
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        for(int i =0;i<bulbs.size();i++){
            if(!result.contains(bulbs.get(i))){
                result.add(bulbs.get(i));
            }else{
                result.remove(bulbs.get(i));
            }
        }
        Collections.sort(result);
        return result;
    }
}