public class Player {
    private String firstname;
    private String lastname;
    private int score;
    // Konstruktor
    public Player(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.score = 0;
    }
    // Getters
    public String getFirstname() { return firstname; }
    public String getLastname() { return lastname; }
    public int getScore() { return score; }
    // Lägg till poäng
    public void addToScore(int value) {
        score += value;
    }
    // Återställ poäng
    public void resetScore() {
        score = 0;
    }
    // Fullständigt namn
    public String getFullName() {
        return firstname + " " + lastname;
    }
}
