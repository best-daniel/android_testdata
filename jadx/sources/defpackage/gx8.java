package defpackage;

import androidx.compose.runtime.g;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gx8 extends hx8 implements e63 {
    public static final gx8 d = new gx8(eec.e, 0);

    @Override // defpackage.hx8
    public final jx8 a() {
        fx8 fx8Var = new fx8(this);
        fx8Var.g = this;
        return fx8Var;
    }

    @Override // defpackage.hx8
    public final jx8 b() {
        fx8 fx8Var = new fx8(this);
        fx8Var.g = this;
        return fx8Var;
    }

    @Override // defpackage.hx8, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof g) {
            return super.containsKey((g) obj);
        }
        return false;
    }

    @Override // defpackage.hx8, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof qnc) {
            return super.containsValue((qnc) obj);
        }
        return false;
    }

    public final gx8 d(g gVar, qnc qncVar) {
        the theVarU = this.a.u(gVar.hashCode(), gVar, qncVar, 0);
        return theVarU == null ? this : new gx8((eec) theVarU.c, this.b + theVarU.b);
    }

    @Override // defpackage.hx8, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof g) {
            return (qnc) super.get((g) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof g) ? obj2 : (qnc) super.getOrDefault((g) obj, (qnc) obj2);
    }
}
