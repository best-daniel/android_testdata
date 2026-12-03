package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gy3 {
    public static final long j;
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final boolean i;

    static {
        uue uueVar = ye4.b;
        j = uof.h(5, df4.SECONDS);
    }

    public gy3(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = z8;
        this.i = z9;
    }

    public final boolean a() {
        return this.a && !this.h && b();
    }

    public final boolean b() {
        return (!this.b || !this.c || !this.d || this.e || this.f || this.g || this.i) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy3)) {
            return false;
        }
        gy3 gy3Var = (gy3) obj;
        return this.a == gy3Var.a && this.b == gy3Var.b && this.c == gy3Var.c && this.d == gy3Var.d && this.e == gy3Var.e && this.f == gy3Var.f && this.g == gy3Var.g && this.h == gy3Var.h && this.i == gy3Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + ksb.i(ksb.i(ksb.i(ksb.i(ksb.i(ksb.i(ksb.i(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DefinitionApplyGate(foreground=");
        sb.append(this.a);
        sb.append(", sessionSurfaceStanding=");
        sb.append(this.b);
        sb.append(", visibleScreenIsRoot=");
        oe9.s(sb, this.c, ", drawerAtRest=", this.d, ", screenOverlayStanding=");
        oe9.s(sb, this.e, ", registryOverlayStanding=", this.f, ", callInProgress=");
        oe9.s(sb, this.g, ", textInputFocused=", this.h, ", nativeSurfaceStanding=");
        return hh3.m(sb, this.i, ")");
    }
}
