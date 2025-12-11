package org.example;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;


public class Main {
    public static Integer szukanieOdLewej(String lancuch) {
        for (int i = 0; i < lancuch.length(); i++) {
            char c = lancuch.charAt(i);

            switch(c) {
                case '1':
                    return 1;
                case '2':
                    return 2;
                case '3':
                    return 3;
                case '4':
                    return 4;
                case '5':
                    return 5;
                case '6':
                    return 6;
                case '7':
                    return 7;
                case '8':
                    return 8;
                case '9':
                    return 9;
            }
        }
        return 0;
    }

    public static Integer szukanieOdPrawej(String lancuch) {
        for (int i = lancuch.length() - 1; i >= 0; i--) {
            char c = lancuch.charAt(i);

            switch(c) {
                case '1':
                    return 1;
                case '2':
                    return 2;
                case '3':
                    return 3;
                case '4':
                    return 4;
                case '5':
                    return 5;
                case '6':
                    return 6;
                case '7':
                    return 7;
                case '8':
                    return 8;
                case '9':
                    return 9;
            }
        }
        return 0;
    }

    public static Integer utworzLiczbe(Integer dziesiatek, Integer jednosci) {
        Integer wynik = 0;
        wynik = wynik + (dziesiatek * 10);
        wynik +=jednosci;
        return wynik;
    }

    public static Integer podsumuj(String nazwaPliku) {
        int suma = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(nazwaPliku))) {
            String linia;
            while ((linia = br.readLine()) != null) {
                int dziesiatek = szukanieOdLewej(linia);
                int jednosci = szukanieOdPrawej(linia);
                int liczba = utworzLiczbe(dziesiatek, jednosci);
                suma += liczba;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return suma;
    }

    public static void main(String[] args) {
        System.out.println(szukanieOdLewej("1abc2"));
        System.out.println(szukanieOdPrawej("1abc2"));
        System.out.println(utworzLiczbe(szukanieOdLewej("1abc2"), szukanieOdPrawej("1abc2")));

        int suma = podsumuj("2023_1_input.txt");
        System.out.println(suma);
    }

}