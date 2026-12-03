package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.b;
import defpackage.at7;
import defpackage.ih1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {
    public final String a;
    public final boolean b;
    public final at7 c;
    public final String d;

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaCodecRenderer$DecoderInitializationException(b bVar, MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, boolean z, int i) {
        String str = "Decoder init failed: [" + i + "], " + bVar;
        String str2 = bVar.p;
        StringBuilder sbL = ih1.l("androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_", i < 0 ? "neg_" : "");
        sbL.append(Math.abs(i));
        this(str, mediaCodecUtil$DecoderQueryException, str2, z, null, sbL.toString());
    }

    public MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, at7 at7Var, String str3) {
        super(str, th);
        this.a = str2;
        this.b = z;
        this.c = at7Var;
        this.d = str3;
    }
}
