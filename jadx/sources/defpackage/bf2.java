package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bf2 implements PointerInputEventHandler {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ p24 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ yr d;
    public final /* synthetic */ ArrayList e;
    public final /* synthetic */ xh3 f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ y68 h;

    public bf2(boolean z, p24 p24Var, int i, yr yrVar, ArrayList arrayList, xh3 xh3Var, Function1 function1, y68 y68Var) {
        this.a = z;
        this.b = p24Var;
        this.c = i;
        this.d = yrVar;
        this.e = arrayList;
        this.f = xh3Var;
        this.g = function1;
        this.h = y68Var;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(f59 f59Var, jf3 jf3Var) {
        if (!this.a) {
            return iic.a;
        }
        double d = nd2.b;
        p24 p24Var = this.b;
        double dC = d * ((double) p24Var.c());
        return pn7.c(f59Var, new af2(this.c, ((double) p24Var.c()) * 8.0d, this.d, dC, this.e, this.f, this.g, this.h, null), jf3Var);
    }
}
