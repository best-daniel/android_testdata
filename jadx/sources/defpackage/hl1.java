package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hl1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hl1(Function1 function1, int i, int i2) {
        this.a = i2;
        this.b = function1;
        this.c = i;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                function1.invoke(Integer.valueOf(i2));
                return Boolean.TRUE;
            case 1:
                function1.invoke(Integer.valueOf(i2));
                return iicVar;
            case 2:
                function1.invoke(Integer.valueOf(i2));
                return iicVar;
            default:
                function1.invoke(Integer.valueOf(i2));
                return iicVar;
        }
    }
}
