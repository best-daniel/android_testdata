package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ic5 {
    public static final Hashtable a;
    public static final Hashtable b;
    public static final Hashtable c;

    static {
        vl3 vl3Var = new vl3(10);
        vl3 vl3Var2 = new vl3(11);
        a = new Hashtable();
        b = new Hashtable();
        c = new Hashtable();
        a("wapip192v1", kc5.b, vl3Var2);
        a("wapi192v1", kc5.c, vl3Var2);
        a("sm2p256v1", kc5.a, vl3Var);
    }

    public static void a(String str, m0 m0Var, f3d f3dVar) {
        a.put(pob.c(str), m0Var);
        c.put(m0Var, str);
        b.put(m0Var, f3dVar);
    }

    public static BigInteger b(String str) {
        return new BigInteger(1, xm5.a(str));
    }
}
