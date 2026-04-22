public class Book{
    private String title;
    private String author;
    private int year;
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;


    }
    public void displayInfo(){
        System.out.println("Книга: " + title + " автор: " + author + " года выпуска: " + year);

    }
    public int getYear(){
        return year;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;

    }
    public void setAuthor(String title){
        this.title = title;

    }
    public void setYear(String author){
        this.author = author;

    }
    public void setYear(int year){
        this.year = year;
    }

}
