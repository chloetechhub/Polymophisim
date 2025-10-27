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

    public void DisplayDetails() {
        System.out.println("Entity performs a general action " + ID);
        System.out.println("Entity Name" + " " + Name);
    }

    public void DisplayDetails(String name,int ID) {
        System.out.println("Entity name "+ name);
        System.out.println("Entity ID "+ ID);
    }
}

