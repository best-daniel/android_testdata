package defpackage;

import android.graphics.ImageDecoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eu0 implements dr3 {
    public final /* synthetic */ int a = 1;
    public final vm8 b;
    public final jua c;
    public final Object d;
    public final Object e;

    public eu0(b56 b56Var, vm8 vm8Var, jua juaVar, ct4 ct4Var) {
        this.d = b56Var;
        this.b = vm8Var;
        this.c = juaVar;
        this.e = ct4Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0020  */
    @Override // defpackage.dr3
    public final Object a(jf3 jf3Var) throws Throwable {
        du0 du0Var;
        jua juaVar;
        b1 b1Var;
        ylb ylbVar;
        int i = this.a;
        jua juaVar2 = this.c;
        zh3 zh3Var = zh3.a;
        int i2 = 1;
        jf3 jf3Var2 = null;
        switch (i) {
            case 0:
                if (jf3Var instanceof du0) {
                    du0Var = (du0) jf3Var;
                    int i3 = du0Var.d;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        du0Var.d = i3 - Integer.MIN_VALUE;
                    } else {
                        du0Var = new du0(this, (kf3) jf3Var);
                    }
                } else {
                    du0Var = new du0(this, (kf3) jf3Var);
                }
                Object objG = du0Var.b;
                int i4 = du0Var.d;
                try {
                    try {
                        if (i4 == 0) {
                            mwc.g(objG);
                            du0Var.a = juaVar2;
                            du0Var.d = 1;
                            if (juaVar2.b(du0Var) == zh3Var) {
                                return zh3Var;
                            }
                        } else {
                            if (i4 != 1) {
                                if (i4 != 2) {
                                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                juaVar = du0Var.a;
                                try {
                                    mwc.g(objG);
                                    zq3 zq3Var = (zq3) objG;
                                    juaVar.d();
                                    return zq3Var;
                                } catch (Throwable th) {
                                    th = th;
                                    juaVar.d();
                                    throw th;
                                }
                            }
                            juaVar2 = du0Var.a;
                            mwc.g(objG);
                        }
                        objG = wye.g(ym4.a, new vp3(b1Var, jf3Var2, 13), du0Var);
                        if (objG == zh3Var) {
                            return zh3Var;
                        }
                        juaVar = juaVar2;
                        zq3 zq3Var2 = (zq3) objG;
                        juaVar.d();
                        return zq3Var2;
                    } catch (Throwable th2) {
                        th = th2;
                        juaVar = juaVar2;
                        juaVar.d();
                        throw th;
                    }
                    b1Var = new b1(this, 17);
                    du0Var.a = juaVar2;
                    du0Var.d = 2;
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            default:
                if (jf3Var instanceof ylb) {
                    ylbVar = (ylb) jf3Var;
                    int i5 = ylbVar.d;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ylbVar.d = i5 - Integer.MIN_VALUE;
                    } else {
                        ylbVar = new ylb(this, (kf3) jf3Var);
                    }
                } else {
                    ylbVar = new ylb(this, (kf3) jf3Var);
                }
                Object obj = ylbVar.b;
                int i6 = ylbVar.d;
                if (i6 == 0) {
                    mwc.g(obj);
                    ylbVar.a = juaVar2;
                    ylbVar.d = 1;
                    if (juaVar2.b(ylbVar) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i6 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    juaVar2 = ylbVar.a;
                    mwc.g(obj);
                }
                try {
                    AutoCloseable autoCloseable = (AutoCloseable) this.e;
                    try {
                        jo9 jo9Var = new jo9();
                        zq3 zq3Var3 = new zq3(new ju0(ImageDecoder.decodeBitmap((ImageDecoder.Source) this.d, new kt(this, jo9Var, i2))), jo9Var.a);
                        u0e.i(autoCloseable, null);
                        juaVar2.d();
                        return zq3Var3;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            u0e.i(autoCloseable, th4);
                            throw th5;
                        }
                    }
                } catch (Throwable th6) {
                    juaVar2.d();
                    throw th6;
                }
        }
    }

    public eu0(ImageDecoder.Source source, AutoCloseable autoCloseable, vm8 vm8Var, jua juaVar) {
        this.d = source;
        this.e = autoCloseable;
        this.b = vm8Var;
        this.c = juaVar;
    }
}
