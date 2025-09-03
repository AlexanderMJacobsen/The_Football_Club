package Player_P;

public class MemberPlayer {

    int memberID;
    String firstName;
    String lastName;
    int age;
    String team; //1st or 2nd string (this refers to whether a player is on the 1st or 2nd team)

    public MemberPlayer(int memberID, String firstName, String lastName, int age, String team) {
        this.memberID = memberID;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.team = team;
    }

    public int getMemberID(){
        return this.memberID;
    }

    public int setMemberID(int newID) {
        return this.memberID = newID;
    }

    public String getFirstName() {
        return this.firstName;
    }
    public String setFirstName(String firstName) {
        return this.firstName = firstName;
    }
    public String getLastName() {
        return this.lastName;
    }
    public String setLastName(String lastName) {
        return this.lastName = lastName;
    }
    public int getAge() {
        return this.age;
    }
    public int setAge(int age) {
        return this.age = age;
    }
    public String getTeam() {
        return this.team;
    }
    public String setTeam(String team) {
        return this.team = team;
    }

    public String toString() {
        return
        "Member ID: " + this.memberID + "\n" +
        "First Name: " + this.firstName +"\n" +
        "Last name: " + this.lastName +"\n" +
        "Age : " + this.age +"\n" +
        "String: " + this.team;
    }

}
