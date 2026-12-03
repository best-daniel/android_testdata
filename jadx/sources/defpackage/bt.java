package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bt extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ct b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt(ct ctVar, long j, int i) {
        super(1);
        this.a = i;
        this.b = ctVar;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f05 f05Var;
        int i = this.a;
        long j = 0;
        long j2 = this.c;
        ct ctVar = this.b;
        switch (i) {
            case 0:
                cdc cdcVar = (cdc) obj;
                if (!rg6.d(cdcVar.a(), ctVar.F1.a())) {
                    ykb ykbVar = (ykb) ctVar.F1.d.g(cdcVar.a());
                    j2 = ykbVar != null ? ((xa6) ykbVar.getValue()).a : 0L;
                } else if (!xa6.a(ctVar.G1, -9223372034707292160L)) {
                    j2 = ctVar.G1;
                }
                ykb ykbVar2 = (ykb) ctVar.F1.d.g(cdcVar.c());
                j = ykbVar2 != null ? ((xa6) ykbVar2.getValue()).a : 0L;
                p8b p8bVar = (p8b) ctVar.E1.getValue();
                return (p8bVar == null || (f05Var = (f05) p8bVar.b.invoke(new xa6(j2), new xa6(j))) == null) ? uhd.g(0.0f, 400.0f, null, 5) : f05Var;
            default:
                if (rg6.d(obj, ctVar.F1.a())) {
                    j = xa6.a(ctVar.G1, -9223372034707292160L) ? j2 : ctVar.G1;
                } else {
                    ykb ykbVar3 = (ykb) ctVar.F1.d.g(obj);
                    if (ykbVar3 != null) {
                        j = ((xa6) ykbVar3.getValue()).a;
                    }
                }
                return new xa6(j);
        }
    }
}
