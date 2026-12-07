package org.webrtc.audio;

import java.nio.ByteBuffer;

/**
 * RecGram: отвод звука звонка для записи (org.recgram.rec.CallRecorder) и голосового
 * предупреждения (VoiceNotice). Модуль WebRTC не видит классов приложения, поэтому
 * приложение регистрирует здесь слушателя (CallAudioDevice.createJavaModule).
 *
 * Слушатель вызывается в звуковых потоках WebRTC с буфером PCM 16 бит и может менять его
 * на месте: микрофон — до отправки собеседнику, собеседник — до вывода в динамик.
 */
public final class RecGramAudioTap {

    public interface Listener {
        void onMic(ByteBuffer buf, int bytes, int sampleRate, int channels);

        void onPlayout(ByteBuffer buf, int bytes, int sampleRate, int channels);
    }

    public static volatile Listener listener;

    private RecGramAudioTap() {
    }

    static void mic(ByteBuffer buf, int bytes, int sampleRate, int channels) {
        final Listener l = listener;
        if (l != null) {
            l.onMic(buf, bytes, sampleRate, channels);
        }
    }

    static void playout(ByteBuffer buf, int bytes, int sampleRate, int channels) {
        final Listener l = listener;
        if (l != null) {
            l.onPlayout(buf, bytes, sampleRate, channels);
        }
    }
}
