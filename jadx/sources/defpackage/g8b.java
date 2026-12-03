package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g8b extends mv6 implements Function1 {
    public final /* synthetic */ long a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ls7 d;
    public final /* synthetic */ p09 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8b(h8b h8bVar, long j, int i, int i2, ls7 ls7Var, p09 p09Var) {
        super(1);
        this.a = j;
        this.b = i;
        this.c = i2;
        this.d = ls7Var;
        this.e = p09Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        o09 o09Var = (o09) obj;
        long j = (((long) this.b) << 32) | (((long) this.c) & 4294967295L);
        vv6 layoutDirection = this.d.getLayoutDirection();
        long j2 = this.a;
        float f = (((int) (j >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        float f3 = layoutDirection == vv6.a ? -1.0f : (-1.0f) * (-1.0f);
        float f4 = (1.0f - 1.0f) * f2;
        int iRound = Math.round((f3 + 1.0f) * f);
        o09.l(o09Var, this.e, (((long) Math.round(f4)) & 4294967295L) | (((long) iRound) << 32));
        return iic.a;
    }
}
