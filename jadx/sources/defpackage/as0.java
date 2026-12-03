package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class as0 {
    public final String a;
    public final String b;
    public final int c;

    public as0(String str, String str2, int i) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof as0)) {
            return false;
        }
        as0 as0Var = (as0) obj;
        return rg6.d(this.a, as0Var.a) && rg6.d(this.b, as0Var.b) && this.c == as0Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return ch0.h(this.c, ")", ch0.o("BgmOffer(track=", this.a, ", title=", this.b, ", bytes="));
    }
}
