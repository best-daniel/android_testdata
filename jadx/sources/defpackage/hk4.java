package defpackage;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes2.dex */
public final class hk4 extends i0 {
    public g0 a;
    public g0 b;

    public static hk4 l(Object obj) {
        if (obj instanceof hk4) {
            return (hk4) obj;
        }
        if (obj == null) {
            return null;
        }
        t0 t0VarX = t0.x(obj);
        hk4 hk4Var = new hk4();
        Enumeration enumerationZ = t0VarX.z();
        hk4Var.a = (g0) enumerationZ.nextElement();
        hk4Var.b = (g0) enumerationZ.nextElement();
        return hk4Var;
    }

    @Override // defpackage.i0, defpackage.a0
    public final q0 c() {
        return new an3(this.a, this.b);
    }
}
