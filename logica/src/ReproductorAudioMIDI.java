package src;

import javax.sound.midi.*;

public class ReproductorAudioMIDI {
    private static final int VELOCIDAD = 100;
    private static final int[] NOTAS_MIDI = {60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71};
    private static Synthesizer synth;
    private static MidiChannel piano;

    public static void iniciarMelodia() {
        try {
            synth = MidiSystem.getSynthesizer();
            synth.open();
            piano = synth.getChannels()[0];
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void reproducirNota(NotaMusical notaMusical) {
        try {
            int notaMidi = NOTAS_MIDI[notaMusical.getNota().ordinal()] + (notaMusical.getOctava() - 4) * 12;
            int duracion = obtenerDuracion(notaMusical.getFigura());
            piano.noteOn(notaMidi, VELOCIDAD);
            Thread.sleep(duracion);
            piano.noteOff(notaMidi);
        } catch (Exception e) { e.printStackTrace(); }
    }

    public static void finalizarMelodia() { synth.close(); }

    private static int obtenerDuracion(Figura figura) {
        switch (figura) {
            case REDONDA: return 2000;
            case BLANCA: return 1000;
            case NEGRA: return 500;
            case CORCHEA: return 250;
            default: return 500;
        }
    }
}