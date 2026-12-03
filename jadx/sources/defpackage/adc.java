package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class adc implements ykb {
    public final edc a;
    public Function1 b;
    public Function1 c;
    public final /* synthetic */ bdc d;

    public adc(bdc bdcVar, edc edcVar, Function1 function1, Function1 function2) {
        this.d = bdcVar;
        this.a = edcVar;
        this.b = function1;
        this.c = function2;
    }

    public final void c(cdc cdcVar) {
        Object objInvoke = this.c.invoke(cdcVar.c());
        boolean zG = this.d.c.g();
        edc edcVar = this.a;
        if (zG) {
            edcVar.i(this.c.invoke(cdcVar.a()), objInvoke, (f05) this.b.invoke(cdcVar));
        } else {
            edcVar.j(objInvoke, (f05) this.b.invoke(cdcVar));
        }
    }

    @Override // defpackage.ykb
    public final Object getValue() {
        c(this.d.c.f());
        return ((tbb) this.a.Z).getValue();
    }
}
