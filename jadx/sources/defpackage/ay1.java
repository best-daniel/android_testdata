package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ay1 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ay1(uc2 uc2Var, a73 a73Var, yc0 yc0Var, ea0 ea0Var, y28 y28Var, Modifier modifier, ma5 ma5Var, int i) {
        this.a = 3;
        this.f = uc2Var;
        this.e = a73Var;
        this.g = yc0Var;
        this.b = ea0Var;
        this.X = y28Var;
        this.Y = modifier;
        this.c = ma5Var;
        this.d = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        Object obj3 = this.Y;
        Object obj4 = this.c;
        Object obj5 = this.X;
        Object obj6 = this.b;
        Object obj7 = this.g;
        Object obj8 = this.f;
        iic iicVar = iic.a;
        int i2 = this.d;
        Object obj9 = this.e;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                mtd.h((yy1) obj9, (uc2) obj8, (id0) obj7, (g9c) obj6, (y28) obj5, (Modifier) obj3, (ma5) obj4, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                t6f.e((jh2) obj9, (String) obj8, (g9c) obj6, (r28) obj7, (a73) obj5, (ma5) obj4, (Function1) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                e72.m((ug2) obj9, (m72) obj8, (g9c) obj6, (String) obj7, (ol5) obj3, (y28) obj5, (ma5) obj4, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                i0e.b((uc2) obj8, (a73) obj9, (yc0) obj7, (ea0) obj6, (y28) obj5, (Modifier) obj3, (ma5) obj4, (Composer) obj, bc3.h(i2 | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2) | 1;
                ((z23) obj9).h(this.f, this.g, this.b, this.X, this.Y, this.c, (Composer) obj, iH);
                break;
            default:
                ((Integer) obj2).getClass();
                zve.d((List) obj9, (k90) obj8, (o90) obj7, (g9c) obj6, (r28) obj5, (Function1) obj4, (Modifier) obj3, (Composer) obj, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ay1(ug2 ug2Var, m72 m72Var, g9c g9cVar, String str, ol5 ol5Var, y28 y28Var, ma5 ma5Var, int i) {
        this.a = 2;
        this.e = ug2Var;
        this.f = m72Var;
        this.b = g9cVar;
        this.g = str;
        this.Y = ol5Var;
        this.X = y28Var;
        this.c = ma5Var;
        this.d = i;
    }

    public /* synthetic */ ay1(jh2 jh2Var, String str, g9c g9cVar, r28 r28Var, a73 a73Var, ma5 ma5Var, Function1 function1, int i) {
        this.a = 1;
        this.e = jh2Var;
        this.f = str;
        this.b = g9cVar;
        this.g = r28Var;
        this.X = a73Var;
        this.c = ma5Var;
        this.Y = function1;
        this.d = i;
    }

    public /* synthetic */ ay1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, int i2) {
        this.a = i2;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.b = obj4;
        this.X = obj5;
        this.Y = obj6;
        this.c = obj7;
        this.d = i;
    }

    public /* synthetic */ ay1(List list, k90 k90Var, o90 o90Var, g9c g9cVar, r28 r28Var, Function1 function1, Modifier modifier, int i) {
        this.a = 5;
        this.e = list;
        this.f = k90Var;
        this.g = o90Var;
        this.b = g9cVar;
        this.X = r28Var;
        this.c = function1;
        this.Y = modifier;
        this.d = i;
    }
}
