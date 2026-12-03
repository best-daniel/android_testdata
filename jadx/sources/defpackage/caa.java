package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class caa implements y9a {
    public final /* synthetic */ bb5 a;
    public final /* synthetic */ Function1 b;

    public caa(bb5 bb5Var, Function1 function1) {
        this.a = bb5Var;
        this.b = function1;
    }

    @Override // defpackage.y9a
    public final Object a(Object obj) {
        return this.b.invoke(obj);
    }

    @Override // defpackage.y9a
    public final Object b(z8a z8aVar, Object obj) {
        return this.a.invoke(z8aVar, obj);
    }
}
