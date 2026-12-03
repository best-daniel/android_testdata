package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bhc extends n99 {
    public static final bhc c = new bhc(chc.a);

    @Override // defpackage.a2
    public final int d(Object obj) {
        return ((zgc) obj).a.length;
    }

    @Override // defpackage.gv2, defpackage.a2
    public final void f(k53 k53Var, int i, Object obj) {
        ahc ahcVar = (ahc) obj;
        ahcVar.getClass();
        short sC = k53Var.e(this.b, i).C();
        ahcVar.b(ahcVar.d() + 1);
        short[] sArr = ahcVar.a;
        int i2 = ahcVar.b;
        ahcVar.b = i2 + 1;
        sArr[i2] = sC;
    }

    @Override // defpackage.a2
    public final Object g(Object obj) {
        short[] sArr = ((zgc) obj).a;
        ahc ahcVar = new ahc();
        ahcVar.a = sArr;
        ahcVar.b = sArr.length;
        ahcVar.b(10);
        return ahcVar;
    }

    @Override // defpackage.n99
    public final Object j() {
        return new zgc(new short[0]);
    }

    @Override // defpackage.n99
    public final void k(l53 l53Var, Object obj, int i) {
        short[] sArr = ((zgc) obj).a;
        l53Var.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            l53Var.C(this.b, i2).g(sArr[i2]);
        }
    }
}
