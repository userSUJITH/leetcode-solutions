class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] arr = new boolean[101];
        for(int x:bulbs){
            arr[x] = !arr[x];
        }
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<=100;i++){
            if(arr[i] != false){
            list.add(i);
            }
        }
        return list;
    }
}