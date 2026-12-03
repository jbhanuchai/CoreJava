package Interfaces.q09;

interface Searchable {
    boolean search(String keyword);
}
class Document implements Searchable {
    private String text = "Java is a programming language";
    public boolean search(String keyword) { return text.contains(keyword); }
}
class WebPage implements Searchable {
    private String content = "Welcome to Java tutorials";
    public boolean search(String keyword) { return content.toLowerCase().contains(keyword.toLowerCase()); }
}
public class Q09_Searchable {
    public static void main(String[] args) {
        Searchable document = new Document();
        Searchable webPage = new WebPage();
        System.out.println("Document: " + document.search("Java"));
        System.out.println("Web page: " + webPage.search("java"));
    }
}
