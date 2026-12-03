package defpackage;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d74 {
    public static final HashMap a;
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        a = map;
        HashMap map2 = new HashMap();
        b = map2;
        m0 m0Var = x78.a;
        map.put("SHA-256", m0Var);
        m0 m0Var2 = x78.c;
        map.put("SHA-512", m0Var2);
        m0 m0Var3 = x78.k;
        map.put("SHAKE128", m0Var3);
        m0 m0Var4 = x78.l;
        map.put("SHAKE256", m0Var4);
        m0 m0Var5 = x78.m;
        map.put("SHAKE256-LEN", m0Var5);
        map2.put(m0Var, "SHA-256");
        map2.put(m0Var2, "SHA-512");
        map2.put(m0Var3, "SHAKE128");
        map2.put(m0Var4, "SHAKE256");
        map2.put(m0Var5, "SHAKE256-LEN");
    }

    public static z64 a(m0 m0Var) {
        if (m0Var.r(x78.a)) {
            return new f4a();
        }
        if (m0Var.r(x78.c)) {
            return new i4a();
        }
        if (m0Var.r(x78.k)) {
            return new j4a(128);
        }
        if (m0Var.r(x78.l)) {
            return new j4a(256);
        }
        if (m0Var.r(x78.m)) {
            return new j4a(256);
        }
        ms4.m(m0Var, "unrecognized digest OID: ");
        return null;
    }

    public static String b(m0 m0Var) {
        String str = (String) b.get(m0Var);
        if (str != null) {
            return str;
        }
        ms4.m(m0Var, "unrecognized digest oid: ");
        return null;
    }

    public static m0 c(String str) {
        m0 m0Var = (m0) a.get(str);
        if (m0Var != null) {
            return m0Var;
        }
        oq3.n(ch0.i("unrecognized digest name: ", str));
        return null;
    }
}
