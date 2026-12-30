class Solution {
    public String kthDistinct(String[] arr, int k) {
        List<String> list = new ArrayList<>();
        int n = arr.length;

        for(int i = 0; i < n; i++){
            boolean flag = true;

            for(int j = 0; j < n; j++){
                if(i != j && arr[i].equals(arr[j])){
                    flag = false;
                    break;
                }
            }

            if(flag){
                list.add(arr[i]);
            }
        }

        return list.size() >= k ? list.get(k - 1) : "";
    }
}