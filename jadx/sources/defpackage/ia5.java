package defpackage;

import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class ia5 extends l implements Destroyable {
    public final byte[] c;
    public volatile boolean d;

    public ia5(ha5 ha5Var, byte[] bArr) {
        super((Object) ha5Var, true);
        int length = bArr.length;
        boolean z = ha5Var.c;
        int i = ha5Var.a;
        int i2 = (ha5Var.b * 64) / 8;
        if (length == (16 * i) + i2 + ((i * 128) / 8) + 16 + i2) {
            this.c = hrd.e(bArr);
        } else {
            oq3.n("'privateKey' has invalid length");
            throw null;
        }
    }

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        if (!this.d) {
            this.d = true;
            hrd.d(this.c);
        }
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.d;
    }
}
