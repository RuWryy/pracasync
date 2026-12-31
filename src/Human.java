public class Human {
    private final Heart heart;
    private Phone phone;
    private int age;
    private String name;
    public Human(){
        this.age = -1;
        this.name = "unknown";
        this.heart = new Heart();
    }
    public Human(int age,String name){
        this.age = age;
        this.name = name;
        this.heart = new Heart();
    }

    public Phone getPhone() {
        return phone;
    }
    public Heart getHeart() {
        return heart;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAge(int age) {
        this.age = age;
    }


}
