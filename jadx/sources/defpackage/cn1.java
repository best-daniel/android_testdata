package defpackage;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.view.View;
import java.util.IdentityHashMap;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cn1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ cn1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.e = obj;
        this.b = obj2;
        this.c = obj3;
        this.d = obj4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        ume umeVarP;
        switch (this.a) {
            case 0:
                en1 en1Var = (en1) ((yn7) this.e).b;
                zv7 zv7Var = (zv7) this.c;
                dn1 dn1Var = (dn1) this.b;
                if (dn1Var != null) {
                    en1Var.N1 = true;
                    dn1Var.b.c(false);
                    en1Var.N1 = false;
                }
                if (zv7Var.isEnabled() && zv7Var.hasSubMenu()) {
                    ((rv7) this.d).q(zv7Var, null, 4);
                    return;
                }
                return;
            case 1:
                try {
                    ((ss3) this.b).a = ((Callable) this.c).call();
                    break;
                } catch (Exception e) {
                    ((o26) this.d).b = e;
                }
                ((CountDownLatch) this.e).countDown();
                return;
            case 2:
                pzc.i((View) this.b, (uzc) this.c, (u5c) this.d);
                ((ValueAnimator) this.e).start();
                return;
            case 3:
                ((ehe) this.e).m((f7e) this.b, (p8e) this.c, (y5e) this.d);
                return;
            case 4:
                ((x9e) this.e).a.d((f7e) this.b, (p8e) this.c, (y5e) this.d);
                return;
            case 5:
                cce cceVar = (cce) this.e;
                cceVar.z = true;
                cceVar.u.d((f7e) this.b, (p8e) this.c, (y5e) this.d);
                return;
            case 6:
                age ageVar = (age) this.e;
                synchronized (ageVar) {
                    try {
                        if (((yfe) this.b).b == 0) {
                            IdentityHashMap identityHashMap = ageVar.a;
                            zfe zfeVar = (zfe) this.c;
                            identityHashMap.remove(zfeVar);
                            if (ageVar.a.isEmpty()) {
                                ageVar.b.shutdown();
                                ageVar.b = null;
                            }
                            zfeVar.zza(this.d);
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                gsf gsfVar = (gsf) this.b;
                jn jnVar = (jn) this.c;
                jlf jlfVar = (jlf) this.d;
                String str2 = (String) this.e;
                x7a x7aVar = (x7a) jnVar.c;
                x7aVar.b = jlfVar;
                zqf zqfVar = (zqf) x7aVar.a;
                if (zqfVar == null || (str = zqfVar.d) == null || str.isEmpty()) {
                    str = "NA";
                } else {
                    brf.h(str);
                }
                bn1 bn1Var = new bn1();
                bn1Var.g = gsfVar.a;
                bn1Var.h = gsfVar.b;
                synchronized (gsf.class) {
                    try {
                        umeVarP = gsf.k;
                        if (umeVarP == null) {
                            rg7 rg7Var = new rg7(new sg7(Resources.getSystem().getConfiguration().getLocales()));
                            b0 b0Var = new b0(4, false);
                            for (int i = 0; i < rg7Var.c(); i++) {
                                Locale localeB = rg7Var.b(i);
                                ug5 ug5Var = fx2.a;
                                b0Var.l(localeB.toLanguageTag());
                            }
                            umeVarP = b0Var.p();
                            gsf.k = umeVarP;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                bn1Var.d = umeVarP;
                bn1Var.b = Boolean.TRUE;
                bn1Var.c = str;
                bn1Var.i = str2;
                bn1Var.e = gsfVar.f.isSuccessful() ? (String) gsfVar.f.getResult() : gsfVar.d.a();
                bn1Var.j = 10;
                bn1Var.k = Integer.valueOf(gsfVar.h);
                jnVar.d = bn1Var;
                gsfVar.c.a(jnVar);
                return;
        }
    }

    public /* synthetic */ cn1(Object obj, Object obj2, Object obj3, Object obj4, boolean z, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
