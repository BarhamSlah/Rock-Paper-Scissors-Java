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

        System.out.println("You chose " + choice);
        System.out.println("Computer chose " + stuff);

        if (choice.equalsIgnoreCase(stuff)) {
            System.out.println("You Tied");
        } else if (stuff.equalsIgnoreCase("Scissors") && choice.equalsIgnoreCase("Rock")) {
            System.out.println("You won");
        } else if (stuff.equalsIgnoreCase("Rock") && choice.equalsIgnoreCase("Paper")) {
            System.out.println("You won");
        } else if (stuff.equalsIgnoreCase("Paper") && choice.equalsIgnoreCase("Scissors")) {
            System.out.println("You won");
        } else if (choice.equalsIgnoreCase("Scissors") && stuff.equalsIgnoreCase("Rock")) {
            System.out.println("You lost");
        } else if (choice.equalsIgnoreCase("Rock") && stuff.equalsIgnoreCase("Paper")) {
            System.out.println("You lost");
        } else if (choice.equalsIgnoreCase("Paper") && stuff.equalsIgnoreCase("Scissors")) {
            System.out.println("You lost");
        } else {
            System.out.println("INVALID CHOICE ");
        }


        System.out.println("Thanks for playing!");
        System.out.println("Do you wanna play again ? ");
        String playAgain = scanner.nextLine();
        if (playAgain.equalsIgnoreCase("yes")) {
            System.out.println("Let's play again");
        } else {
            running = false;
        }

    }
    scanner.close();
}