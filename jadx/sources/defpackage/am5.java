package defpackage;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class am5 extends t75 {
    public final MessageDigest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am5(vu0 vu0Var) throws NoSuchAlgorithmException {
        super(vu0Var);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.getClass();
        this.b = messageDigest;
    }

    @Override // defpackage.t75, defpackage.y7b
    public final void i0(z11 z11Var, long j) {
        z11Var.getClass();
        irf.c(z11Var.b, 0L, j);
        fra fraVar = z11Var.a;
        fraVar.getClass();
        long j2 = 0;
        while (j2 < j) {
            int iMin = (int) Math.min(j - j2, fraVar.c - fraVar.b);
            this.b.update(fraVar.a, fraVar.b, iMin);
            j2 += (long) iMin;
            fraVar = fraVar.f;
            fraVar.getClass();
        }
        this.a.i0(z11Var, j);
    }
}
