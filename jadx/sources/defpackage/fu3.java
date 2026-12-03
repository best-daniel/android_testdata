package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.RemoteException;
import android.os.StrictMode;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleDestroyedException;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fu3 implements v27 {
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;

    public fu3(z27 z27Var) {
        this.a = 6;
        this.b = z27Var;
        rs2 rs2Var = rs2.c;
        Class<?> cls = z27Var.getClass();
        ps2 ps2Var = (ps2) rs2Var.a.get(cls);
        this.c = ps2Var == null ? rs2Var.a(cls, null) : ps2Var;
    }

    public void a(g27 g27Var) {
        dq7 dq7Var = (dq7) this.b;
        switch (pp7.a[g27Var.ordinal()]) {
            case 1:
                aj0 aj0Var = dq7Var.a;
                yaa yaaVar = (yaa) aj0Var.b;
                if (yaaVar == null) {
                    aj0Var.c(1);
                } else {
                    try {
                        hbf hbfVar = (hbf) yaaVar.c;
                        hbfVar.k(hbfVar.i(), 5);
                    } catch (RemoteException e) {
                        omc.l(e);
                        return;
                    }
                }
                break;
            case 2:
                Bundle bundle = new Bundle();
                dq7Var.getClass();
                StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
                try {
                    aj0 aj0Var2 = dq7Var.a;
                    aj0Var2.getClass();
                    aj0Var2.d(bundle, new n7d(aj0Var2, bundle));
                    if (((yaa) aj0Var2.b) == null) {
                        aj0.b(dq7Var);
                    }
                    StrictMode.setThreadPolicy(threadPolicy);
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicy);
                    throw th;
                }
                break;
            case 3:
                aj0 aj0Var3 = dq7Var.a;
                aj0Var3.getClass();
                aj0Var3.d(null, new y7d(aj0Var3, 0));
                break;
            case 4:
                aj0 aj0Var4 = dq7Var.a;
                aj0Var4.getClass();
                aj0Var4.d(null, new y7d(aj0Var4, 1));
                break;
            case 5:
                aj0 aj0Var5 = dq7Var.a;
                yaa yaaVar2 = (yaa) aj0Var5.b;
                if (yaaVar2 == null) {
                    aj0Var5.c(5);
                } else {
                    try {
                        hbf hbfVar2 = (hbf) yaaVar2.c;
                        hbfVar2.k(hbfVar2.i(), 4);
                    } catch (RemoteException e2) {
                        omc.l(e2);
                        return;
                    }
                }
                break;
            case 6:
                aj0 aj0Var6 = dq7Var.a;
                yaa yaaVar3 = (yaa) aj0Var6.b;
                if (yaaVar3 == null) {
                    aj0Var6.c(4);
                } else {
                    try {
                        hbf hbfVar3 = (hbf) yaaVar3.c;
                        hbfVar3.k(hbfVar3.i(), 13);
                    } catch (RemoteException e3) {
                        omc.l(e3);
                        return;
                    }
                }
                break;
            default:
                rr3.f(g27Var, "Unsupported lifecycle event: ");
                return;
        }
        this.c = g27Var.a();
    }

    public void b(h27 h27Var) {
        while (true) {
            h27 h27Var2 = (h27) this.c;
            if (h27Var2 == h27Var) {
                return;
            }
            int iCompareTo = h27Var2.compareTo(h27Var);
            h27 h27Var3 = (h27) this.c;
            if (iCompareTo < 0) {
                g27.Companion.getClass();
                g27 g27VarB = e27.b(h27Var3);
                if (g27VarB == null) {
                    x21.j((h27) this.c, "no event up from ");
                    return;
                }
                a(g27VarB);
            } else if (h27Var3.compareTo(h27Var) > 0) {
                e27 e27Var = g27.Companion;
                h27 h27Var4 = (h27) this.c;
                e27Var.getClass();
                g27 g27VarA = e27.a(h27Var4);
                if (g27VarA == null) {
                    x21.j((h27) this.c, "no event down from ");
                    return;
                }
                a(g27VarA);
            } else {
                continue;
            }
        }
    }

    @Override // defpackage.v27
    public final void onStateChanged(a37 a37Var, g27 g27Var) {
        Object ev9Var;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                du3 du3Var = (du3) obj;
                switch (eu3.a[g27Var.ordinal()]) {
                    case 1:
                        du3Var.onCreate(a37Var);
                        break;
                    case 2:
                        du3Var.onStart(a37Var);
                        break;
                    case 3:
                        du3Var.onResume(a37Var);
                        break;
                    case 4:
                        du3Var.onPause(a37Var);
                        break;
                    case 5:
                        du3Var.onStop(a37Var);
                        break;
                    case 6:
                        du3Var.onDestroy(a37Var);
                        break;
                    case 7:
                        oq3.n("ON_ANY must not been send by anybody");
                        break;
                    default:
                        x21.d();
                        break;
                }
                v27 v27Var = (v27) this.c;
                if (v27Var != null) {
                    v27Var.onStateChanged(a37Var, g27Var);
                }
                break;
            case 1:
                y85 y85Var = (y85) obj;
                u85 u85Var = (u85) this.c;
                if (!u85Var.d.N()) {
                    a37Var.getLifecycle().d(this);
                    if (((FrameLayout) y85Var.a).isAttachedToWindow()) {
                        u85Var.o(y85Var);
                    }
                    break;
                }
                break;
            case 2:
                if (g27Var == g27.ON_DESTROY) {
                    ((Handler) obj).removeCallbacks((i6) this.c);
                    a37Var.getLifecycle().d(this);
                }
                break;
            case 3:
                if (g27Var == g27.ON_START) {
                    ((j27) obj).d(this);
                    ((s9a) this.c).d();
                }
                break;
            case 4:
                if (pp7.a[g27Var.ordinal()] != 1) {
                    b(g27Var.a());
                } else {
                    h27 h27Var = (h27) this.c;
                    h27 h27Var2 = h27.c;
                    if (h27Var.compareTo(h27Var2) > 0) {
                        b(h27Var2);
                    }
                }
                break;
            case 5:
                ki8 ki8Var = (ki8) obj;
                int i2 = pi8.a[g27Var.ordinal()];
                if (i2 == 1) {
                    ki8Var.g(true);
                    break;
                } else if (i2 == 2) {
                    ki8Var.g(false);
                    break;
                } else if (i2 == 3) {
                    ki8Var.e();
                    ((j27) this.c).d(this);
                    break;
                }
                break;
            case 6:
                z27 z27Var = (z27) obj;
                HashMap map = ((ps2) this.c).a;
                ps2.a((List) map.get(g27Var), a37Var, g27Var, z27Var);
                ps2.a((List) map.get(g27.ON_ANY), a37Var, g27Var, z27Var);
                break;
            default:
                ji1 ji1Var = (ji1) this.c;
                j27 j27Var = (j27) obj;
                g27.Companion.getClass();
                if (g27Var == e27.c(h27.e)) {
                    j27Var.d(this);
                    try {
                        ev9Var = iic.a;
                    } catch (Throwable th) {
                        ev9Var = new ev9(th);
                    }
                    ji1Var.resumeWith(ev9Var);
                } else if (g27Var == g27.ON_DESTROY) {
                    j27Var.d(this);
                    ji1Var.resumeWith(new ev9(new LifecycleDestroyedException(null)));
                }
                break;
        }
    }

    public /* synthetic */ fu3(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public fu3(j27 j27Var, ji1 ji1Var, ik0 ik0Var) {
        this.a = 7;
        this.b = j27Var;
        this.c = ji1Var;
    }

    public fu3(ki8 ki8Var, qi8 qi8Var, j27 j27Var) {
        this.a = 5;
        this.b = ki8Var;
        this.c = j27Var;
    }

    public fu3(dq7 dq7Var) {
        this.a = 4;
        dq7Var.getClass();
        this.b = dq7Var;
        this.c = h27.b;
    }

    public fu3(u85 u85Var, y85 y85Var) {
        this.a = 1;
        this.c = u85Var;
        this.b = y85Var;
    }
}
