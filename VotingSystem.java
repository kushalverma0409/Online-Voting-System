import java.util.HashSet;
import java.util.Scanner;

public class VotingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] candidates = {"Alice", "Bob", "Charlie"};
        int[] votes = {0, 0, 0};

        HashSet<String> voters = new HashSet<>();

        int choice;

        do {
            System.out.println("\n--- Online Voting System ---");
            System.out.println("1. Vote");
            System.out.println("2. Show Results");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter your Voter ID: ");
                    String voterId = sc.next();

                    if (voters.contains(voterId)) {
                        System.out.println("❌ You have already voted!");
                        break;
                    }

                    System.out.println("\nCandidates:");
                    for (int i = 0; i < candidates.length; i++) {
                        System.out.println((i + 1) + ". " + candidates[i]);
                    }

                    System.out.print("Enter your vote (1-" + candidates.length + "): ");
                    int vote = sc.nextInt();

                    if (vote >= 1 && vote <= candidates.length) {
                        votes[vote - 1]++;
                        voters.add(voterId);
                        System.out.println("✅ Vote cast successfully!");
                    } else {
                        System.out.println("❌ Invalid choice!");
                    }
                    break;

                case 2:
                    System.out.println("\n--- Results ---");
                    for (int i = 0; i < candidates.length; i++) {
                        System.out.println(candidates[i] + ": " + votes[i] + " votes");
                    }

                    int maxVotes = 0;
                    String winner = "";

                    for (int i = 0; i < candidates.length; i++) {
                        if (votes[i] > maxVotes) {
                            maxVotes = votes[i];
                            winner = candidates[i];
                        }
                    }

                    System.out.println("🏆 Winner: " + winner);
                    break;

                case 3:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("❌ Invalid option!");
            }

        } while (choice != 3);

        sc.close();
    }
}