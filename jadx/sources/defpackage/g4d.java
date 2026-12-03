package defpackage;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class g4d {
    public static final Map i;
    public final qx3 a;
    public final int b;
    public final int c;
    public final m0 d;
    public final int e;
    public final String f;
    public final int g;
    public final c62 h;

    static {
        HashMap map = new HashMap();
        m0 m0Var = x78.a;
        map.put(1, new g4d(10, m0Var, -1));
        map.put(2, new g4d(16, m0Var, -1));
        map.put(3, new g4d(20, m0Var, -1));
        m0 m0Var2 = x78.c;
        map.put(4, new g4d(10, m0Var2, -1));
        map.put(5, new g4d(16, m0Var2, -1));
        map.put(6, new g4d(20, m0Var2, -1));
        m0 m0Var3 = x78.k;
        map.put(7, new g4d(10, m0Var3, -1));
        map.put(8, new g4d(16, m0Var3, -1));
        map.put(9, new g4d(20, m0Var3, -1));
        m0 m0Var4 = x78.l;
        map.put(10, new g4d(10, m0Var4, -1));
        map.put(11, new g4d(16, m0Var4, -1));
        map.put(12, new g4d(20, m0Var4, -1));
        map.put(13, new g4d(10, m0Var, 24));
        map.put(14, new g4d(16, m0Var, 24));
        map.put(15, new g4d(20, m0Var, 24));
        m0 m0Var5 = x78.m;
        map.put(16, new g4d(10, m0Var5, 32));
        map.put(17, new g4d(16, m0Var5, 32));
        map.put(18, new g4d(20, m0Var5, 32));
        map.put(19, new g4d(10, m0Var5, 24));
        map.put(20, new g4d(16, m0Var5, 24));
        map.put(21, new g4d(20, m0Var5, 24));
        i = Collections.unmodifiableMap(map);
    }

    public g4d(int i2, m0 m0Var, int i3) {
        if (i2 < 2) {
            oq3.n("height must be >= 2");
            throw null;
        }
        if (m0Var == null) {
            s16.u("digest == null");
            throw null;
        }
        this.b = i2;
        int i4 = 2;
        while (true) {
            int i5 = this.b;
            if (i4 > i5) {
                oq3.j("should never happen...");
                throw null;
            }
            if ((i5 - i4) % 2 == 0) {
                this.c = i4;
                String strB = d74.b(m0Var);
                this.f = strB;
                this.d = m0Var;
                c62 c62Var = i3 > 0 ? new c62(m0Var, i3) : new c62(m0Var);
                this.h = c62Var;
                int i6 = c62Var.b;
                this.g = i6;
                int i7 = c62Var.c;
                this.e = i7;
                this.a = (qx3) qx3.c.get(qx3.a(i6, i7, c62Var.d, i2, strB));
                return;
            }
            i4++;
        }
    }

    public g4d(int i2, z64 z64Var) {
        this(i2, d74.c(z64Var.getAlgorithmName()), -1);
    }
}
