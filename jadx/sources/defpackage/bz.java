package defpackage;

import android.graphics.Bitmap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class bz implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ yc0 b;

    public /* synthetic */ bz(yc0 yc0Var, int i) {
        this.a = i;
        this.b = yc0Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        yc0 yc0Var = this.b;
        switch (i) {
            case 0:
                String str = (String) obj;
                Bitmap bitmap = (Bitmap) obj2;
                str.getClass();
                bitmap.getClass();
                Map mapSingletonMap = Collections.singletonMap(str, bitmap);
                mapSingletonMap.getClass();
                for (Map.Entry entry : mapSingletonMap.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Bitmap bitmap2 = (Bitmap) entry.getValue();
                    yc0 yc0Var2 = this.b;
                    yc0Var2.m(str2, bitmap2);
                    String strConcat = str2.concat("#2");
                    xh3 xh3Var = yc0Var2.d;
                    fv3 fv3Var = q84.a;
                    wye.e(xh3Var, ut3.c, null, new s8(8, (jf3) null, bitmap2, yc0Var2, strConcat), 2);
                }
                return iicVar;
            case 1:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                str3.getClass();
                str4.getClass();
                HashMap map = yc0Var.f;
                fc0 fc0Var = (fc0) map.get(str3);
                if (fc0Var instanceof ec0) {
                    yc0Var.h(((ec0) fc0Var).a, str4);
                    return iicVar;
                }
                dc0 dc0Var = dc0.a;
                if (rg6.d(fc0Var, dc0Var)) {
                    map.put(str4, dc0Var);
                    yc0Var.j.put(str3, str4);
                    yc0Var.d("animation:".concat(str4));
                    return iicVar;
                }
                if ((fc0Var instanceof cc0) || fc0Var == null) {
                    return iicVar;
                }
                x21.d();
                return null;
            default:
                String str5 = (String) obj;
                ((Double) obj2).getClass();
                str5.getClass();
                nc0 nc0VarL = yc0Var.l(new uc2(str5, null, null, null, false, null, null, null, null, null, false, null, false, null, 16382));
                if (nc0VarL instanceof lc0) {
                    return new su1(new fn(((lc0) nc0VarL).a));
                }
                if (nc0VarL instanceof kc0) {
                    return ru1.a;
                }
                if (rg6.d(nc0VarL, mc0.a) || nc0VarL == null) {
                    return tu1.a;
                }
                x21.d();
                return null;
        }
    }
}
