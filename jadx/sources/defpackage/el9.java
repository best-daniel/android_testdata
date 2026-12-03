package defpackage;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class el9 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ double b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ el9(Object obj, Object obj2, Object obj3, double d, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = d;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        float f;
        int i = this.a;
        double d = this.b;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        switch (i) {
            case 0:
                ((bg1) obj3).a(p2f.e(bjf.e((LatLng) obj2, ((Number) ((yr) obj).e()).floatValue(), d)));
                return iic.a;
            default:
                dx8 dx8Var = (dx8) obj3;
                ae4 ae4Var = (ae4) obj2;
                ykb ykbVar = (ykb) obj;
                if (dx8Var.a) {
                    f = 0.0f;
                } else if (dx8Var.b) {
                    f = ae4Var.a;
                } else {
                    double dDoubleValue = ((Number) ykbVar.getValue()).doubleValue();
                    double d2 = 0.0d;
                    if (d > 0.0d) {
                        double d3 = dDoubleValue % d;
                        if (d3 < 0.0d) {
                            d3 += d;
                        }
                        d2 = d3 / d;
                    }
                    f = (float) (d2 * 360.0d);
                    ae4Var.a = f;
                }
                return Float.valueOf(f);
        }
    }
}
