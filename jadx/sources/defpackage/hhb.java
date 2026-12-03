package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hhb implements x53, Iterable, yp6 {
    public final x9b a;
    public final int b;
    public final gq9 c;

    public hhb(x9b x9bVar, int i, sc5 sc5Var, gq9 gq9Var) {
        this.a = x9bVar;
        this.b = i;
        this.c = gq9Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hhb)) {
            return false;
        }
        hhb hhbVar = (hhb) obj;
        return hhbVar.b == this.b && hhbVar.a == this.a && hhbVar.c.equals(this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.a.hashCode() + (this.b * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ghb(this.a, this.b, null, this.c);
    }
}
