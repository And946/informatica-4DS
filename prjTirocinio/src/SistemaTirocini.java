import java.util.Scanner;

public class SistemaTirocini {
    private Azienda[] aziende;
    private Studente[] studenti;

    public SistemaTirocini() {
        this.aziende = new Azienda[20];
        this.studenti = new Studente[100];
    }

    public void aggStud(Studente s) {
        int i = 0;
        boolean cond = true;
        while (i < studenti.length && cond) {
            if (studenti[i] == null) {
                studenti[i] = new Studente(s);
                cond = false;
            }
            ++i;
        }
    }

    public void aggAzienda(Azienda a) {
        for (int i = 0; i < aziende.length; i++) {
            if (aziende[i] == null) {
                aziende[i] = a;
                break;
            }
        }
    }

    public void visualizzaAziende() {
        System.out.println("Elenco Aziende registrate:");
        for (int i = 0; i < aziende.length; i++) {
            if (aziende[i] != null) {
                System.out.println("[" + i + "] " + aziende[i].getNome());
            }
        }
    }

    // + visualizzaAzienda(int iAz)
    public void visualizzaAzienda(int iAz) {
        if (iAz >= 0 && iAz < aziende.length && aziende[iAz] != null) {
            aziende[iAz].toString();
        } else {
            System.out.println("Indice azienda non valido.");
        }
    }

    // + abbinaTirocinio()
    // Visto che nell'UML non ha parametri, chiediamo gli indici in input (o puoi passarli come parametri)
    public void abbinaTirocinio() {
        Scanner input = new Scanner(System.in);

        // 1. Scelta dello studente
        System.out.println("Seleziona l'indice dello studente:");
        for (int i = 0; i < studenti.length; i++) {
            if (studenti[i] != null) {
                System.out.println("[" + i + "] Studente " + i); // o studenti[i].getNome()
            }
        }
        int iStud = input.nextInt();

        // 2. Scelta dell'azienda
        visualizzaAziende();
        System.out.println("Seleziona l'indice dell'azienda:");
        int iAz = input.nextInt();

        // 3. Scelta del tirocinio offerto da quell'azienda
        visualizzaAzienda(iAz);
        System.out.println("Seleziona l'indice del tirocinio da abbinare:");
        int iTir = input.nextInt();

        // 4. Inserimento ore svolte dallo studente
        System.out.println("Inserisci il numero di ore svolte dallo studente:");
        int oreSvolte = input.nextInt();

        // Recupero l'offerta dall'azienda e creo la copia personale nello studente
        if (studenti[iStud] != null && aziende[iAz] != null) {
            Tirocinio offerta = aziende[iAz].getTirocinio(iTir);
            if (offerta != null) {
                studenti[iStud].aggTirocinioSv(offerta, oreSvolte);
                System.out.println("Tirocinio abbinato con successo!");
            }
        }
    }

    /*
     * ALTERNATIVA PIÙ VELOCE PER I COMPITI IN CLASSE:
     * Se non vuoi usare lo Scanner dentro abbinaTirocinio(), puoi passare
     * direttamente gli indici (o gli oggetti) tra le parentesi:
     */
    public void abbinaTirocinio(int iStud, int iAz, int iTir, int oreSvolte) {
        if (studenti[iStud] != null && aziende[iAz] != null) {
            Tirocinio offerta = aziende[iAz].getTirocinio(iTir);
            if (offerta != null) {
                studenti[iStud].aggTirocinioSv(offerta, oreSvolte);
            }
        }
    }
}