package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bv3 {
    public static final long c;
    public static final List d;
    public final List a;
    public final long b;

    static {
        uue uueVar = ye4.b;
        df4 df4Var = df4.SECONDS;
        c = uof.h(60, df4Var);
        long jH = uof.h(5, df4Var);
        df4 df4Var2 = df4.MILLISECONDS;
        d = kv2.n(new ye4(uof.h(100, df4Var2)), new ye4(uof.h(300, df4Var2)), new ye4(uof.h(300, df4Var2)), new ye4(uof.h(500, df4Var2)), new ye4(uof.h(500, df4Var2)), new ye4(uof.h(500, df4Var2)), new ye4(uof.h(1200, df4Var2)), new ye4(uof.h(2700, df4Var2)), new ye4(uof.h(4800, df4Var2)), new ye4(jH), new ye4(jH), new ye4(jH), new ye4(jH), new ye4(jH), new ye4(jH), new ye4(jH), new ye4(jH));
    }

    public bv3() {
        List list = d;
        list.getClass();
        this.a = list;
        this.b = c;
    }
}
