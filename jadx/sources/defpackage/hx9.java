package defpackage;

import io.livekit.android.room.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hx9 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hx9(c cVar, int i) {
        super(2);
        this.a = i;
        this.b = cVar;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                b6c b6cVar = (b6c) obj;
                String str = ((ws8) obj2).a;
                b6cVar.getClass();
                str.getClass();
                c cVar = this.b;
                cf3 cf3Var = cVar.p;
                jf3 jf3Var = null;
                if (cf3Var != null) {
                    wye.e(cf3Var, null, null, new gx9(cVar, b6cVar, str, jf3Var, 0), 3);
                    return iicVar;
                }
                rg6.l("coroutineScope");
                throw null;
            case 1:
                b6c b6cVar2 = (b6c) obj;
                String str2 = ((ws8) obj2).a;
                b6cVar2.getClass();
                str2.getClass();
                c cVar2 = this.b;
                cf3 cf3Var2 = cVar2.p;
                jf3 jf3Var2 = null;
                if (cf3Var2 != null) {
                    wye.e(cf3Var2, null, null, new gx9(cVar2, b6cVar2, str2, jf3Var2, 1), 3);
                    return iicVar;
                }
                rg6.l("coroutineScope");
                throw null;
            default:
                kx9 kx9Var = (kx9) obj;
                kx9 kx9Var2 = (kx9) obj2;
                c cVar3 = this.b;
                jx2 jx2Var = cVar3.h;
                de0 de0Var = cVar3.f;
                kx9Var.getClass();
                kx9Var2.getClass();
                if (kx9Var != kx9Var2) {
                    int iOrdinal = kx9Var.ordinal();
                    if (iOrdinal == 0) {
                        de0Var.start();
                        jx2Var.start();
                    } else if (iOrdinal == 2) {
                        de0Var.stop();
                        jx2Var.stop();
                        cVar3.k.stop();
                    }
                }
                return iicVar;
        }
    }
}
