package util;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.FloatControl;
import javax.sound.sampled.LineEvent;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.SourceDataLine;
import javax.sound.sampled.UnsupportedAudioFileException;

// ===== SOUNDS =====
// Real WAV files are played if they exist. Otherwise a built-in synthesized sound is used,
// so the game is never silent while you are still making your own.
// Put WAV files in  assets/sounds/  (16-bit, mono, 22050 Hz keeps them small). MP3 is not supported.
//
//   #snd_click        sounds/click.wav     any button
//   #snd_correct      sounds/correct.wav   right choice
//   #snd_mistake      sounds/mistake.wav   wrong choice (fast heartbeat)
//   #snd_pain         sounds/aww.wav       the patient's cry on a wrong choice (silent if missing)
//   #snd_win          sounds/win.wav       level completed
//   #snd_fail         sounds/fail.wav      game over
//   #snd_music_menu   sounds/menu.wav      music for the menu screens (loops)
//   #snd_music_level  sounds/level.wav     music for story, gameplay and result screens (loops)
public class SoundPlayer {
    static final boolean SOUND_ON = true; // set to false to mute everything
    private static final float RATE = 22050f;
    private static Clip music;
    private static String musicName;

    // eighth notes, 0 is a rest. Used for the built-in music.
    private static final double[] MENU_NOTES = {
        220, 262, 330, 262, 220, 262, 330, 262,   175, 220, 262, 220, 175, 220, 262, 220,
        262, 330, 392, 330, 262, 330, 392, 330,   196, 247, 294, 247, 196, 247, 294, 247};
    private static final double[] LEVEL_NOTES = {
        110, 110, 0, 110, 117, 0, 110, 0,   110, 110, 0, 110, 124, 0, 110, 0,
        110, 110, 0, 110, 117, 0, 110, 0,   147, 0, 139, 0, 131, 0, 124, 0};

    public static void click()   { play("sounds/click.wav",   () -> synth(sweep(900, 600, 45))); }  // #snd_click
    public static void correct() { play("sounds/correct.wav", () -> synth(sweep(600, 950, 220))); } // #snd_correct
    public static void mistake() { play("sounds/mistake.wav", () -> synth(heartbeat())); }          // #snd_mistake
    public static void pain()    { play("sounds/aww.wav", null); }                                  // #snd_pain
    public static void win()     { play("sounds/win.wav",     () -> synth(notes(new double[]{523, 659, 784, 1047}, 150))); } // #snd_win
    public static void fail()    { play("sounds/fail.wav",    () -> synth(notes(new double[]{392, 330, 262, 196}, 260))); }  // #snd_fail

    public static void musicMenu()  { loop("sounds/menu.wav", MENU_NOTES, 0.27); }   // #snd_music_menu

    public static void musicLevel() { loop("sounds/level.wav", LEVEL_NOTES, 0.25); } // #snd_music_level

    static void stop() {
        if (music != null) {
            music.stop();
            music.close();
        }
        music = null;
        musicName = null;
    }

    // plays a sound file once, or the fallback if the file doesn't exist
    private static void play(String name, Runnable fallback) {
        if (!SOUND_ON) return;
        byte[] data = ImageLoader.bytes(name);
        if (data != null) {
            try {
                final Clip c = AudioSystem.getClip();
                c.open(AudioSystem.getAudioInputStream(new ByteArrayInputStream(data)));
                c.addLineListener(e -> { if (e.getType() == LineEvent.Type.STOP) c.close(); });
                c.start();
                return;
            } catch (IOException | UnsupportedAudioFileException | LineUnavailableException | IllegalArgumentException ex) {
                System.err.println("Could not play " + name + ": " + ex.getMessage());   // the built-in sound is used
            }
        }
        if (fallback != null) fallback.run();
    }

    // loops music. The same music keeps playing if it is already on.
    private static void loop(String name, double[] notes, double step) {
        if (!SOUND_ON) return;
        if (name.equals(musicName) && music != null) return;
        stop();
        try {
            Clip c = AudioSystem.getClip();
            byte[] data = ImageLoader.bytes(name);
            if (data != null) c.open(AudioSystem.getAudioInputStream(new ByteArrayInputStream(data)));
            else {
                byte[] pcm = toBytes(chiptune(notes, step));
                c.open(new AudioFormat(RATE, 16, 1, true, false), pcm, 0, pcm.length);
            }
            try { ((FloatControl) c.getControl(FloatControl.Type.MASTER_GAIN)).setValue(-6f); } catch (IllegalArgumentException ignored) { } // no volume control: keep the normal volume
            c.loop(Clip.LOOP_CONTINUOUSLY);
            music = c;
            musicName = name;
        } catch (IOException | UnsupportedAudioFileException | LineUnavailableException | IllegalArgumentException ex) {
            System.err.println("Could not play music " + name + ": " + ex.getMessage());   // the game continues without it
        }
    }

    // ----- built-in synthesized sounds -----

    private static double[] sweep(double f0, double f1, int ms) {
        int n = (int) (RATE * ms / 1000);
        double[] s = new double[n];
        double ph = 0;
        for (int i = 0; i < n; i++) {
            double t = (double) i / n;
            ph += 2 * Math.PI * (f0 + (f1 - f0) * t) / RATE;
            s[i] = Math.sin(ph) * Math.min(1, Math.min(t * 10, (1 - t) * 4));
        }
        return s;
    }

    private static double[] notes(double[] freqs, int ms) {
        int n = (int) (RATE * ms / 1000);
        double[] s = new double[n * freqs.length];
        for (int k = 0; k < freqs.length; k++) System.arraycopy(sweep(freqs[k], freqs[k], ms), 0, s, k * n, n);
        return s;
    }

    // a fast heartbeat: four "lub-dub" beats
    private static double[] heartbeat() {
        double period = 0.40;
        double[] s = new double[(int) (RATE * (4 * period + 0.2))];
        for (int b = 0; b < 4; b++) {
            thump(s, (int) (RATE * b * period), 1.0, 70);
            thump(s, (int) (RATE * (b * period + 0.15)), 0.7, 60);
        }
        return s;
    }

    private static void thump(double[] s, int start, double amp, double f) {
        int len = (int) (RATE * 0.18);
        for (int i = 0; i < len && start + i < s.length; i++) {
            double t = i / RATE;
            s[start + i] += amp * Math.exp(-t * 28) * (Math.sin(2 * Math.PI * f * t) + 0.5 * Math.sin(2 * Math.PI * f * 2 * t)
                + 0.3 * Math.sin(2 * Math.PI * f * 3 * t));
        }
    }

    // simple retro music: one note per entry
    private static double[] chiptune(double[] notes, double step) {
        int n = (int) (RATE * step);
        double[] s = new double[n * notes.length];
        for (int k = 0; k < notes.length; k++) {
            if (notes[k] <= 0) continue;
            for (int i = 0; i < n; i++) {
                double t = (double) i / n;
                double ph = 2 * Math.PI * notes[k] * i / RATE;
                double wave = 0.5 * Math.signum(Math.sin(ph)) + 0.5 * Math.sin(ph);
                s[k * n + i] = wave * Math.min(1, i / 200.0) * Math.exp(-t * 2.2) * Math.min(1, (1 - t) * 12) * 0.45;
            }
        }
        return s;
    }

    private static byte[] toBytes(double[] s) {
        byte[] b = new byte[s.length * 2];
        for (int i = 0; i < s.length; i++) {
            short x = (short) (Math.max(-1, Math.min(1, s[i] * 0.6)) * Short.MAX_VALUE);
            b[2 * i] = (byte) (x & 0xff);
            b[2 * i + 1] = (byte) ((x >> 8) & 0xff);
        }
        return b;
    }

    private static void synth(final double[] samples) {
        if (!SOUND_ON) return;
        new Thread(() -> {
            try {
                byte[] pcm = toBytes(samples);
                AudioFormat fmt = new AudioFormat(RATE, 16, 1, true, false);
                try (SourceDataLine l = AudioSystem.getSourceDataLine(fmt)) {
                    l.open(fmt);
                    l.start();
                    l.write(pcm, 0, pcm.length);
                    l.drain();
                }
            } catch (LineUnavailableException | IllegalArgumentException ex) {   // no audio device: stay silent
                System.err.println("Could not play sound: " + ex.getMessage());
            }
        }).start();
    }
}
