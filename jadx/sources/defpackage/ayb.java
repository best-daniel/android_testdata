package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ayb implements bb5 {
    public final /* synthetic */ int X;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ Modifier b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ ayb(int i, Modifier modifier, long j, long j2, z23 z23Var, bb5 bb5Var, z23 z23Var2, int i2) {
        this.X = i;
        this.b = modifier;
        this.c = j;
        this.d = j2;
        this.e = z23Var;
        this.f = bb5Var;
        this.g = z23Var2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        int i2 = this.X;
        iic iicVar = iic.a;
        Object obj3 = this.f;
        Object obj4 = this.g;
        Object obj5 = this.e;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(1597441);
                d7f.a(this.X, this.b, this.c, this.d, (z23) obj5, (bb5) obj3, (z23) obj4, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                d7f.b(this.b, this.c, this.d, (z23) obj5, (bb5) obj3, (z23) obj4, (Composer) obj, iH2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                h9f.a((List) obj5, (w65) obj4, this.c, this.d, (g9c) obj3, this.b, (Composer) obj, iH3);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ ayb(Modifier modifier, long j, long j2, z23 z23Var, bb5 bb5Var, z23 z23Var2, int i) {
        this.b = modifier;
        this.c = j;
        this.d = j2;
        this.e = z23Var;
        this.f = bb5Var;
        this.g = z23Var2;
        this.X = i;
    }

    public /* synthetic */ ayb(List list, w65 w65Var, long j, long j2, g9c g9cVar, Modifier modifier, int i) {
        this.e = list;
        this.g = w65Var;
        this.c = j;
        this.d = j2;
        this.f = g9cVar;
        this.b = modifier;
        this.X = i;
    }
}
