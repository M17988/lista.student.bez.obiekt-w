import java.util.Scanner;
import java.util.ArrayList;

public class Main {
  public static void main(String[] args) {
    System.out.println("Hello world!");
    
    Scanner wczytywanie = new Scanner(System.in);
    
    ArrayList<String> lista_studentow = new ArrayList<String>();
    
    while(true){
      System.out.println("Możliwe opcję: ");
      System.out.println("1. Dodaj studenta");
      System.out.println("2. Wyświetl wszystkich studentów");
      System.out.println("0. Wyjdź z programu");
      System.out.print("Wybierz opcję: ");
      
      int wybor = wczytywanie.nextInt();
      wczytywanie.nextLine(); // CZYSZCZENIE BUFORA (bardzo ważne!)
      
      switch(wybor){
          case 1:
          String imie_studenta = " ";
          while (true) {
            System.out.print("Podaj imię studenta: ");
            imie_studenta = wczytywanie.nextLine();

            if (imie_studenta.isBlank()) {
                System.out.println("Nie możesz zostawić pustego pola!");
            } else if (!imie_studenta.matches("[a-zA-ZĄ-ź]+")) {
                System.out.println("Użyłeś niedozwolonych znaków (cyfr lub symboli)!");
            }
            else {
              lista_studentow.add(imie_studenta);
              System.out.println("Dodano studenta: " + imie_studenta);
              break;
          }
          }
            break;
          case 2:
            System.out.println("Lista studentów: ");
          if (lista_studentow.isEmpty()){
            System.out.println("Lista jest pusta!");
          }
          else{
            for(int i=0; i<lista_studentow.size(); i++){
              System.out.println((i+1) + ". " + lista_studentow.get(i));
            }
          }
            break;
          case 0:
            System.out.println("Wychodzę z programu.");
            wczytywanie.close();
            return;
          default:
            System.out.println("Nieprawidłowy wybór, spróbuj ponownie.");
      }
  }
}
}