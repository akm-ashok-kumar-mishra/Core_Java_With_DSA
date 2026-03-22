package com.PatternProg;

public class Snake {

    public static void main(String[] args) {

        int n = 4;
        int num = 1;

        for(int i=1;i<=n;i++){

            if(i%2!=0){

                for(int j=1;j<=n;j++)
                    System.out.print(num++ +" ");
            }
            else{

                int temp = num+n-1;

                for(int j=1;j<=n;j++){
                    System.out.print(temp-- +" ");
                }

                num += n;
            }

            System.out.println();
        }
    }
}
