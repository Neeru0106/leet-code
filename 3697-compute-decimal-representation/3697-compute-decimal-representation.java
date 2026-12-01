class Solution {
    public int[] decimalRepresentation(int n) {
        int product=1;
        List<Integer> list=new ArrayList<>();
        while(n!=0){
            int ele=n%10;
            if(ele!=0){
                list.add(product*ele);
            }
            product*=10;
            n/=10;
        }
        Collections.reverse(list);
        return list.stream().mapToInt(Integer::intValue).toArray();
    }
}