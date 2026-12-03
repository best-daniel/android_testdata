package defpackage;

import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fr6 implements gr6 {
    public final /* synthetic */ ci4 a;
    public final /* synthetic */ g1 b;

    public fr6(ci4 ci4Var, g1 g1Var) {
        this.a = ci4Var;
        this.b = g1Var;
    }

    @Override // defpackage.gr6
    public final b85 a(Class cls) throws GeneralSecurityException {
        try {
            return new ka9(this.a, cls);
        } catch (IllegalArgumentException e) {
            throw new GeneralSecurityException("Primitive type not supported", e);
        }
    }

    @Override // defpackage.gr6
    public final b85 b() {
        ci4 ci4Var = this.a;
        return new ka9(ci4Var, (Class) ci4Var.c);
    }

    @Override // defpackage.gr6
    public final Class c() {
        return this.b.getClass();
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
