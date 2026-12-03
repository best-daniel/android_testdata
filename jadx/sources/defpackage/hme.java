package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hme implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;

    public /* synthetic */ hme(Object obj, int i, int i2) {
        this.a = i2;
        this.b = obj;
        this.c = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                ((x7a) obj2).o0(i2);
                break;
            case 1:
                ((x7a) obj2).o0(i2);
                break;
            case 2:
                ((x7a) obj2).o0(i2);
                break;
            case 3:
                ((x7a) obj2).o0(i2);
                break;
            case 4:
                ((x7a) obj2).o0(i2);
                break;
            default:
                uv6 uv6Var = (uv6) obj;
                uv6Var.getClass();
                ((hd2) obj2).b.put(Integer.valueOf(i2), uv6Var);
                break;
        }
        return iicVar;
    }
}
