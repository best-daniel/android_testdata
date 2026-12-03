package defpackage;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ef7 {
    public final Context a;
    public final s8 b;
    public final o1 c;
    public final xh3 d;
    public cu4 e;
    public String f;
    public int g;
    public boolean h;
    public boolean i;
    public String j;
    public Uri k;
    public cf7 l;
    public boolean m;
    public int n;
    public ekb o;
    public float p;
    public float q;
    public float r;
    public long s;
    public ekb t;

    public ef7(Context context, s8 s8Var, o1 o1Var, cf3 cf3Var) {
        cf3Var.getClass();
        this.a = context;
        this.b = s8Var;
        this.c = o1Var;
        this.d = cf3Var;
        this.g = 100;
        this.r = 1.0f;
        this.s = 1500L;
    }

    public final void a() {
        ekb ekbVar = this.t;
        if (ekbVar == null || !ekbVar.isActive()) {
            this.t = wye.e(this.d, null, null, new ir(this, null), 3);
        }
    }

    public final void b() {
        this.n++;
        ekb ekbVar = this.o;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        this.o = null;
        this.f = null;
        this.g = 100;
        this.h = false;
        this.l = null;
        this.j = null;
        this.k = null;
        this.m = false;
        this.q = 0.0f;
        this.r = 1.0f;
        cu4 cu4Var = this.e;
        if (cu4Var != null) {
            cu4Var.n1();
            cu4Var.h();
            cu4Var.m1(0.0f);
        }
    }
}
