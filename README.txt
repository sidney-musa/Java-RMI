How to run:
in the directory where the file has been saved, first run the windows
command java Server. This sets up the server for the clients to connect
to. It also contains the log for interactions. After the Server is 
compiled and run, then do the same for Client. A simple GUI should appear
with instructions on how to submit a vote.
to simultaneously run and test multiple instances of the Client in Windows Command use:
 start cmd /k java Client
start cmd /k java Client
start cmd /k java Client

RMI registry is set up in the code so it is not required to run the
rmiregistry command. this is done on port 1099. if your computer is 
already using this it may prevent the server from setting up.

