package defpackage;

import android.view.autofill.AutofillValue;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ch3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ dh3 b;

    public /* synthetic */ ch3(dh3 dh3Var, eua euaVar) {
        this.a = 3;
        this.b = dh3Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        boolean z = false;
        dh3 dh3Var = this.b;
        switch (i) {
            case 0:
                y68 y68Var = dh3Var.G1.t;
                Boolean bool = Boolean.TRUE;
                ((tbb) y68Var).setValue(bool);
                ((tbb) dh3Var.G1.s).setValue(bool);
                t17 t17Var = dh3Var.G1;
                AutofillValue autofillValue = ((um) obj).a;
                CharSequence textValue = autofillValue.isText() ? autofillValue.getTextValue() : null;
                textValue.getClass();
                dh3.d1(t17Var, (String) textValue, dh3Var.H1, dh3Var.I1);
                return bool;
            case 1:
                List list = (List) obj;
                if (dh3Var.G1.d() != null) {
                    g5c g5cVarD = dh3Var.G1.d();
                    g5cVarD.getClass();
                    list.add(g5cVarD.a);
                    z = true;
                }
                return Boolean.valueOf(z);
            case 2:
                dh3.d1(dh3Var.G1, ((su) obj).b, dh3Var.H1, dh3Var.I1);
                return Boolean.TRUE;
            default:
                su suVar = (su) obj;
                if (!dh3Var.H1 && dh3Var.I1) {
                    y4c y4cVar = dh3Var.G1.e;
                    if (y4cVar != null) {
                        List listN = kv2.n(new e05(), new bx2(suVar, 1));
                        t17 t17Var2 = dh3Var.G1;
                        hs3 hs3Var = t17Var2.d;
                        rg3 rg3Var = t17Var2.v;
                        t3c t3cVarA = hs3Var.a(listN);
                        y4cVar.a(null, t3cVarA);
                        rg3Var.invoke(t3cVarA);
                    } else {
                        t3c t3cVar = dh3Var.F1;
                        String str = t3cVar.a.b;
                        long j = t3cVar.b;
                        int i2 = p5c.c;
                        String string = sob.U(str, (int) (j >> 32), (int) (j & 4294967295L), suVar).toString();
                        int length = suVar.b.length() + ((int) (dh3Var.F1.b >> 32));
                        dh3Var.G1.v.invoke(new t3c(string, faf.d(length, length), 4));
                    }
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ ch3(dh3 dh3Var, int i) {
        this.a = i;
        this.b = dh3Var;
    }
}
