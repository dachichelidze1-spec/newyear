public class toy extends Elf{
    public int difficultyLevel;
    public String type;

    toy(String name, String nickname, int age, int skilllevel, String gender,int difficultyLevel,String type) {
        super(name, nickname, age, skilllevel, gender);
        this.difficultyLevel=difficultyLevel;
        this.type=type;
    }
public void isChallenging(){
        if(difficultyLevel<=skilllevel){
            System.out.println("sheudzlia am sachuqris gaketeba");
        }
        else{
            System.out.println("ar sheudzlia am sachuqris gaketeba");
        }
}



}
