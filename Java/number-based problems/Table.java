import java.util.*;

class Table{
   
    public static void main(String[] args) {
        
        table(1,2);
    }


    static void table(int index,int n){


        if(index>10){
          return ;
        }

        int p = index*n;
        String res = String.format("%d x %d = %d",n,index,p);
        System.out.println(res);

        table(index+1,n);
    }



}