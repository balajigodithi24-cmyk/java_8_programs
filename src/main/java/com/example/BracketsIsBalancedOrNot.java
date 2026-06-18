package com.example;

import java.util.Stack;

public class BracketsIsBalancedOrNot {

    public boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) {

            if(ch == '(' || ch == '{' || ch == '[' ) {
                stack.push(ch);
            } else {
                if(stack.isEmpty())
                    return false;
                char top = stack.pop();
                if((ch == ')' && top != '(') ||
                        (ch == '}' && top !='{') ||
                (ch == ']' && top != '[')) {
                   return false;

                }
            }
        }
        return stack.isEmpty();
    }
    public static void main(String[] args) {

        String s = "([{}]){}";
        BracketsIsBalancedOrNot bracketsIsBalancedOrNot = new BracketsIsBalancedOrNot();
        System.out.println(bracketsIsBalancedOrNot.isBalanced(s));

    }
}
