public class reindeer extends WorkshopMember{
public int speed;
public String nosecolour;


    reindeer(String name, String nickname, int age,String nosecolour,int speed) {
        super(name, nickname, age);
        this.nosecolour=nosecolour;
        this.speed=speed;
    }
public void fly(){
        System.out.println(name+" gafrenistvis mzad aris");
}
public void trainForChristmas(){
        System.out.println(name+" axaliwlistvis varjishobs da emzadeba");
    }
    public void rankig(){
       if(speed<50){
           System.out.println("F");
       }
     else if(speed<100&speed>50){
            System.out.println("D");
        }
       else if(speed<150&speed>100){
            System.out.println("C");
        }
       else if(speed<200&speed>150){
            System.out.println("B");
        }
       else if(speed<300&speed>200){
           System.out.println("A");
       }
    }

}

