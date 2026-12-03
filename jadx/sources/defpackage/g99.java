package defpackage;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g99 implements um7 {
    public final e99 a;
    public final int b;

    public g99(e99 e99Var, int i) throws InvalidAlgorithmParameterException {
        this.a = e99Var;
        this.b = i;
        if (i < 10) {
            throw new InvalidAlgorithmParameterException("tag size too small, need at least 10 bytes");
        }
        e99Var.b(new byte[0], i);
    }

    @Override // defpackage.um7
    public final void a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (MessageDigest.isEqual(b(bArr2), bArr)) {
            return;
        }
        s16.m("invalid MAC");
    }

    @Override // defpackage.um7
    public final byte[] b(byte[] bArr) {
        return this.a.b(bArr, this.b);
    }
}
