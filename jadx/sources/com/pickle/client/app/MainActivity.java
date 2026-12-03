package com.pickle.client.app;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import defpackage.ah1;
import defpackage.aj4;
import defpackage.azc;
import defpackage.bh1;
import defpackage.cc;
import defpackage.cib;
import defpackage.cn4;
import defpackage.cxb;
import defpackage.cy5;
import defpackage.d1d;
import defpackage.g23;
import defpackage.gbb;
import defpackage.hn7;
import defpackage.i13;
import defpackage.iy1;
import defpackage.j48;
import defpackage.jf3;
import defpackage.jjf;
import defpackage.jo9;
import defpackage.kv9;
import defpackage.m23;
import defpackage.m30;
import defpackage.m7f;
import defpackage.ma5;
import defpackage.nb;
import defpackage.nd6;
import defpackage.ny7;
import defpackage.qc5;
import defpackage.qg3;
import defpackage.r20;
import defpackage.r26;
import defpackage.r34;
import defpackage.rg6;
import defpackage.s43;
import defpackage.sm9;
import defpackage.tbb;
import defpackage.v7;
import defpackage.w10;
import defpackage.we9;
import defpackage.wye;
import defpackage.x95;
import defpackage.xb9;
import defpackage.xse;
import defpackage.xze;
import defpackage.y68;
import defpackage.yn7;
import defpackage.z23;
import defpackage.zv3;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class MainActivity extends g23 {
    public static final /* synthetic */ int g = 0;
    public m30 a;
    public w10 b;
    public boolean c;
    public String d = "";
    public final y68 e = j.f(null);
    public final y68 f = j.f(null);

    public final void f(z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-527792878);
        int i2 = (qc5Var.i(this) ? 32 : 16) | i;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            boolean zA = azc.a();
            qc5Var.k(AndroidCompositionLocals_androidKt.a);
            y68 y68Var = this.e;
            ((tbb) y68Var).getValue();
            y68 y68Var2 = this.f;
            ((tbb) y68Var2).getValue();
            boolean zI = qc5Var.i(this) | qc5Var.h(zA);
            Object objS = qc5Var.S();
            int i3 = 7;
            j48 j48Var = s43.a;
            if (zI || objS == j48Var) {
                objS = new iy1(this, zA, i3);
                qc5Var.o0(objS);
            }
            xze.j((ma5) objS, qc5Var);
            ((Boolean) ((tbb) d1d.a).getValue()).getClass();
            boolean zI2 = qc5Var.i(this);
            Object objS2 = qc5Var.S();
            if (zI2 || objS2 == j48Var) {
                objS2 = new nd6(this, i3);
                qc5Var.o0(objS2);
            }
            xze.j((ma5) objS2, qc5Var);
            jjf.b(new we9[]{hn7.a.a(y68Var), hn7.b.a(y68Var2)}, xse.k(532810194, new qg3(zA, z23Var), qc5Var), qc5Var, 48);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new zv3(this, z23Var, i, 20);
        }
    }

    public final void g(Configuration configuration) {
        m30 m30Var = this.a;
        if (m30Var != null) {
            m30Var.b = (configuration.uiMode & 48) == 32;
            m30Var.i();
        } else {
            y68 y68Var = azc.a;
            ((tbb) azc.a).setValue(Boolean.valueOf((configuration.uiMode & 48) == 32));
        }
        i(azc.a());
        h(configuration);
    }

    public final void h(Configuration configuration) {
        int i;
        if (configuration.smallestScreenWidthDp >= 600.0d) {
            i = -1;
        } else {
            i = ((Boolean) ((tbb) d1d.a).getValue()).booleanValue() ? 4 : 1;
        }
        if (getRequestedOrientation() != i) {
            setRequestedOrientation(i);
        }
    }

    public final void i(boolean z) {
        Boolean bool = (Boolean) ((tbb) this.f).getValue();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : z;
        Boolean bool2 = (Boolean) ((tbb) this.e).getValue();
        if (bool2 != null) {
            z = bool2.booleanValue();
        }
        int i = 28;
        int i2 = 29;
        aj4.a(this, zBooleanValue ? new cxb(0, 0, 2, new gbb(i2)) : new cxb(0, 0, 1, new gbb(i)), z ? new cxb(0, 0, 2, new gbb(i2)) : new cxb(0, 0, 1, new gbb(i)));
    }

    public final r26 j() {
        Application application = getApplication();
        application.getClass();
        return ((PickleApplication) application).e;
    }

    @Override // defpackage.g23, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        r26 r26VarJ = j();
        String str = this.d;
        r26VarJ.getClass();
        str.getClass();
        kv9 kv9Var = (kv9) ((HashMap) r26VarJ.b).get(str);
        if (kv9Var != null) {
            HashMap map = kv9Var.a;
            Integer num = (Integer) map.get(Integer.valueOf(i));
            if (num != null) {
                int iIntValue = num.intValue();
                if (iIntValue <= 1) {
                    map.remove(Integer.valueOf(i));
                } else {
                    map.put(Integer.valueOf(i), Integer.valueOf(iIntValue - 1));
                }
                kv9Var.b++;
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // defpackage.g23, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        g(configuration);
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public final void onCreate(Bundle bundle) {
        r34 cibVar = Build.VERSION.SDK_INT >= 31 ? new cib(this) : new r34(this);
        cibVar.a();
        cibVar.f(new x95(this, 14));
        super.onCreate(bundle);
        this.d = nb.a(this);
        Application application = getApplication();
        application.getClass();
        PickleApplication pickleApplication = (PickleApplication) application;
        boolean z = true;
        if (bundle == null || !bundle.getBoolean("pickle.start_intent_handled")) {
            Intent intent = getIntent();
            if (((intent != null ? intent.getFlags() : 0) & 1048576) == 0) {
                z = false;
            }
        }
        this.c = z;
        Intent intent2 = getIntent();
        jo9 jo9Var = new jo9();
        cibVar.e(new x95(jo9Var, 15));
        wye.e(m7f.b(this), null, null, new ah1(pickleApplication, this, jo9Var, intent2, (jf3) null), 3);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        if (isFinishing()) {
            r26 r26VarJ = j();
            String str = this.d;
            r26VarJ.getClass();
            str.getClass();
            ((HashMap) r26VarJ.b).remove(str);
        }
        w10 w10Var = this.b;
        if (w10Var != null) {
            r20 r20Var = w10Var.v;
            r20Var.getClass();
            if (r20Var.j == this) {
                r20Var.j = null;
                r20Var.g.d = false;
                yn7 yn7Var = r20Var.k;
                if (yn7Var != null) {
                    ((m23) yn7Var.b).dismiss();
                }
                r20Var.k = null;
            }
            bh1 bh1Var = w10Var.w;
            bh1Var.getClass();
            if (isFinishing() && rg6.d((String) bh1Var.e, nb.a(this))) {
                i13 i13Var = (i13) bh1Var.h;
                if (i13Var != null) {
                    i13Var.S(cn4.a);
                }
                bh1Var.h = null;
                bh1Var.e = null;
            }
            if (((g23) bh1Var.c) == this) {
                cc ccVar = (cc) bh1Var.d;
                if (ccVar != null) {
                    ccVar.b();
                }
                bh1Var.d = null;
                bh1Var.c = null;
            }
            xb9 xb9Var = w10Var.J0;
            xb9Var.getClass();
            if (xb9Var.g == this) {
                cc ccVar2 = xb9Var.h;
                if (ccVar2 != null) {
                    ccVar2.b();
                }
                cc ccVar3 = xb9Var.i;
                if (ccVar3 != null) {
                    ccVar3.b();
                }
                xb9Var.h = null;
                xb9Var.i = null;
                xb9Var.g = null;
            }
            ny7 ny7Var = w10Var.g;
            ny7Var.getClass();
            if (((Activity) ny7Var.b) == this) {
                ny7Var.b = null;
            }
            if (w10Var.L == this) {
                w10Var.L = null;
            }
            if (isFinishing()) {
                v7 v7Var = w10Var.Z0;
                String strA = nb.a(this);
                v7Var.getClass();
                if (rg6.d((String) v7Var.f, strA)) {
                    v7Var.f = null;
                }
            }
        }
        this.b = null;
        super.onDestroy();
    }

    @Override // defpackage.g23, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
        Application application = getApplication();
        application.getClass();
        wye.e(m7f.b(this), null, null, new cy5((PickleApplication) application, intent, null, 11), 3);
    }

    @Override // android.app.Activity
    public final void onResume() {
        super.onResume();
        r26 r26VarJ = j();
        String str = this.d;
        r26VarJ.getClass();
        str.getClass();
        HashMap map = (HashMap) r26VarJ.b;
        kv9 kv9Var = (kv9) map.get(str);
        if (kv9Var == null) {
            return;
        }
        kv9Var.b = 0;
        if (kv9Var.a.isEmpty()) {
            map.remove(str);
        }
    }

    @Override // defpackage.g23, defpackage.f23, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("pickle.start_intent_handled", this.c);
    }

    @Override // android.app.Activity
    public final void onUserInteraction() {
        super.onUserInteraction();
        w10 w10Var = this.b;
        if (w10Var != null) {
            w10Var.l1++;
        }
    }

    @Override // defpackage.g23, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        intent.getClass();
        super.startActivityForResult(intent, i, bundle);
        j().x(i, this.d);
    }

    @Override // defpackage.g23, android.app.Activity
    public final void startIntentSenderForResult(IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        intentSender.getClass();
        super.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        j().x(i, this.d);
    }
}
