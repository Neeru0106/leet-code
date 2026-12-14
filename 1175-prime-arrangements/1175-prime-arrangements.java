class Solution {
    long fact(long n){
        long product=1;
        while(n>0){
            product=(product*n)%1000000007;
            n--;
        }
        return product;
    }
    public long seive(int n){
        boolean[] freq=new boolean[n+1];
        long count=0;
        for(int i=2;i*i<=n;i++){
            if(!freq[i]){
                for(int j=i*i;j<=n;j+=i){
                    freq[j]=true;
                }
            }
        }
        for(int i=2;i<=n;i++){
            if(!freq[i]){
                count++;
            }
        }
        return (count);
    }
    public int numPrimeArrangements(int n) {
        long p=seive(n);
        return (int)(fact(p)*(fact(n-p))%1000000007L);
    }
}