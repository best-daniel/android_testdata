package defpackage;

import java.security.spec.InvalidKeySpecException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bue {
    public static final z23 a = new z23(new c33(0), false, 699959593);
    public static final z23 b = new z23(new d33(0), false, 1787821069);

    public static uy4 b(du8 du8Var, iz4 iz4Var, String str, em9 em9Var, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            em9Var = null;
        }
        return new uy4(du8Var, iz4Var, str, em9Var);
    }

    public static fhb c(q21 q21Var, iz4 iz4Var) {
        return new fhb(q21Var, iz4Var, null);
    }

    public static InvalidKeySpecException d(String str, Exception exc) {
        return (InvalidKeySpecException) new InvalidKeySpecException(str).initCause(exc);
    }
}
