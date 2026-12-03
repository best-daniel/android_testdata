package defpackage;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ikb extends cn6 {
    public final m18 a;
    public final cn6 b;
    public final cn6 c;
    public final cn6 d;
    public final cn6 e;
    public final cn6 f;

    public ikb(m18 m18Var) {
        this.a = m18Var;
        Set set = lmc.a;
        this.b = m18Var.a(List.class, set, null);
        this.c = m18Var.a(Map.class, set, null);
        this.d = m18Var.a(String.class, set, null);
        this.e = m18Var.a(Double.class, set, null);
        this.f = m18Var.a(Boolean.class, set, null);
    }

    @Override // defpackage.cn6
    public final Object fromJson(ro6 ro6Var) {
        int iOrdinal = ro6Var.C().ordinal();
        if (iOrdinal == 0) {
            return this.b.fromJson(ro6Var);
        }
        if (iOrdinal == 2) {
            return this.c.fromJson(ro6Var);
        }
        if (iOrdinal == 5) {
            return this.d.fromJson(ro6Var);
        }
        if (iOrdinal == 6) {
            return this.e.fromJson(ro6Var);
        }
        if (iOrdinal == 7) {
            return this.f.fromJson(ro6Var);
        }
        if (iOrdinal == 8) {
            ro6Var.z();
            return null;
        }
        StringBuilder sb = new StringBuilder("Expected a value but was ");
        sb.append(ro6Var.C());
        String strI = ro6Var.i();
        sb.append(" at path ");
        sb.append(strI);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017 A[PHI: r1
      0x0017: PHI (r1v4 java.lang.Class<?>) = (r1v1 java.lang.Class<?>), (r1v2 java.lang.Class<?>) binds: [B:7:0x0015, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // defpackage.cn6
    public final void toJson(pp6 pp6Var, Object obj) {
        Class<?> cls = obj.getClass();
        if (cls == Object.class) {
            pp6Var.c();
            pp6Var.i();
            return;
        }
        Class<?> cls2 = Map.class;
        if (cls2.isAssignableFrom(cls)) {
            cls = cls2;
        } else {
            cls2 = Collection.class;
            if (cls2.isAssignableFrom(cls)) {
                cls = cls2;
            }
        }
        this.a.a(cls, lmc.a, null).toJson(pp6Var, obj);
    }

    public final String toString() {
        return "JsonAdapter(Object)";
    }
}
