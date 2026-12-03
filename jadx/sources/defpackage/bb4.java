package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bb4 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ fb4 b;

    public /* synthetic */ bb4(fb4 fb4Var, int i) {
        this.a = i;
        this.b = fb4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        fb4 fb4Var = this.b;
        switch (i) {
            case 0:
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                fb4Var.e = uv6Var;
                return iicVar;
            case 1:
                uv6 uv6Var2 = (uv6) obj;
                uv6Var2.getClass();
                fb4Var.d = uv6Var2;
                return iicVar;
            case 2:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return ((Boolean) ((tbb) fb4Var.c).getValue()).booleanValue() ? pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, false, null, null, null, false, false, true, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -131073) : pc6Var;
            case 3:
                fb4Var.a(((Number) ((yr) obj).e()).floatValue());
                return iicVar;
            default:
                fb4Var.a(Math.max(0.0f, ((Number) ((yr) obj).e()).floatValue()));
                return iicVar;
        }
    }
}
