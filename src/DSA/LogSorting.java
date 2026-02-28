package DSA;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;


class LogData{
    String date;
    String time;
    String status;
    String message;
    int index;

    LogData(String date, String time, String status, String message, int index){
        this.date = date;
        this.time = time;
        this.status = status;
        this.message = message;
        this.index = index;
    }

}




class LogComparator implements Comparator<LogData> {


    private static final DateTimeFormatter DATE_FMT =
            DateTimeFormatter.ofPattern("dd-MM-yyyy");

    private static final DateTimeFormatter TIME_FMT =
            DateTimeFormatter.ofPattern("HH:mm");

    @Override
    public int compare(LogData a, LogData b){
        LocalDate d1 = LocalDate.parse(a.date, DATE_FMT);
        LocalDate d2 = LocalDate.parse(b.date, DATE_FMT);

        int d_comp = d1.compareTo(d2);

        if(d_comp != 0) return d_comp;

        LocalTime t1 = LocalTime.parse(a.time, TIME_FMT);
        LocalTime t2 = LocalTime.parse(b.time, TIME_FMT);

        int t_comp = t1.compareTo(t2);

        if(t_comp != 0) return t_comp;

        return Integer.compare(a.index, b.index);
    }
}


public class LogSorting {




    public static List<List<String>> getLogs(List<List<String>> logs){

        List<List<String>> filtered_list = new ArrayList<>();
        List<LogData> logData = new ArrayList<>();

        for(List<String> l : logs){
            for(String i : l){
                if(i.equals("ERROR") || i.equals("CRITICAL")){
                      filtered_list.add(l);
                }
            }
        }


       int i =0;
        for(List<String> data : filtered_list){
            logData.add(new LogData(data.get(0), data.get(1), data.get(2),data.get(3),i++));
        }

        logData.sort(new LogComparator());

        List<List<String>> res = new ArrayList<>();

        for(LogData obj : logData){
           res.add(new ArrayList<>(Arrays.asList(obj.date,obj.time,obj.status, obj.message)));
        }



        return res;
    }


    public static void main(String[] args) {
        List<List<String>> logs = new ArrayList<>();

        logs.add(new ArrayList<>(Arrays.asList("12-02-2020","12:30","OK","hello1")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2025","12:30","ERROR","hello1")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2026","12:30","OK","hello1")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2019","12:30","CRITICAL","hello1")));
        logs.add(new ArrayList<>(Arrays.asList("12-02-2012","12:30","ERROR","hello1")));

        List<List<String>> res = getLogs(logs);

        for(List<String> l : res){
            for(String i : l){
                System.out.print(i + " ");
            }
            System.out.println();
        }

    }
}
