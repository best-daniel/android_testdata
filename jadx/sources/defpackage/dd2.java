package defpackage;

import android.content.Context;
import android.view.View;
import java.io.File;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dd2 implements ma5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ y68 b;
    public final /* synthetic */ y68 c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ dd2(yc0 yc0Var, xh3 xh3Var, y68 y68Var, Context context, View view, vc2 vc2Var, vd2 vd2Var, y68 y68Var2) {
        this.d = yc0Var;
        this.e = xh3Var;
        this.b = y68Var;
        this.f = context;
        this.g = view;
        this.X = vc2Var;
        this.Y = vd2Var;
        this.c = y68Var2;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.d;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (i) {
            case 0:
                xh3 xh3Var = (xh3) obj6;
                Context context = (Context) obj5;
                View view = (View) obj4;
                vc2 vc2Var = (vc2) obj2;
                vd2 vd2Var = (vd2) obj;
                yz yzVar = ((yc0) obj3).q;
                if (yzVar != null) {
                    y68 y68Var = this.b;
                    if (!((Boolean) y68Var.getValue()).booleanValue()) {
                        y68Var.setValue(Boolean.TRUE);
                        wye.e(xh3Var, null, null, new aw(context, view, vc2Var, yzVar, vd2Var, y68Var, this.c, (jf3) null, 3), 3);
                    }
                }
                break;
            case 1:
                final nc6 nc6Var = (nc6) obj3;
                wv1 wv1Var = (wv1) obj6;
                final cl2 cl2Var = (cl2) obj5;
                Function1 function1 = (Function1) obj4;
                s32 s32Var = (s32) obj2;
                final y68 y68Var2 = (y68) obj;
                final y68 y68Var3 = this.b;
                if (!((Boolean) y68Var3.getValue()).booleanValue()) {
                    if (nc6Var.c.I() != null) {
                        zk2.j(nc6Var, function1, s32Var, cl2Var);
                    }
                    wv1Var.b();
                    final String strC = cl2Var.c();
                    final jh2 jh2VarH = cl2Var.h();
                    final wx3 wx3Var = (wx3) nc6Var.n.invoke(strC, jh2VarH);
                    if (wx3Var != null) {
                        y68Var3.setValue(Boolean.TRUE);
                        final y68 y68Var4 = this.c;
                        wx3Var.invokeOnCompletion(new Function1() { // from class: cj2
                            /* JADX WARN: Code duplicated, block: B:20:0x0058  */
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) {
                                Object ev9Var;
                                wx3 wx3Var2 = wx3Var;
                                Throwable th = (Throwable) obj7;
                                y68Var3.setValue(Boolean.FALSE);
                                if (th == null) {
                                    try {
                                        ev9Var = (Boolean) wx3Var2.getCompleted();
                                        ev9Var.getClass();
                                    } catch (Throwable th2) {
                                        ev9Var = new ev9(th2);
                                    }
                                    Object obj8 = Boolean.FALSE;
                                    if (ev9Var instanceof ev9) {
                                        ev9Var = obj8;
                                    }
                                    if (((Boolean) ev9Var).booleanValue()) {
                                        cl2 cl2Var2 = cl2Var;
                                        if (rg6.d(cl2Var2.c(), strC)) {
                                            cl2Var2.n("");
                                        }
                                        if (rg6.d(cl2Var2.h(), jh2VarH)) {
                                            cl2Var2.v(null);
                                        }
                                        zk2.v(nc6Var, cl2Var2, y68Var2);
                                    } else {
                                        y68Var4.setValue(Boolean.TRUE);
                                    }
                                } else {
                                    y68Var4.setValue(Boolean.TRUE);
                                }
                                return iic.a;
                            }
                        });
                    }
                }
                break;
            default:
                xh3 xh3Var2 = (xh3) obj6;
                Context context2 = (Context) obj5;
                View view2 = (View) obj4;
                File file = (File) obj3;
                String str = (String) obj2;
                vd2 vd2Var2 = (vd2) obj;
                y68 y68Var5 = this.b;
                if (!((Boolean) y68Var5.getValue()).booleanValue()) {
                    y68Var5.setValue(Boolean.TRUE);
                    wye.e(xh3Var2, null, null, new aw(context2, view2, file, str, vd2Var2, y68Var5, this.c, (jf3) null), 3);
                }
                break;
        }
        return iicVar;
    }

    public /* synthetic */ dd2(xh3 xh3Var, y68 y68Var, Context context, View view, File file, String str, vd2 vd2Var, y68 y68Var2) {
        this.e = xh3Var;
        this.b = y68Var;
        this.f = context;
        this.g = view;
        this.d = file;
        this.X = str;
        this.Y = vd2Var;
        this.c = y68Var2;
    }

    public /* synthetic */ dd2(nc6 nc6Var, wv1 wv1Var, cl2 cl2Var, y68 y68Var, Function1 function1, s32 s32Var, y68 y68Var2, y68 y68Var3) {
        this.d = nc6Var;
        this.e = wv1Var;
        this.f = cl2Var;
        this.b = y68Var;
        this.g = function1;
        this.X = s32Var;
        this.c = y68Var2;
        this.Y = y68Var3;
    }
}
