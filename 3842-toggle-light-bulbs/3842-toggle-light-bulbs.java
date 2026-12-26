class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>list = new ArrayList<>();
        Map<Integer , Integer>map = new HashMap<>();

        for(Integer i : bulbs){
            map.put(i , map.getOrDefault(i , 0) + 1);
        }

        for(Map.Entry<Integer , Integer>entry  : map.entrySet()){
            if(entry.getValue() %2 == 1){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;

    }
}