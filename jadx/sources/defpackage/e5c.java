package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e5c {
    public final su a;
    public final i6c b;
    public final List c;
    public final int d;
    public final boolean e;
    public final int f;
    public final p24 g;
    public final vv6 h;
    public final v55 i;
    public final long j;

    public e5c(su suVar, i6c i6cVar, List list, int i, boolean z, int i2, p24 p24Var, vv6 vv6Var, v55 v55Var, long j) {
        this.a = suVar;
        this.b = i6cVar;
        this.c = list;
        this.d = i;
        this.e = z;
        this.f = i2;
        this.g = p24Var;
        this.h = vv6Var;
        this.i = v55Var;
        this.j = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e5c)) {
            return false;
        }
        e5c e5cVar = (e5c) obj;
        return rg6.d(this.a, e5cVar.a) && rg6.d(this.b, e5cVar.b) && rg6.d(this.c, e5cVar.c) && this.d == e5cVar.d && this.e == e5cVar.e && this.f == e5cVar.f && rg6.d(this.g, e5cVar.g) && this.h == e5cVar.h && rg6.d(this.i, e5cVar.i) && bd3.b(this.j, e5cVar.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + ((this.i.hashCode() + ((this.h.hashCode() + ((this.g.hashCode() + px3.c(this.f, ksb.i((ch0.b(oe9.f(this.b, this.a.hashCode() * 31, 31), 31, this.c) + this.d) * 31, 31, this.e), 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TextLayoutInput(text=" + ((Object) this.a) + ", style=" + this.b + ", placeholders=" + this.c + ", maxLines=" + this.d + ", softWrap=" + this.e + ", overflow=" + ((Object) z9f.h(this.f)) + ", density=" + this.g + ", layoutDirection=" + this.h + ", fontFamilyResolver=" + this.i + ", constraints=" + ((Object) bd3.l(this.j)) + ')';
    }
}
