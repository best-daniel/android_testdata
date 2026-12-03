package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gsa extends u14 implements dw6, oc4, gg5 {
    public tsa E1;
    public final i1c F1;

    public gsa(su suVar, i6c i6cVar, v55 v55Var, Function1 function1, int i, boolean z, int i2, int i3, List list, Function1 function2, tsa tsaVar, ph0 ph0Var) {
        this.E1 = tsaVar;
        i1c i1cVar = new i1c(suVar, i6cVar, v55Var, function1, i, z, i2, i3, list, function2, tsaVar, ph0Var, null);
        a1(i1cVar);
        this.F1 = i1cVar;
        if (this.E1 == null) {
            throw qq6.k("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }

    @Override // defpackage.dw6
    public final int A0(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.F1.A0(nl7Var, fs7Var, i);
    }

    @Override // defpackage.t08
    public final boolean P0() {
        return false;
    }

    @Override // defpackage.dw6
    public final ks7 d(ls7 ls7Var, fs7 fs7Var, long j) {
        return this.F1.d(ls7Var, fs7Var, j);
    }

    @Override // defpackage.dw6
    public final int e0(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.F1.e0(nl7Var, fs7Var, i);
    }

    @Override // defpackage.dw6
    public final int g(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.F1.g(nl7Var, fs7Var, i);
    }

    @Override // defpackage.gg5
    public final void i0(we8 we8Var) {
        tsa tsaVar = this.E1;
        if (tsaVar != null) {
            tsaVar.d = c96.h(tsaVar.d, we8Var, null, 2);
            mta mtaVar = tsaVar.b;
            long j = tsaVar.a;
            mtaVar.a = false;
            psa psaVar = mtaVar.e;
            if (psaVar != null) {
                psaVar.invoke(Long.valueOf(j));
            }
        }
    }

    @Override // defpackage.dw6
    public final int o0(nl7 nl7Var, fs7 fs7Var, int i) {
        return this.F1.o0(nl7Var, fs7Var, i);
    }

    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) throws Throwable {
        this.F1.w0(nw6Var);
    }
}
