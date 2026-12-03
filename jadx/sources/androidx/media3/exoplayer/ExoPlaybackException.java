package androidx.media3.exoplayer;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b;
import defpackage.crf;
import defpackage.g8a;
import defpackage.mmc;
import defpackage.mu7;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {
    public final mu7 X;
    public final boolean Y;
    public final int c;
    public final String d;
    public final int e;
    public final b f;
    public final int g;

    /* JADX WARN: Illegal instructions before constructor call */
    public ExoPlaybackException(int i, Throwable th, int i2, String str, int i3, b bVar, int i4, mu7 mu7Var, boolean z) {
        String str2;
        int i5;
        b bVar2;
        String string;
        String str3;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            bVar2 = bVar;
            string = "Source error";
        } else if (i != 1) {
            string = i != 3 ? "Unexpected runtime error" : "Remote error";
            str2 = str;
            i5 = i3;
            bVar2 = bVar;
        } else {
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            bVar2 = bVar;
            sb.append(bVar2);
            sb.append(", format_supported=");
            String str4 = mmc.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_SUBTYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    g8a.p();
                    throw null;
                }
                str3 = "YES";
            }
            sb.append(str3);
            string = sb.toString();
        }
        this(TextUtils.isEmpty(null) ? string : string.concat(": null"), th, i2, i, str2, i5, bVar2, i4, mu7Var, SystemClock.elapsedRealtime(), z);
    }

    public final ExoPlaybackException a(mu7 mu7Var) {
        String message = getMessage();
        String str = mmc.a;
        return new ExoPlaybackException(message, getCause(), this.a, this.c, this.d, this.e, this.f, this.g, mu7Var, this.b, this.Y);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExoPlaybackException(String str, Throwable th, int i, int i2, String str2, int i3, b bVar, int i4, mu7 mu7Var, long j, boolean z) {
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        crf.f(!z || i2 == 1);
        crf.f(th != null || i2 == 3);
        this.c = i2;
        this.d = str2;
        this.e = i3;
        this.f = bVar;
        this.g = i4;
        this.X = mu7Var;
        this.Y = z;
    }

    public ExoPlaybackException(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, null, false);
    }
}
