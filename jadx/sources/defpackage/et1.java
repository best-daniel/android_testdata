package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class et1 implements ma5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ xh3 c;
    public final /* synthetic */ y68 d;
    public final /* synthetic */ y68 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object y1;

    public /* synthetic */ et1(int i, q7 q7Var, ks1 ks1Var, ss1 ss1Var, xh3 xh3Var, y68 y68Var, y68 y68Var2, y68 y68Var3, y68 y68Var4, y68 y68Var5) {
        this.b = i;
        this.d = y68Var;
        this.e = y68Var2;
        this.Y = ks1Var;
        this.c = xh3Var;
        this.Z = q7Var;
        this.y1 = ss1Var;
        this.f = y68Var3;
        this.g = y68Var4;
        this.X = y68Var5;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 1;
        Object obj = this.y1;
        Object obj2 = this.Z;
        Object obj3 = this.Y;
        xh3 xh3Var = this.c;
        Object obj4 = this.X;
        Object obj5 = this.g;
        int i3 = this.b;
        Object obj6 = this.f;
        jf3 jf3Var = null;
        switch (i) {
            case 0:
                ks1 ks1Var = (ks1) obj3;
                q7 q7Var = (q7) obj2;
                ss1 ss1Var = (ss1) obj;
                y68 y68Var = (y68) obj6;
                y68 y68Var2 = (y68) obj5;
                y68 y68Var3 = (y68) obj4;
                y68 y68Var4 = this.d;
                if (!((Boolean) y68Var4.getValue()).booleanValue()) {
                    y68 y68Var5 = this.e;
                    if (((pa4) y68Var5.getValue()) == null) {
                        pa4 pa4Var = new pa4(i3, cn4.a);
                        String str = ks1Var.c;
                        if (str != null) {
                            y68Var5.setValue(pa4Var);
                            wt1.g(y68Var4, true);
                            wye.e(xh3Var, null, null, new tt1(q7Var, str, pa4Var, ks1Var, ss1Var, y68Var, y68Var5, y68Var2, y68Var4, y68Var3, null), 3);
                        }
                    }
                }
                break;
            default:
                yc0 yc0Var = (yc0) obj5;
                ArrayList arrayList = (ArrayList) obj4;
                Context context = (Context) obj3;
                View view = (View) obj2;
                vd2 vd2Var = (vd2) obj;
                Bitmap bitmap = (Bitmap) ((rf2) obj6).d.invoke(Integer.valueOf(i3));
                Object rc0Var = bitmap != null ? new rc0(bitmap, jf3Var, i2) : yc0Var.q;
                y68 y68Var6 = this.d;
                if (!((Boolean) y68Var6.getValue()).booleanValue() && rc0Var != null) {
                    uc2 uc2Var = (uc2) arrayList.get(i3);
                    y68Var6.setValue(Boolean.TRUE);
                    wye.e(xh3Var, null, null, new aw(context, view, uc2Var, rc0Var, vd2Var, y68Var6, this.e, (jf3) null, 4), 3);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ et1(rf2 rf2Var, int i, yc0 yc0Var, ArrayList arrayList, xh3 xh3Var, y68 y68Var, Context context, View view, vd2 vd2Var, y68 y68Var2) {
        this.f = rf2Var;
        this.b = i;
        this.g = yc0Var;
        this.X = arrayList;
        this.c = xh3Var;
        this.d = y68Var;
        this.Y = context;
        this.Z = view;
        this.y1 = vd2Var;
        this.e = y68Var2;
    }
}
