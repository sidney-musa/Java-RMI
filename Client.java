import java.rmi.*;
import java.rmi.registry.*;
//import java.io.Console;
import javax.swing.*;
import java.awt.*;


public class Client extends JFrame{
    private CastVote stub;
    private String ticket;
    private JComboBox<String> options;
    private JLabel status;

    public Client(CastVote stub){
        this.stub = stub;
        setTitle("Voting Client");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        JButton getTicketBtn = new JButton("Get Ticket");
        JButton voteBtn = new JButton("Vote");
        JButton resultsBtn = new JButton("Get Results");

        options = new JComboBox<>(new String[]{"Option A", "Option B", "Option C"});
        status = new JLabel("Click 'Get Ticket' to start");

        getTicketBtn.addActionListener(e -> requestTicket());
        voteBtn.addActionListener(e -> vote());
        resultsBtn.addActionListener(e -> getVotingResults());

        add(getTicketBtn);
        add(options);
        add(voteBtn);
        add(resultsBtn);
        add(status);

        setVisible(true);
    }

     private void requestTicket() {
        try {
            ticket = stub.requestTicket();
            status.setText("ticket: " + ticket);
        } catch (Exception e) {
            status.setText("error getting ticket");
        }
    }
    private void vote() {
        if (ticket == null) {
            status.setText("get a ticket first!");
            return;
        }

        String choice = (String) options.getSelectedItem();

        try {
            stub.vote(choice, ticket);
            status.setText("you voted for " + choice + "!");
        } catch (Exception e) {
            status.setText("vote failed: " + e.getMessage()); 
        }
    }

     private void getVotingResults() {
        if (ticket == null) {
           status.setText("no ticket!");
            return;
        }

        try {
            String results = stub.getVotingResults(ticket);
            status.setText(results);
        } catch (Exception e) {
            status.setText("Error: " + e.getMessage());
        }
    }


    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            CastVote stub = (CastVote) registry.lookup("CastVote");
            SwingUtilities.invokeLater(() -> new Client(stub));

            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
}