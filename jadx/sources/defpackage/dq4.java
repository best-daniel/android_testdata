package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dq4 extends mv6 implements Function1 {
    public final /* synthetic */ p09 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ gr d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dq4(p09 p09Var, long j, long j2, gr grVar) {
        super(1);
        this.a = p09Var;
        this.b = j;
        this.c = j2;
        this.d = grVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long j = this.b;
        long j2 = this.c;
        p09 p09Var = this.a;
        ((o09) obj).g(p09Var);
        p09Var.i0(pa6.e((((long) (((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) (((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L), p09Var.e), 0.0f, this.d);
        return iic.a;
    }
}
