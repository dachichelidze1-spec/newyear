public class Elf extends WorkshopMember implements christmascelebrator,christmasspirit{
    public String gender;
    public int skilllevel;

    private int skillevel;
    Elf(String name,String nickname,int age,int skilllevel,String gender){
        super(name,nickname,age);
        this.gender=gender;
        this.skillevel=skilllevel;
    }
public void makegifts(){System.out.println("elf named "+name+"is taking care of gifts");}
public void  makeToy(){System.out.println("elf named "+name+"is making gifts");}

    @Override
    public void celebrateChristmas() {
        System.out.println("axali wlis gadaxda");
    }

    @Override
    public void hostChristmasParty() {
        System.out.println("axali wlistvis gartoba");
    }

    @Override
    public void spreadJoy() {
        System.out.println("spreading holy spirit");
    }

    @Override
    public void singCarols() {
        System.out.println("singing");
    }

    @Override
    public void decorateTree() {
        System.out.println("decorating the tree");
    }
}
