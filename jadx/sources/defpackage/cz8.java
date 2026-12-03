package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cz8 implements Serializable {
    public boolean c;
    public boolean e;
    public boolean g;
    public int a = 0;
    public long b = 0;
    public String d = "";
    public boolean f = false;
    public int X = 1;
    public final String Y = "";
    public final String y1 = "";
    public final int Z = 5;

    public final boolean equals(Object obj) {
        if (!(obj instanceof cz8)) {
            return false;
        }
        cz8 cz8Var = (cz8) obj;
        if (this == cz8Var) {
            return true;
        }
        return this.a == cz8Var.a && this.b == cz8Var.b && this.d.equals(cz8Var.d) && this.f == cz8Var.f && this.X == cz8Var.X && this.Y.equals(cz8Var.Y) && this.Z == cz8Var.Z && this.y1.equals(cz8Var.y1);
    }

    public final int hashCode() {
        return ((this.y1.hashCode() + ((hh3.B(this.Z) + ksb.h((((ksb.h((Long.valueOf(this.b).hashCode() + ((2173 + this.a) * 53)) * 53, 53, this.d) + (this.f ? 1231 : 1237)) * 53) + this.X) * 53, 53, this.Y)) * 53)) * 53) + 1237;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Country Code: ");
        sb.append(this.a);
        sb.append(" National Number: ");
        sb.append(this.b);
        if (this.e && this.f) {
            sb.append(" Leading Zero(s): true");
        }
        if (this.g) {
            sb.append(" Number of leading zeros: ");
            sb.append(this.X);
        }
        if (this.c) {
            sb.append(" Extension: ");
            sb.append(this.d);
        }
        return sb.toString();
    }
}
