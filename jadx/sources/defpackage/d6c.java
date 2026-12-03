package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d6c extends jq0 {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.jq0
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Object c(String str, kf3 kf3Var) {
        c6c c6cVar;
        if (kf3Var instanceof c6c) {
            c6cVar = (c6c) kf3Var;
            int i = c6cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6cVar.c = i - Integer.MIN_VALUE;
            } else {
                c6cVar = new c6c(this, kf3Var);
            }
        } else {
            c6cVar = new c6c(this, kf3Var);
        }
        Object obj = c6cVar.a;
        int i2 = c6cVar.c;
        if (i2 != 0) {
            if (i2 == 1) {
                mwc.g(obj);
                return ((gv9) obj).a;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        zta ztaVar = zta.E1;
        c6cVar.c = 1;
        Object objA = this.a.a(str, ztaVar, c6cVar);
        zh3 zh3Var = zh3.a;
        return objA == zh3Var ? zh3Var : objA;
    }
}
