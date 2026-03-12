import java.util.*;

class CareerLensFinal {

    // Linked List Node
    static class Node {
        String career;
        Node next;

        Node(String career) {
            this.career = career;
            this.next = null;
        }
    }

    static Node head = null;

    // Stack for history
    static Stack<String> history = new Stack<>();

    // Queue for quiz users
    static Queue<String> userQueue = new LinkedList<>();

    // HashMap for quick lookup
    static HashMap<String,String> careerField = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    // Insert career into Linked List
    static void addCareer(String career) {
        Node newNode = new Node(career);

        if(head == null){
            head = newNode;
            return;
        }

        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = newNode;
    }

    // Display Linked List
    static void viewCareers(){

        Node temp = head;

        System.out.println("\nAvailable Careers:");

        while(temp != null){
            System.out.println("- " + temp.career);
            temp = temp.next;
        }
    }

    // Linear Search
    static void searchCareer(){

        sc.nextLine();

        System.out.print("Enter career name: ");
        String key = sc.nextLine();

        Node temp = head;

        while(temp != null){

            if(temp.career.equalsIgnoreCase(key)){

                System.out.println("Career Found: " + temp.career);

                history.push(temp.career); // stack usage
                return;
            }

            temp = temp.next;
        }

        System.out.println("Career not found.");
    }

    // Bubble Sort
    static void sortCareers(){

        ArrayList<String> list = new ArrayList<>();

        Node temp = head;

        while(temp != null){
            list.add(temp.career);
            temp = temp.next;
        }

        for(int i=0;i<list.size()-1;i++){
            for(int j=0;j<list.size()-i-1;j++){

                if(list.get(j).compareTo(list.get(j+1))>0){

                    String t = list.get(j);
                    list.set(j,list.get(j+1));
                    list.set(j+1,t);

                }
            }
        }

        System.out.println("\nSorted Careers:");

        for(String c:list)
            System.out.println(c);
    }

    // Stack display
    static void viewHistory(){

        System.out.println("\nRecently Viewed Careers:");

        for(String c:history)
            System.out.println(c);
    }

    // Queue simulation
    static void addUser(){

        sc.nextLine();

        System.out.print("Enter user name: ");
        String name = sc.nextLine();

        userQueue.add(name);

        System.out.println(name + " added to quiz queue.");
    }

    static void processUser(){

        if(userQueue.isEmpty()){
            System.out.println("No users in queue.");
            return;
        }

        String user = userQueue.remove();

        System.out.println("Processing quiz for: " + user);

        takeQuiz();
    }

    // Quiz Module
    static void takeQuiz(){

        int tech=0,medical=0,education=0,business=0,creative=0;
        int ans;

        System.out.println("\n--- Career Quiz ---");

        System.out.println("1.Build robot/app 2.Human body 3.Teaching 4.Business");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("2.Logical solution 2.Health 3.Guide 4.Motivate");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("3.Invent tech 2.Save life 3.Teaching 4.Company");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("4.Tech lab 2.Hospital 3.Classroom 4.Business");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("5.Tech change 2.Healthcare 3.Education 4.Jobs");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("6.Tech solver 2.Care 3.Guide 4.Leader");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("7.Math/CS 2.Biology 3.Social 4.Economics");
        ans=sc.nextInt();

        if(ans==1) tech++;
        else if(ans==2) medical++;
        else if(ans==3) education++;
        else if(ans==4) business++;

        System.out.println("8.Dance 2.Sing 3.Draw 4.Write");
        ans=sc.nextInt();
        creative++;

        int max = Math.max(Math.max(tech,medical),Math.max(education,Math.max(business,creative)));

        System.out.println("\nRecommended Field:");

        if(max==tech) System.out.println("Technology");
        else if(max==medical) System.out.println("Medical");
        else if(max==education) System.out.println("Education");
        else if(max==business) System.out.println("Business");
        else System.out.println("Creative");
    }

    public static void main(String[] args) {

        // Initialize careers
        addCareer("Software Developer");
        addCareer("AI Engineer");
        addCareer("Data Scientist");
        addCareer("Doctor");
        addCareer("Medical Researcher");
        addCareer("Teacher");
        addCareer("Professor");
        addCareer("Entrepreneur");
        addCareer("Business Manager");
        addCareer("Designer");
        addCareer("Writer");
        addCareer("Artist");

        // HashMap mapping
        careerField.put("Doctor","Medical");
        careerField.put("Teacher","Education");
        careerField.put("Entrepreneur","Business");
        careerField.put("Software Developer","Technology");

        int choice;

        do{

            System.out.println("\n====== CareerLens ======");
            System.out.println("1.Add User to Quiz Queue");
            System.out.println("2.Process Quiz User");
            System.out.println("3.View Careers");
            System.out.println("4.Search Career");
            System.out.println("5.Sort Careers");
            System.out.println("6.View History (Stack)");
            System.out.println("7.Exit");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    addUser();
                    break;

                case 2:
                    processUser();
                    break;

                case 3:
                    viewCareers();
                    break;

                case 4:
                    searchCareer();
                    break;

                case 5:
                    sortCareers();
                    break;

                case 6:
                    viewHistory();
                    break;

            }

        }while(choice!=7);

    }
}