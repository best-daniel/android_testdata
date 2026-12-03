package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class db4 implements PointerInputEventHandler {
    public final /* synthetic */ gb4 a;
    public final /* synthetic */ fb4 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ f05 d;
    public final /* synthetic */ ma5 e;
    public final /* synthetic */ Function1 f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ y68 h;

    public db4(gb4 gb4Var, fb4 fb4Var, boolean z, f05 f05Var, ma5 ma5Var, Function1 function1, Function1 function2, y68 y68Var) {
        this.a = gb4Var;
        this.b = fb4Var;
        this.c = z;
        this.d = f05Var;
        this.e = ma5Var;
        this.f = function1;
        this.g = function2;
        this.h = y68Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(f59 f59Var, jf3 jf3Var) {
        gb4 gb4Var = this.a;
        aub aubVar = (aub) f59Var;
        float fC = aubVar.c() * ((float) gb4Var.d);
        return pn7.c(aubVar, new cb4(this.b, aubVar.c() * ((float) gb4Var.a), this.c, this.d, this.e, this.f, fC, this.g, this.h, null), jf3Var);
    }
}
