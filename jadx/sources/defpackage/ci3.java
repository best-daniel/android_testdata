package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ci3 extends mv6 implements Function1 {
    public final /* synthetic */ oo9 a;
    public final /* synthetic */ cf3 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ bb5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci3(oo9 oo9Var, cf3 cf3Var, long j, bb5 bb5Var) {
        super(1);
        this.a = oo9Var;
        this.b = cf3Var;
        this.c = j;
        this.d = bb5Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        oo9 oo9Var = this.a;
        wx3 wx3Var = (wx3) oo9Var.a;
        if (wx3Var != null) {
            wx3Var.cancel(null);
        }
        oo9Var.a = wye.a(this.b, null, null, new mf0(this.c, this.d, obj, (jf3) null), 3);
        return iic.a;
    }
}
