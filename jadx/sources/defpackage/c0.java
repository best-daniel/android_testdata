package defpackage;

import java.io.IOException;
import java.math.BigInteger;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends q0 {
    public static final c0[] b = new c0[16];
    public final byte[] a;

    public c0(byte[] bArr) {
        if (g0.C(bArr)) {
            oq3.n("malformed enumerated");
            throw null;
        }
        int i = 0;
        if ((bArr[0] & 128) != 0) {
            oq3.n("enumerated must be non-negative");
            throw null;
        }
        this.a = bArr;
        int length = bArr.length - 1;
        while (i < length) {
            byte b2 = bArr[i];
            i++;
            if (b2 != (bArr[i] >> 7)) {
                return;
            }
        }
    }

    public static c0 v(ey3 ey3Var) throws IOException {
        int iC = ey3Var.c();
        if (iC > 1) {
            return new c0(ey3Var.h());
        }
        if (iC == 0) {
            oq3.n("ENUMERATED has zero length");
            return null;
        }
        int i = ey3Var.read();
        if (i >= 16) {
            return new c0(i);
        }
        c0[] c0VarArr = b;
        c0 c0Var = c0VarArr[i];
        if (c0Var != null) {
            return c0Var;
        }
        c0 c0Var2 = new c0(i);
        c0VarArr[i] = c0Var2;
        return c0Var2;
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return hrd.n(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof c0) {
            return Arrays.equals(this.a, ((c0) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        pm7Var.e0(10, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return pm7.S(this.a.length, z);
    }

    public c0(int i) {
        if (i >= 0) {
            this.a = BigInteger.valueOf(i).toByteArray();
        } else {
            oq3.n("enumerated must be non-negative");
            throw null;
        }
    }
}
