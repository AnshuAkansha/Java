package test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class helloWorld {

    public Map<String, Integer> summarize(List<Enteries> entries)
    {
        Map<String, Integer> resultMap = new HashMap<>();
        for(Enteries entry : entries)
        {
            String stat = entry.getStatus();
           if(resultMap.containsKey(stat))
           {
               int amount = resultMap.get(stat);
               amount +=   entry.getAmount();
               resultMap.put(stat, amount);
           }
           else
           {
               resultMap.put(stat, entry.getAmount());
           }

        }
        return resultMap;
    }

    public static void main(String[] args) {
        List<Enteries> entryObj = new ArrayList<>();
        entryObj.add(new Enteries("a1", 100, "success", 1000));
        entryObj.add(new Enteries("a2", 200, "fail", 1001));
        entryObj.add(new Enteries("a3", 50, "success", 1002));
        entryObj.add(new Enteries("a4", 75, "pending", 1003));
        //id: "a4", amount: 75,  status: "pending",  timestamp: 1003
       // int sum = summarize(entryObj);
        helloWorld obj = new helloWorld();
        //int amount = obj.summarize(entryObj);
        Map<String, Integer> resultMap =  obj.summarize(entryObj);
        System.out.println("result---"+resultMap);
    }

}
/*
* const entries = [

  { id: "a1", amount: 100, status: "success",  timestamp: 1000 },

  { id: "a2", amount: 200, status: "failed",   timestamp: 1001 },

  { id: "a3", amount: 50,  status: "success",  timestamp: 1002 },

];
function summarize(entries) → number
*
*
* const entries = [

  { id: "a1", amount: 100, status: "success",  timestamp: 1000 },

  { id: "a2", amount: 200, status: "failed",   timestamp: 1001 },

  { id: "a3", amount: 50,  status: "success",  timestamp: 1002 },

  { id: "a4", amount: 75,  status: "pending",  timestamp: 1003 },

];

summarize(entries);

// → { success: 150, failed: 200, pending: 75 }

* */