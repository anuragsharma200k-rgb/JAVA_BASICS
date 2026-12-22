public class temp_magic {
    public static void main(String[]args){
        String name = "bluen colour";
        String name2= "red coulour";
        //HERE  WE TAKE TWO DIFFERENT VARIABLE WITH DIFFRENT VALUE ;
        //NOW I WANT TO SWAP IT TOGETHER;
        //HERE WE WILL TAKE TEMP VARIABLE ;
        String temp;
        temp=name;
        name =name2;
        name2=temp;
        // HERE WE USE TEMP VARIALE FOR JUST HOLDING VALUE OF NAME AND THEN WE ASSIGN VALUE OF NAME2 TO NAME AND THEN WE ASSIGN VALUE OF TEMP TO NAME2;+
        
        System.out.println("the value of name is :"+name);
        System.out.println("the value of name2 is :"+name2);
    }
    
}
