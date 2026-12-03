package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ajc implements ex6, Serializable {
    public ma5 a;
    public Object b;

    @Override // defpackage.ex6
    public final boolean d() {
        return this.b != uue.A1;
    }

    @Override // defpackage.ex6
    public final Object getValue() {
        Object obj = this.b;
        if (obj != uue.A1) {
            return obj;
        }
        ma5 ma5Var = this.a;
        ma5Var.getClass();
        Object objInvoke = ma5Var.invoke();
        this.b = objInvoke;
        this.a = null;
        return objInvoke;
    }

    public final String toString() {
        return d() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
