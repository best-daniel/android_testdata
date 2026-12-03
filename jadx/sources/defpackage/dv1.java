package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dv1 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ List b;
    public final /* synthetic */ g9c c;
    public final /* synthetic */ y28 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dv1(z52 z52Var, List list, m72 m72Var, g9c g9cVar, String str, id0 id0Var, Function1 function1, y28 y28Var, int i) {
        this.f = z52Var;
        this.b = list;
        this.g = m72Var;
        this.c = g9cVar;
        this.X = str;
        this.Y = id0Var;
        this.Z = function1;
        this.d = y28Var;
        this.e = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.e;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.g;
        Object obj7 = this.f;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                sv1.g(this.b, (a73) obj7, (s7b) obj6, this.c, this.d, (ma5) obj5, (yc0) obj4, (ud2) obj3, (Composer) obj, iH);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                e72.o((z52) obj7, this.b, (m72) obj6, this.c, (String) obj5, (id0) obj4, (Function1) obj3, this.d, (Composer) obj, iH2);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ dv1(List list, a73 a73Var, s7b s7bVar, g9c g9cVar, y28 y28Var, ma5 ma5Var, yc0 yc0Var, ud2 ud2Var, int i) {
        this.b = list;
        this.f = a73Var;
        this.g = s7bVar;
        this.c = g9cVar;
        this.d = y28Var;
        this.X = ma5Var;
        this.Y = yc0Var;
        this.Z = ud2Var;
        this.e = i;
    }
}
