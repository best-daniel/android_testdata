package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class f61 {
    public final e5c a;

    public f61(e5c e5cVar) {
        this.a = e5cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f61)) {
            return false;
        }
        e5c e5cVar = this.a;
        su suVar = e5cVar.a;
        e5c e5cVar2 = ((f61) obj).a;
        return rg6.d(suVar, e5cVar2.a) && e5cVar.b.c(e5cVar2.b) && rg6.d(e5cVar.c, e5cVar2.c) && e5cVar.d == e5cVar2.d && e5cVar.e == e5cVar2.e && e5cVar.f == e5cVar2.f && rg6.d(e5cVar.g, e5cVar2.g) && e5cVar.h == e5cVar2.h && e5cVar.i == e5cVar2.i && bd3.b(e5cVar.j, e5cVar2.j);
    }

    public final int hashCode() {
        e5c e5cVar = this.a;
        int iHashCode = e5cVar.a.hashCode() * 31;
        i6c i6cVar = e5cVar.b;
        jhb jhbVar = i6cVar.a;
        long j = jhbVar.b;
        l6c[] l6cVarArr = k6c.b;
        int iHashCode2 = Long.hashCode(j) * 31;
        w65 w65Var = jhbVar.c;
        int i = (iHashCode2 + (w65Var != null ? w65Var.a : 0)) * 31;
        s65 s65Var = jhbVar.d;
        int iHashCode3 = (i + (s65Var != null ? Integer.hashCode(s65Var.a) : 0)) * 31;
        t65 t65Var = jhbVar.e;
        int iHashCode4 = (iHashCode3 + (t65Var != null ? Integer.hashCode(t65Var.a) : 0)) * 31;
        w55 w55Var = jhbVar.f;
        int iHashCode5 = (iHashCode4 + (w55Var != null ? w55Var.hashCode() : 0)) * 31;
        String str = jhbVar.g;
        int iE = hh3.e((iHashCode5 + (str != null ? str.hashCode() : 0)) * 31, jhbVar.h, 31);
        mq0 mq0Var = jhbVar.i;
        int iHashCode6 = (iE + (mq0Var != null ? Float.hashCode(mq0Var.a) : 0)) * 31;
        w3c w3cVar = jhbVar.j;
        int iHashCode7 = (iHashCode6 + (w3cVar != null ? w3cVar.hashCode() : 0)) * 31;
        qg7 qg7Var = jhbVar.k;
        int iHashCode8 = (iHashCode7 + (qg7Var != null ? qg7Var.a.hashCode() : 0)) * 31;
        long j2 = jhbVar.l;
        int i2 = qv2.k;
        int iE2 = hh3.e(iHashCode8, j2, 31);
        r19 r19Var = jhbVar.o;
        int iHashCode9 = (i6cVar.b.hashCode() + ((iE2 + (r19Var != null ? r19Var.hashCode() : 0)) * 31)) * 31;
        w19 w19Var = i6cVar.c;
        return Long.hashCode(e5cVar.j) + ((e5cVar.i.hashCode() + ((e5cVar.h.hashCode() + ((e5cVar.g.hashCode() + px3.c(e5cVar.f, ksb.i((ch0.b((iHashCode9 + (w19Var != null ? w19Var.hashCode() : 0) + iHashCode) * 31, 31, e5cVar.c) + e5cVar.d) * 31, 31, e5cVar.e), 31)) * 31)) * 31)) * 31);
    }
}
