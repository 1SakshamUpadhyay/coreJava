package xFinal.InnerClass;

// Member Inner Class
public class Car_Type1 {
    private String model;
    private boolean isengine;

     public Car_Type1(String model){
         this.model=model;
         this.isengine=false;
     }

     class Engine{
         void start(){
             if(!isengine){
                 isengine=true;
                 System.out.println(model+" is running");
             }
             else {
                 System.out.println(model+" is already running");
             }
         }

         void stop(){
             if(isengine){
                 isengine=false;
                 System.out.println(model+" is stopped");
             }
             else {
                 System.out.println(model+" is already stopped");
             }
         }
     }
}
