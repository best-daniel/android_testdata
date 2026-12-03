package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class go6 extends sn6 {
    public final i57 a;

    public go6() {
        p55 p55Var = i57.Y;
        this.a = new i57(false);
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof go6) && ((go6) obj).a.equals(this.a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
