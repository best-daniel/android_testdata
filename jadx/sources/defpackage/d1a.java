package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d1a extends utb implements Function3 {
    public /* synthetic */ boolean a;
    public /* synthetic */ Double b;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        d1a d1aVar = new d1a(3, (jf3) obj3);
        d1aVar.a = zBooleanValue;
        d1aVar.b = (Double) obj2;
        return d1aVar.invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        Double d = this.b;
        mwc.g(obj);
        return Boolean.valueOf(z || d != null);
    }
}
