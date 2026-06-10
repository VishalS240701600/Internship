import java.util.Scanner;
interface Displayable {
    void displayDetails();
}
class Team implements Displayable{
    private int tId;
    private String Name;
    private String owner;
    private String Captain;
    private double budget;
    Team(String Name, String owner, String Captain, double budget, int tId){
        this.tId=tId;
        this.Name = Name;
        this.owner = owner;
        this.Captain = Captain;
        this.budget = budget;
    }
    public int getTId() { return tId; }
    public String getName() { return Name; }
    public String getOwner() { return owner; }
    public String getCaptain() { return Captain; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public void setcaptain(String Captain) { this.Captain = Captain; }

    @Override
    public void displayDetails(){
        System.out.println("Team ID: " + tId);
        System.out.println("Name: " + Name);
        System.out.println("Owner: " + owner);
        System.out.println("Captain: " + Captain);
        System.out.println("Budget: " + budget);
    }
}
abstract class Player implements Displayable{
    protected int pId;
    protected String name;
    protected String type;
    protected double bprice;
    protected int soldTo;
    protected double soldAmount;
    Player(String name, String type, double bprice, int pId){
        this.pId = pId;
        this.name = name;
        this.type = type;
        this.bprice = bprice;
        this.soldTo = 0;
        this.soldAmount = 0;
    }
    public int getPlayerId() { return pId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public double getbprice() { return bprice; }
    public int getSoldTo() { return soldTo; }
    public void setSoldTo(int teamId) { this.soldTo = teamId; }
    public void setSoldAmount(double amount) { this.soldAmount = amount; }
    public abstract void Performance();
    @Override
    public void displayDetails(){
        System.out.println("Player ID: " + pId);
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Base Price: " + bprice);
        System.out.println("Status: " + (soldTo == 0 ? "Unsold" : "Sold to Team " + soldTo + " for " + soldAmount));
        Performance();
    }
}
class Batsman extends Player{
    private int innings;
    private int runs;
    private double avg;
    public Batsman(String name, String type, double bprice, int pId, int innings, int runs, double avg){
        super(name, type, bprice, pId);
        this.innings = innings;
        this.runs = runs;
        this.avg = avg;
    }
    public void setInnings(int innings) { this.innings = innings; }
    public void setRuns(int runs) { this.runs = runs; }
    public void setavg(double avg) { this.avg = avg; }
    @Override
    public void Performance(){
        System.out.println("Innings: " + innings);
        System.out.println("Runs: " + runs);
        System.out.println("avg: " + avg);
    }
}
class Bowler extends Player{
    private int innings;
    private int wickets;
    private double avg;
    public Bowler(String name, String type, double bprice, int pId, int innings, int wickets, double avg){
        super(name, type, bprice, pId);
        this.innings = innings;
        this.wickets = wickets;
        this.avg = avg;
    }
    public void setInnings(int innings) { this.innings = innings; }
    public void setWickets(int wickets) { this.wickets = wickets; }
    public void setavg(double avg) { this.avg = avg; }
    @Override
    public void Performance(){
        System.out.println("Innings: " + innings);
        System.out.println("Wickets: " + wickets);
        System.out.println("avg: " + avg);
    }
}
class Allrounder extends Player{
    private int innings;
    private int runs;
    private double batavg;
    private int wickets;
    private double bowlavg;
    public Allrounder(String name, String type, double bprice, int pId, int innings, int runs, double batavg, int wickets, double bowlavg){
        super(name, type, bprice, pId);
        this.innings = innings;
        this.runs = runs;
        this.batavg = batavg;
        this.wickets = wickets;
        this.bowlavg = bowlavg;
    }
    public void setInnings(int innings) { this.innings = innings; }
    public void setRuns(int runs) { this.runs = runs; }
    public void setbatavg(double batavg) { this.batavg = batavg; }
    public void setWickets(int wickets) { this.wickets = wickets; }
    public void setbowlavg(double bowlavg) { this.bowlavg = bowlavg; }
    @Override
    public void Performance(){
        System.out.println("Innings: " + innings);
        System.out.println("Runs: " + runs);
        System.out.println("Batting avg: " + batavg);
        System.out.println("Wickets: " + wickets);
        System.out.println("Bowling avg: " + bowlavg);
    }
}
class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);
        Team[] teams= new Team[8];
        Player[] players = new Player[100];
        int teamcount=0;
        int pcount=0;
        int c;
        do{
            System.out.println("--------NPL--------");
            System.out.println("1. Team");
            System.out.println("2. Player");
            System.out.println("3. Auction");
            System.out.println("4. Exit");
            c = sc.nextInt();
            switch(c){
                case 1:
                    System.out.println("1.Login");
                    System.out.println("2.Register");
                    System.out.println("Enter choice");
                    int tc=sc.nextInt();
                    if(tc==1){
                        System.out.println("Enter Team ID");
                        int tid=sc.nextInt();
                        if(tid>0 && tid<=teamcount){
                            System.out.println("1.View Details");
                            System.out.println("2.Update Captain");
                            System.out.println("Enter choice");
                            int tc1=sc.nextInt();
                            if(tc1==1){
                                teams[tid-1].displayDetails();
                            }
                            else if(tc1==2){
                                System.out.println("Enter new Captain ID");
                                int newcapid = sc.nextInt();
                                String newCaptain="";
                                for(int i=0;i<pcount;i++){
                                    if(players[i].getPlayerId()==newcapid && players[i].getSoldTo()==tid){
                                        newCaptain = players[i].getName();
                                        break;
                                    }
                                }
                                teams[tid-1].setcaptain(newCaptain);
                                System.out.println("Captain updated successfully.");
                            }
                            else{
                                System.out.println("Invalid choice.");
                            }
                        }
                        else{
                            System.out.println("Invalid Team ID.");
                        }
                    }
                    else if(tc==2){
                        if(teamcount<8){
                            System.out.println("Enter Team Name");
                            String name = sc.next();
                            System.out.println("Enter Owner Name");
                            String owner = sc.next();
                            System.out.println("Enter Budget");
                            double budget = sc.nextDouble();
                            System.out.println("Your registeration fee would be as follows:"+budget/100);
                            System.out.println("Enter 1 to confirm\nEnter 2 to cancel");
                            int confirm = sc.nextInt();
                            if(confirm == 1){
                                teams[teamcount] = new Team(name, owner, "TBA", budget, teamcount+1);
                                teamcount++;
                                System.out.println("Processing your request...");
                                System.out.println("Team registered successfully.");
                            } else {
                                System.out.println("Registration cancelled.");
                            }
                        }
                        else{
                            System.out.println("Team limit reached.");
                        }
                    }
                    else{
                        System.out.println("Invalid choice.");
                    }
                    break;
                case 2:
                    System.out.println("1.Player Login");
                    System.out.println("2.Player Register");
                    System.out.println("Enter choice");
                    int pc=sc.nextInt();
                    if(pc==1){
                        System.out.println("Enter Player ID");
                        int pid=sc.nextInt();
                        if(pid>0 && pid<=pcount){
                            System.out.println("1.View Details");
                            System.out.println("2.Update Stats");
                            System.out.println("3.Exit");
                            System.out.println("Enter choice");
                            int pc1=sc.nextInt();
                            if(pc1==1){
                                players[pid-1].displayDetails();
                            }
                            else if(pc1==2){
                                String playerType = players[pid-1].getType();
                                if(playerType.equals("Batsman")){
                                    System.out.println("Enter Innings");
                                    int innings = sc.nextInt();
                                    System.out.println("Enter Runs");
                                    int runs = sc.nextInt();
                                    System.out.println("Enter avg");
                                    double avg = sc.nextDouble();
                                    ((Batsman)players[pid-1]).setInnings(innings);
                                    ((Batsman)players[pid-1]).setRuns(runs);
                                    ((Batsman)players[pid-1]).setavg(avg);
                                    System.out.println("Stats updated successfully.");
                                }
                                else if(playerType.equals("Bowler")){
                                    System.out.println("Enter Innings");
                                    int innings = sc.nextInt();
                                    System.out.println("Enter Wickets");
                                    int wickets = sc.nextInt();
                                    System.out.println("Enter avg");
                                    double avg = sc.nextDouble();
                                    ((Bowler)players[pid-1]).setInnings(innings);
                                    ((Bowler)players[pid-1]).setWickets(wickets);
                                    ((Bowler)players[pid-1]).setavg(avg);
                                    System.out.println("Stats updated successfully.");
                                }
                                else if(playerType.equals("Allrounder")){
                                    System.out.println("Enter Innings");
                                    int innings = sc.nextInt();
                                    System.out.println("Enter Runs");
                                    int runs = sc.nextInt();
                                    System.out.println("Enter Batting avg");
                                    double batavg = sc.nextDouble();
                                    System.out.println("Enter Wickets");
                                    int wickets = sc.nextInt();
                                    System.out.println("Enter Bowling avg");
                                    double bowlavg = sc.nextDouble();
                                    ((Allrounder)players[pid-1]).setInnings(innings);
                                    ((Allrounder)players[pid-1]).setRuns(runs);
                                    ((Allrounder)players[pid-1]).setbatavg(batavg);
                                    ((Allrounder)players[pid-1]).setWickets(wickets);
                                    ((Allrounder)players[pid-1]).setbowlavg(bowlavg);
                                    System.out.println("Stats updated successfully.");
                                }
                                else{
                                    System.out.println("Invalid player type.");
                                }
                            }
                            else if(pc1==3){
                                System.out.println("Exiting player menu...");
                                break;
                            }
                            else{
                                System.out.println("Invalid choice.");
                            }
                        }
                        else{
                            System.out.println("Invalid Player ID.");
                        }
                    }
                    else if(pc==2){
                        if(pcount<100){
                            System.out.println("Enter Player Name");
                            String name = sc.next();
                            System.out.println("Enter Player Type (1.Batsman / 2.Bowler / 3.Allrounder)");
                            int type = sc.nextInt();
                            System.out.println("Enter Base Price");
                            double bprice = sc.nextDouble();
                            if(type==1){
                                System.out.println("Enter Innings");
                                int innings = sc.nextInt();
                                System.out.println("Enter Runs");
                                int runs = sc.nextInt();
                                System.out.println("Enter avg");
                                double avg = sc.nextDouble();
                                players[pcount] = new Batsman(name, "Batsman", bprice, pcount+1, innings, runs, avg);
                                pcount++;
                                System.out.println("Player registered successfully.");
                            }
                            else if(type==2){
                                System.out.println("Enter Innings");
                                int innings = sc.nextInt();
                                System.out.println("Enter Wickets");
                                int wickets = sc.nextInt();
                                System.out.println("Enter avg");
                                double avg = sc.nextDouble();
                                players[pcount] = new Bowler(name, "Bowler", bprice, pcount+1, innings, wickets, avg);
                                pcount++;
                                System.out.println("Player registered successfully.");
                            }
                            else if(type==3){
                                System.out.println("Enter Innings");
                                int innings = sc.nextInt();
                                System.out.println("Enter Runs");
                                int runs = sc.nextInt();
                                System.out.println("Enter Batting avg");
                                double batavg = sc.nextDouble();
                                System.out.println("Enter Wickets");
                                int wickets = sc.nextInt();
                                System.out.println("Enter Bowling avg");
                                double bowlavg = sc.nextDouble();
                                players[pcount] = new Allrounder(name, "Allrounder", bprice, pcount+1, innings, runs, batavg, wickets, bowlavg);
                                pcount++;
                                System.out.println("Player registered successfully.");
                            }
                            else{
                                System.out.println("Invalid player type.");
                            }
                        }
                        else{
                            System.out.println("Player limit reached.");
                        }
                    }
                    else{
                        System.out.println("Invalid choice.");
                    }
                    break;
                case 3:
                    for (int i = 0; i < pcount; i++){
                        Player player = players[i];
                        if (player.getSoldTo() == 0) {
                            player.displayDetails();
                            double highestBid = player.getbprice();
                            int highestTeamId = 0;
                            int passCount = 0;
                            while(passCount < teamcount){
                                System.out.println("Current Highest Bid: " + highestBid);
                                System.out.print("Enter Team ID (0 to pass): ");
                                int teamId = sc.nextInt();
                                if(teamId == 0){
                                    passCount++;
                                }
                                else if(teamId > 0 && teamId <= teamcount){
                                    System.out.print("Enter Bid Amount: ");
                                    double bidAmount = sc.nextDouble();
                                    if(bidAmount >= highestBid){
                                        if(teams[teamId-1].getBudget() >= bidAmount){
                                            highestBid = bidAmount;
                                            highestTeamId = teamId;
                                            passCount = 0;
                                            System.out.println("Bid placed by Team " + teamId + "!");
                                        }
                                        else{
                                            System.out.println("Insufficient Budget!");
                                        }
                                    }
                                    else{
                                        System.out.println("Bid Amount is less than Current Highest Bid!");
                                    }
                                }
                                else{
                                    System.out.println("Invalid Team ID.");
                                }
                            }
                            if(highestTeamId != 0){
                                teams[highestTeamId-1].setBudget(teams[highestTeamId-1].getBudget() - highestBid);
                                player.setSoldTo(highestTeamId);
                                player.setSoldAmount(highestBid);
                                System.out.println("Player Sold to Team " + highestTeamId + " for " + highestBid + "!");
                            }
                            else{
                                System.out.println("Player Unsold.");
                            }
                        }
                    }
                    break;
            }
        } while(c != 4);
    }
}
