class Book{
    private String title , author;
     public void setDetails(String t, String a){
        title = t;
        author = a;
    }
    public String getTitle(){
        return title;
    }
    public String getAuthor(){
        return author;
    }
}
class EBook extends Book{
    private double fileSize;

    public void setFileSize(double size){
        fileSize = size;
    }
    public void display(){
        System.out.println(getTitle() + " " +getAuthor() + " " +fileSize);
    }
}
public class Book1{
    public static void main(String[] args) {
        EBook book = new EBook();
        book.setDetails("Java Programming", "James Gosling");
        book.setFileSize(2.6);
        book.display();
    }
}
