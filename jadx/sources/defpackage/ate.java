package defpackage;

import com.google.android.gms.internal.play_billing.zzfv;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ate extends wse {
    public final byte[] c;

    public ate(byte[] bArr) {
        this.c = bArr;
    }

    @Override // defpackage.wse
    public final byte a(int i) {
        return this.c[i];
    }

    @Override // defpackage.wse
    public final int c(int i, int i2) {
        return uxe.a(i, this.c, 0, i2);
    }

    @Override // defpackage.wse
    public final int f() {
        return this.c.length;
    }

    @Override // defpackage.wse
    public final wse h(int i, int i2) {
        byte[] bArr = this.c;
        int iN = wse.n(0, i2, bArr.length);
        return iN == 0 ? wse.b : new qse(bArr, 0, iN);
    }

    @Override // defpackage.wse
    public final void i(byte[] bArr, int i) {
        System.arraycopy(this.c, 0, bArr, 0, i);
    }

    @Override // defpackage.wse
    public final void j(w0 w0Var) throws zzfv {
        byte[] bArr = this.c;
        w0Var.d0(bArr, 0, bArr.length);
    }

    @Override // defpackage.wse
    public final boolean l(wse wseVar) {
        boolean z = wseVar instanceof ate;
        byte[] bArr = this.c;
        if (z) {
            return Arrays.equals(bArr, ((ate) wseVar).c);
        }
        boolean z2 = wseVar instanceof qse;
        if (!z2) {
            return wseVar.l(this);
        }
        qse qseVar = (qse) wseVar;
        int i = qseVar.e;
        int length = bArr.length;
        if (length > i) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > i) {
            oq3.n(qq6.h("Ran off end of other: 0, ", length, i, ", "));
            return false;
        }
        if (z) {
            return wse.p(0, 0, length, bArr, ((ate) wseVar).c);
        }
        if (!z2) {
            return wseVar.h(0, length).equals(h(0, length));
        }
        return wse.p(0, qseVar.d, length, bArr, qseVar.c);
    }
}
