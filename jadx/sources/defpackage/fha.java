package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fha {
    public final String a;
    public final ega b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public fha(ega egaVar, String str, boolean z, boolean z2, boolean z3, int i) {
        this(ch0.e(), egaVar, str, z, (i & 8) != 0 ? false : z2, (i & 16) != 0 ? false : z3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fha)) {
            return false;
        }
        fha fhaVar = (fha) obj;
        return rg6.d(this.a, fhaVar.a) && rg6.d(this.b, fhaVar.b) && rg6.d(this.c, fhaVar.c) && this.d == fhaVar.d && this.e == fhaVar.e && this.f == fhaVar.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + ksb.i(ksb.i(ksb.h((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        return "ScreenStackEntry(id=" + this.a + ", route=" + this.b + ", owningTab=" + this.c + ", card=" + this.d + ", originPush=" + this.e + ", drawerRoot=" + this.f + ")";
    }

    public fha(String str, ega egaVar, String str2, boolean z, boolean z2, boolean z3) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = egaVar;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = z3;
    }
}
