// Online Java Compiler
// Use this editor to write, compile and run your Java code online

import java.util.*;

class Main {
    // Vocales en lowercase, lista de las vocales
    static HashSet<Character> vowels = new HashSet<>();
    
    // Usamos un hashset para 
    public static void getVowels() {
        // Inicializamos el hashset
        vowels.add('a');
        vowels.add('e');
        vowels.add('i');
        vowels.add('o');
        vowels.add('u');
    }
    
    public static int countVowels(String text) {
        // Variable de control vowel count
        int vowelCount = 0; 
        for(int i = 0; i < text.length(); i++) {
            // Char c
            Character c = text.charAt(i);
            // Vowels
            
            // Ciclamos por cada caracter en vowels
            // Usamos un HashSet bombazo porque es mas rapido yknow???
            if(vowels.contains(Character.toLowerCase(c))) vowelCount++;
        }
        // Retornamos vowel count
        return vowelCount;
    }
    
    public static void main(String[] args) {
        // Inicializamos el hashset
        getVowels();
        // Crear un scanner
        Scanner sc = new Scanner(System.in);
        // Obtener el string
        System.out.printf("Ingrese el texto: ");
        String text = sc.nextLine();
        
        System.out.printf("La cantidad de vocales en el texto \"%s\" es %d", text, countVowels(text));
    }
}
