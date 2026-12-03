package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class er1 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ List c;

    public /* synthetic */ er1(int i, int i2, List list, List list2) {
        this.a = i2;
        this.b = list;
        this.c = list2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        List list = this.c;
        List list2 = this.b;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                gr1.a(list2, list, composer, bc3.h(1));
                break;
            default:
                gr1.c(list2, list, composer, bc3.h(1));
                break;
        }
        return iicVar;
    }
}
