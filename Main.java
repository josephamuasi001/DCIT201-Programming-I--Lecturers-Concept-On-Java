public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("My book", 
            "James Luaom",
            "1726738732828",
            88,
            90
        );
        // book1.setTitle("My first copy book"); OR
        String title = "My first title";
        book1.setTitle(title);
        book1.setAuthor("James Luaom");
        book1.setIsbn("198298272891");
        book1.setPageCount(66);
        book1.setPrice(250.50);

        Book book2 = new Book("Book name 2",
                "Yebioa Luaom",
                "88782712891",
                12,
                232
            );


        System.out.println(book1.getFullDetails());
        System.out.println(book2.getFullDetails());


    }
}
