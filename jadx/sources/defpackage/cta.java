package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cta {
    public final uk5 a;
    public final long b;
    public final bta c;
    public final boolean d;

    public cta(uk5 uk5Var, long j, bta btaVar, boolean z) {
        this.a = uk5Var;
        this.b = j;
        this.c = btaVar;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cta)) {
            return false;
        }
        cta ctaVar = (cta) obj;
        return this.a == ctaVar.a && nh8.c(this.b, ctaVar.b) && this.c == ctaVar.c && this.d == ctaVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + hh3.e(this.a.hashCode() * 31, this.b, 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append((Object) nh8.i(this.b));
        sb.append(", anchor=");
        sb.append(this.c);
        sb.append(", visible=");
        return oe9.o(sb, this.d, ')');
    }
}
