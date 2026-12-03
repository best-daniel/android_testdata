package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dt6 {
    public static final dt6 f = new dt6(0, null, 0, 0, null, 127);
    public final int a;
    public final Boolean b;
    public final int c;
    public final int d;
    public final Boolean e;

    public dt6(int i, Boolean bool, int i2, int i3, Boolean bool2, int i4) {
        this((i4 & 1) != 0 ? -1 : i, (i4 & 2) != 0 ? null : bool, (i4 & 4) != 0 ? 0 : i2, (i4 & 8) != 0 ? -1 : i3, (i4 & 32) != 0 ? null : bool2);
    }

    public static dt6 a(int i) {
        dt6 dt6Var = f;
        return new dt6(dt6Var.a, dt6Var.b, i, 7, null);
    }

    public final l56 b(boolean z) {
        int i = this.a;
        qs6 qs6Var = new qs6(i);
        if (i == -1) {
            qs6Var = null;
        }
        int i2 = qs6Var != null ? qs6Var.a : 0;
        Boolean bool = this.b;
        boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
        int i3 = this.c;
        ft6 ft6Var = new ft6(i3);
        if (i3 == 0) {
            ft6Var = null;
        }
        int i4 = ft6Var != null ? ft6Var.a : 1;
        int i5 = this.d;
        k56 k56Var = i5 != -1 ? new k56(i5) : null;
        return new l56(z, i2, zBooleanValue, i4, k56Var != null ? k56Var.a : 1, qg7.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dt6)) {
            return false;
        }
        dt6 dt6Var = (dt6) obj;
        return this.a == dt6Var.a && rg6.d(this.b, dt6Var.b) && this.c == dt6Var.c && this.d == dt6Var.d && rg6.d(this.e, dt6Var.e);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Boolean bool = this.b;
        int iC = px3.c(this.d, px3.c(this.c, (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31, 31), 961);
        Boolean bool2 = this.e;
        return (iC + (bool2 != null ? bool2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) qs6.a(this.a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) ft6.a(this.c)) + ", imeAction=" + ((Object) k56.a(this.d)) + ", platformImeOptions=nullshowKeyboardOnFocus=" + this.e + ", hintLocales=null)";
    }

    public dt6(int i, Boolean bool, int i2, int i3, Boolean bool2) {
        this.a = i;
        this.b = bool;
        this.c = i2;
        this.d = i3;
        this.e = bool2;
    }
}
