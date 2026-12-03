package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class id4 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ id4(z80 z80Var, iz2 iz2Var, boolean z, boolean z2, ma5 ma5Var, sub subVar, int i) {
        this.e = z80Var;
        this.f = iz2Var;
        this.b = z;
        this.c = z2;
        this.g = ma5Var;
        this.X = subVar;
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
                ((Integer) obj2).intValue();
                int iH = bc3.h(i2 | 1);
                dze.c((zd4) obj6, (lha) obj5, (tc6) obj4, (Map) obj3, this.b, this.c, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                tub.b((Modifier) obj6, this.b, this.c, (sub) obj5, (r58) obj4, (e3b) obj3, (Composer) obj, iH2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                vbf.b((z80) obj6, (iz2) obj5, this.b, this.c, (ma5) obj4, (sub) obj3, (Composer) obj, iH3);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ id4(zd4 zd4Var, lha lhaVar, tc6 tc6Var, Map map, boolean z, boolean z2, int i) {
        this.e = zd4Var;
        this.f = lhaVar;
        this.g = tc6Var;
        this.X = map;
        this.b = z;
        this.c = z2;
        this.d = i;
    }

    public /* synthetic */ id4(Modifier modifier, boolean z, boolean z2, sub subVar, r58 r58Var, e3b e3bVar, int i) {
        this.e = modifier;
        this.b = z;
        this.c = z2;
        this.f = subVar;
        this.g = r58Var;
        this.X = e3bVar;
        this.d = i;
    }
}
