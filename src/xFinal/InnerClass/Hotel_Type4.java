package xFinal.InnerClass;

// Local Inner Class
public class Hotel_Type4 {
    private int totalrooms;
    private int reservedrooms;

    public Hotel_Type4(int totalrooms, int reservedrooms) {
        this.totalrooms = totalrooms;
        this.reservedrooms = reservedrooms;
    }

    public void reserve(String guestname,int Noofrooms){
        class Reservation{
            boolean validate(){
                if(guestname==null || guestname.isBlank()){
                    System.out.println("Empty option is not there");
                    return false;
                }
                if(Noofrooms<0){
                    System.out.println("Sir ji Hotel hai kuch toh lo");
                    return false;
                }
                if(Noofrooms+reservedrooms>totalrooms){
                    System.out.println("Not available");
                    return false;
                }
                return true;
            }
        }
        Reservation r=new Reservation();
        if(r.validate()){
            reservedrooms+=Noofrooms;
            System.out.println("Rooms booked for:"+guestname+" no:"+Noofrooms);
        }
        else {
            System.out.println("Fail!!");
        }
    }
}
