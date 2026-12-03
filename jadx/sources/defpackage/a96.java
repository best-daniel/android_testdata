package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a96 {
    public final double a;
    public final v9b b;
    public final v9b c;
    public final v9b d;
    public final v9b e;
    public final v9b f;

    public a96(double d, v9b v9bVar, v9b v9bVar2, v9b v9bVar3, v9b v9bVar4, v9b v9bVar5) {
        this.a = d;
        this.b = v9bVar;
        this.c = v9bVar2;
        this.d = v9bVar3;
        this.e = v9bVar4;
        this.f = v9bVar5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a96)) {
            return false;
        }
        a96 a96Var = (a96) obj;
        return Double.compare(this.a, a96Var.a) == 0 && this.b.equals(a96Var.b) && this.c.equals(a96Var.c) && this.d.equals(a96Var.d) && this.e.equals(a96Var.e) && this.f.equals(a96Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Double.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "InputFrames(height=" + this.a + ", leading=" + this.b + ", text=" + this.c + ", dictation=" + this.d + ", mic=" + this.e + ", trailing=" + this.f + ")";
    }
}
