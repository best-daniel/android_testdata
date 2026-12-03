package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eaa {
    public static final kp9 d = new kp9("L(\\d)T(\\d)(h|_KEY|_KEY_SHIFT)?");
    public final int a;
    public final int b;
    public final String c;

    public eaa(int i, int i2, String str) {
        str.getClass();
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eaa)) {
            return false;
        }
        eaa eaaVar = (eaa) obj;
        return this.a == eaaVar.a && this.b == eaaVar.b && rg6.d(this.c, eaaVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + px3.c(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScalabilityMode(spatial=");
        sb.append(this.a);
        sb.append(", temporal=");
        sb.append(this.b);
        sb.append(", suffix=");
        return px3.l(sb, this.c, ')');
    }
}
