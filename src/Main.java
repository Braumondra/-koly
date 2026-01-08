
void main() {
    //Hodnocení testu
    List<Integer> results = List.of(45, 78, 92, 60, 30, 89, 100, 55);
    //větší než
    results.stream().filter(n -> n >90).forEach(System.out::println);
    //průměr
    double avg=results.stream().mapToInt(n -> n).average().orElse(0);
    System.out.println(avg);
    //Podmínka podle známek
    List<String> slovniHodnoceni = results.stream().map(r -> {String hodnoceni;
                if (r < 50) hodnoceni = "nedostatečně";
                else if (r < 65) hodnoceni = "dostatečně";
                else if (r < 80) hodnoceni = "dobře";
                else if (r < 90) hodnoceni = "chvalitebně";
                else hodnoceni = "výborně";
                return hodnoceni + " - " + r;
            })
            .toList();
    System.out.println(slovniHodnoceni);

    // Textová transformace
    String text = "Stream API v jazyce Java je mocný nástroj.";
//  (a) Rozděl text do slov a vypiš jen ta, která mají délku alespoň 5 znaků.
    Arrays.stream(text.split(" ")).filter(n->n.length()>=5).forEach(System.out::println);
    //Délka slova
    Arrays.stream(text.split(" ")).map(n->n.length()).toList().forEach(System.out::println);
    //Vytvoř nový seznam slov, kde budou všechna písmena převedena na velká a od-
    //straněna slova kratší než 4 znaky.
    Arrays.stream(text.split(" ")).map(n->n.toUpperCase()).filter(n->n.length()>4).toList().forEach(System.out::println);

    //Úloha 3. Telefonní seznam
    List<String> entries = List.of("Anna:1234", "Petr:6789", "Karel:1357", "Anna:4321");
    entries.stream().map(n ->n.split(":")[0]).distinct().forEach(System.out::println);

    //Vytvoř mapu, kde klíčem bude jméno a hodnotou seznam jeho čísel.
    Map<String, List<String>> mapa = entries.stream()
            .map(e -> e.split(":"))
            .collect(Collectors.groupingBy(
                    arr -> arr[0],                          // klíč = jméno
                    Collectors.mapping(arr -> arr[1],       // hodnota = číslo
                            Collectors.toList())
            ));
    mapa.forEach((jmeno, cisla) -> System.out.println(jmeno + " -> " + cisla));

    //Spočítej, kolik různých lidí je v seznamu.,
    long a=entries.stream().map(n ->n.split(":")[0]).distinct().count();
    System.out.println(a);
    //Úloha 4. Práce s Optional
    List<Integer> numbers = List.of(7, 2, 9, 4, 10, 3);
    Optional<Integer> min = numbers.stream().filter(n->n>5).filter(n->n%2==0).findFirst();
    //dvojnásobek
    min.map(n -> n * 2) .ifPresentOrElse( System.out::println, () -> System.out.println("nenalezeno") );
    System.out.println(min);

    //Úloha 5. Objekty: knihy v knihovně

    List<Book> books = List.of(
            new Book("Java základy", 300),
            new Book("Stream API", 180),
            new Book("Algoritmy", 450),
            new Book("Testování", 220)
    );

    //(a) Vypiš názvy všech knih s více než 200 stranami, seřazené podle počtu stran sestupně.
    books.stream().filter(b->b.getPages()>200).sorted(Comparator.comparing(Book::getPages)).map(Book::getTitle).forEach(System.out::println);
    //Spočítej průměrný počet stran všech knih.
    double average=books.stream().mapToInt(Book::getPages).average().orElse(0);
    System.out.println(average);

}
