public class Problema7 {
    public static void main(String[] args) {
        String [] artistas = {"Adele", "Artic Monkeys", "Faraon", "Bruno Mars", "Avicii"};
        System.out.println("Artistas que empiecen con la Letra: A");

        for (String artista : artistas){
            if (artista.startsWith("A")){
                System.out.println(artista);
            }
        }
    }
}
