package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e1a extends utb implements db5 {
    @Override // defpackage.db5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj2).longValue();
        e1a e1aVar = new e1a(4, (jf3) obj4);
        iic iicVar = iic.a;
        e1aVar.invokeSuspend(iicVar);
        return iicVar;
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        mwc.g(obj);
        return iic.a;
    }
}
