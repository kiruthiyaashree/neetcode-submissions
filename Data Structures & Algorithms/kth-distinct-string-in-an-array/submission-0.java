
class Solution {
    public String kthDistinct(String[] arr, int k) {
        int[] count_Arr = new int[arr.length];
        String dis ="";

        for(int i=0;i<arr.length;i++)
        {
            int count=0;

            for(int j=i+1;j<arr.length;j++)
            {
                if(arr[i].equals(arr[j]))
                {
                    count_Arr[i]=1;
                    count_Arr[j]=1;
                    count++;
                    break;
                }
            }

            if(count==0 && count_Arr[i]==0 && k!=0)
            {
                dis = arr[i];
                k--;
            }
        }

        return k==0 ? dis : "";
    }
}


