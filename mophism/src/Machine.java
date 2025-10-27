
    public class Machine extends Entity {
        String model;
        int power;
        
        public Machine(int ID, String name,String model,int power) {
            super(ID, name);
        }

        public void action() {
            System.out.println("model" + " " + model);
            System.out.println("power" + " " + power);

        }
    }
