import java.io.*;
import java.net.*;
import java.util.*;

public class CalcolatriceClient
{
        private static final Scanner INPUT=new Scanner(System.in);
        private static final String HOST="localhost";
        private static final int PORTA=8844;
        public static void main(String[] args)
        {
                try(Socket s=new Socket(HOST,PORTA))
                {
                        PrintWriter out=new PrintWriter(new OutputStreamWriter(s.getOutputStream(),java.nio.charset.StandardCharsets.UTF_8),true);
                        BufferedReader in=new BufferedReader(new InputStreamReader(s.getInputStream(),java.nio.charset.StandardCharsets.UTF_8));
                        System.out.println("=== CALCOLATRICE REMOTA ===\nFormato: NUMERO OPERAZIONE NUMERO\nOperatori: +, -, *, /.\nScrivere \"quit\" poer uscire.");
                        while(true)
                        {
                                System.out.print("Calcolo > ");
                                if(!INPUT.hasNextLine()) break;
                                String i=INPUT.nextLine().trim();
                                if(i.equalsIgnoreCase("quit"))
                                {
                                        out.println("QUIT");
                                        String x=in.readLine();
                                        System.out.println(x==null?"Server disconnesso\n":x);
                                        break;
                                }

                                out.println(i);
                                String r=in.readLine();
                                if(r==null)
                                {
                                        System.out.println("Server disconnesso\n");
                                        break;
                                }

                                System.out.println(r);
                        }
                }

                catch(IOException e)
                {
                        e.printStackTrace();
                }
        }
}
