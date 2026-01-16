public class santa extends WorkshopMember implements christmasspirit{
    private int behavourscore;
    santa(String name, String nickname, int age,int behavourscore) {
        super(name, nickname, age);
        this.behavourscore=behavourscore;
    }

    @Override
    public void spreadJoy() {
        System.out.println("bednierebis gavrceleba");
    }

    @Override
    public void singCarols() {
        System.out.println("simrera");
    }

    @Override
    public void decorateTree() {
        System.out.println("xeebis dekerireba");
    }

    public void delivergifts() {
        System.out.println("xeebtan sachuqrebis dadeba");
    }
    public void checkNaughtyOrNiceList() {
       if (behavourscore<5){
           System.out.println("coal as a gift");
       }
        else {
           System.out.println("good child");
       }


    }



}
