package Collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;


class MyCmp1 implements Comparator<Group>{

    private static int dateKey(String s){
        int day = Integer.parseInt(s.substring(0,2));
        int month = Integer.parseInt(s.substring(3,5));
        int year = Integer.parseInt(s.substring(6,10));

        return year*10000 + month*100 + day;
    }

    private static int timeKey(String s){
        int hrs = Integer.parseInt(s.substring(0,2));
        int mins = Integer.parseInt(s.substring(3,5));

        return hrs*60 + mins;

    }

    @Override
    public int compare(Group o1,Group o2){

        int d = Integer.compare(dateKey(o1.date), dateKey(o2.date));
        if(d != 0) return d;

        int t = Integer.compare(timeKey(o1.time), timeKey(o2.time));
        if(t != 0) return t;

        return Integer.compare(o1.index, o2.index);
    }
}

class Group{
    String date;
    String time;
    String status;
    String message;
    int index;

    public Group(String date, String time, String status, String message, int index){

        this.date = date;
        this.time = time;
        this.status = status;
        this.message = message;
        this.index = index;
    }
}



public class SortDate {


    static List<List<String>> sortlog(List<List<String>> logs){

        List<List<String>> filtered = new ArrayList<>();
        List<Group> group = new ArrayList<>();

        for(List<String> l : logs){
            for(String i : l){
                if(i.equals("CRITICAL") || i.equals("ERROR")){
                    filtered.add(l);
                }
            }
        }



        int i =0;
        for(List<String> l : filtered){
            group.add(new Group(l.get(0),l.get(1),l.get(2),l.get(3),i++));
        }

        group.sort(new MyCmp1());

        List<List<String>> res = new ArrayList<>();

        for(Group obj : group){
            List<String> t = new ArrayList<>();
            t.add(obj.date);
            t.add(obj.time);
            t.add(obj.status);
            t.add(obj.message);

            res.add(t);
        }

        return res;
    }


    public static void main(String[] args) {
        List<List<String>> logs = new ArrayList<>();

        logs.add(new ArrayList<>(Arrays.asList("12-02-2020","12:30","OK","hello1")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2025","12:30","ERROR","hello2")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2026","12:30","OK","hello3")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2012","12:29","CRITICAL","hello4")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2012","12:30","ERROR","hello5")));

       sortlog(logs);

        System.out.println(sortlog(logs));
    }

}
