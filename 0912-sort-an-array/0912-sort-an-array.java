
class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length-1);
        return nums;
    }

    public void mergeSort(int[] nums, int l, int h) {
        if(l>=h) {
            return;
        }

        int mid=l+(h-l)/2;

        mergeSort(nums, l, mid);
        mergeSort(nums, mid+1, h);

        merge(nums, l, mid, h);
    }

    public void merge(int[] nums, int l, int mid, int h) {
        int[] temp=new int[h-l+1];

        int i=l;
        int j=mid+1;
        int k=0;

        while(i<=mid && j<=h) {
            if(nums[i]<=nums[j]) {
                temp[k]=nums[i];
                i++;
            }
            else {
                temp[k]=nums[j];
                j++;
            }
            k++;
        }

        while(i<=mid) {
            temp[k]=nums[i];
            i++;
            k++;
        }

        while(j<=h) {
            temp[k]=nums[j];
            j++;
            k++;
        }

        for(int p=0; p<temp.length; p++) {
            nums[l+p]=temp[p];
        }
    }
}
