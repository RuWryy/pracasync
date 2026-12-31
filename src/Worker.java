public class Worker extends Human{
    private String profession;
    private static int id = 0;

    public static int getId() {
        return id;
    }
    public String getProfession() {
        return profession;
    }
    public void setProfession(String profession) {
        this.profession = profession;
    }

    public Worker(int age,String name, String profession){
        super(age,name);
        this.profession = profession;
        id++;
    }
    public Worker(int age,String name){
        super(age,name);
        this.profession = "unknown";
        id++;
    }
}
