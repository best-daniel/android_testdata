package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ead {
    public static final dy6 d = new dy6(16);
    public final ead a;
    public final t6b b;
    public boolean c = false;

    public /* synthetic */ ead(ead eadVar, t6b t6bVar) {
        if (eadVar != null) {
            crf.f(eadVar.c);
        }
        this.a = eadVar;
        this.b = t6bVar;
    }

    public final ead a() {
        if (this.c) {
            oq3.j("Already frozen");
            return null;
        }
        this.c = true;
        ead eadVar = this.a;
        return (eadVar == null || !this.b.isEmpty()) ? this : eadVar;
    }

    public final boolean b() {
        if (this.b.containsKey(d)) {
            return true;
        }
        ead eadVar = this.a;
        return eadVar != null && eadVar.b();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SpanExtras<");
        for (ead eadVar = this; eadVar != null; eadVar = eadVar.a) {
            for (int i = 0; i < eadVar.b.c; i++) {
                sb.append('[');
                sb.append(this.b.k(i));
                sb.append("], ");
            }
        }
        sb.append('>');
        return sb.toString();
    }
}
