package com.exercise;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Scanner input = new Scanner(System.in);
        int scelta = 0;
        String titolo;
        String autore;
        int durata = -1;

        do {
            System.out.println("Gestisci la tua playlist:");
            System.out.println("    1. Aggiungi canzone in coda");
            System.out.println("    2. Aggiungi una canzone dopo la prima");
            System.out.println("    3. Rimuovi una canzone inserendo il titolo");
            System.out.println("    4. Inserisci una canzone della playlist in testa inserendo il titolo");
            System.out.println("    5. Inserisci in testa una canzone casuale");
            System.out.println("    6. Stampa la durata totale della playlist");
            System.out.println("    7. Stampa la playlist per titolo");
            System.out.println("    8. Stampa la playlist per durata");
            do {
                scelta = Integer.parseInt(input.nextLine());
            } while(scelta < 0 || scelta > 8);

            System.out.println();

            switch (scelta) {
                case 1:
                    System.out.println("Inserire il titolo");
                    titolo = input.nextLine();
                    System.out.println("Inserire l'autore");
                    autore = input.nextLine();
                    boolean valido = false;
                    while ( ! valido ) {
                        try {
                            System.out.println("Inserire la durata");
                            durata = Integer.parseInt(input.nextLine());
                            if ( durata > 0 )
                                valido = true;
                        } catch(Exception e) {
                            System.out.println("Inserire un dato numerico intero");
                        }
                    } 
                    playlist.addSong(titolo, autore, durata);
                    break;
            
                case 2:
                    System.out.println("Inserire il titolo");
                    titolo = input.nextLine();
                    System.out.println("Inserire l'autore");
                    autore = input.nextLine();
                    do {
                        System.out.println("Inserire la durata");
                        durata = Integer.parseInt(input.nextLine());
                    } while(durata < 0);

                    playlist.playNext(titolo, autore, durata);
                    break;

                case 3:
                    System.out.println("Inserire il titolo");
                    titolo = input.nextLine();
                    if(playlist.removeSong(titolo)) {
                        System.out.println("Canzone rimossa con successo");
                    } else {
                        System.out.println("Errore: canzone non trovata");
                    }
                    break;

                case 4:
                    System.out.println("Inserire il titolo");
                    titolo = input.nextLine();
                    playlist.moveToTop(titolo);
                    break;

                case 5:
                    playlist.shuffle();
                    break;

                case 6:
                    System.out.println(playlist.getTotalDuration());
                    break;

                case 7:
                    playlist.printPlaylist();
                    break;

                case 8:
                    playlist.printPlaylistByDuration();
                    break;

                default:
                    break;
            }
        } while(scelta != 0);
        
        input.close();
    }
}
