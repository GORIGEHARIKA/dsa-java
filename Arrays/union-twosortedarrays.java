//porblem:union of two sorted arrays

//approach:
//traverse both arrays
//compare elements in two arrays
//place them in incresing order in new array
//if elements are equal store only onces
//avoid duplicates while inserting

//TC:O(n1+n2)
//sc:O(n1+n2)

class Solution {
    public int[] unionArray(int[] nums1, int[] nums2) {
        int n1=nums1.length;
        int n2=nums2.length;
      int k=0;
      int i=0;
      int j=0;
      int[] arr=new int[n1+n2];
      while(i<n1 && j<n2)
      {int val;
        if(nums1[i]<nums2[j])
        {
          val=nums1[i];
          i++;
        }
        else if(nums1[i]>nums2[j])
        {
            val=nums2[j];
            j++;

        }
        else{
            val=nums1[i];
            i++;
            j++;
        }
        if(k==0 || arr[k-1]!=val)
        {
            arr[k++]=val;
        }
      }
      while(i<n1)
      {
        if(k==0 || arr[k-1]!=nums1[i])
        arr[k++]=nums1[i];
        i++;
      }
      while(j<n2)
      {
        if(k==0 || arr[k-1]!=nums2[j])
        arr[k++]=nums2[j];
        j++;
      }
      int[] result = new int[k];
        for(int x = 0; x < k; x++) {
            result[x] = arr[x];
        }
       
        return result;
    }
      }
