public class Patterns{
    public static void main(String args[]){

        //right angled triangle
        for(int i = 1 ; i <= 5 ; i++){
            for(int j = 1 ; j <=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //inverted Rightangled triangle
        for(int i = 5 ; i >= 1 ; i--){
            for(int j = 1 ; j <=i ; j++){
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println();
        //centered Pyramid
         for(int i=1; i<=5; i++) {
            for(int j=1; j<=5-i; j++) {
                System.out.print(" ");
            }
            for(int j=1; j<=2*i-1; j++) {
            System.out.print("*");
            }
            System.out.println();
        }

        //inverted pyramid
        for(int i = 5 ; i >= 1 ; i-- ){
            for(int j = 1 ; j <= 5-i; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= 2*i -1 ; j++){
                System.out.print("*");
            }
        System.out.println();

        }
        System.out.println();


        //diamond
        for(int i = 1 ; i <=3 ; i++){
            for(int j = 1; j <= 3-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= 2*i -1 ; j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        for(int i = 2 ; i >=1 ; i--){
            for(int j = 1; j <= 3-i ; j++){
                System.out.print(" ");
            }
            for(int j = 1 ; j <= 2*i -1 ; j++){
                System.out.print("*");
            }
            System.out.println("");
        }

        //flyods triangle
        int num = 1;
        for(int i = 1 ; i <=4 ; i++){
            for(int j = 1 ; j<=i ;j++){
                System.out.print(num++);
            }
            System.out.println();
        }

        //number triangle
        for(int i=1; i<=4; i++) {
            for(int j=1; j<=i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        //hollow square
        for(int i=1; i<=5; i++) {
            for(int j=1; j<=5; j++) {
                if(i==1 || i==5 || j==1 || j==5)
                    System.out.print("*");
                 else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }
}