package AnalyticStorage;

import java.util.*;

public class AnalyticStore implements IAnalyticStore {

    private final IAnalyticStore analyticStore;
    private final int k;
    private final Queue<ActionEnums> buffer;
    private final Map<ActionEnums,Integer> freqMap;
    private int total;

    AnalyticStore(IAnalyticStore iAnalyticStore, int k){
        this.analyticStore = iAnalyticStore;
        this.k = k;
        this.buffer = new LinkedList<>();
        this.freqMap = new HashMap<>();
        this.total = 0;
    }


    @Override
    public void storeActions(Queue<ActionEnums> q) {
        System.out.println("Haiiyaann");
    }

    public void registerAction(ActionEnums action){
        buffer.add(action);
        total += 1;
        freqMap.put(action,freqMap.getOrDefault(action, 0)+1);

        if(buffer.size() == k){
            Queue<ActionEnums> store = new LinkedList<>(buffer);
            analyticStore.storeActions(store);
            buffer.clear();
        }
    }

   public int getActionsNotSent(){
        return buffer.size();
   }

   public int getTotal(){
        return total;
   }


}
