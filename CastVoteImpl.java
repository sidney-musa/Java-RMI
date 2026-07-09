import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.concurrent.*;
import java.util.logging.*;

public class CastVoteImpl extends UnicastRemoteObject implements CastVote {

    private Map<String, Integer> voteCounts;//option,count
    final Map<String, String> votes = new ConcurrentHashMap<>();//ticket,option 
    final Map<String, Boolean> tickets = new ConcurrentHashMap<>();//ticket, used
    // tickets.replace(ticket, false, true);
    // atomic "use-once" semantics ???
    private static final Logger logger = Logger.getLogger(CastVoteImpl.class.getName());


     protected CastVoteImpl() throws RemoteException {
        super();
        
       
        voteCounts = new ConcurrentHashMap<>();

        // initialise options here
        voteCounts.put("Option A", 0);
        voteCounts.put("Option B", 0);
        voteCounts.put("Option C", 0);
        logger.info("options initialised");
    }

    @Override
    public String requestTicket() throws RemoteException{
        logger.info("ticket requested"); 
        UUID uuid = UUID.randomUUID();
        String ticket = uuid.toString();
        tickets.put(ticket,false); // false indicates no vote yet
        logger.info("ticket sent");
        return ticket;

    }
    public void vote(String choice, String ticket) throws RemoteException {
         if (tickets.get(ticket) == null ||tickets.get(ticket)) { 
            logger.warning("invalid vote attempt");
            throw new RemoteException("invalid or used ticket");
            
        }
        if (!voteCounts.containsKey(choice)) {
            logger.warning("invalid vote selection");
            throw new RemoteException("invalid voting option");}
            
        else{
            voteCounts.compute(choice, (k, v) -> v + 1); 
            tickets.replace(ticket, false, true);  // marks ticket as used
            votes.put(ticket, choice);
            System.out.println("vote received for  " + choice + "!");
            logger.info("vote for " + choice);
        }

        
    }
    
    public String getVotingResults(String ticket) throws RemoteException{
        if(!tickets.containsKey(ticket)){
            logger.warning("invalid ticket");
            throw new RemoteException("invalid ticket");
        }
        if (!votes.containsKey(ticket)){
            logger.warning("invalid vote result request");
            throw new RemoteException("you must vote before seeing results");
        }
        double aCount = voteCounts.get("Option A");
        double bCount = voteCounts.get("Option B");
        double cCount = voteCounts.get("Option C");
        
        String totalVotes = String.valueOf(aCount + bCount + cCount);
        double aPercent = aCount / Double.parseDouble(totalVotes) * 100;
        double bPercent = bCount / Double.parseDouble(totalVotes) * 100;
        double cPercent = cCount / Double.parseDouble(totalVotes)* 100;

        
        String results = "these are the voting results: Option A: " + aCount + " votes " + String.valueOf(aPercent) +
         "%  Option B: " + bCount + " votes " + String.valueOf(bPercent) + 
         "%  Option C: " + cCount + " votes " + String.valueOf(cPercent) + "%  total votes: "+ totalVotes;
        logger.info("voting results displayed");
        

        return results;
    }
}