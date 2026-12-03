package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class in2 {
    public final String a;
    public final int b;
    public final long c;

    public in2(String str, int i) {
        long jNanoTime = System.nanoTime();
        this.a = str;
        this.b = i;
        this.c = jNanoTime;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof in2)) {
            return false;
        }
        in2 in2Var = (in2) obj;
        return this.a.equals(in2Var.a) && this.b == in2Var.b && this.c == in2Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + px3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return ksb.n(this.c, ")", ch0.m(this.b, "Anchor(roomId=", this.a, ", seq=", ", id="));
    }
}
