const EventEmitter = require('events');

class Semaforo extends EventEmitter {
  constructor() {
    super();
    this.stato = 'rosso';
    this.timerId = null;
  }
  
  cambiaColore(nuovoColore) {
    const coloriValidi = ['rosso', 'giallo', 'verde'];
    
    // Validazione del colore
    if (!coloriValidi.includes(nuovoColore)) {
      throw new Error(`Colore non valido: ${nuovoColore}. Scegli tra 'rosso', 'giallo' o 'verde'.`);
    }

    // Se il colore non cambia, non facciamo nulla
    if (this.stato === nuovoColore) return;
    
    const vecchioStato = this.stato;
    this.stato = nuovoColore;
    
    // Evento generale di cambio colore
    this.emit('cambio-colore', { vecchioStato, nuovoStato: this.stato });
    
    // Eventi specifici per colore
    this.emit(this.stato);
  }
  
  avviaSequenza() {
    const sequenza = ['verde', 'giallo', 'rosso'];
    let indice = 0;

    // Cambia subito al primo colore della sequenza
    this.cambiaColore(sequenza[indice]);

    this.timerId = setInterval(() => {
      indice = (indice + 1) % sequenza.length;
      this.cambiaColore(sequenza[indice]);
    }, 3000);
  }

  fermaSequenza() {
    if (this.timerId) {
      clearInterval(this.timerId);
      this.timerId = null;
    }
  }
}

// Crea istanza
const semaforo = new Semaforo();

// Listener per il primo cambio in assoluto (once)
semaforo.once('cambio-colore', ({ vecchioStato, nuovoStato }) => {
  console.log(`[PRIMO CAMBIO] Il semaforo è passato da ${vecchioStato} a ${nuovoStato}`);
});

// Listener per ogni cambio colore
let contatoreCambi = 0;
semaforo.on('cambio-colore', ({ vecchioStato, nuovoStato }) => {
  contatoreCambi++;
  console.log(`[Cambio #${contatoreCambi}] ${vecchioStato.toUpperCase()} -> ${nuovoStato.toUpperCase()}`);
});

// Listener specifico per 'rosso'
semaforo.on('rosso', () => {
  console.log('STOP! Il semaforo rosso.');
});

// Listener specifici opzionali per gli altri colori
semaforo.on('verde', () => console.log('VIA!'));
semaforo.on('giallo', () => console.log('ATTENZIONE!'));

// Avvia la sequenza automatica (verde -> giallo -> rosso ogni 3 secondi)
semaforo.avviaSequenza();
