package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class aq4 extends mv6 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ hq4 b;
    public final /* synthetic */ ht4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aq4(hq4 hq4Var, ht4 ht4Var, int i) {
        super(1);
        this.a = i;
        this.b = hq4Var;
        this.c = ht4Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        f05 f05Var;
        f05 f05Var2;
        int i = this.a;
        xp4 xp4Var = xp4.c;
        xp4 xp4Var2 = xp4.b;
        xp4 xp4Var3 = xp4.a;
        float f = 1.0f;
        hq4 hq4Var = this.b;
        ht4 ht4Var = this.c;
        switch (i) {
            case 0:
                cdc cdcVar = (cdc) obj;
                if (cdcVar.b(xp4Var3, xp4Var2)) {
                    sw4 sw4Var = hq4Var.a.a;
                    return (sw4Var == null || (f05Var2 = sw4Var.a) == null) ? cq4.b : f05Var2;
                }
                if (!cdcVar.b(xp4Var2, xp4Var)) {
                    return cq4.b;
                }
                sw4 sw4Var2 = ht4Var.a.a;
                return (sw4Var2 == null || (f05Var = sw4Var2.a) == null) ? cq4.b : f05Var;
            case 1:
                int iOrdinal = ((xp4) obj).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            x21.d();
                            return null;
                        }
                        if (ht4Var.a.a != null) {
                            f = 0.0f;
                        }
                    }
                } else if (hq4Var.a.a != null) {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 2:
                cdc cdcVar2 = (cdc) obj;
                if (cdcVar2.b(xp4Var3, xp4Var2)) {
                    haa haaVar = hq4Var.a.d;
                    return haaVar != null ? haaVar.c : cq4.b;
                }
                if (!cdcVar2.b(xp4Var2, xp4Var)) {
                    return cq4.b;
                }
                haa haaVar2 = ht4Var.a.d;
                return haaVar2 != null ? haaVar2.c : cq4.b;
            default:
                int iOrdinal2 = ((xp4) obj).ordinal();
                if (iOrdinal2 == 0) {
                    haa haaVar3 = hq4Var.a.d;
                    if (haaVar3 != null) {
                        f = haaVar3.a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        x21.d();
                        return null;
                    }
                    haa haaVar4 = ht4Var.a.d;
                    if (haaVar4 != null) {
                        f = haaVar4.a;
                    }
                }
                return Float.valueOf(f);
        }
    }
}
