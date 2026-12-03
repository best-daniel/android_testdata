package defpackage;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hc5 {
    public static final Hashtable a;
    public static final Hashtable b;

    static {
        ul3 ul3Var = new ul3(3);
        ul3 ul3Var2 = new ul3(4);
        Hashtable hashtable = new Hashtable();
        a = hashtable;
        Hashtable hashtable2 = new Hashtable();
        b = hashtable2;
        Hashtable hashtable3 = new Hashtable();
        l0 l0Var = jc5.b;
        hashtable.put(qob.a("wapip192v1"), l0Var);
        hashtable3.put(l0Var, "wapip192v1");
        hashtable2.put(l0Var, ul3Var2);
        l0 l0Var2 = jc5.a;
        hashtable.put(qob.a("sm2p256v1"), l0Var2);
        hashtable3.put(l0Var2, "sm2p256v1");
        hashtable2.put(l0Var2, ul3Var);
    }

    public static BigInteger a(String str) {
        return new BigInteger(1, ym5.a(str));
    }
}
