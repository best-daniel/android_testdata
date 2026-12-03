package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hs2 extends vbf {
    public final /* synthetic */ Method E;
    public final /* synthetic */ Class F;
    public final /* synthetic */ int G;

    public hs2(Method method, Class cls, int i) {
        this.E = method;
        this.F = cls;
        this.G = i;
    }

    @Override // defpackage.vbf
    public final Object f() {
        return this.E.invoke(null, this.F, Integer.valueOf(this.G));
    }

    public final String toString() {
        return this.F.getName();
    }
}
