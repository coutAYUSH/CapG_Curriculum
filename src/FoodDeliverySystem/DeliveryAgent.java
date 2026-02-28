package FoodDeliverySystem;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class DeliveryAgent {

    private static Queue<AgentDetail> agentList;
    private static Set<AgentDetail> agentSet;
    private static Set<AgentDetail> approvedAgent;

    public DeliveryAgent(){
        agentList = new LinkedList<>();
        agentSet = new HashSet<>();
    }

    public AgentDetail assignAgent(){
        if(agentList.isEmpty()){
            System.out.println("No delivery partner present ");
            return null;
        }

        while(!approvedAgent.contains(agentList.peek())){
            agentList.poll();
        }
        AgentDetail obj = agentList.poll();


        agentSet.add(obj);
        return obj;
    }

    public void addAgent(String name){
        AgentDetail obj = new AgentDetail(name);
        if(!approvedAgent.isEmpty() && approvedAgent.contains(obj)){
            System.out.println("Agent already exists ");
            return;
        }

        approvedAgent.add(obj);
        agentList.add(obj);
    }

    public void addBackAgent(AgentDetail agent){

         agentSet.remove(agent);
        if(approvedAgent.contains(agent)) {

            agentList.add(agent);
        }

    }

    public void removeAgent(AgentDetail agentDetail){
           if(!approvedAgent.contains(agentDetail)){
               System.out.println("Agent does not exist ");
               return;
           }

           approvedAgent.remove(agentDetail);

           if(agentSet.contains(agentDetail)){
               agentSet.remove(agentDetail);
           }

    }


}
