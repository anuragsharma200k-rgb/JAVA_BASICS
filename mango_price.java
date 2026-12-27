public class mango_price {
    public static void main(String[] args){
        int[] a ={10,20,15,30,25};
        int max = a[0];
        int min =a[0];
        for(int i=0;i<a.length;i++){
            if(a[i]>max){
                max=a[i];
            }
            if(min>a[i]){
                min=a[i];
            }

        }
        System.out.println("the maximum amunt of mango is : "+max);
        System.out.println("The minimum amount of mango is : "+min);

    }
    
}
