import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Mood {
    private LocalDate date;
    private LocalTime time;
    private String name;
    private String notes;

    private static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("EEEE, MMM dd, yyyy");
    private static DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("at hh:mm");

    public Mood(String name){
        this.date = LocalDate.now();
        this.time = LocalTime.MIDNIGHT;
        this.name = name;
        this.notes = "";
    }

    public Mood(String name, LocalDate date){
        this.date = date;
        this.time = LocalTime.MIDNIGHT;
        this.name = name;
        this.notes = "";
    }

    public Mood(String name, LocalDate date, LocalTime time){
        this.date = date;
        this.time = time;
        this.name = name;
        this.notes = "";
    }

    public Mood(String name, String notes){
        this.date = LocalDate.now();
        this.time = LocalTime.MIDNIGHT;
        this.name = name;
        this.notes = notes;
    }

    public Mood(String name, LocalDate date, String notes){
        this.date = date;
        this.time = LocalTime.MIDNIGHT;
        this.name = name;
        this.notes = notes;
    }

    public Mood(String name, LocalDate date, LocalTime time, String notes){
        this.date = date;
        this.time = time;
        this.name = name;
        this.notes = notes;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getTime() {
        return time;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setTime(LocalTime time) {
        this.time = time;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String toString() {
        return name + " - " + date.format(dateFormatter) + " " + time.format(timeFormatter) + "\n" + notes;
    }

    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Mood mood = (Mood) obj;
        return date.equals(mood.date) && time.equals(mood.time);
    }

}
