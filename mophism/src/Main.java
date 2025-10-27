public class Main {
    public static void main(String[] args) {

        Entity e = new Entity(67, "Muhwezi");
        Entity en = new Human(89, "Chloe","manager",23);
        Machine m= new Machine(90,"SUV","Toyota",134);

        e.action();
        en.action();
        en.DisplayDetails();
        m.action();
    }
}