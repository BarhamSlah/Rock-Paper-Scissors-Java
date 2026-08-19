void main() {

    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    System.out.println("Welcome to Rock Scissors Paper 😁 ");

    boolean running = true;

    while (running) {
        String[] stuffs = {"Rock", "Scissors", "Paper"};
        int randomNumber = random.nextInt(stuffs.length);
        String stuff = stuffs[randomNumber];

        System.out.println("Enter your choice (Paper📃 - Rock🪨 - Scissors✂️) ");
        String choice = scanner.nextLine();

        System.out.println("You chose " + choice);
        System.out.println("Computer chose " + stuff);

        if ((!choice.equalsIgnoreCase("Rock")) && (!choice.equalsIgnoreCase("Paper") && !choice.equalsIgnoreCase("Scissors"))) {
            System.out.println("Invalid choice");
            continue;
        } else if ((stuff.equalsIgnoreCase("Scissors") && choice.equalsIgnoreCase("Rock")) ||
                (stuff.equalsIgnoreCase("Rock") && choice.equalsIgnoreCase("Paper")) ||
                (stuff.equalsIgnoreCase("Paper") && choice.equalsIgnoreCase("Scissors"))) {
            System.out.println("You won the game! 🏆🏆");
            System.out.println(choice + " beats " + stuff);
        } else if (choice.equalsIgnoreCase(stuff)) {
            System.out.println("You tied the game 🤝🤝");
        } else {
            System.out.println("You lost the game 😔😔");
            System.out.println(stuff + " beats " + choice);
        }

        System.out.println("Thanks for playing! 😘");


        String playAgain ;
         do{
             System.out.println("Do you wanna play again ? ");
              playAgain = scanner.nextLine();
         } while (!playAgain.equalsIgnoreCase("yes") && !playAgain.equalsIgnoreCase("no"));

         if (playAgain.equalsIgnoreCase("yes")) {
             System.out.println("Let's play again");
         }  else if (playAgain.equalsIgnoreCase("no")) {
             running = false;
         }
}
        scanner.close();

}
