package defpackage;

import android.app.Application;
import android.content.res.AssetManager;
import java.io.File;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ez implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w10 b;

    public /* synthetic */ ez(w10 w10Var, int i) {
        this.a = i;
        this.b = w10Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        Double d;
        Double d2;
        int i = this.a;
        String str = "request_accepted";
        String str2 = "friend_request";
        int i2 = 7;
        jf3 jf3Var = null;
        iic iicVar = iic.a;
        w10 w10Var = this.b;
        switch (i) {
            case 0:
                Application application = w10Var.a;
                new File(application.getFilesDir(), "definitions");
                AssetManager assets = application.getAssets();
                assets.getClass();
                return new ohc(new c60(assets), kv2.m("ui"));
            case 1:
                Application application2 = w10Var.a;
                new File(application2.getFilesDir(), "definitions");
                AssetManager assets2 = application2.getAssets();
                assets2.getClass();
                return new whc(new c60(assets2), kv2.m(new lr8("ui", "asset:///")));
            case 2:
                return Boolean.valueOf(w10Var.i());
            case 3:
                LinkedHashMap linkedHashMap = ((cy2) w10Var.o0.j.getValue()).c.a;
                r28 r28Var = (r28) linkedHashMap.get("chat-send-rise");
                double dDoubleValue = 0.0d;
                double dDoubleValue2 = (r28Var == null || (d2 = (Double) r28Var.c.get("typing_delay")) == null) ? 0.0d : d2.doubleValue();
                r28 r28Var2 = (r28) linkedHashMap.get("chat-activity-swap");
                if (r28Var2 != null && (d = (Double) r28Var2.c.get("min_hold")) != null) {
                    dDoubleValue = d.doubleValue();
                }
                return new pr1(dDoubleValue2, dDoubleValue);
            case 4:
                clb clbVar = w10Var.c1;
                clbVar.k(null, Long.valueOf(((Number) clbVar.getValue()).longValue() + 1));
                return iicVar;
            case 5:
                a0a a0aVar = w10Var.a2;
                if (a0aVar != null) {
                    return (vf2) a0aVar.invoke();
                }
                return null;
            case 6:
                return Boolean.valueOf(hrd.m((cy2) w10Var.o0.j.getValue()));
            case 7:
                tfb tfbVar = w10Var.G0;
                tfbVar.getClass();
                double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
                zw9 zw9Var = tfbVar.E;
                fq6[] fq6VarArr = tfb.b0;
                zw9Var.L(Double.valueOf(dCurrentTimeMillis), fq6VarArr[12]);
                String str3 = tfbVar.Z;
                if (str3 != null) {
                    qz qzVar = tfbVar.a;
                    tfb.a0.getClass();
                    String strConcat = "social.requests_checked_at.".concat(str3);
                    fq6 fq6Var = fq6VarArr[12];
                    zw9Var.getClass();
                    fq6Var.getClass();
                    qzVar.a(strConcat, String.valueOf(((Number) zw9Var.b).doubleValue()));
                }
                rx7 rx7Var = w10Var.P0;
                long jCurrentTimeMillis = System.currentTimeMillis();
                rx7Var.getClass();
                rx7Var.a(jCurrentTimeMillis, new ie6(str2, i2));
                return iicVar;
            case 8:
                w10Var.G0.T(null);
                return iicVar;
            case 9:
                rx7 rx7Var2 = w10Var.P0;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                rx7Var2.getClass();
                rx7Var2.a(jCurrentTimeMillis2, new ie6(str, i2));
                return iicVar;
            case 10:
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                rx7 rx7Var3 = w10Var.P0;
                rx7Var3.getClass();
                rx7Var3.a(jCurrentTimeMillis3, new ie6(str2, i2));
                rx7Var3.getClass();
                rx7Var3.a(jCurrentTimeMillis3, new ie6(str, i2));
                return iicVar;
            case 11:
                w10Var.G0.h();
                return iicVar;
            case 12:
                return w10Var.r.d;
            case 13:
                ew ewVar = w10Var.p;
                wye.e(ewVar.i, null, null, new zv(ewVar, jf3Var, 0), 3);
                return iicVar;
            case 14:
                return w10Var.w.h();
            case 15:
                bn1 bn1Var = w10Var.A;
                ((clb) bn1Var.f).k(null, ((bh1) bn1Var.c).i());
                ((clb) bn1Var.g).k(null, Boolean.TRUE);
                w10Var.O0.I();
                return iicVar;
            case 16:
                return Double.valueOf(((Number) w10Var.a1.b.a.getValue()).doubleValue());
            case 17:
                return Boolean.valueOf(w10Var.r1);
            default:
                return ((cy2) w10Var.o0.j.getValue()).c;
        }
    }
}
