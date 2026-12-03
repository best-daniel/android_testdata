package defpackage;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class er6 implements gr6 {
    public final /* synthetic */ g1 a;

    public er6(g1 g1Var) {
        this.a = g1Var;
    }

    @Override // defpackage.gr6
    public final b85 a(Class cls) throws GeneralSecurityException {
        try {
            return new b85(this.a, cls);
        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException("Primitive type not supported", e);
        }
    }

    @Override // defpackage.gr6
    public final b85 b() {
        g1 g1Var = this.a;
        return new b85(g1Var, (Class) g1Var.c);
    }

    @Override // defpackage.gr6
    public final Class c() {
        return null;
    }

    @Override // defpackage.gr6
    public final Class d() {
        return this.a.getClass();
    }

    @Override // defpackage.gr6
    public final Set e() {
        return ((Map) this.a.b).keySet();
    }
}
