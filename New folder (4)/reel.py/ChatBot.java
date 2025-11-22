imoprt java.util.Scanner;
public class ChatBot{

public static void main(String arg[]){
Scanner sc = new Scanner(System.in);


System.out.println("Hey, I'm a ChatBot. What's your name?");
String name = sc.nextLine();
System.out.println("Nice to meet you, " + name + "! How can I assist you today?");
System.out.println("Ask me a math quetion (like 5 + 7 or 12 + 8):");
String question = sc.nextLine();

try{
    double result = eval(quetion);
    System.out.println(" Answer: " + result);
}catch(Exception e){
    System.out.println("Sorry, I couldn't understand the question.");

}
sc.close();




}
}

public static double evel(String expression){
   return new Object(){
        int pos = -1, ch;

        void nextChar(){
            ch = (++pos < expression.length()) ? expression.charAt(pos) : -1;
        }
        

        boolean eat(int charToEat){
            while(ch == ' ') nextChar();
            if(ch == charToEat){
                nextChar();
                return true;
            }
            return false;
        }

        double parse(){
            nextChar();
            double x = parseExpression();
            if(pos < expression.length()) throw new RuntimeException("Unexpected: " + (char)ch);
            return x;
        }

        double parseExpression(){
            double x = parseTerm();
            for(;;){
                if(eat('+')) x += parseTerm();
                else if(eat('-')) x -= parseTerm();
                else return x;
            }
        }

        double parseTerm(){
            double x = parseFactor();
            for(;;){
                if(eat('*')) x *= parseFactor();
                else if(eat('/')) x /= parseFactor();
                else return x;
            }
        }

        double parseFactor(){
            if(eat('+')) return parseFactor();
            if(eat('-')) return -parseFactor();

            double x;
            int startPos = this.pos;
            if(eat('(')){
                x = parseExpression();
                eat(')');
            }else if((ch >= '0' && ch <= '9') || ch == '.'){
                while((ch >= '0' && ch <= '9') || ch == '.') nextChar();
                x = Double.parseDouble(expression.substring(startPos, this.pos));
            }else{
                throw new RuntimeException("Unexpected: " + (char)ch);
            }

            return x;
        }
   }.parse();

}