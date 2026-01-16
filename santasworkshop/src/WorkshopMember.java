abstract class WorkshopMember {
public String name;
public String nickname;
public int age;
WorkshopMember(String name,String nickname,int age){
    this.age=age;
    this.name=name;
    this.nickname=nickname;
}

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNickname() {
        return nickname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }
}
