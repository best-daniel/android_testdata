package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class apb extends qc4 {
    public final float a;
    public final float b;
    public final int c;
    public final int d;
    public final lo e;

    public apb(float f, float f2, int i, int i2, lo loVar, int i3) {
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        loVar = (i3 & 16) != 0 ? null : loVar;
        this.a = f;
        this.b = f2;
        this.c = i;
        this.d = i2;
        this.e = loVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof apb)) {
            return false;
        }
        apb apbVar = (apb) obj;
        return this.a == apbVar.a && this.b == apbVar.b && this.c == apbVar.c && this.d == apbVar.d && rg6.d(this.e, apbVar.e);
    }

    public final int hashCode() {
        int iC = px3.c(this.d, px3.c(this.c, ksb.f(Float.hashCode(this.a) * 31, this.b, 31), 31), 31);
        lo loVar = this.e;
        return iC + (loVar != null ? loVar.hashCode() : 0);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Stroke(width=");
        sb.append(this.a);
        sb.append(", miter=");
        sb.append(this.b);
        sb.append(", cap=");
        String str2 = "Unknown";
        int i = this.c;
        if (i == 0) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else {
            str = i == 2 ? "Square" : "Unknown";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.d;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.e);
        sb.append(')');
        return sb.toString();
    }
}
