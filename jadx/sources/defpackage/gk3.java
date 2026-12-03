package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gk3 extends mv6 implements bb5 {
    public final /* synthetic */ fdc a;
    public final /* synthetic */ Modifier b;
    public final /* synthetic */ f05 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ z23 e;
    public final /* synthetic */ int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk3(fdc fdcVar, Modifier modifier, f05 f05Var, Function1 function1, z23 z23Var, int i) {
        super(2);
        this.a = fdcVar;
        this.b = modifier;
        this.c = f05Var;
        this.d = function1;
        this.e = z23Var;
        this.f = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        llf.a(this.a, this.b, this.c, this.d, this.e, (Composer) obj, bc3.h(this.f | 1));
        return iic.a;
    }
}
