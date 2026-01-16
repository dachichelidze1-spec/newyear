import java.util.ArrayList;
import java.util.List;

public class childe {


    private String name;
    private int behaviorScore;


    private List<String> wishList;


    public childe(String name, int behaviorScore,List<String> wishList) {
        this.name = name;
        this.behaviorScore = behaviorScore;
        this.wishList = wishList;
    }


    public void addWish(String wish) {
        wishList.add(wish);
    }


    public List<String> getWishList() {
        return wishList;
    }
}
