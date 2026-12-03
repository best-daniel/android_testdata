package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d0c implements PointerInputEventHandler {
    public final /* synthetic */ g0c a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ h0c c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ rd6 e;
    public final /* synthetic */ iz2 f;
    public final /* synthetic */ nr4 g;

    public d0c(g0c g0cVar, Function1 function1, h0c h0cVar, Function1 function2, rd6 rd6Var, iz2 iz2Var, nr4 nr4Var) {
        this.a = g0cVar;
        this.b = function1;
        this.c = h0cVar;
        this.d = function2;
        this.e = rd6Var;
        this.f = iz2Var;
        this.g = nr4Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(f59 f59Var, jf3 jf3Var) {
        return pn7.c(f59Var, new c0c(this.a, this.b, this.c, this.d, this.e, this.f, this.g, null), jf3Var);
    }
}
