class Main {
  public static void main(String[] args) {
    (new Main()).init();
  }

  void init(){
  System.out.println("Problem 1:");
  System.out.println("Total cost for 5 tickets: $" + groupSavings(5));  
  System.out.println("Total cost for 12 tickets: $" + groupSavings(12));

  System.out.println("Problemn 2:");
  System.out.println("Savings for $150 and 3 cans: $" + groceryDiscount(150 , 3));
  System.out.println("Savings for $250 and 5 cans: $" + groceryDiscount(250 , 5));

  }

  /*
    Problem 1:      
    Write a function groupSavings() that takes the number of tickets you want 
    to purchase. Return the total cost by applying the following prices:
    1 to 8 tickets  : each ticket costs $11.00
    9 to 16 tickets : each ticket costs $10.50
    over 16 tickts  : each ticket costs $8.50
  */
  double groupSavings(int tickets){
    double cost = 0.0;
    if(tickets >= 1 && tickets <= 8){
      cost = tickets * 11.0;
    }else if(tickets >= 9 && tickets <= 16){
      cost = tickets * 10.5;
    }else if(tickets > 16){
      cost = tickets * 8.5;
    }
    return cost;
  }
  
  /*
    Problem 2:
    Write a function groceryDiscount() that takes the total amount spent at 
    a grocery store and the number of cans purchased. Based on the total amount 
    and the number of cans purchased, you get a savings on your total bill.
    
    Return the amount saved:
      Spend $100 to $200 and purchase at least 3 cans: $10 savings
      Spend over $200 and purchase more than 4 cans: $25 savings
      Otherwise: No discount.
    */
  double groceryDiscount(double totalAmount, int cansPurchased){
    double savings = 0.0;
    if(totalAmount >= 100 && totalAmount <= 200 && cansPurchased >= 3){
      savings = 10.0;
    }else if(totalAmount > 200 && cansPurchased > 4){
      savings = 25.0;
    }
}