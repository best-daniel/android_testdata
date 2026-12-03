package defpackage;

import android.media.AudioAttributes;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ad0 {
    public static final ad0 d = new ad0(0, 1);
    public final int a;
    public final int b;
    public AudioAttributes c;

    static {
        hh3.t(0, 1, 2, 3, 4);
        mmc.C(5);
        mmc.C(6);
    }

    public ad0(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final AudioAttributes a() {
        AudioAttributes audioAttributes = this.c;
        if (audioAttributes != null) {
            return audioAttributes;
        }
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.a).setFlags(0).setUsage(this.b);
        usage.setAllowedCapturePolicy(1);
        usage.setHapticChannelsMuted(true);
        if (Build.VERSION.SDK_INT >= 32) {
            usage.setSpatializationBehavior(0);
            usage.setIsContentSpatialized(false);
        }
        AudioAttributes audioAttributesBuild = usage.build();
        this.c = audioAttributesBuild;
        return audioAttributesBuild;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ad0.class != obj.getClass()) {
            return false;
        }
        ad0 ad0Var = (ad0) obj;
        return this.a == ad0Var.a && this.b == ad0Var.b;
    }

    public final int hashCode() {
        return ((((((527 + this.a) * 961) + this.b) * 31) + 1) * 29791) + 1;
    }
}
