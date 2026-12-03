package androidx.compose.foundation.lazy.layout;

import defpackage.eg6;
import defpackage.jn;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public final Object a(int i) {
        eg6 eg6VarM = b().m(i);
        return eg6VarM.c.getType().invoke(Integer.valueOf(i - eg6VarM.a));
    }

    public abstract jn b();

    public final Object c(int i) {
        Object objInvoke;
        eg6 eg6VarM = b().m(i);
        int i2 = i - eg6VarM.a;
        Function1 key = eg6VarM.c.getKey();
        return (key == null || (objInvoke = key.invoke(Integer.valueOf(i2))) == null) ? new DefaultLazyKey(i) : objInvoke;
    }
}
