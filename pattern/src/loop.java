public class loop{
    public void right(){
        System.out.println("Right angle triangle:");
        for (int i=0;i<=4;i++){
            for (int j=0;j<=i;j++){
                System.out.print(" * ");
            }
            System.out.println();
        }
    }
    public void invert_angle(){
        System.out.println("Left angle triangle:");
        for (int i = 0; i <= 4; i++) {
            for (int j = i; j <= 4; j++) {
                System.out.print("*  ");
            }
            System.out.println();
        }
    }
    public static void main (String sr[]){
        loop display=new loop();
        display.right();
        display.invert_angle();
    }
}