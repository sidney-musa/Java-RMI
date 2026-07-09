import java.rmi.*;
import java.rmi.registry.*;
import java.util.logging.*;

public class Server {   
   private static final Logger logger = Logger.getLogger(Server.class.getName());
       public static void main(String[] args) {
        try {
            CastVoteImpl obj = new CastVoteImpl();
            
            logger.info("server setup");
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("CastVote", obj); // instatiating vote options

            logger.info("server started");

        } catch (Exception e) {
            e.printStackTrace();
            logger.severe("server setup failed :(");
        }
    }
}