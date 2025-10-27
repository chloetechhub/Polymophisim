public class Entity {
    String Name;
    int ID;

    public Entity(int ID, String name) {
        this.ID = ID;
        Name = name;
    }

    void action() {
        System.out.println("Created ID " + ID + " for " + Name);
    }
}

