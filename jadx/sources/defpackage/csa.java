package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class csa {
    public final long a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final f5c f;

    public csa(long j, int i, int i2, int i3, int i4, f5c f5cVar) {
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f5cVar;
    }

    public final isa a(int i) {
        return new isa(uve.c(this.f, i), i, this.a);
    }

    public final ek3 b() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return ek3.b;
        }
        return i > i2 ? ek3.a : ek3.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionInfo(id=");
        sb.append(this.a);
        sb.append(", range=(");
        int i = this.c;
        sb.append(i);
        sb.append('-');
        f5c f5cVar = this.f;
        sb.append(uve.c(f5cVar, i));
        sb.append(',');
        int i2 = this.d;
        sb.append(i2);
        sb.append('-');
        sb.append(uve.c(f5cVar, i2));
        sb.append("), prevOffset=");
        return oe9.n(sb, this.e, ')');
    }
}
