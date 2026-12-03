package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e1b implements f1b {
    public final boolean a;
    public final boolean b;

    public e1b(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1b)) {
            return false;
        }
        e1b e1bVar = (e1b) obj;
        return this.a == e1bVar.a && this.b == e1bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 961);
    }

    public final String toString() {
        return "Succeeded(updateRequired=" + this.a + ", motionPipeline=null, admissionRequired=" + this.b + ")";
    }
}
