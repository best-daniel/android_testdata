package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fta {
    public final long a;
    public final long b;
    public final uv6 c;
    public final boolean d;
    public final jsa e;
    public final rd0 f;
    public final u58 g;
    public final ArrayList h;
    public int i;
    public int j;
    public int k;

    public fta(long j, long j2, uv6 uv6Var, boolean z, jsa jsaVar, rd0 rd0Var) {
        this.a = j;
        this.b = j2;
        this.c = uv6Var;
        this.d = z;
        this.e = jsaVar;
        this.f = rd0Var;
        int i = qk7.a;
        this.g = new u58(6);
        this.h = new ArrayList();
        this.i = -1;
        this.j = -1;
        this.k = -1;
    }

    public final int a(int i, s74 s74Var, s74 s74Var2) {
        if (i == -1) {
            int iOrdinal = vve.b(s74Var, s74Var2).ordinal();
            if (iOrdinal == 0) {
                return this.k - 1;
            }
            if (iOrdinal == 1) {
                return this.k;
            }
            if (iOrdinal != 2) {
                x21.d();
                return 0;
            }
        }
        return i;
    }
}
