package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class dv9 extends cv9 implements lb5 {
    public final int a;

    public dv9(int i, jf3 jf3Var) {
        super(jf3Var);
        this.a = i;
    }

    @Override // defpackage.lb5
    public final int getArity() {
        return this.a;
    }

    @Override // defpackage.rp0
    public final String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        yo9.a.getClass();
        return zo9.a(this);
    }
}
