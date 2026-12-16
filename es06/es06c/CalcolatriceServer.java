import java.io.*;
import java.net.*;

public class CalcolatriceServer
{
        private static final int PORTA=8844;
        public static void main(String[] args)
        {
                try(ServerSocket s=new ServerSocket(PORTA))
                {
                        System.out.println("Server avviato sulla porta: "+PORTA);
                        while(true)
                        {
                                Socket c=s.accept();
                                String r=new BufferedReader(new InputStreamReader(c.getInputStream())).readLine();
                                if(r.equalsIgnoreCase("quit")) break;
                                String[] parti=r.trim().split("\\s+");
                                if(parti.length!=3) break;
                                double n1=Double.parseDouble(parti[0]);
                                String operazione=parti[1];
                                double n2=Double.parseDouble(parti[2]);
                                if(!Double.isFinite(n1)||!Double.isFinite(n2)) break;
                                try
                                {
                                        double a=calcola(n1,operazione,n2);
                                        System.out.println("Risultato: "+a);
                                }

                                catch(Exception e)
                                {
                                        e.getMessage();
                                }
                        }
                }

                catch(IOException e)
                {
                        e.printStackTrace();
                }
        }

        private static double calcola(double n1,String o,double n2) throws ArithmeticException,IllegalArgumentException
        {
                switch(o)
                {
                        case "+": return n1+n2;
                        case "-": return n1-n2;
                        case "*": return n1*n2;
                        case "/": if(n2==0) throw new ArithmeticException("Divsione per zero!\n"); return n1/n2;
                        default: throw new IllegalArgumentException("Operazione non supportata!\n");
                }
        }
}


