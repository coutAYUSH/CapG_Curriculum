package ATMSYSTEM;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AtmService  {

    private List<AtmUser> userlist = new ArrayList<>();
    private Map<String,String> balance = new HashMap<>();

    public boolean valid(String pin){
        for(AtmUser i : userlist){
            if(i.pin.equals(pin)){
                if(i.status) return true;
            }
        }

        return false;
    }

    public void register(String acn, String pin){
        userlist.add(new AtmUser(acn,pin));
        System.out.println("User registered successfully");
    }

    public void login(String no,String pin){

        for(AtmUser i : userlist){
            if(i.AccountNumber.equals(no)){
                if(i.pin.equals(pin)){
                    i.status = true;
                }else{
                    System.out.println("Incorrect password ");
                }
            }
        }
    }


    public void deposit(String pin, String amount){
        for(AtmUser i : userlist){
            if(i.pin.equals(pin)){
                if(i.status){
                    if(balance.containsKey(pin)){
                        balance.put(pin,balance.get(pin) + amount);
                    }else{
                        balance.put(pin,amount);
                    }
                }
            }else {
                System.out.println("Wrong pin entered");
            }
        }
    }


    public void chechBalance(String pin){
        if(valid(pin)){
            System.out.println(balance.get(pin));
        }
    }

    public void withdrawal(String pin){
        if(valid(pin)){

        }
    }

}
