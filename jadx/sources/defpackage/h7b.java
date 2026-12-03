package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h7b extends b8c {
    public static final Object g = new Object();
    public final long b;
    public final long c;
    public final boolean d;
    public final xt7 e;
    public final tt7 f;

    static {
        pt7 pt7Var = new pt7();
        new sm6();
        List list = Collections.EMPTY_LIST;
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        st7 st7Var = new st7();
        vt7 vt7Var = vt7.a;
        Uri uri = Uri.EMPTY;
        if (uri != null) {
            new ut7(uri, null, null, list, up9Var, -9223372036854775807L);
        }
        new rt7(pt7Var);
        new tt7(st7Var);
        au7 au7Var = au7.C;
    }

    public h7b(long j, boolean z, boolean z2, xt7 xt7Var) {
        tt7 tt7Var = z2 ? xt7Var.c : null;
        this.b = j;
        this.c = j;
        this.d = z;
        xt7Var.getClass();
        this.e = xt7Var;
        this.f = tt7Var;
    }

    @Override // defpackage.b8c
    public final int b(Object obj) {
        return g != obj ? -1 : 0;
    }

    @Override // defpackage.b8c
    public final z7c f(int i, z7c z7cVar, boolean z) {
        crf.j(i, 1);
        Object obj = z ? g : null;
        kc kcVar = kc.c;
        z7cVar.h(null, obj, 0, this.b, 0L, false);
        return z7cVar;
    }

    @Override // defpackage.b8c
    public final int h() {
        return 1;
    }

    @Override // defpackage.b8c
    public final Object l(int i) {
        crf.j(i, 1);
        return g;
    }

    @Override // defpackage.b8c
    public final a8c m(int i, a8c a8cVar, long j) {
        crf.j(i, 1);
        Object obj = a8c.o;
        a8cVar.b(this.e, this.d, false, this.f, 0L, this.c);
        return a8cVar;
    }

    @Override // defpackage.b8c
    public final int o() {
        return 1;
    }
}
