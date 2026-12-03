package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gr0 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ gr0(z23 z23Var, Object obj, Object obj2, Object obj3, int i) {
        this.a = 5;
        this.d = z23Var;
        this.c = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        int i2 = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.d;
        Object obj6 = this.c;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                cve.a((a69) obj6, (z23) obj5, (x9c) obj3, (z23) obj4, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                yv0.b((String) obj6, (String) obj5, (xu0) obj4, (wg) obj3, r08.b, (Composer) obj, iH);
                break;
            case 2:
                ((Integer) obj2).getClass();
                mx1.u((g9c) obj6, (r28) obj4, (ma5) obj3, (z23) obj5, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                mx1.c((ma5) obj6, (y28) obj4, (Function1) obj3, (z23) obj5, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                caf.a((su) obj6, (i6c) obj5, (Modifier) obj4, (qv2) obj3, (Composer) obj, bc3.h(1), this.b);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2) | 1;
                ((z23) obj5).e(this.c, this.e, this.f, (Composer) obj, iH2);
                break;
            case 6:
                ((Integer) obj2).intValue();
                wjf.b((String) obj6, (String) obj5, (List) obj4, (wg) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                pd6.l((df8) obj6, (bu9) obj5, (Modifier) obj4, (Modifier) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                c6f.a((ma5) obj6, (Modifier) obj5, (uz6) obj4, (kz6) obj3, (Composer) obj, bc3.h(1), this.b);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                j7f.a((Boolean) obj6, this.d, (a37) obj4, (Function1) obj3, (Composer) obj, iH3);
                break;
            case 10:
                ((Integer) obj2).getClass();
                c28.b((wo8) obj6, (yr) obj5, (f05) obj4, (f05) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                jve.c((Modifier) obj6, (jsa) obj4, (Function1) obj3, (z23) obj5, (Composer) obj, bc3.h(i2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                jze.d((z80) obj6, (q9b) obj5, (List) obj4, (Modifier) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ gr0(a69 a69Var, z23 z23Var, x9c x9cVar, z23 z23Var2, int i) {
        this.a = 0;
        this.c = a69Var;
        this.d = z23Var;
        this.f = x9cVar;
        this.e = z23Var2;
        this.b = i;
    }

    public /* synthetic */ gr0(Object obj, Object obj2, cb5 cb5Var, z23 z23Var, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.e = obj2;
        this.f = cb5Var;
        this.d = z23Var;
        this.b = i;
    }

    public /* synthetic */ gr0(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }

    public /* synthetic */ gr0(Object obj, Object obj2, Object obj3, Object obj4, int i, int i2, int i3) {
        this.a = i3;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i2;
    }

    public /* synthetic */ gr0(String str, String str2, xu0 xu0Var, wg wgVar, int i) {
        this.a = 1;
        this.c = str;
        this.d = str2;
        this.e = xu0Var;
        this.f = wgVar;
        this.b = i;
    }
}
