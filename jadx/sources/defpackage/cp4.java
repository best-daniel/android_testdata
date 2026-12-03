package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class cp4 {
    public static final bp4 Companion = new bp4();
    public final Integer a;
    public final boolean b;

    public /* synthetic */ cp4(int i, Integer num, boolean z) {
        if (3 != (i & 3)) {
            zpf.b(i, 3, ap4.a.getDescriptor());
            throw null;
        }
        this.a = num;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cp4)) {
            return false;
        }
        cp4 cp4Var = (cp4) obj;
        return rg6.d(this.a, cp4Var.a) && this.b == cp4Var.b;
    }

    public final int hashCode() {
        Integer num = this.a;
        return Boolean.hashCode(this.b) + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final String toString() {
        return "EnergyValues(pct=" + this.a + ", exhausted=" + this.b + ")";
    }

    public cp4(Integer num, boolean z) {
        this.a = num;
        this.b = z;
    }
}
