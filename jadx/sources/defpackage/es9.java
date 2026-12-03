package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class es9 implements js8 {
    public final String b;
    public final tw9 c;

    public es9(String str, tw9 tw9Var) {
        str.getClass();
        this.b = str;
        this.c = tw9Var;
    }

    @Override // defpackage.js8
    public final Object b(p24 p24Var, Object obj) {
        p24Var.getClass();
        tw9 tw9Var = obj instanceof tw9 ? (tw9) obj : null;
        String str = this.b;
        str.getClass();
        return new es9(str, tw9Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es9)) {
            return false;
        }
        es9 es9Var = (es9) obj;
        return rg6.d(this.b, es9Var.b) && rg6.d(this.c, es9Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.b.hashCode() * 31;
        tw9 tw9Var = this.c;
        return iHashCode + (tw9Var == null ? 0 : tw9Var.hashCode());
    }

    public final String toString() {
        return "ReorderStackRowData(id=" + this.b + ", rigid=" + this.c + ")";
    }
}
