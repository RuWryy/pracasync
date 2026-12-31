public class Phone {
    private String name;
    public Phone(String name){
        this.name = name;
    }
    public Phone(){
        this.name = "Iphone";
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void call(){
        System.out.println("Ring-Ring");
    }
}
