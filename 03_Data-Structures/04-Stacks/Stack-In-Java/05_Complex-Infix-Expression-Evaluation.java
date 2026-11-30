 

// Approach : Modified Shunt Yard Algo + prevMeaningfulChar concept !!! (Written by me :)
// This algo works for ( , + , ) , * , / , - , +
// It also supports unary minus like --> -2 + 4 || 2 - (-5*5) etc
// This approach can solve Basic Calculator 1 , 2 and 3 leetcode problems :)

// https://leetcode.com/problems/basic-calculator/description/ (Basic Calculator - 1)
// https://leetcode.com/problems/basic-calculator-ii/ (Basic Calculator - 2)


import java.util.Scanner;
import java.util.Deque;
import java.util.ArrayDeque;


 class Solution{

    public Solution(){}

    boolean isDigit(char ch)
    {
        if(ch >='0' && ch<='9')
        return true;

        return false;
    }

    int precedence(char opr)
    {
        int precedence = -1;

        switch(opr)
        {
            case '+' : precedence = 1;
                       break;
            case '-' : precedence = 1;
                        break;
            case '*' : precedence = 2;
                        break;
            case '/' : precedence = 2;
                       break;
        }

        return precedence;
    }

    int operation(int v1, int v2, char opr)
    {
         int result = 0;

         switch(opr)
         {
            case '+' : result = v1 + v2;
                       break;
            case '-' : result = v1 - v2;
                       break;
            case '*' : result = v1 * v2;
                       break;
            case '/' : result = v1 / v2;
                       break;
         }

         return result;
    }

 
   int evaluateComplexInfixEvaluation(String infix)
   { 
      int n = infix.length();

      Deque<Integer> operand = new ArrayDeque<>();
      Deque<Character> operator = new ArrayDeque<>();

      char prevMeaningfulChar = '$';

      for(int i=0;i<n;i++)
      {
         char ch = infix.charAt(i);

         if(ch == ' ')
         continue;

         if(isDigit(ch))
         {
            int val = 0;

            while(i<n && isDigit(infix.charAt(i)))
            {
                val = val*10 + infix.charAt(i) - '0';
                i++;
            }
            i--;

            operand.push(val);
         }
         else if(ch == '(')
         {
            operator.push(ch);
         }
         else if(ch == ')')
         {
             while(operator.peek() != '(')
             {
                int v2 = operand.pop();
                int v1 = operand.pop();

                char opr = operator.pop();

                operand.push(operation(v1,v2,opr));
             }

             operator.pop();
         }
         else
         {
            if(ch == '-' && (prevMeaningfulChar == '$' || prevMeaningfulChar == '('))
            {
                operand.push(0);
                operator.push(ch);
            }
            else
            {
                while(!operator.isEmpty() && precedence(operator.peek()) >= precedence(ch))
                {
                    int v2 = operand.pop();
                    int v1 = operand.pop();

                    char opr = operator.pop();

                    operand.push(operation(v1,v2,opr));
                }

                operator.push(ch);
            }
         }

         prevMeaningfulChar = ch;
      }

      
      while(!operator.isEmpty())
      {
         int v2 = operand.pop();
         int v1 = operand.pop();

         char opr = operator.pop();

         operand.push(operation(v1,v2,opr));
      }


      return operand.pop();

   }

 }

 class Main{
  
   public static void main(String[] args){
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the infix expression : ");
        
        String infix = sc.nextLine();

        Solution s1 = new Solution();

        System.out.println("Result : " + s1.evaluateComplexInfixEvaluation(infix));
         
   }





 }








