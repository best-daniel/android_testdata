package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gs2 extends vbf {
    public final /* synthetic */ Method E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Class G;

    public gs2(Method method, Object obj, Class cls) {
        this.E = method;
        this.F = obj;
        this.G = cls;
    }

    @Override // defpackage.vbf
    public final Object f() {
        return this.E.invoke(this.F, this.G);
    }

    public final String toString() {
        return this.G.getName();
    }
}
