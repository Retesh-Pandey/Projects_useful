import java.util.*;

class ResearchPaper {
    String title;
    String domain;
    int citations;

    ResearchPaper(String title, String domain, int citations) {
        this.title = title;
        this.domain = domain;
        this.citations = citations;
    }
}

public class MTechResearchRecommender {

    static ArrayList<ResearchPaper> papers = new ArrayList<>();

    public static void addSamplePapers() {
        papers.add(new ResearchPaper(
                "Deep Learning for Healthcare",
                "AI",
                450));

        papers.add(new ResearchPaper(
                "Blockchain Security Models",
                "Cyber Security",
                320));

        papers.add(new ResearchPaper(
                "IoT Smart City Framework",
                "IoT",
                280));

        papers.add(new ResearchPaper(
                "NLP for Chatbots",
                "AI",
                390));

        papers.add(new ResearchPaper(
                "Cloud Resource Optimization",
                "Cloud Computing",
                210));
    }

    public static void recommend(String interest) {
        boolean found = false;

        System.out.println("\nRecommended Papers:");

        for (ResearchPaper p : papers) {
            if (p.domain.equalsIgnoreCase(interest)) {
                System.out.println("--------------------------");
                System.out.println("Title: " + p.title);
                System.out.println("Domain: " + p.domain);
                System.out.println("Citations: " + p.citations);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No papers found in this domain.");
        }
    }

    public static void main(String[] args) {

        addSamplePapers();

        Scanner sc = new Scanner(System.in);

        System.out.println("===== M.Tech Research Paper Recommender =====");
        System.out.print("Enter your research domain (AI/IoT/Cyber Security/Cloud Computing): ");

        String interest = sc.nextLine();

        recommend(interest);

        sc.close();
    }
}