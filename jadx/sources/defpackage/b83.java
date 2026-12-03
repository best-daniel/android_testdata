package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b83 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ double b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ b83(p73 p73Var, ks1 ks1Var, String str, String str2, Map map, double d, int i) {
        this.e = p73Var;
        this.f = ks1Var;
        this.c = str;
        this.g = str2;
        this.X = map;
        this.b = d;
        this.d = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.d;
        Object obj3 = this.X;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                r93.a((p73) obj6, (ks1) obj5, this.c, (String) obj4, (Map) obj3, this.b, (Composer) obj, iH);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                zo4.a((Integer) obj6, this.b, this.c, (dqf) obj5, (wg) obj4, (Modifier) obj3, (Composer) obj, iH2);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ b83(Integer num, double d, String str, dqf dqfVar, wg wgVar, Modifier modifier, int i) {
        this.e = num;
        this.b = d;
        this.c = str;
        this.f = dqfVar;
        this.g = wgVar;
        this.X = modifier;
        this.d = i;
    }
}
