package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h62 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ String b;
    public final /* synthetic */ y28 c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object y1;

    public /* synthetic */ h62(dm2 dm2Var, String str, jh2 jh2Var, y28 y28Var, String str2, Function1 function1, ma5 ma5Var, z23 z23Var, int i, int i2) {
        this.g = dm2Var;
        this.b = str;
        this.X = jh2Var;
        this.c = y28Var;
        this.Y = str2;
        this.d = function1;
        this.Z = ma5Var;
        this.y1 = z23Var;
        this.e = i;
        this.f = i2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.e;
        Object obj3 = this.y1;
        Object obj4 = this.Z;
        Object obj5 = this.Y;
        Object obj6 = this.X;
        Object obj7 = this.g;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                e72.e((List) obj7, (m72) obj6, (g9c) obj5, this.b, (id0) obj4, this.d, (ol5) obj3, this.c, (Composer) obj, iH, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                ((dm2) obj7).h(this.b, (jh2) obj6, this.c, (String) obj5, this.d, (ma5) obj4, (z23) obj3, (Composer) obj, iH2, this.f);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ h62(List list, m72 m72Var, g9c g9cVar, String str, id0 id0Var, Function1 function1, ol5 ol5Var, y28 y28Var, int i, int i2) {
        this.g = list;
        this.X = m72Var;
        this.Y = g9cVar;
        this.b = str;
        this.Z = id0Var;
        this.d = function1;
        this.y1 = ol5Var;
        this.c = y28Var;
        this.e = i;
        this.f = i2;
    }
}
