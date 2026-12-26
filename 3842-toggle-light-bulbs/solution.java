// 8 ms | 46.3 MB
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> on = new HashSet<>();

        for (int bulb : bulbs) {
            if (!on.add(bulb)) {
                on.remove(bulb);
            }
        }

        List<Integer> result = new ArrayList<>(on);
        Collections.sort(result);
        return result;
    }
}