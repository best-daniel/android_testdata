package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class at extends mv6 implements Function1 {
    public final /* synthetic */ ct a;
    public final /* synthetic */ p09 b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at(ct ctVar, p09 p09Var, long j) {
        super(1);
        this.a = ctVar;
        this.b = p09Var;
        this.c = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        zh zhVar = this.a.F1.b;
        p09 p09Var = this.b;
        o09.l((o09) obj, p09Var, zhVar.a((((long) p09Var.b) & 4294967295L) | (((long) p09Var.a) << 32), this.c, vv6.a));
        return iic.a;
    }
}
