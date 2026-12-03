package defpackage;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class cn3 extends q0 {
    public final byte[] a;

    public cn3(byte[] bArr) {
        this.a = bArr;
    }

    @Override // defpackage.q0, defpackage.i0
    public final int hashCode() {
        return hrd.n(this.a);
    }

    @Override // defpackage.q0
    public final boolean l(q0 q0Var) {
        if (q0Var instanceof cn3) {
            return Arrays.equals(this.a, ((cn3) q0Var).a);
        }
        return false;
    }

    @Override // defpackage.q0
    public final void n(pm7 pm7Var, boolean z) throws IOException {
        pm7Var.e0(20, z, this.a);
    }

    @Override // defpackage.q0
    public final boolean o() {
        return false;
    }

    @Override // defpackage.q0
    public final int q(boolean z) {
        return pm7.S(this.a.length, z);
    }

    public final String toString() {
        return pob.a(this.a);
    }
}
