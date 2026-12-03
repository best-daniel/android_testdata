package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ikc {
    public final Function1 a;
    public final mi5 b;
    public final vxa c;
    public final ex6 d;

    public ikc(Function1 function1, mi5 mi5Var, vxa vxaVar, ex6 ex6Var) {
        function1.getClass();
        this.a = function1;
        this.b = mi5Var;
        this.c = vxaVar;
        this.d = ex6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!ikc.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        ikc ikcVar = (ikc) obj;
        return this.c == ikcVar.c && this.b == ikcVar.b;
    }

    public final int hashCode() {
        return (this.b.hashCode() + (this.c.hashCode() * 31)) * 31;
    }

    public final String toString() {
        return "UseCaseCameraConfig(cameraGraphFactory=" + this.a + ", graphStateToCameraStateAdapter=" + this.b + ", sessionConfigAdapter=" + this.c + ", sessionProcessor=null, lazyCreationResult=" + this.d + ')';
    }
}
