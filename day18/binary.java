public class binary {
    public static void main(String[] args) {
        int[] a={1,2,3,4,5,6,};
        int k=6;
        int low=0,high=a.length-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(a[mid]==k){
                System.out.println("found" + k);
                return;
            }else if(a[mid]<k){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
    }
}
