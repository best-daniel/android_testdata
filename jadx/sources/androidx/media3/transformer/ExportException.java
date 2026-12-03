package androidx.media3.transformer;

import android.os.SystemClock;
import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import defpackage.hh3;
import defpackage.jt2;
import defpackage.r56;
import defpackage.tp9;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExportException extends Exception {
    public static final tp9 b;
    public final int a;

    static {
        tp9 tp9Var;
        r56 r56Var = new r56(4);
        r56Var.R(1001, "ERROR_CODE_FAILED_RUNTIME_CHECK");
        r56Var.R(2000, "ERROR_CODE_IO_UNSPECIFIED");
        r56Var.R(2001, "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED");
        r56Var.R(2002, "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT");
        r56Var.R(2003, "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE");
        r56Var.R(2004, "ERROR_CODE_IO_BAD_HTTP_STATUS");
        r56Var.R(2005, "ERROR_CODE_IO_FILE_NOT_FOUND");
        r56Var.R(2006, "ERROR_CODE_IO_NO_PERMISSION");
        r56Var.R(2007, "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED");
        r56Var.R(2008, "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE");
        r56Var.R(3001, "ERROR_CODE_DECODER_INIT_FAILED");
        r56Var.R(3002, "ERROR_CODE_DECODING_FAILED");
        r56Var.R(3003, "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED");
        r56Var.R(4001, "ERROR_CODE_ENCODER_INIT_FAILED");
        r56Var.R(4002, "ERROR_CODE_ENCODING_FAILED");
        r56Var.R(4003, "ERROR_CODE_ENCODING_FORMAT_UNSUPPORTED");
        r56Var.R(5001, "ERROR_CODE_VIDEO_FRAME_PROCESSING_FAILED");
        r56Var.R(6001, "ERROR_CODE_AUDIO_PROCESSING_FAILED");
        r56Var.R(7001, "ERROR_CODE_MUXING_FAILED");
        r56Var.R(7002, "ERROR_CODE_MUXING_TIMEOUT");
        r56Var.R(7003, "ERROR_CODE_MUXING_APPEND");
        if (r56Var.b == 0) {
            tp9Var = tp9.Y;
        } else {
            tp9Var = new tp9(r56Var.b, (Object[]) r56Var.c);
        }
        b = tp9Var;
    }

    public ExportException(String str, Throwable th, int i, int i2) {
        super(str, th);
        this.a = i;
        SystemClock.elapsedRealtime();
    }

    public static ExportException a(Throwable th, int i) {
        return new ExportException("Asset loader error", th, i, 0);
    }

    public static ExportException b(AudioProcessor$UnhandledAudioFormatException audioProcessor$UnhandledAudioFormatException, String str) {
        StringBuilder sbR = hh3.r("Audio error: ", str, ", audioFormat=");
        sbR.append(audioProcessor$UnhandledAudioFormatException.a);
        return new ExportException(sbR.toString(), audioProcessor$UnhandledAudioFormatException, 6001, 0);
    }

    public static ExportException c(Exception exc, int i, jt2 jt2Var) {
        return new ExportException("Codec exception: " + jt2Var, exc, i, 0);
    }

    public static ExportException d(Exception exc) {
        return exc instanceof RuntimeException ? new ExportException("Unexpected runtime error", exc, 1001, 0) : new ExportException("Unexpected error", exc, 1000, 0);
    }
}
