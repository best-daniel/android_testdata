package defpackage;

import kotlin.UByteArray;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ggc extends n99 {
    public static final ggc c = new ggc(hgc.a);

    @Override // defpackage.a2
    public final int d(Object obj) {
        return ((UByteArray) obj).a.length;
    }

    @Override // defpackage.gv2, defpackage.a2
    public final void f(k53 k53Var, int i, Object obj) {
        fgc fgcVar = (fgc) obj;
        fgcVar.getClass();
        byte B = k53Var.e(this.b, i).B();
        fgcVar.b(fgcVar.d() + 1);
        byte[] bArr = fgcVar.a;
        int i2 = fgcVar.b;
        fgcVar.b = i2 + 1;
        bArr[i2] = B;
    }

    @Override // defpackage.a2
    public final Object g(Object obj) {
        byte[] bArr = ((UByteArray) obj).a;
        fgc fgcVar = new fgc();
        fgcVar.a = bArr;
        fgcVar.b = bArr.length;
        fgcVar.b(10);
        return fgcVar;
    }

    @Override // defpackage.n99
    public final Object j() {
        return new UByteArray(new byte[0]);
    }

    @Override // defpackage.n99
    public final void k(l53 l53Var, Object obj, int i) {
        byte[] bArr = ((UByteArray) obj).a;
        l53Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            l53Var.C(this.b, i2).i(bArr[i2]);
        }
    }
}
