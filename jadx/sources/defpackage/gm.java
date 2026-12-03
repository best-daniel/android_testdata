package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gm extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ cb5 d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ cb5 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gm(cb5 cb5Var, Object obj, cb5 cb5Var2, int i, int i2, int i3) {
        super(2);
        this.a = i3;
        this.d = cb5Var;
        this.e = obj;
        this.f = cb5Var2;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.b;
        cb5 cb5Var = this.f;
        Object obj3 = this.e;
        cb5 cb5Var2 = this.d;
        switch (i) {
            case 0:
                ((Number) obj2).intValue();
                i48.b((ma5) cb5Var2, (m44) obj3, (z23) cb5Var, (Composer) obj, bc3.h(i2 | 1), this.c);
                break;
            default:
                ((Number) obj2).intValue();
                bc3.a((Function1) cb5Var2, (Modifier) obj3, (Function1) cb5Var, (Composer) obj, bc3.h(i2 | 1), this.c);
                break;
        }
        return iicVar;
    }
}
