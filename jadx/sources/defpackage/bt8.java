package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bt8 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ x25 c;
    public /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bt8(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 3;
        x25 x25Var = (x25) obj;
        jf3 jf3Var = (jf3) obj3;
        switch (i) {
            case 0:
                bt8 bt8Var = new bt8(i2, jf3Var, 0);
                bt8Var.c = x25Var;
                bt8Var.d = obj2;
                return bt8Var.invokeSuspend(iicVar);
            default:
                bt8 bt8Var2 = new bt8(i2, jf3Var, 1);
                bt8Var2.c = x25Var;
                bt8Var2.d = obj2;
                return bt8Var2.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        yp3 yp3Var;
        int i = this.a;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                x25 x25Var = this.c;
                lr8 lr8Var = (lr8) this.d;
                jbc jbcVar = (jbc) lr8Var.a;
                vac vacVar = (vac) lr8Var.b;
                u25 yp3Var2 = jbcVar == null ? new yp3(new lr8(Boolean.FALSE, vacVar), 1) : new r60(11, ol.e(new po3(0, 11, jbc.class, jbcVar, "muted", "getMuted()Z")), vacVar);
                this.b = 1;
                return fy0.e(x25Var, yp3Var2, this) == zh3Var ? zh3Var : iicVar;
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    x25 x25Var2 = this.c;
                    Map map = (Map) this.d;
                    if (map.isEmpty()) {
                        yp3Var = new yp3(bn4.a, 1);
                    } else {
                        Collection<jbc> collectionValues = map.values();
                        ArrayList arrayList = new ArrayList(kv2.d(collectionValues, 10));
                        for (jbc jbcVar2 : collectionValues) {
                            arrayList.add(new r60(12, ol.e(new po3(0, 12, jbc.class, jbcVar2, "track", "getTrack()Lio/livekit/android/room/track/Track;")), jbcVar2));
                        }
                        Object[] array = jv2.v0(arrayList).toArray(new u25[0]);
                        if (array != null) {
                            yp3Var = new yp3((u25[]) array, 4);
                        } else {
                            s16.u("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                        }
                    }
                    this.b = 1;
                    return fy0.e(x25Var2, yp3Var, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i3 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
