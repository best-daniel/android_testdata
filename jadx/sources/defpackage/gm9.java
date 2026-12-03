package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gm9 {
    public final Context a;
    public final r46 b;
    public final xub c;
    public final xub d;
    public final xub e;
    public final u23 f;

    public gm9(Context context, r46 r46Var, xub xubVar, xub xubVar2, xub xubVar3, u23 u23Var) {
        this.a = context;
        this.b = r46Var;
        this.c = xubVar;
        this.d = xubVar2;
        this.e = xubVar3;
        this.f = u23Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gm9) {
            gm9 gm9Var = (gm9) obj;
            return rg6.d(this.a, gm9Var.a) && this.b.equals(gm9Var.b) && this.c == gm9Var.c && this.d == gm9Var.d && this.e == gm9Var.e && this.f == gm9Var.f;
        }
        return false;
    }

    public final int hashCode() {
        return (this.f.hashCode() + ((oq3.d.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
    }

    public final String toString() {
        return "Options(application=" + this.a + ", defaults=" + this.b + ", mainCoroutineContextLazy=" + this.c + ", memoryCacheLazy=" + this.d + ", diskCacheLazy=" + this.e + ", eventListenerFactory=" + oq3.d + ", componentRegistry=" + this.f + ", logger=null)";
    }
}
