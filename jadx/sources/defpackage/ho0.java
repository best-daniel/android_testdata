package defpackage;

import android.graphics.drawable.AnimatedImageDrawable;
import android.location.Location;
import android.widget.ImageView;
import com.pickle.client.platform.location.b;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ho0(boolean z, f59 f59Var, d55 d55Var) {
        this.a = 6;
        this.b = z;
        this.c = d55Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        int i2 = 1;
        int i3 = 0;
        iic iicVar = iic.a;
        boolean z = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                r33 r33Var = (r33) obj2;
                ((eo0) r33Var.a).f(z);
                ((do0) r33Var.b).f(z);
                return new jo0((i37) obj, r33Var, i3);
            case 1:
                hk1 hk1Var = (hk1) obj2;
                an anVar = (an) obj;
                anVar.getClass();
                ak1 ak1Var = new ak1(anVar, hk1Var);
                nj1 nj1Var = hk1Var.n;
                anVar.a.getFrameNumber();
                return Boolean.valueOf(yf3.a(new lk1(nj1Var, ak1Var), z));
            case 2:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, null, null, null, false, false, false, null, null, null, false, null, null, null, this.b, false, false, 0.0d, null, null, null, (mzc) obj2, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -4227073);
            case 3:
                AnimatedImageDrawable animatedImageDrawable = (AnimatedImageDrawable) obj2;
                ImageView imageView = (ImageView) obj;
                imageView.getClass();
                if (imageView.getDrawable() != animatedImageDrawable) {
                    imageView.setImageDrawable(animatedImageDrawable);
                }
                if (z) {
                    if (!animatedImageDrawable.isRunning()) {
                        animatedImageDrawable.start();
                    }
                } else if (animatedImageDrawable.isRunning()) {
                    animatedImageDrawable.stop();
                }
                return iicVar;
            case 4:
                Function1 function1 = (Function1) obj2;
                String str = (String) obj;
                str.getClass();
                if (z) {
                    function1.invoke(str);
                }
                return iicVar;
            case 5:
                ykb ykbVar = (ykb) obj2;
                fw9 fw9Var = (fw9) obj;
                fw9Var.getClass();
                fw9Var.l(((Number) ykbVar.getValue()).floatValue() * 45.0f);
                fw9Var.b(z ? 0.0f : 1.0f - ((Number) ykbVar.getValue()).floatValue());
                return iicVar;
            case 6:
                d55 d55Var = (d55) obj2;
                if (z) {
                    try {
                        d55 d55Var2 = d55.b;
                        d55Var.a();
                        break;
                    } catch (Throwable unused) {
                    }
                }
                return iicVar;
            case 7:
                fb4 fb4Var = (fb4) obj2;
                fw9 fw9Var2 = (fw9) obj;
                fw9Var2.getClass();
                fw9Var2.z(z ? fb4Var.b.k() : 0.0f);
                return iicVar;
            case 8:
                ((Double) obj).doubleValue();
                ((rd6) obj2).d(pf6.a, z);
                return iicVar;
            case 9:
                b bVar = (b) obj2;
                Location location = (Location) obj;
                if (location != null && bVar.j == null && bVar.m) {
                    List list = b.v;
                    xg7 xg7VarB = m9f.b(location, z);
                    bVar.j = xg7VarB;
                    ny7 ny7Var = bVar.b;
                    ny7Var.d = xg7VarB;
                    mh7 mh7Var = (mh7) ny7Var.c;
                    if (mh7Var != null) {
                        xg7VarB = new xg7(mh7Var.a, mh7Var.b, xg7VarB.c, xg7VarB.d, xg7VarB.e);
                    }
                    ((clb) ny7Var.a).k(null, xg7VarB);
                }
                return iicVar;
            case 10:
                v3 v3Var = (v3) obj2;
                pc6 pc6Var2 = (pc6) obj;
                pc6Var2.getClass();
                return pc6.a(pc6Var2, null, null, null, z && v3Var.isEmpty(), false, false, null, null, null, false, null, null, null, false, pc6Var2.p && v3Var.isEmpty(), false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -65545);
            case 11:
                c43 c43Var = (c43) obj2;
                c43Var.F(z);
                return new jo0((i37) obj, c43Var, i2);
            case 12:
                ma5 ma5Var = (ma5) obj2;
                eua euaVar = (eua) obj;
                euaVar.getClass();
                cua.g(euaVar, 0);
                if (z) {
                    cua.b(euaVar, new t69(i2, ma5Var));
                } else {
                    euaVar.a(aua.j, iicVar);
                }
                return iicVar;
            case 13:
                w10 w10Var = (w10) obj2;
                ((b94) obj).getClass();
                r20 r20Var = w10Var.v;
                if (r20Var.l != z) {
                    r20Var.l = z;
                    g23 g23Var = r20Var.j;
                    if (g23Var != null) {
                        r20Var.a(g23Var);
                    }
                }
                return new qz6(w10Var, 6);
            default:
                p09 p09Var = (p09) obj2;
                o09 o09Var = (o09) obj;
                o09Var.getClass();
                if (z) {
                    o09Var.j(0.0f, 0, 0, p09Var);
                }
                return iicVar;
        }
    }

    public /* synthetic */ ho0(Object obj, boolean z, int i) {
        this.a = i;
        this.c = obj;
        this.b = z;
    }

    public /* synthetic */ ho0(boolean z, Object obj, int i) {
        this.a = i;
        this.b = z;
        this.c = obj;
    }
}
