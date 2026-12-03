package defpackage;

import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hk2 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ double b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hk2(Object obj, double d, int i) {
        this.a = i;
        this.c = obj;
        this.b = d;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        double dDoubleValue = 0.0d;
        double d = this.b;
        Object obj = this.c;
        switch (i) {
            case 0:
                return Double.valueOf(Math.max(((Number) ((ykb) obj).getValue()).doubleValue(), Math.max(d, 12.0d)));
            case 1:
                double dDoubleValue2 = ((Number) ((on5) ((rn5) obj)).b.invoke()).doubleValue() - d;
                return Double.valueOf(dDoubleValue2 >= 0.0d ? dDoubleValue2 : 0.0d);
            default:
                Object objInvoke = ((ag6) obj).a.invoke();
                d dVar = objInvoke instanceof d ? (d) objInvoke : null;
                if (dVar != null) {
                    InlineClassDescriptor inlineClassDescriptor = tn6.a;
                    Double dH = yob.h(dVar.a());
                    if (dH != null) {
                        dDoubleValue = dH.doubleValue();
                    }
                }
                return tn6.b(Double.valueOf(dDoubleValue + d));
        }
    }
}
