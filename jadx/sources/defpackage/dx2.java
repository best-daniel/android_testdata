package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dx2 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ l3c b;
    public final /* synthetic */ z23 c;
    public final /* synthetic */ int d;

    public /* synthetic */ dx2(l3c l3cVar, z23 z23Var, int i, int i2) {
        this.a = i2;
        this.b = l3cVar;
        this.c = z23Var;
        this.d = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.d;
        z23 z23Var = this.c;
        l3c l3cVar = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                cdf.b(l3cVar, z23Var, composer, bc3.h(i2 | 1));
                break;
            default:
                ujf.b(l3cVar, z23Var, composer, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }
}
