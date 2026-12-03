package androidx.compose.ui;

import defpackage.bb5;
import defpackage.r08;
import defpackage.sw2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface Modifier {
    boolean a(Function1 function1);

    Object c(Object obj, bb5 bb5Var);

    default Modifier e(Modifier modifier) {
        return modifier == r08.b ? this : new sw2(this, modifier);
    }
}
