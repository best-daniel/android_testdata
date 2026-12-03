package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gv1 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ g9c c;
    public final /* synthetic */ y28 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ gv1(String str, String str2, fn fnVar, boolean z, g9c g9cVar, y28 y28Var, ma5 ma5Var, int i) {
        this.f = str;
        this.g = str2;
        this.X = fnVar;
        this.b = z;
        this.c = g9cVar;
        this.d = y28Var;
        this.Y = ma5Var;
        this.e = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.e;
        Object obj3 = this.Y;
        Object obj4 = this.X;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                sv1.e((String) obj6, (String) obj5, (fn) obj4, this.b, this.c, this.d, (ma5) obj3, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                e72.b((List) obj6, this.b, (n52) obj5, (m72) obj4, this.c, (id0) obj3, this.d, (Composer) obj, iH2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                e72.f((List) obj6, (Function1) obj5, (nx1) obj4, this.b, (p52) obj3, this.c, this.d, (Composer) obj, iH3);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ gv1(List list, Function1 function1, nx1 nx1Var, boolean z, p52 p52Var, g9c g9cVar, y28 y28Var, int i) {
        this.f = list;
        this.g = function1;
        this.X = nx1Var;
        this.b = z;
        this.Y = p52Var;
        this.c = g9cVar;
        this.d = y28Var;
        this.e = i;
    }

    public /* synthetic */ gv1(List list, boolean z, n52 n52Var, m72 m72Var, g9c g9cVar, id0 id0Var, y28 y28Var, int i) {
        this.f = list;
        this.b = z;
        this.g = n52Var;
        this.X = m72Var;
        this.c = g9cVar;
        this.Y = id0Var;
        this.d = y28Var;
        this.e = i;
    }
}
