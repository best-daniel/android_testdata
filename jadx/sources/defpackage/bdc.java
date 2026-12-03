package defpackage;

import androidx.compose.runtime.j;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bdc {
    public final xec a;
    public final y68 b = j.f(null);
    public final /* synthetic */ fdc c;

    public bdc(fdc fdcVar, xec xecVar, String str) {
        this.c = fdcVar;
        this.a = xecVar;
    }

    public final adc a(Function1 function1, Function1 function2) {
        y68 y68Var = this.b;
        adc adcVar = (adc) ((tbb) y68Var).getValue();
        fdc fdcVar = this.c;
        if (adcVar == null) {
            Object objInvoke = function2.invoke(fdcVar.a.u());
            Object objInvoke2 = function2.invoke(fdcVar.a.u());
            xec xecVar = this.a;
            mu muVar = (mu) xecVar.a.invoke(objInvoke2);
            muVar.d();
            edc edcVar = new edc(fdcVar, objInvoke, muVar, xecVar);
            adcVar = new adc(this, edcVar, function1, function2);
            ((tbb) y68Var).setValue(adcVar);
            fdcVar.i.add(edcVar);
        }
        adcVar.c = function2;
        adcVar.b = function1;
        adcVar.c(fdcVar.f());
        return adcVar;
    }
}
