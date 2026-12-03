package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bu9 {
    public final r28 a;
    public final w28 b;
    public final pif c;
    public final pif d;
    public final String e;
    public final az2 f;
    public final q28 g;
    public final r28 h;
    public final au9 i;
    public final au9 j;
    public final az2 k;
    public final boolean l;
    public final boolean m;

    public /* synthetic */ bu9(r28 r28Var, w28 w28Var, pif pifVar, pif pifVar2, az2 az2Var, q28 q28Var, r28 r28Var2, au9 au9Var, au9 au9Var2, az2 az2Var2, boolean z, boolean z2, int i) {
        this(r28Var, w28Var, pifVar, pifVar2, (String) null, (i & 32) != 0 ? null : az2Var, (i & 64) != 0 ? null : q28Var, (i & 128) != 0 ? null : r28Var2, (i & 256) != 0 ? null : au9Var, (i & 512) != 0 ? null : au9Var2, (i & 1024) != 0 ? null : az2Var2, (i & 2048) != 0 ? false : z, (i & 4096) != 0 ? true : z2);
    }

    public static bu9 a(bu9 bu9Var, String str) {
        r28 r28Var = bu9Var.a;
        w28 w28Var = bu9Var.b;
        pif pifVar = bu9Var.c;
        pif pifVar2 = bu9Var.d;
        az2 az2Var = bu9Var.f;
        q28 q28Var = bu9Var.g;
        r28 r28Var2 = bu9Var.h;
        au9 au9Var = bu9Var.i;
        au9 au9Var2 = bu9Var.j;
        az2 az2Var2 = bu9Var.k;
        boolean z = bu9Var.l;
        boolean z2 = bu9Var.m;
        r28Var.getClass();
        return new bu9(r28Var, w28Var, pifVar, pifVar2, str, az2Var, q28Var, r28Var2, au9Var, au9Var2, az2Var2, z, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bu9)) {
            return false;
        }
        bu9 bu9Var = (bu9) obj;
        return rg6.d(this.a, bu9Var.a) && rg6.d(this.b, bu9Var.b) && rg6.d(this.c, bu9Var.c) && rg6.d(this.d, bu9Var.d) && rg6.d(this.e, bu9Var.e) && rg6.d(this.f, bu9Var.f) && rg6.d(this.g, bu9Var.g) && rg6.d(this.h, bu9Var.h) && rg6.d(this.i, bu9Var.i) && rg6.d(this.j, bu9Var.j) && rg6.d(this.k, bu9Var.k) && this.l == bu9Var.l && this.m == bu9Var.m;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w28 w28Var = this.b;
        int iHashCode2 = (iHashCode + (w28Var == null ? 0 : w28Var.hashCode())) * 31;
        pif pifVar = this.c;
        int iHashCode3 = (iHashCode2 + (pifVar == null ? 0 : pifVar.hashCode())) * 31;
        pif pifVar2 = this.d;
        int iHashCode4 = (iHashCode3 + (pifVar2 == null ? 0 : pifVar2.hashCode())) * 31;
        String str = this.e;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        az2 az2Var = this.f;
        int iHashCode6 = (iHashCode5 + (az2Var == null ? 0 : az2Var.hashCode())) * 31;
        q28 q28Var = this.g;
        int iHashCode7 = (iHashCode6 + (q28Var == null ? 0 : q28Var.a.hashCode())) * 31;
        r28 r28Var = this.h;
        int iHashCode8 = (iHashCode7 + (r28Var == null ? 0 : r28Var.hashCode())) * 31;
        au9 au9Var = this.i;
        int iHashCode9 = (iHashCode8 + (au9Var == null ? 0 : au9Var.hashCode())) * 31;
        au9 au9Var2 = this.j;
        int iHashCode10 = (iHashCode9 + (au9Var2 == null ? 0 : au9Var2.hashCode())) * 31;
        az2 az2Var2 = this.k;
        return Boolean.hashCode(this.m) + ksb.i((iHashCode10 + (az2Var2 != null ? az2Var2.hashCode() : 0)) * 31, 31, this.l);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResolvedMotion(atom=");
        sb.append(this.a);
        sb.append(", curve=");
        sb.append(this.b);
        sb.append(", duration=");
        sb.append(this.c);
        sb.append(", delay=");
        sb.append(this.d);
        sb.append(", phaseResetLocal=");
        sb.append(this.e);
        sb.append(", animateOn=");
        sb.append(this.f);
        sb.append(", transition=");
        sb.append(this.g);
        sb.append(", transitionAtom=");
        sb.append(this.h);
        sb.append(", exitTransition=");
        sb.append(this.i);
        sb.append(", enterTransition=");
        sb.append(this.j);
        sb.append(", transitionAnchor=");
        sb.append(this.k);
        sb.append(", hapticOnChange=");
        sb.append(this.l);
        sb.append(", playsAtomHaptic=");
        return hh3.m(sb, this.m, ")");
    }

    public bu9(r28 r28Var, w28 w28Var, pif pifVar, pif pifVar2, String str, az2 az2Var, q28 q28Var, r28 r28Var2, au9 au9Var, au9 au9Var2, az2 az2Var2, boolean z, boolean z2) {
        this.a = r28Var;
        this.b = w28Var;
        this.c = pifVar;
        this.d = pifVar2;
        this.e = str;
        this.f = az2Var;
        this.g = q28Var;
        this.h = r28Var2;
        this.i = au9Var;
        this.j = au9Var2;
        this.k = az2Var2;
        this.l = z;
        this.m = z2;
    }
}
