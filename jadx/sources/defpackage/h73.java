package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h73 {
    public final d73 a;
    public final xq4 b;
    public final m0b c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final f73 i;
    public final boolean j;
    public final kk8 k;
    public final g73 l;
    public final g73 m;
    public final zw9 n;
    public final Set o;
    public final z1b p;
    public final int q;

    /* JADX WARN: Illegal instructions before constructor call */
    public h73(boolean z, g73 g73Var, int i) {
        boolean z2 = (i & 128) != 0 ? false : z;
        g73 g73Var2 = (i & 2048) != 0 ? new g73() : g73Var;
        this(d73.a, xq4.a, g0b.a, false, false, false, false, z2, f73.a, false, kk8.CHAT_ROOM, g73Var2, g73Var2, new zw9(g73Var2, bn4.a), fn4.a, z1b.e, 0);
    }

    public static h73 a(h73 h73Var, d73 d73Var, xq4 xq4Var, m0b m0bVar, boolean z, boolean z2, boolean z3, boolean z4, f73 f73Var, boolean z5, kk8 kk8Var, g73 g73Var, g73 g73Var2, zw9 zw9Var, Set set, z1b z1bVar, int i, int i2) {
        d73 d73Var2 = (i2 & 1) != 0 ? h73Var.a : d73Var;
        xq4 xq4Var2 = (i2 & 2) != 0 ? h73Var.b : xq4Var;
        m0b m0bVar2 = (i2 & 4) != 0 ? h73Var.c : m0bVar;
        boolean z6 = (i2 & 8) != 0 ? h73Var.d : z;
        boolean z7 = (i2 & 16) != 0 ? h73Var.e : z2;
        boolean z8 = (i2 & 32) != 0 ? h73Var.f : z3;
        boolean z9 = (i2 & 64) != 0 ? h73Var.g : z4;
        boolean z10 = (i2 & 128) != 0 ? h73Var.h : false;
        f73 f73Var2 = (i2 & 256) != 0 ? h73Var.i : f73Var;
        boolean z11 = (i2 & 512) != 0 ? h73Var.j : z5;
        kk8 kk8Var2 = (i2 & 1024) != 0 ? h73Var.k : kk8Var;
        g73 g73Var3 = (i2 & 2048) != 0 ? h73Var.l : g73Var;
        g73 g73Var4 = (i2 & 4096) != 0 ? h73Var.m : g73Var2;
        zw9 zw9Var2 = (i2 & 8192) != 0 ? h73Var.n : zw9Var;
        d73 d73Var3 = d73Var2;
        Set set2 = (i2 & 16384) != 0 ? h73Var.o : set;
        z1b z1bVar2 = (i2 & 32768) != 0 ? h73Var.p : z1bVar;
        int i3 = (i2 & 65536) != 0 ? h73Var.q : i;
        h73Var.getClass();
        d73Var3.getClass();
        xq4Var2.getClass();
        m0bVar2.getClass();
        f73Var2.getClass();
        kk8Var2.getClass();
        g73Var3.getClass();
        g73Var4.getClass();
        set2.getClass();
        z1bVar2.getClass();
        return new h73(d73Var3, xq4Var2, m0bVar2, z6, z7, z8, z9, z10, f73Var2, z11, kk8Var2, g73Var3, g73Var4, zw9Var2, set2, z1bVar2, i3);
    }

    public final h73 b(Set set, Function1 function1) {
        g73 g73Var = (g73) function1.invoke(this.l);
        g73 g73Var2 = (g73) function1.invoke(this.m);
        zw9 zw9Var = this.n;
        zw9 zw9Var2 = zw9Var != null ? new zw9((g73) zw9Var.b, jv2.f0((List) zw9Var.c, function1)) : null;
        Set setG = this.o;
        if (!setG.containsAll(set)) {
            setG = q2b.g(setG, set);
        }
        return a(this, null, null, null, false, false, false, false, null, false, null, g73Var, g73Var2, zw9Var2, setG, null, 0, 100351);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h73)) {
            return false;
        }
        h73 h73Var = (h73) obj;
        return this.a == h73Var.a && this.b == h73Var.b && rg6.d(this.c, h73Var.c) && this.d == h73Var.d && this.e == h73Var.e && this.f == h73Var.f && this.g == h73Var.g && this.h == h73Var.h && this.i == h73Var.i && this.j == h73Var.j && this.k == h73Var.k && rg6.d(this.l, h73Var.l) && rg6.d(this.m, h73Var.m) && rg6.d(this.n, h73Var.n) && rg6.d(this.o, h73Var.o) && rg6.d(this.p, h73Var.p) && this.q == h73Var.q;
    }

    public final int hashCode() {
        int iHashCode = (this.m.hashCode() + ((this.l.hashCode() + ((this.k.hashCode() + ksb.i((this.i.hashCode() + ksb.i(ksb.i(ksb.i(ksb.i(ksb.i((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h)) * 31, 31, this.j)) * 31)) * 31)) * 31;
        zw9 zw9Var = this.n;
        return Integer.hashCode(this.q) + ((this.p.hashCode() + ((this.o.hashCode() + ((iHashCode + (zw9Var == null ? 0 : zw9Var.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State(bootPhase=");
        sb.append(this.a);
        sb.append(", establishmentDisplay=");
        sb.append(this.b);
        sb.append(", establishmentPhase=");
        sb.append(this.c);
        sb.append(", agentRejoinWaiting=");
        sb.append(this.d);
        sb.append(", sessionSuperseded=");
        oe9.s(sb, this.e, ", networkPathUnavailable=", this.f, ", roomConnected=");
        oe9.s(sb, this.g, ", firstMeetingActive=", this.h, ", firstReplyState=");
        sb.append(this.i);
        sb.append(", firstMeetingHandover=");
        sb.append(this.j);
        sb.append(", firstMeetingLanding=");
        sb.append(this.k);
        sb.append(", session=");
        sb.append(this.l);
        sb.append(", screenSession=");
        sb.append(this.m);
        sb.append(", screenSeed=");
        sb.append(this.n);
        sb.append(", receivedUnits=");
        sb.append(this.o);
        sb.append(", sourcePending=");
        sb.append(this.p);
        sb.append(", sourceCarriedReplaceCount=");
        return ch0.h(this.q, ")", sb);
    }

    public h73(d73 d73Var, xq4 xq4Var, m0b m0bVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, f73 f73Var, boolean z6, kk8 kk8Var, g73 g73Var, g73 g73Var2, zw9 zw9Var, Set set, z1b z1bVar, int i) {
        g73Var.getClass();
        z1bVar.getClass();
        this.a = d73Var;
        this.b = xq4Var;
        this.c = m0bVar;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
        this.i = f73Var;
        this.j = z6;
        this.k = kk8Var;
        this.l = g73Var;
        this.m = g73Var2;
        this.n = zw9Var;
        this.o = set;
        this.p = z1bVar;
        this.q = i;
    }
}
