public class Main {
    public static void main(String[] args) {
//        Inheritance of Worker class from Human class age and name;
        Worker jake = new Worker(21,"Jake", "CEO");
        System.out.println("Hi i am " + jake.getName() + " " + jake.getAge() + "y.o and im " + jake.getProfession());

//        composition
        jake.getHeart().beat();

//        aggregation
        Phone iphone18 = new Phone();
        jake.setPhone(iphone18);
        jake.getPhone().call();
//        works without jake
        jake.setPhone(null);
        iphone18.call();
    }
}
