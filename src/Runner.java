public class Runner {
    public static void main(String[] args) {
Petya petya = new Petya();
petya.kovyrat();

        for (int i = 0; i < 10; i++) {
            Object randomObject = toSee();
            if (randomObject.getClass().equals(Mama.class)){
                Mama mama = (Mama) randomObject;
            System.out.println(mama.khlopat());}
            if (randomObject.getClass().equals(Papa.class)){
                Papa papa = (Papa) randomObject;
                System.out.println(papa.chesat(););
            }
        }
    }
    public static Object toSee(){
int a=1+ (int) (Math.random()*2);
if(a==1){
    return new Mama();
}
if(a==2){
    return new Papa();
} return null;
    }
}
