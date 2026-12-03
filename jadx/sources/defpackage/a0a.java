package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a0a implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ v1b b;

    public /* synthetic */ a0a(v1b v1bVar, int i) {
        this.a = i;
        this.b = v1bVar;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        Object value;
        Function1 function1;
        Object value2;
        jn2 jn2VarI;
        Window window;
        int i = this.a;
        int i2 = 0;
        iic iicVar = iic.a;
        v1b v1bVar = this.b;
        switch (i) {
            case 0:
                clb clbVar = v1bVar.d.d;
                do {
                    value = clbVar.getValue();
                } while (!clbVar.a(value, h73.a((h73) value, null, null, null, false, false, false, false, null, false, null, null, null, null, null, null, 0, 130559)));
                return iicVar;
            case 1:
                return (xg7) ((am9) v1bVar.a.B.b).a.getValue();
            case 2:
                return Integer.valueOf(((h73) v1bVar.d.e.a.getValue()).q);
            case 3:
                return new ou5(v1bVar.f, (yn7) v1bVar.a.A0.d, new i1b(v1bVar, 4), new a0a(v1bVar, 9));
            case 4:
                v1bVar.d.O.n.b(xza.a);
                return iicVar;
            case 5:
                p73 p73Var = v1bVar.d;
                Set set = eb3.a;
                p73Var.getClass();
                w10 w10Var = p73Var.a;
                eu1 eu1Var = new eu1(p73Var, 26);
                w10Var.M1 = eu1Var;
                String str = w10Var.F1;
                if (str != null) {
                    w10Var.F1 = null;
                    eu1Var.invoke(str);
                }
                eu1 eu1Var2 = new eu1(p73Var, 27);
                w10Var.N1 = eu1Var2;
                String str2 = w10Var.G1;
                if (str2 != null) {
                    w10Var.G1 = null;
                    eu1Var2.invoke(str2);
                }
                eu1 eu1Var3 = new eu1(p73Var, 28);
                w10Var.O1 = eu1Var3;
                String str3 = w10Var.H1;
                if (str3 != null) {
                    w10Var.H1 = null;
                    eu1Var3.invoke(str3);
                }
                eu1 eu1Var4 = new eu1(p73Var, 29);
                w10Var.P1 = eu1Var4;
                String str4 = w10Var.I1;
                if (str4 != null) {
                    w10Var.I1 = null;
                    eu1Var4.invoke(str4);
                }
                f83 f83Var = new f83(p73Var, 13);
                w10Var.Q1 = f83Var;
                if (w10Var.J1) {
                    w10Var.J1 = false;
                    f83Var.invoke();
                }
                f83 f83Var2 = new f83(p73Var, 14);
                w10Var.R1 = f83Var2;
                if (w10Var.K1) {
                    w10Var.K1 = false;
                    f83Var2.invoke();
                }
                v93 v93Var = new v93(p73Var, i2);
                w10Var.V1 = v93Var;
                n20 n20Var = w10Var.L1;
                if (n20Var != null) {
                    w10Var.L1 = null;
                    v93Var.invoke(n20Var);
                }
                return iicVar;
            case 6:
                g73 g73Var = ((h73) v1bVar.d.e.a.getValue()).l;
                String str5 = v1bVar.f;
                String str6 = g73Var.c0;
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = g73Var.b0;
                if (str7 == null) {
                    str7 = "";
                }
                String str8 = g73Var.d0;
                if (str8 == null) {
                    str8 = "";
                }
                return new vf2(str5, str6, str7, str8, g73Var.m, g73Var.k, 0, null, 960);
            case 7:
                w10 w10Var2 = v1bVar.a;
                w10Var2.T1 = new i1b(v1bVar, 3);
                ArrayList arrayList = w10Var2.U1;
                if (!arrayList.isEmpty() && (function1 = w10Var2.T1) != null) {
                    List listV0 = jv2.v0(arrayList);
                    arrayList.clear();
                    function1.invoke(listV0);
                }
                p73 p73Var2 = v1bVar.d;
                Set set2 = eb3.a;
                p73Var2.getClass();
                w10 w10Var3 = p73Var2.a;
                f83 f83Var3 = new f83(p73Var2, 12);
                w10Var3.S1 = f83Var3;
                v20 v20Var = w10Var3.v.g;
                v20Var.g = true;
                if (v20Var.f && !v20Var.a) {
                    v20Var.f = false;
                    f83Var3.invoke();
                }
                return iicVar;
            case 8:
                p73 p73Var3 = v1bVar.d;
                clb clbVar2 = p73Var3.d;
                if (((h73) clbVar2.getValue()).i == f73.c) {
                    p73Var3.B.k = false;
                    do {
                        value2 = clbVar2.getValue();
                    } while (!clbVar2.a(value2, h73.a((h73) value2, null, null, null, false, false, false, false, f73.a, false, null, null, null, null, null, null, 0, 130815)));
                    Map map = r93.a;
                    w10 w10Var4 = p73Var3.a;
                    String strI = w10Var4.v0.i();
                    b12 b12Var = (strI == null || (jn2VarI = w10Var4.S0.i(strI)) == null) ? null : jn2VarI.b;
                    p73Var3.i(r93.n(b12Var != null ? (y02) b12Var.c.getValue() : null, ((h73) clbVar2.getValue()).h));
                }
                return iicVar;
            case 9:
                g23 g23Var = v1bVar.a.L;
                View decorView = (g23Var == null || (window = g23Var.getWindow()) == null) ? null : window.getDecorView();
                if (decorView instanceof ViewGroup) {
                    return (ViewGroup) decorView;
                }
                return null;
            default:
                return (cy2) v1bVar.a.o0.j.getValue();
        }
    }
}
