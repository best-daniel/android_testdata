package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b5d implements js8 {
    public final boolean b;
    public final boolean c;
    public final tw9 d;

    public b5d(boolean z, boolean z2, tw9 tw9Var) {
        this.b = z;
        this.c = z2;
        this.d = tw9Var;
    }

    @Override // defpackage.js8
    public final Object b(p24 p24Var, Object obj) {
        p24Var.getClass();
        return new b5d(this.b, this.c, obj instanceof tw9 ? (tw9) obj : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b5d)) {
            return false;
        }
        b5d b5dVar = (b5d) obj;
        return this.b == b5dVar.b && this.c == b5dVar.c && rg6.d(this.d, b5dVar.d);
    }

    public final int hashCode() {
        int i = ksb.i(Boolean.hashCode(this.b) * 31, 31, this.c);
        tw9 tw9Var = this.d;
        return i + (tw9Var == null ? 0 : tw9Var.hashCode());
    }

    public final String toString() {
        return "ZStackChildData(fillWidth=" + this.b + ", fillHeight=" + this.c + ", rigid=" + this.d + ")";
    }
}
