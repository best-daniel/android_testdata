package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a8b {
    public static final a8b c = new a8b(-1, -1);
    public final int a;
    public final int b;

    static {
        new a8b(0, 0);
        mmc.C(0);
        mmc.C(1);
    }

    public a8b(int i, int i2) {
        crf.f((i == -1 || i >= 0) && (i2 == -1 || i2 >= 0));
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof a8b) {
            a8b a8bVar = (a8b) obj;
            if (this.a == a8bVar.a && this.b == a8bVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.a;
        int i2 = i << 16;
        return this.b ^ ((i >>> 16) | i2);
    }

    public final String toString() {
        return this.a + "x" + this.b;
    }
}
