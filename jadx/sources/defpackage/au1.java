package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class au1 {
    public final zt1 a;
    public final uc2 b;
    public final gc2 c;
    public final double d;
    public final String e;
    public final Integer f;

    public au1(zt1 zt1Var, uc2 uc2Var, gc2 gc2Var, double d, String str, Integer num, int i) {
        uc2Var = (i & 2) != 0 ? null : uc2Var;
        gc2Var = (i & 4) != 0 ? null : gc2Var;
        str.getClass();
        this.a = zt1Var;
        this.b = uc2Var;
        this.c = gc2Var;
        this.d = d;
        this.e = str;
        this.f = num;
    }

    public final String a() {
        String str;
        uc2 uc2Var = this.b;
        if (uc2Var != null && (str = uc2Var.a) != null) {
            return str;
        }
        gc2 gc2Var = this.c;
        return gc2Var != null ? gc2Var.a : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof au1)) {
            return false;
        }
        au1 au1Var = (au1) obj;
        return this.a == au1Var.a && rg6.d(this.b, au1Var.b) && rg6.d(this.c, au1Var.c) && Double.compare(this.d, au1Var.d) == 0 && rg6.d(this.e, au1Var.e) && rg6.d(this.f, au1Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        uc2 uc2Var = this.b;
        int iHashCode2 = (iHashCode + (uc2Var == null ? 0 : uc2Var.hashCode())) * 31;
        gc2 gc2Var = this.c;
        int iH = ksb.h(ksb.g((iHashCode2 + (gc2Var == null ? 0 : gc2Var.hashCode())) * 31, 31, this.d), 31, this.e);
        Integer num = this.f;
        return iH + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "ChatArchiveItem(kind=" + this.a + ", attachment=" + this.b + ", page=" + this.c + ", at=" + this.d + ", messageId=" + this.e + ", seq=" + this.f + ")";
    }
}
