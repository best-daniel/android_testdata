package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl8 extends etc {
    public final SharedPreferences a;
    public final q37 b;
    public final t58 c;
    public final t58 d;
    public final t58 e;
    public final t58 f;
    public final t58 g;
    public final t58 h;
    public final t58 i;
    public final t58 j;
    public final t58 k;
    public final fv7 l;
    public final fv7 m;

    public bl8(SharedPreferences sharedPreferences, q37 q37Var) {
        sharedPreferences.getClass();
        q37Var.getClass();
        this.a = sharedPreferences;
        this.b = q37Var;
        t58 t58Var = new t58();
        this.c = t58Var;
        t58 t58Var2 = new t58();
        this.d = t58Var2;
        t58 t58Var3 = new t58();
        this.e = t58Var3;
        t58 t58Var4 = new t58();
        this.f = t58Var4;
        t58 t58Var5 = new t58();
        this.g = t58Var5;
        this.h = new t58();
        this.i = new t58();
        this.j = new t58();
        this.k = new t58();
        lb8 lb8Var = new lb8(6);
        fv7 fv7Var = new fv7();
        int i = 5;
        int i2 = 0;
        fv7Var.l(t58Var, new pcc(i2, new h4c(i, fv7Var, lb8Var)));
        this.l = fv7Var;
        lb8 lb8Var2 = new lb8(7);
        fv7 fv7Var2 = new fv7();
        fv7Var2.l(t58Var2, new pcc(i2, new h4c(i, fv7Var2, lb8Var2)));
        this.m = fv7Var2;
        t58Var.j("");
        jf3 jf3Var = null;
        String string = sharedPreferences.getString("key_profile_name", null);
        t58Var2.j(string == null ? "" : string);
        t58Var3.j("");
        t58Var4.j(sk8.NotSelected);
        t58Var5.j(Boolean.TRUE);
        wye.e(nof.c(this), null, null, new m64(this, jf3Var, 24), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        zk8 zk8Var;
        if (kf3Var instanceof zk8) {
            zk8Var = (zk8) kf3Var;
            int i = zk8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zk8Var.c = i - Integer.MIN_VALUE;
            } else {
                zk8Var = new zk8(this, kf3Var);
            }
        } else {
            zk8Var = new zk8(this, kf3Var);
        }
        Object objG = zk8Var.a;
        int i2 = zk8Var.c;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            g6 g6Var = new g6(this, jf3Var, 28);
            zk8Var.c = 1;
            objG = wye.g(ut3Var, g6Var, zk8Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        objG.getClass();
        return objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(zp zpVar, kf3 kf3Var) {
        al8 al8Var;
        if (kf3Var instanceof al8) {
            al8Var = (al8) kf3Var;
            int i = al8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                al8Var.c = i - Integer.MIN_VALUE;
            } else {
                al8Var = new al8(this, kf3Var);
            }
        } else {
            al8Var = new al8(this, kf3Var);
        }
        Object objG = al8Var.a;
        int i2 = al8Var.c;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objG);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            vp3 vp3Var = new vp3(this, zpVar, jf3Var, 23);
            al8Var.c = 1;
            objG = wye.g(ut3Var, vp3Var, al8Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        objG.getClass();
        return objG;
    }
}
