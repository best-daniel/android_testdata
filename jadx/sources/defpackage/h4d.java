package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class h4d {
    public static final Map h;
    public final int a;
    public final int b;
    public final int c;
    public final m0 d;
    public final String e;
    public final int f;
    public final int g;

    static {
        HashMap map = new HashMap();
        m0 m0Var = x78.a;
        map.put(1, new h4d(10, m0Var, -1));
        map.put(2, new h4d(16, m0Var, -1));
        map.put(3, new h4d(20, m0Var, -1));
        m0 m0Var2 = x78.c;
        map.put(4, new h4d(10, m0Var2, -1));
        map.put(5, new h4d(16, m0Var2, -1));
        map.put(6, new h4d(20, m0Var2, -1));
        m0 m0Var3 = x78.k;
        map.put(7, new h4d(10, m0Var3, -1));
        map.put(8, new h4d(16, m0Var3, -1));
        map.put(9, new h4d(20, m0Var3, -1));
        m0 m0Var4 = x78.l;
        map.put(10, new h4d(10, m0Var4, -1));
        map.put(11, new h4d(16, m0Var4, -1));
        map.put(12, new h4d(20, m0Var4, -1));
        map.put(13, new h4d(10, m0Var, 24));
        map.put(14, new h4d(16, m0Var, 24));
        map.put(15, new h4d(20, m0Var, 24));
        m0 m0Var5 = x78.m;
        map.put(16, new h4d(10, m0Var5, 32));
        map.put(17, new h4d(16, m0Var5, 32));
        map.put(18, new h4d(20, m0Var5, 32));
        map.put(19, new h4d(10, m0Var5, 24));
        map.put(20, new h4d(16, m0Var5, 24));
        map.put(21, new h4d(20, m0Var5, 24));
        h = Collections.unmodifiableMap(map);
    }

    public h4d(int i, m0 m0Var, int i2) {
        if (i < 2) {
            oq3.n("height must be >= 2");
            throw null;
        }
        if (i > 30) {
            oq3.n("height must be <= 30");
            throw null;
        }
        if (m0Var == null) {
            s16.u("digest == null");
            throw null;
        }
        this.b = i;
        int i3 = 2;
        while (true) {
            int i4 = this.b;
            if (i3 > i4) {
                oq3.j("should never happen...");
                throw null;
            }
            if ((i4 - i3) % 2 == 0) {
                this.c = i3;
                String strB = c74.b(m0Var);
                this.e = strB;
                this.d = m0Var;
                i2 = i2 <= 0 ? c74.a(m0Var).f() : i2;
                this.f = i2;
                int i5 = new wh8(m0Var, i2).c;
                this.g = i5;
                rx3 rx3Var = (rx3) rx3.d.get(cu2.e(i2, i5, i, strB));
                this.a = rx3Var != null ? rx3Var.b : 0;
                return;
            }
            i3++;
        }
    }

    public h4d(int i, z64 z64Var) {
        this(i, c74.c(z64Var.getAlgorithmName()), -1);
    }
}
