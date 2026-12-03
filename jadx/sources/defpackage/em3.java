package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class em3 extends fm3 {
    @Override // defpackage.fm3
    public final void b(StringBuilder sb) {
        sb.append('(');
        sb.append(this.a);
    }

    @Override // defpackage.fm3
    public final void c(StringBuilder sb) {
        sb.append(this.a);
        sb.append(']');
    }

    @Override // defpackage.fm3
    public final boolean e(Comparable comparable) {
        nl9 nl9Var = nl9.c;
        return this.a.compareTo(comparable) < 0;
    }

    @Override // defpackage.fm3
    public final int hashCode() {
        return ~this.a.hashCode();
    }

    public final String toString() {
        return "/" + this.a + "\\";
    }
}
