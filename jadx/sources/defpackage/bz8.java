package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bz8 implements Serializable {
    public boolean X;
    public int Y;
    public String Z;
    public boolean a;
    public int b;
    public long c;
    public boolean d;
    public String e;
    public boolean f;
    public boolean g;
    public int y1;
    public String z1;

    public final boolean equals(Object obj) {
        if (!(obj instanceof bz8)) {
            return false;
        }
        bz8 bz8Var = (bz8) obj;
        if (this == bz8Var) {
            return true;
        }
        return this.b == bz8Var.b && this.c == bz8Var.c && this.e.equals(bz8Var.e) && this.g == bz8Var.g && this.Y == bz8Var.Y && this.Z.equals(bz8Var.Z) && this.y1 == bz8Var.y1 && this.z1.equals(bz8Var.z1);
    }

    public final int hashCode() {
        return ((this.z1.hashCode() + ((hh3.B(this.y1) + ksb.h((((ksb.h((Long.valueOf(this.c).hashCode() + ((2173 + this.b) * 53)) * 53, 53, this.e) + (this.g ? 1231 : 1237)) * 53) + this.Y) * 53, 53, this.Z)) * 53)) * 53) + 1237;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Country Code: ");
        sb.append(this.b);
        sb.append(" National Number: ");
        sb.append(this.c);
        if (this.f && this.g) {
            sb.append(" Leading Zero(s): true");
        }
        if (this.X) {
            sb.append(" Number of leading zeros: ");
            sb.append(this.Y);
        }
        if (this.d) {
            sb.append(" Extension: ");
            sb.append(this.e);
        }
        return sb.toString();
    }
}
