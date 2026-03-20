package xFinal.InnerClass;

// Static Inner Class
public class Computer_Type2 {
    private String brand;
    private String model;

    private OperatingSys os;

    // Static Inner Class Implementation
    static class USB{
        private String type;

        public USB(String type) {
            this.type = type;
        }
        public void displayinfo(){
            System.out.println("USB Type:"+type);
        }

    }

    public Computer_Type2(String brand,String model,String osname){
        this.brand=brand;
        this.model=model;
        this.os=new OperatingSys(osname);
    }

    class OperatingSys{
        private String osnname;

        public OperatingSys(String osnname) {
            this.osnname = osnname;
        }
        public void displayinfo(){
            System.out.println("Computer brand:"+brand+" OS:"+osnname);
        }
    }

    public OperatingSys getOs() {
        return os;
    }
}
