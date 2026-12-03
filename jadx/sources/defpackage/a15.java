package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a15 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ ls7 e;
    public final /* synthetic */ p09 f;
    public final /* synthetic */ Object g;

    public /* synthetic */ a15(Object obj, long j, int i, int i2, ls7 ls7Var, p09 p09Var, int i3) {
        this.a = i3;
        this.g = obj;
        this.b = j;
        this.c = i;
        this.d = i2;
        this.e = ls7Var;
        this.f = p09Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        p09 p09Var = this.f;
        ls7 ls7Var = this.e;
        int i2 = this.d;
        int i3 = this.c;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                long jA = ((z05) obj2).h.a(this.b, (((long) i3) << 32) | (((long) i2) & 4294967295L), ls7Var.getLayoutDirection());
                ppb.g(o09Var, p09Var, (int) (jA >> 32), (int) (4294967295L & jA));
                break;
            case 1:
                o09 o09Var2 = (o09) obj;
                o09Var2.getClass();
                long jA2 = ((yr7) obj2).g.a(this.b, (((long) i3) << 32) | (((long) i2) & 4294967295L), ls7Var.getLayoutDirection());
                ppb.g(o09Var2, p09Var, (int) (jA2 >> 32), (int) (4294967295L & jA2));
                break;
            default:
                is isVar = (is) obj2;
                o09 o09Var3 = (o09) obj;
                o09Var3.getClass();
                vv6 layoutDirection = ls7Var.getLayoutDirection();
                long j = this.b;
                long jA3 = isVar.D1.a(j, (((long) i2) & 4294967295L) | (((long) i3) << 32), layoutDirection);
                int i4 = ls7Var.getLayoutDirection() == vv6.b ? i3 - ((int) (j >> 32)) : 0;
                if (isVar.E1) {
                    i4 = (int) (jA3 >> 32);
                }
                o09.l(o09Var3, p09Var, c28.m(i4, isVar.F1 ? (int) (4294967295L & jA3) : 0, p09Var));
                break;
        }
        return iicVar;
    }
}
