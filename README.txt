Part 1: comparison table (Lecture 3)
                   Inheritance             Composition                Aggregation

Relationship          is-a                    owns                       uses

Lifetime          It is one Object         they cant live             both of them can live
                                           separately                 without another

In Java           extends                  private final Obj obj;     private Obj obj;
                                           created inside the class   created outside, passed by setter

When to use       You need to say          When one Object is         When two Objects are
                   B is A like             does not make sense        independent and one can
                   cat is animal           without another            use second.

Example          Human -> Worker            Human -> Heart                Human - Phone
       public class Worker extends Human    private final Heart heart;    private Phone phone;
                                            public Human(){               in Main.java:
                                            this.heart = new Heart();}    Phone iphone18 = new Phone();
                                                                          jake.setPhone(iphone18);




