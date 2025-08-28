package org.hhnet.engine.audio;

import javax.sound.sampled.*;
import java.io.*;

public final class Audio {
    public static Clip loadWav(InputStream in) throws Exception {
        try (BufferedInputStream b = new BufferedInputStream(in)) {
            AudioInputStream ais = AudioSystem.getAudioInputStream(b);
            Clip clip = AudioSystem.getClip();
            clip.open(ais);
            return clip;
        }
    }
}
