package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.os.Trace;
import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import androidx.camera.core.impl.CameraValidator$CameraIdListIncorrectException;
import androidx.concurrent.futures.b;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ai1 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ bi1 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ Executor d;
    public final /* synthetic */ int e;
    public final /* synthetic */ b f;
    public final /* synthetic */ long g;

    public /* synthetic */ ai1(bi1 bi1Var, Context context, Executor executor, int i, b bVar, long j) {
        this.b = bi1Var;
        this.c = context;
        this.d = executor;
        this.e = i;
        this.f = bVar;
        this.g = j;
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x017f A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d2 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01e4 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x020d A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x0211 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0215 A[Catch: all -> 0x0228, TryCatch #4 {all -> 0x0228, blocks: (B:5:0x001a, B:7:0x0022, B:9:0x0027, B:11:0x0048, B:13:0x0056, B:15:0x0065, B:17:0x0073, B:19:0x0094, B:22:0x00a2, B:23:0x00cb, B:25:0x00d1, B:26:0x00e1, B:28:0x0113, B:30:0x0119, B:31:0x0120, B:32:0x0122, B:37:0x0128, B:60:0x016e, B:62:0x017f, B:63:0x0187, B:67:0x0190, B:91:0x021d, B:68:0x01c6, B:69:0x01c9, B:73:0x01ce, B:75:0x01d2, B:76:0x01d4, B:79:0x01d8, B:83:0x01df, B:84:0x01e0, B:86:0x01e4, B:87:0x020d, B:89:0x0211, B:90:0x0215, B:96:0x0227, B:44:0x0135, B:47:0x0138, B:48:0x0146, B:54:0x014e, B:55:0x015b, B:58:0x015f, B:59:0x016d, B:71:0x01cb, B:72:0x01cd, B:77:0x01d5, B:78:0x01d7), top: B:109:0x001a, inners: #1, #8 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01e4, please report this as an issue */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        int i;
        jg1 jg1Var;
        wv9 wv9VarB;
        switch (this.a) {
            case 0:
                bi1 bi1Var = this.b;
                Executor executor = this.d;
                executor.execute(new ai1(bi1Var, this.c, executor, this.e + 1, this.f, this.g));
                return;
            default:
                bi1 bi1Var2 = this.b;
                Context context = this.c;
                Executor executor2 = this.d;
                int i2 = this.e;
                b bVar = this.f;
                long j = this.g;
                dcf.a("CX:initAndRetryRecursively");
                try {
                    try {
                        fe1 fe1VarJ = bi1Var2.c.j();
                        try {
                            if (fe1VarJ == null) {
                                throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                            }
                            obj = null;
                            try {
                                wh0 wh0Var = new wh0(bi1Var2.d, bi1Var2.e);
                                pg1 pg1VarC = bi1Var2.c.c();
                                context.getClass();
                                lx0 lx0Var = new lx0(context, pg1VarC);
                                long jK = bi1Var2.c.k();
                                if (bi1Var2.c.n() == null) {
                                    throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                                }
                                xh1 xh1Var = new xh1(context);
                                bi1Var2.i = xh1Var;
                                try {
                                    zw9 zw9Var = new zw9(xh1Var);
                                    bi1Var2.j = zw9Var;
                                    try {
                                        bi1Var2.g = fe1VarJ.a(context, wh0Var, pg1VarC, jK, bi1Var2.c, zw9Var);
                                        if (bi1Var2.c.l() == null) {
                                            throw new InitializationException(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                                        }
                                        mh1 mh1Var = new mh1(context, (co3) ((xub) bi1Var2.g.h).getValue(), bi1Var2.g.d());
                                        bi1Var2.h = mh1Var;
                                        bi1Var2.j.c = mh1Var;
                                        if (executor2 instanceof ee1) {
                                            ((ee1) executor2).a(bi1Var2.g);
                                        }
                                        bi1Var2.a.d(bi1Var2.g);
                                        pd1 pd1Var = (pd1) bi1Var2.g.f;
                                        pd1Var.b(bi1Var2.a);
                                        bi1Var2.k = new hxa(bi1Var2.a, pd1Var, bi1Var2.i, bi1Var2.j);
                                        Iterator it = bi1Var2.a.c().iterator();
                                        while (it.hasNext()) {
                                            ((af1) it.next()).q().m(bi1Var2.k);
                                        }
                                        bi1Var2.n.g(lx0Var, bi1Var2.g, bi1Var2.a);
                                        ig1 ig1Var = bi1Var2.n;
                                        mh1 mh1Var2 = bi1Var2.h;
                                        ig1Var.getClass();
                                        mh1Var2.getClass();
                                        ig1Var.m.add(mh1Var2);
                                        ig1 ig1Var2 = bi1Var2.n;
                                        pd1 pd1Var2 = (pd1) bi1Var2.g.f;
                                        ig1Var2.getClass();
                                        pd1Var2.getClass();
                                        ig1Var2.m.add(pd1Var2);
                                        lx0Var.v(bi1Var2.a);
                                        if (i2 > 1 && Trace.isEnabled()) {
                                            Trace.setCounter("CX:CameraProvider-RetryStatus", -1);
                                        }
                                        synchronized (bi1Var2.b) {
                                            try {
                                                bi1Var2.p = 4;
                                                break;
                                            } catch (Throwable th) {
                                                th = th;
                                                while (true) {
                                                    try {
                                                        throw th;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                    }
                                                }
                                            }
                                        }
                                        bVar.a(null);
                                        Trace.endSection();
                                        return;
                                    } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e) {
                                        e = e;
                                        i = 4;
                                        obj = null;
                                        jg1Var = new jg1(j, e);
                                        wv9VarB = bi1Var2.l.b(jg1Var);
                                        if (Trace.isEnabled()) {
                                            Trace.setCounter("CX:CameraProvider-RetryStatus", jg1Var.a);
                                        }
                                        if (wv9VarB.b) {
                                            synchronized (bi1Var2.b) {
                                                bi1Var2.p = 3;
                                                if (wv9VarB.c) {
                                                    synchronized (bi1Var2.b) {
                                                        bi1Var2.p = i;
                                                        bVar.a(obj);
                                                    }
                                                } else {
                                                    if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                                        String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).a;
                                                        s9f.j("CameraX", str, e);
                                                        bVar.c(new InitializationException(new CameraUnavailableException(str)));
                                                    } else if (e instanceof InitializationException) {
                                                        bVar.c(e);
                                                    } else {
                                                        bVar.c(new InitializationException(e));
                                                    }
                                                    bi1Var2.n.f();
                                                }
                                            }
                                        } else {
                                            synchronized (bi1Var2.b) {
                                                bi1Var2.p = 3;
                                                if (wv9VarB.c) {
                                                    synchronized (bi1Var2.b) {
                                                        bi1Var2.p = i;
                                                        bVar.a(obj);
                                                    }
                                                } else {
                                                    if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                                                        String str2 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).a;
                                                        s9f.j("CameraX", str2, e);
                                                        bVar.c(new InitializationException(new CameraUnavailableException(str2)));
                                                    } else if (e instanceof InitializationException) {
                                                        bVar.c(e);
                                                    } else {
                                                        bVar.c(new InitializationException(e));
                                                    }
                                                    bi1Var2.n.f();
                                                }
                                            }
                                        }
                                    }
                                } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e2) {
                                    e = e2;
                                    obj = null;
                                    i = 4;
                                }
                            } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e3) {
                                e = e3;
                            }
                        } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e4) {
                            e = e4;
                        }
                    } catch (Throwable th3) {
                        Trace.endSection();
                        throw th3;
                    }
                } catch (InitializationException | CameraValidator$CameraIdListIncorrectException | RuntimeException e5) {
                    e = e5;
                    obj = null;
                }
                i = 4;
                jg1Var = new jg1(j, e);
                wv9VarB = bi1Var2.l.b(jg1Var);
                if (Trace.isEnabled()) {
                    Trace.setCounter("CX:CameraProvider-RetryStatus", jg1Var.a);
                }
                if (wv9VarB.b || i2 >= Integer.MAX_VALUE) {
                    synchronized (bi1Var2.b) {
                        bi1Var2.p = 3;
                        break;
                    }
                    if (wv9VarB.c) {
                        synchronized (bi1Var2.b) {
                            bi1Var2.p = i;
                            break;
                        }
                        bVar.a(obj);
                    } else if (e instanceof CameraValidator$CameraIdListIncorrectException) {
                        String str3 = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((CameraValidator$CameraIdListIncorrectException) e).a;
                        s9f.j("CameraX", str3, e);
                        bVar.c(new InitializationException(new CameraUnavailableException(str3)));
                    } else if (e instanceof InitializationException) {
                        bVar.c(e);
                    } else {
                        bVar.c(new InitializationException(e));
                    }
                    Trace.endSection();
                    return;
                }
                s9f.s("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                bi1Var2.e.postDelayed(new ai1(bi1Var2, executor2, j, i2, context, bVar), "retry_token", wv9VarB.a);
                bi1Var2.n.f();
                Trace.endSection();
                return;
        }
    }

    public /* synthetic */ ai1(bi1 bi1Var, Executor executor, long j, int i, Context context, b bVar) {
        this.b = bi1Var;
        this.d = executor;
        this.g = j;
        this.e = i;
        this.c = context;
        this.f = bVar;
    }
}
