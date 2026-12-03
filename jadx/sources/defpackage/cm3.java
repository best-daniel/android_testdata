package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cm3 implements zqc {
    public final mpc a;
    public final vpc b;

    public cm3(mpc mpcVar, vpc vpcVar) {
        this.a = mpcVar;
        this.b = vpcVar;
    }

    @Override // defpackage.zqc
    public final mpc a() {
        return this.a;
    }

    @Override // defpackage.zqc
    public final vpc b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cm3)) {
            return false;
        }
        cm3 cm3Var = (cm3) obj;
        return this.a.equals(cm3Var.a) && this.b.equals(cm3Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CustomVideoPreset(capture=" + this.a + ", encoding=" + this.b + ')';
    }
}
