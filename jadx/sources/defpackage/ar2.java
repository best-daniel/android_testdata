package defpackage;

import android.view.autofill.AutofillValue;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ar2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ eua b;

    public /* synthetic */ ar2(eua euaVar, int i) {
        this.a = i;
        this.b = euaVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        boolean z = true;
        eua euaVar = this.b;
        switch (i) {
            case 0:
                ydc ydcVar = (ydc) obj;
                ydcVar.getClass();
                ls8 ls8Var = (ls8) ydcVar;
                ls8Var.D1 = true;
                ls8Var.C1.invoke(euaVar);
                gwe.d(ls8Var);
                return Boolean.FALSE;
            default:
                AutofillValue autofillValue = ((um) obj).a;
                Boolean boolValueOf = autofillValue.isToggle() ? Boolean.valueOf(autofillValue.getToggleValue()) : null;
                if (boolValueOf != null) {
                    w8c w8cVar = boolValueOf.booleanValue() ? w8c.a : w8c.b;
                    fq6[] fq6VarArr = cua.a;
                    dua duaVar = aua.K;
                    fq6 fq6Var = cua.a[26];
                    euaVar.a(duaVar, w8cVar);
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
        }
    }
}
