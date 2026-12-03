package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c00 extends utb implements bb5 {
    public final /* synthetic */ w10 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c00(w10 w10Var, String str, boolean z, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = w10Var;
        this.b = str;
        this.c = z;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        return new c00(this.a, this.b, this.c, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        return ((c00) create((xh3) obj, (jf3) obj2)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        Object ev9Var;
        Object ev9Var2;
        mwc.g(obj);
        String str = this.b;
        boolean z = this.c;
        LinkedHashMap linkedHashMap = w10.g2;
        g23 g23Var = this.a.L;
        boolean z2 = false;
        if (g23Var != null) {
            try {
                ev9Var = Uri.parse(str);
            } catch (Throwable th) {
                ev9Var = new ev9(th);
            }
            if (ev9Var instanceof ev9) {
                ev9Var = null;
            }
            Uri uri = (Uri) ev9Var;
            if (uri != null) {
                try {
                    zr2 zr2Var = new zr2(4);
                    ((Intent) zr2Var.b).putExtra("androidx.browser.customtabs.extra.ENABLE_EPHEMERAL_BROWSING", z);
                    zr2Var.M(azc.a() ? 2 : 1);
                    pz0 pz0VarQ = zr2Var.q();
                    String strK = plf.k(g23Var);
                    if (strK != null) {
                        ((Intent) pz0VarQ.b).setPackage(strK);
                    }
                    Intent intent = (Intent) pz0VarQ.b;
                    intent.setData(uri);
                    g23Var.startActivity(intent, (Bundle) pz0VarQ.c);
                    ev9Var2 = iic.a;
                } catch (Throwable th2) {
                    ev9Var2 = new ev9(th2);
                }
                z2 = true ^ (ev9Var2 instanceof ev9);
            }
        }
        return Boolean.valueOf(z2);
    }
}
