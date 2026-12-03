package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hv1 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ hv1(z23 z23Var, String str, String str2, g9c g9cVar, String str3, int i, bb5 bb5Var, int i2, int i3) {
        this.e = z23Var;
        this.f = str;
        this.g = str2;
        this.Y = g9cVar;
        this.X = str3;
        this.b = i;
        this.Z = bb5Var;
        this.c = i2;
        this.d = i3;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj3 = this.Z;
        Object obj4 = this.Y;
        Object obj5 = this.X;
        Object obj6 = this.g;
        Object obj7 = this.f;
        Object obj8 = this.e;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                sv1.a((z23) obj8, (String) obj7, (String) obj6, (g9c) obj4, (String) obj5, this.b, (bb5) obj3, (Composer) obj, bc3.h(this.c | 1), this.d);
                break;
            default:
                nr4 nr4Var = (nr4) obj8;
                ns9 ns9Var = (ns9) obj7;
                b bVar = (b) obj6;
                rd6 rd6Var = (rd6) obj5;
                iz2 iz2Var = (iz2) obj4;
                Modifier modifier = (Modifier) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(1 & iIntValue, (iIntValue & 3) != 2)) {
                    qc5Var.Y();
                } else {
                    boolean zI = qc5Var.i(nr4Var) | qc5Var.i(ns9Var) | qc5Var.i(bVar);
                    int i2 = this.b;
                    boolean zE = zI | qc5Var.e(i2);
                    int i3 = this.c;
                    boolean zE2 = zE | qc5Var.e(i3);
                    Object objS = qc5Var.S();
                    if (zE2 || objS == s43.a) {
                        b72 b72Var = new b72(nr4Var, ns9Var, bVar, i2, i3);
                        qc5Var.o0(b72Var);
                        objS = b72Var;
                    }
                    sd6.a((Function1) objS, xse.k(2099805956, new xg(this.d, rd6Var, iz2Var, modifier), qc5Var), qc5Var, 48);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ hv1(nr4 nr4Var, ns9 ns9Var, b bVar, int i, int i2, int i3, rd6 rd6Var, iz2 iz2Var, Modifier modifier) {
        this.e = nr4Var;
        this.f = ns9Var;
        this.g = bVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.X = rd6Var;
        this.Y = iz2Var;
        this.Z = modifier;
    }
}
