package defpackage;

import android.app.Activity;
import android.os.Build;
import com.pickle.client.app.MainActivity;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gn7 extends utb implements bb5 {
    public final /* synthetic */ int a = 1;
    public int b;
    public final /* synthetic */ MainActivity c;
    public final /* synthetic */ vha d;
    public final /* synthetic */ mz9 e;
    public final /* synthetic */ lha f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn7(vha vhaVar, MainActivity mainActivity, mz9 mz9Var, lha lhaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = vhaVar;
        this.c = mainActivity;
        this.e = mz9Var;
        this.f = lhaVar;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                return new gn7(this.d, this.c, this.e, this.f, jf3Var);
            default:
                return new gn7(this.c, this.d, this.e, this.f, jf3Var);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((gn7) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        MainActivity mainActivity;
        int i = this.a;
        zh3 zh3Var = zh3.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                vha vhaVar = this.d;
                try {
                    if (i2 == 0) {
                        mwc.g(obj);
                        fn7 fn7Var = new fn7(this.e, 0);
                        vhaVar.getClass();
                        int i3 = Build.VERSION.SDK_INT;
                        MainActivity mainActivity2 = this.c;
                        if (i3 < 34 || vhaVar.j != null) {
                            mainActivity = mainActivity2;
                        } else {
                            vhaVar.i = mainActivity2;
                            vhaVar.k = fn7Var;
                            mainActivity = mainActivity2;
                            vhaVar.j = new zw9(mainActivity, new pk(0, vhaVar, vha.class, "screenshotTaken", "screenshotTaken()V", 0, 14));
                        }
                        lzc.r0.getClass();
                        n91 n91VarA = he0.a(new nhc(kzc.a(mainActivity), mainActivity, (jf3) null, 2));
                        fv3 fv3Var = q84.a;
                        yk5 yk5Var = in7.a;
                        if (yk5Var.get(pt2.f) != null) {
                            throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + yk5Var).toString());
                        }
                        u25 u25VarE = yk5Var.equals(ym4.a) ? n91VarA : pb5.e(n91VarA, yk5Var, 0, null, 6);
                        q60 q60Var = new q60(14, mainActivity, this.f);
                        this.b = 1;
                        if (u25VarE.collect(q60Var, this) == zh3Var) {
                            return zh3Var;
                        }
                    } else {
                        if (i2 != 1) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        mwc.g(obj);
                    }
                    if (Build.VERSION.SDK_INT < 34) {
                        vhaVar.getClass();
                    } else {
                        zw9 zw9Var = vhaVar.j;
                        if (zw9Var != null) {
                            ((Activity) zw9Var.b).unregisterScreenCaptureCallback((qba) zw9Var.c);
                        }
                        vhaVar.j = null;
                        vhaVar.i = null;
                        vhaVar.k = null;
                    }
                    return iicVar;
                } catch (Throwable th) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        zw9 zw9Var2 = vhaVar.j;
                        if (zw9Var2 != null) {
                            ((Activity) zw9Var2.b).unregisterScreenCaptureCallback((qba) zw9Var2.c);
                        }
                        vhaVar.j = null;
                        vhaVar.i = null;
                        vhaVar.k = null;
                    } else {
                        vhaVar.getClass();
                    }
                    throw th;
                }
            default:
                int i4 = this.b;
                if (i4 == 0) {
                    mwc.g(obj);
                    lha lhaVar = this.f;
                    vha vhaVar2 = this.d;
                    MainActivity mainActivity3 = this.c;
                    gn7 gn7Var = new gn7(vhaVar2, mainActivity3, this.e, lhaVar, (jf3) null);
                    this.b = 1;
                    Object objD = he9.d(mainActivity3.getLifecycle(), h27.d, gn7Var, this);
                    if (objD != zh3Var) {
                        objD = iicVar;
                    }
                    if (objD == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iicVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gn7(MainActivity mainActivity, vha vhaVar, mz9 mz9Var, lha lhaVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.c = mainActivity;
        this.d = vhaVar;
        this.e = mz9Var;
        this.f = lhaVar;
    }
}
