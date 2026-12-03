package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g83 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ p73 b;
    public final /* synthetic */ b12 c;

    public /* synthetic */ g83(p73 p73Var, b12 b12Var, int i) {
        this.a = i;
        this.b = p73Var;
        this.c = b12Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        p73 p73Var = this.b;
        b12 b12Var = this.c;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                p73Var.getClass();
                if (iIntValue > b12Var.g().h) {
                    wye.e(p73Var.a.c, null, null, new r83(p73Var, b12Var, iIntValue, null), 3);
                }
                return iicVar;
            case 1:
                String str = (String) obj;
                str.getClass();
                p73 p73Var2 = this.b;
                p73Var2.getClass();
                wye.e(p73Var2.a.c, null, null, new u83(p73Var2, this.c, str, null, 1), 3);
                return iicVar;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                p73 p73Var3 = this.b;
                p73Var3.getClass();
                wye.e(p73Var3.a.c, null, null, new u83(p73Var3, this.c, str2, null, 0), 3);
                return iicVar;
            case 3:
                String str3 = (String) obj;
                str3.getClass();
                ((qbb) p73Var.B.u).k();
                String str4 = b12Var.g().b;
                if (str4 == null) {
                    return null;
                }
                sb0 sb0Var = p73Var.a.x0;
                sb0Var.getClass();
                fb0 fb0Var = new fb0(str4, str3);
                HashMap map = sb0Var.B;
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    Double d = rg6.d((fb0) entry.getValue(), fb0Var) ? (Double) sb0Var.q.get((String) entry.getKey()) : null;
                    if (d != null) {
                        arrayList.add(d);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                int size = arrayList.size();
                double dDoubleValue = 0.0d;
                int i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    dDoubleValue += ((Number) obj2).doubleValue();
                }
                return Double.valueOf(dDoubleValue / ((double) arrayList.size()));
            default:
                jh2 jh2Var = (jh2) obj;
                jh2Var.getClass();
                r93.K(this.b, "Continue", jh2Var, new oo2(b12Var), null, false, 24);
                return iicVar;
        }
    }
}
