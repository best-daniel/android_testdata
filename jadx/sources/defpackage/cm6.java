package defpackage;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cm6 {
    public final String a;
    public final Context b;
    public final a71 c;
    public final b71 d;
    public final lh3 e;
    public final i13 f;
    public final bb5 g;
    public final bb5 h;
    public final Function1 i;
    public final Function1 j;
    public final Function3 k;
    public final v68 l;
    public final i13 m;

    public cm6(String str, Context context, a71 a71Var, b71 b71Var, lh3 lh3Var, i13 i13Var, bb5 bb5Var, bb5 bb5Var2, Function1 function1, Function1 function2, Function3 function3, v68 v68Var, i13 i13Var2) {
        a71Var.getClass();
        lh3Var.getClass();
        bb5Var.getClass();
        bb5Var2.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        v68Var.getClass();
        this.a = str;
        this.b = context;
        this.c = a71Var;
        this.d = b71Var;
        this.e = lh3Var;
        this.f = i13Var;
        this.g = bb5Var;
        this.h = bb5Var2;
        this.i = function1;
        this.j = function2;
        this.k = function3;
        this.l = v68Var;
        this.m = i13Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cm6) {
            cm6 cm6Var = (cm6) obj;
            return this.a.equals(cm6Var.a) && this.b.equals(cm6Var.b) && rg6.d(this.c, cm6Var.c) && this.d == cm6Var.d && rg6.d(this.e, cm6Var.e) && this.f == cm6Var.f && rg6.d(this.g, cm6Var.g) && rg6.d(this.h, cm6Var.h) && rg6.d(this.i, cm6Var.i) && rg6.d(this.j, cm6Var.j) && rg6.d(this.k, cm6Var.k) && rg6.d(this.l, cm6Var.l) && this.m == cm6Var.m;
        }
        return false;
    }

    public final int hashCode() {
        return this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 961);
    }

    public final String toString() {
        return "PendingConnectionRequest(requestIdMatcher=" + this.a + ", context=" + this.b + ", callAttributes=" + this.c + ", callChannel=" + this.d + ", coroutineContext=" + this.e + ", completableDeferred=" + this.f + ", onAnswer=" + this.g + ", onDisconnect=" + this.h + ", onSetActive=" + this.i + ", onSetInactive=" + this.j + ", onEvent=" + this.k + ", onStateChangedCallback=" + this.l + ", preferredStartingCallEndpoint=null, execution=" + this.m + ')';
    }
}
