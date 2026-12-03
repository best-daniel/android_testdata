package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gs4 extends zec {
    public zec a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ v7 c;
    public final /* synthetic */ jfc d;
    public final /* synthetic */ hs4 e;

    public gs4(hs4 hs4Var, boolean z, boolean z2, v7 v7Var, jfc jfcVar) {
        this.e = hs4Var;
        this.b = z;
        this.c = v7Var;
        this.d = jfcVar;
    }

    @Override // defpackage.zec
    public final Object a(so6 so6Var) throws IOException {
        if (this.b) {
            so6Var.C0();
            return null;
        }
        zec zecVarZ = this.a;
        if (zecVarZ == null) {
            zecVarZ = this.c.z(this.e, this.d);
            this.a = zecVarZ;
        }
        return zecVarZ.a(so6Var);
    }
}
