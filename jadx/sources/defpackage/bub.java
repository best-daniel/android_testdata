package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bub {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public bub(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bub)) {
            return false;
        }
        bub bubVar = (bub) obj;
        return Float.compare(this.a, bubVar.a) == 0 && Float.compare(this.b, bubVar.b) == 0 && Float.compare(this.c, bubVar.c) == 0 && Float.compare(this.d, bubVar.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + ksb.f(ksb.f(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        return "ViewBox(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ")";
    }
}
