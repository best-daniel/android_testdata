package defpackage;

import android.graphics.Bitmap;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hr0 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hr0(z23 z23Var, ma5 ma5Var, Modifier modifier, boolean z, xv7 xv7Var, eq8 eq8Var, int i) {
        this.a = 3;
        this.X = z23Var;
        this.d = ma5Var;
        this.e = modifier;
        this.b = z;
        this.f = xv7Var;
        this.g = eq8Var;
        this.c = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.X;
        Object obj7 = this.d;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                cve.c((a69) obj7, (x9c) obj5, (xh3) obj4, this.b, (y68) obj3, (z23) obj6, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                nwd.c((Bitmap) obj7, (kd2) obj5, this.b, (Modifier) obj4, (uc2) obj3, (yc0) obj6, (Composer) obj, iH2);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                bf3.c((String) obj7, this.b, (ye3) obj5, (Modifier) obj4, (Function3) obj3, (ma5) obj6, (Composer) obj, iH3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iH4 = bc3.h(i2 | 1);
                edf.a((z23) obj6, (ma5) obj7, (Modifier) obj5, this.b, (xv7) obj4, (eq8) obj3, (Composer) obj, iH4);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iH5 = bc3.h(i2 | 1);
                h9f.d((List) obj7, this.b, (Function1) obj5, (g9c) obj4, (r28) obj3, (Modifier) obj6, (Composer) obj, iH5);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH6 = bc3.h(i2 | 1);
                u9c.b((a69) obj7, (z23) obj6, (x9c) obj5, (Modifier) obj4, this.b, (z23) obj3, (Composer) obj, iH6);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ hr0(a69 a69Var, z23 z23Var, x9c x9cVar, Modifier modifier, boolean z, z23 z23Var2, int i) {
        this.a = 5;
        this.d = a69Var;
        this.X = z23Var;
        this.e = x9cVar;
        this.f = modifier;
        this.b = z;
        this.g = z23Var2;
        this.c = i;
    }

    public /* synthetic */ hr0(a69 a69Var, x9c x9cVar, xh3 xh3Var, boolean z, y68 y68Var, z23 z23Var, int i) {
        this.a = 0;
        this.d = a69Var;
        this.e = x9cVar;
        this.f = xh3Var;
        this.b = z;
        this.g = y68Var;
        this.X = z23Var;
        this.c = i;
    }

    public /* synthetic */ hr0(Bitmap bitmap, kd2 kd2Var, boolean z, Modifier modifier, uc2 uc2Var, yc0 yc0Var, int i) {
        this.a = 1;
        this.d = bitmap;
        this.e = kd2Var;
        this.b = z;
        this.f = modifier;
        this.g = uc2Var;
        this.X = yc0Var;
        this.c = i;
    }

    public /* synthetic */ hr0(Object obj, boolean z, Object obj2, Object obj3, Object obj4, Object obj5, int i, int i2) {
        this.a = i2;
        this.d = obj;
        this.b = z;
        this.e = obj2;
        this.f = obj3;
        this.g = obj4;
        this.X = obj5;
        this.c = i;
    }
}
