class Solution {
    boolean[] sieve (int n)
    {
        boolean []check=new boolean [n+1];
        Arrays.fill(check,true);
        check[0]=false;
        check[1]=false;
        for(int i=2;i<=n;i++)
        {
            if(check[i]==true)
            {
                for(int j=i*i;j<=n;j=j+i)
                {
                    check[j]=false;
                }
            }
        }
        return check;
    }
    public int longestGoodSubsequence(int[] nums) {
        int n=nums.length;
        boolean []check=sieve(n);
        int []len=new int[n];
        int ans=1;
        for(int i=0;i<n;i++)
        {
            len[i]=1;
            for(int j=0;j<i;j++)
            {
                if(check[i-j]==true)
                {
                    len[i]=Math.max(len[i],len[j]+1);
                }
            }
            ans=Math.max(ans,len[i]);
        }
        return ans;
    }
}