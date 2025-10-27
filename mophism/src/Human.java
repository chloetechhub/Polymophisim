public class Human extends Entity {
    String Occupation;
    int age;

    public Human(int ID, String name, String occupation, int age) {
        super(ID, name);
        Occupation = occupation;
        this.age = age;
    }
}