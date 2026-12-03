package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bmb implements kp3 {
    public final kp3 a;
    public long b;
    public Uri c;
    public Map d;

    public bmb(kp3 kp3Var) {
        kp3Var.getClass();
        this.a = kp3Var;
        this.c = Uri.EMPTY;
        this.d = Collections.EMPTY_MAP;
    }

    @Override // defpackage.kp3
    public final void A(ds3 ds3Var) {
        ds3Var.getClass();
        this.a.A(ds3Var);
    }

    @Override // defpackage.kp3
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.kp3
    public final long f(np3 np3Var) {
        kp3 kp3Var = this.a;
        this.c = np3Var.a;
        this.d = Collections.EMPTY_MAP;
        try {
            return kp3Var.f(np3Var);
        } finally {
            Uri uriZ = kp3Var.z();
            if (uriZ != null) {
                this.c = uriZ;
            }
            this.d = kp3Var.r();
        }
    }

    @Override // defpackage.kp3
    public final Map r() {
        return this.a.r();
    }

    @Override // defpackage.cp3
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.a.read(bArr, i, i2);
        if (i3 != -1) {
            this.b += (long) i3;
        }
        return i3;
    }

    @Override // defpackage.kp3
    public final Uri z() {
        return this.a.z();
    }
}
