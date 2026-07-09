import java.rmi.*;

interface CastVote extends java.rmi.Remote {

 public String requestTicket() throws java.rmi.RemoteException;
 public void vote(String choice, String ticket) throws java.rmi.RemoteException;
 public String getVotingResults(String ticket) throws java.rmi.RemoteException;
}