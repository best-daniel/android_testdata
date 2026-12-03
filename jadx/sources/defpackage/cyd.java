package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cyd {
    public final Object a;
    public final int b;

    public cyd(int i, oxd oxdVar) {
        this.a = oxdVar;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cyd)) {
            return false;
        }
        cyd cydVar = (cyd) obj;
        return this.a == cydVar.a && this.b == cydVar.b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
