package ATMSYSTEM;

public class AtmUser {

    public String AccountNumber;
    public String pin;
    public boolean status;



    AtmUser(String AcNo, String pin){
        this.AccountNumber = AcNo;
        this.pin = pin;
        this.status = false;
    }
}
