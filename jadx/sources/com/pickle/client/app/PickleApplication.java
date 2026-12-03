package com.pickle.client.app;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.provider.Settings;
import com.pickle.client.app.PickleApplication;
import defpackage.cf3;
import defpackage.ck6;
import defpackage.f6f;
import defpackage.fv3;
import defpackage.g20;
import defpackage.gmf;
import defpackage.h20;
import defpackage.ib3;
import defpackage.im9;
import defpackage.in7;
import defpackage.jj6;
import defpackage.jkf;
import defpackage.kf3;
import defpackage.ki6;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.n05;
import defpackage.o26;
import defpackage.oq3;
import defpackage.oz8;
import defpackage.pk6;
import defpackage.pz8;
import defpackage.q84;
import defpackage.qkf;
import defpackage.r26;
import defpackage.sob;
import defpackage.t7b;
import defpackage.tsf;
import defpackage.w10;
import defpackage.w50;
import defpackage.wx3;
import defpackage.wye;
import defpackage.xrb;
import defpackage.xub;
import defpackage.y80;
import defpackage.yz5;
import defpackage.zh3;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PickleApplication extends Application implements t7b {
    public final cf3 a;
    public final xub b;
    public final xub c;
    public w10 d;
    public final r26 e;
    public final o26 f;

    public PickleApplication() {
        xrb xrbVarB = f6f.b();
        fv3 fv3Var = q84.a;
        this.a = qkf.a(jkf.u(xrbVarB, in7.a.f));
        final int i = 0;
        this.b = new xub(new ma5(this) { // from class: nz8
            public final /* synthetic */ PickleApplication b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i2 = i;
                jf3 jf3Var = null;
                PickleApplication pickleApplication = this.b;
                switch (i2) {
                    case 0:
                        return wye.a(pickleApplication.a, null, null, new qz8(pickleApplication, jf3Var, 0), 3);
                    default:
                        return wye.a(pickleApplication.a, null, null, new cy5(pickleApplication, jf3Var, 27), 3);
                }
            }
        });
        final int i2 = 1;
        this.c = new xub(new ma5(this) { // from class: nz8
            public final /* synthetic */ PickleApplication b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i3 = i2;
                jf3 jf3Var = null;
                PickleApplication pickleApplication = this.b;
                switch (i3) {
                    case 0:
                        return wye.a(pickleApplication.a, null, null, new qz8(pickleApplication, jf3Var, 0), 3);
                    default:
                        return wye.a(pickleApplication.a, null, null, new cy5(pickleApplication, jf3Var, 27), 3);
                }
            }
        });
        this.e = new r26(20);
        this.f = new o26(this, 11);
    }

    @Override // defpackage.t7b
    public final im9 a(Context context) {
        context.getClass();
        return w50.a.f(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(kf3 kf3Var) {
        pz8 pz8Var;
        if (kf3Var instanceof pz8) {
            pz8Var = (pz8) kf3Var;
            int i = pz8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pz8Var.c = i - Integer.MIN_VALUE;
            } else {
                pz8Var = new pz8(this, kf3Var);
            }
        } else {
            pz8Var = new pz8(this, kf3Var);
        }
        Object objAwait = pz8Var.a;
        int i2 = pz8Var.c;
        if (i2 == 0) {
            mwc.g(objAwait);
            pz8Var.c = 1;
            objAwait = ((wx3) this.c.getValue()).await(pz8Var);
            zh3 zh3Var = zh3.a;
            if (objAwait == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objAwait);
        }
        return ((oz8) objAwait).a;
    }

    public final Object c(kf3 kf3Var) {
        return ((wx3) this.b.getValue()).await(kf3Var);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        super.onConfigurationChanged(configuration);
        w10 w10Var = this.d;
        if (w10Var != null) {
            h20.b.getClass();
            h20 h20Var = h20.c;
            String strR = w10Var.e.R();
            ArrayList arrayListQ = w10Var.e.Q();
            h20.d = strR != null ? g20.b(strR) : null;
            h20.c = g20.c(strR, arrayListQ);
            if (h20.c != h20Var) {
                w10Var.a();
            }
        }
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        LinkedHashMap linkedHashMap = w10.g2;
        String string = Settings.Secure.getString(getContentResolver(), "android_id");
        if (string == null) {
            string = "";
        }
        w10.h2 = string;
        tsf tsfVar = pk6.B;
        yz5 yz5Var = new yz5(getApplicationContext().getAssets(), 13);
        yz5 yz5Var2 = ck6.b;
        if (ck6.b == null) {
            ck6.b = yz5Var;
        }
        yz5 yz5Var3 = jj6.d;
        if (jj6.d == null) {
            jj6.d = yz5Var;
        }
        yz5 yz5Var4 = ki6.e;
        if (ki6.e == null) {
            ki6.e = yz5Var;
        }
        pk6 pk6VarX = tsfVar.x(this);
        wye.e(pk6VarX.c, null, null, new ib3(pk6VarX, null, 21), 3);
        y80 y80Var = y80.a;
        LinkedHashMap linkedHashMap2 = w10.g2;
        linkedHashMap2.getClass();
        y80.d.putAll(linkedHashMap2);
        String languageTags = getResources().getConfiguration().getLocales().toLanguageTags();
        languageTags.getClass();
        List listX = sob.X(languageTags, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        h20.b.getClass();
        gmf.e(this, g20.c(null, arrayList));
        n05.e(this);
    }
}
