class Solution {
    public int[] decimalRepresentation(int n) {
        int cnt = 0;
        int t = n;
        while(t!=0)
        {
            if(t%10==0)
            {
                t/=10;
                continue;
            }
            t/=10;
            cnt++;
        }
        int [] ans = new int[cnt];
        int val = 1;
        int i = cnt-1;
        while(n>0)
        {
            if(n%10!=0)
            {
                ans[i] = val*(n%10);
                i--;
            }
            n/=10;
            val*=10;
        }
        return ans;
    }
}