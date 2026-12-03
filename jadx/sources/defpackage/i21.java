package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i21 extends ob5 implements Function3 {
    public static final i21 a = new i21(3, l21.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) throws Throwable {
        l21 l21Var = (l21) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = l21.d;
        l21Var.getClass();
        if (obj3 != n21.l) {
            return obj3;
        }
        throw l21Var.q();
    }
}
