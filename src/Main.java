void main() {

    Random random = new Random();
    Scanner scanner = new Scanner(System.in);

    boolean running = true;

    while (running) {
        String[] stuffs = {"Rock", "Scissors", "Paper"};
        int randomNumber = random.nextInt(stuffs.length);
        String stuff = stuffs[randomNumber];

        System.out.println("Enter your choice (Paper - Rock - Scissors) ");
        String choice = scanner.nextLine();

        if ((!choice.equalsIgnoreCase("Rock")) && (!choice.equalsIgnoreCase("Paper") && !choice.equalsIgnoreCase("Scissors"))) {
            System.out.println("Invalid choice");
            continue;
        } else if ((stuff.equalsIgnoreCase("Scissors") && choice.equalsIgnoreCase("Rock")) ||
                (stuff.equalsIgnoreCase("Rock") && choice.equalsIgnoreCase("Paper")) ||
                (stuff.equalsIgnoreCase("Paper") && choice.equalsIgnoreCase("Scissors"))) {
            System.out.println("You won");
        } else if (choice.equalsIgnoreCase(stuff)) {
            System.out.println("You Tied");
        } else {
            System.out.println("You Lost");
        }

        System.out.println("You chose " + choice);
        System.out.println("Computer chose " + stuff);

        System.out.println("Thanks for playing!");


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
