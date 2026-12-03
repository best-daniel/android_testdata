package defpackage;

import android.hardware.camera2.CaptureResult;
import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hk1 implements fj1 {
    public final zi1 a;
    public final z15 b;
    public final gac c;
    public final dsc d;
    public final plc e;
    public final yw2 f;
    public final slc g;
    public final ze9 h;
    public final jlc i;
    public final xub j;
    public final xub k;
    public int l;
    public an m;
    public final nj1 n;

    public hk1(zi1 zi1Var, z15 z15Var, gac gacVar, dsc dscVar, plc plcVar, yw2 yw2Var, slc slcVar, qf1 qf1Var, ze9 ze9Var, jlc jlcVar) {
        zi1Var.getClass();
        z15Var.getClass();
        gacVar.getClass();
        dscVar.getClass();
        plcVar.getClass();
        yw2Var.getClass();
        qf1Var.getClass();
        ze9Var.getClass();
        jlcVar.getClass();
        this.a = zi1Var;
        this.b = z15Var;
        this.c = gacVar;
        this.d = dscVar;
        this.e = plcVar;
        this.f = yw2Var;
        this.g = slcVar;
        this.h = ze9Var;
        this.i = jlcVar;
        this.j = new xub(new gj1(qf1Var, 0));
        this.k = new xub(new b1(this, 22));
        this.l = 1;
        this.n = new nj1();
    }

    @Override // defpackage.fj1
    public final void a(int i) {
        this.l = i;
    }

    @Override // defpackage.fj1
    public final rj1 b(int i, int i2) {
        return new rj1(this, i, i2);
    }

    @Override // defpackage.fj1
    public final Object c(List list, int i, s63 s63Var, int i2, int i3, int i4, kf3 kf3Var) {
        return h(kv2.n(ij1.a, ij1.b, ij1.c), i2, i4, i3, new hj1(list, i, s63Var), kf3Var);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x011e  */
    /* JADX WARN: Code duplicated, block: B:64:0x0125 A[Catch: all -> 0x0041, TRY_LEAVE, TryCatch #1 {all -> 0x0041, blocks: (B:14:0x003c, B:62:0x011f, B:64:0x0125, B:21:0x0055, B:58:0x0109), top: B:93:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0134  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:78:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x015d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0167  */
    /* JADX WARN: Code duplicated, block: B:84:0x016f  */
    /* JADX WARN: Code duplicated, block: B:86:0x0176  */
    /* JADX WARN: Code duplicated, block: B:89:0x0187  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v25, types: [bi3, jf3, lh3] */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public final Object d(hj1 hj1Var, long j, int i, List list, kf3 kf3Var) {
        jj1 jj1Var;
        Throwable th;
        ?? r4;
        hj1 hj1Var2;
        int i2;
        hk1 hk1Var;
        hj1 hj1Var3;
        long j2;
        int i3;
        hk1 hk1Var2;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        hj1 hj1Var4;
        List list2;
        int i4;
        hk1 hk1Var3;
        ?? r2;
        List listM;
        List list3 = list;
        if (kf3Var instanceof jj1) {
            jj1Var = (jj1) kf3Var;
            int i5 = jj1Var.Y;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                jj1Var.Y = i5 - Integer.MIN_VALUE;
            } else {
                jj1Var = new jj1(this, kf3Var);
            }
        } else {
            jj1Var = new jj1(this, kf3Var);
        }
        Object objC = jj1Var.g;
        ?? r5 = jj1Var.Y;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (r5 == 0) {
                    mwc.g(objC);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture");
                    }
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list3);
                    }
                    if (list3.contains(ij1.a)) {
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                        }
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Acquiring session for locking 3A");
                        }
                        oe1 oe1VarA = this.i.a();
                        jj1Var.c = this;
                        jj1Var.d = list3;
                        hj1Var3 = hj1Var;
                        jj1Var.e = hj1Var3;
                        j2 = j;
                        jj1Var.a = j2;
                        i3 = i;
                        jj1Var.b = i3;
                        jj1Var.Y = 1;
                        objC = oe1VarA.c(jj1Var);
                        if (objC != zh3Var) {
                            hk1Var2 = this;
                        }
                        return zh3Var;
                    }
                    hj1Var2 = hj1Var;
                    i2 = i;
                    hk1Var = this;
                    if (list3.contains(ij1.b)) {
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 == null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        ArrayList arrayListN = hk1Var.n(hj1Var2);
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                        listM = arrayListN;
                        r2 = 0;
                    } else {
                        r2 = 0;
                        listM = kv2.m(zif.a(null));
                    }
                    if (list3.contains(ij1.c)) {
                        wye.e(hk1Var.e.e, r2, r2, new y90(listM, (jf3) r2, this, i2), 3);
                    }
                    return listM;
                }
                if (r5 == 1) {
                    int i6 = jj1Var.b;
                    j2 = jj1Var.a;
                    hj1Var3 = jj1Var.e;
                    List list4 = jj1Var.d;
                    hk1Var2 = jj1Var.c;
                    mwc.g(objC);
                    i3 = i6;
                    list3 = list4;
                } else {
                    if (r5 == 2) {
                        i4 = jj1Var.b;
                        AutoCloseable autoCloseable3 = jj1Var.f;
                        hj1Var4 = jj1Var.e;
                        list2 = jj1Var.d;
                        hk1Var3 = jj1Var.c;
                        mwc.g(objC);
                        autoCloseable2 = autoCloseable3;
                        jj1Var.c = hk1Var3;
                        jj1Var.d = list2;
                        jj1Var.e = hj1Var4;
                        jj1Var.f = autoCloseable2;
                        jj1Var.b = i4;
                        jj1Var.Y = 3;
                        if (((wx3) objC).join(jj1Var) != zh3Var) {
                            hk1Var = hk1Var3;
                            r5 = autoCloseable2;
                        }
                        return zh3Var;
                    }
                    if (r5 != 3) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    i4 = jj1Var.b;
                    AutoCloseable autoCloseable4 = jj1Var.f;
                    hj1Var4 = jj1Var.e;
                    list2 = jj1Var.d;
                    hk1Var = jj1Var.c;
                    mwc.g(objC);
                    r5 = autoCloseable4;
                }
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture done");
                }
                u0e.i(r5, null);
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
                i2 = i4;
                hj1Var2 = hj1Var4;
                list3 = list2;
                if (list3.contains(ij1.b)) {
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                    }
                    if (hj1Var2 == null) {
                        oq3.j("Required value was null.");
                        return null;
                    }
                    ArrayList arrayListN2 = hk1Var.n(hj1Var2);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                    }
                    listM = arrayListN2;
                    r2 = 0;
                } else {
                    r2 = 0;
                    listM = kv2.m(zif.a(null));
                }
                if (list3.contains(ij1.c)) {
                    wye.e(hk1Var.e.e, r2, r2, new y90(listM, (jf3) r2, this, i2), 3);
                }
                return listM;
                re1 re1Var = (re1) autoCloseable;
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture");
                }
                boolean z = i3 == 0;
                boolean z2 = i3 == 0;
                jj1Var.c = hk1Var2;
                jj1Var.d = list3;
                jj1Var.e = hj1Var3;
                jj1Var.f = autoCloseable;
                jj1Var.b = i3;
                jj1Var.Y = 2;
                i13 i13VarF = re1.f(re1Var, z, z2, j2);
                if (i13VarF != zh3Var) {
                    hj1 hj1Var5 = hj1Var3;
                    autoCloseable2 = autoCloseable;
                    objC = i13VarF;
                    hj1Var4 = hj1Var5;
                    list2 = list3;
                    i4 = i3;
                    hk1Var3 = hk1Var2;
                    jj1Var.c = hk1Var3;
                    jj1Var.d = list2;
                    jj1Var.e = hj1Var4;
                    jj1Var.f = autoCloseable2;
                    jj1Var.b = i4;
                    jj1Var.Y = 3;
                    if (((wx3) objC).join(jj1Var) != zh3Var) {
                        hk1Var = hk1Var3;
                        r5 = autoCloseable2;
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#aePreCaptureApplyCapture: Locking 3A for capture done");
                        }
                        u0e.i(r5, null);
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                        }
                        i2 = i4;
                        hj1Var2 = hj1Var4;
                        list3 = list2;
                        if (list3.contains(ij1.b)) {
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                            }
                            if (hj1Var2 == null) {
                                oq3.j("Required value was null.");
                                return null;
                            }
                            ArrayList arrayListN3 = hk1Var.n(hj1Var2);
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                            }
                            listM = arrayListN3;
                            r2 = 0;
                        } else {
                            r2 = 0;
                            listM = kv2.m(zif.a(null));
                        }
                        if (list3.contains(ij1.c)) {
                            wye.e(hk1Var.e.e, r2, r2, new y90(listM, (jf3) r2, this, i2), 3);
                        }
                        return listM;
                    }
                }
                return zh3Var;
            } catch (Throwable th2) {
                th = th2;
                r4 = autoCloseable;
                try {
                    throw th;
                } catch (Throwable th3) {
                    u0e.i(r4, th);
                    throw th3;
                }
            }
            autoCloseable = (AutoCloseable) objC;
        } catch (Throwable th4) {
            th = th4;
            r4 = r5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(hj1 hj1Var, int i, int i2, List list, kf3 kf3Var) {
        kj1 kj1Var;
        if (kf3Var instanceof kj1) {
            kj1Var = (kj1) kf3Var;
            int i3 = kj1Var.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kj1Var.f = i3 - Integer.MIN_VALUE;
            } else {
                kj1Var = new kj1(this, kf3Var);
            }
        } else {
            kj1Var = new kj1(this, kf3Var);
        }
        kj1 kj1Var2 = kj1Var;
        Object objK = kj1Var2.d;
        int i4 = kj1Var2.f;
        Object obj = zh3.a;
        if (i4 == 0) {
            mwc.g(objK);
            if (((Boolean) this.j.getValue()).booleanValue()) {
                kj1Var2.a = hj1Var;
                kj1Var2.b = list;
                kj1Var2.c = i;
                kj1Var2.f = 1;
                objK = k(i2, kj1Var2);
                if (objK != obj) {
                }
            } else {
                kj1Var2.f = 4;
                Object objF = f(hj1Var, i, list, kj1Var2);
                if (objF != obj) {
                    return objF;
                }
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                mwc.g(objK);
                return objK;
            }
            if (i4 == 3) {
                mwc.g(objK);
                return objK;
            }
            if (i4 == 4) {
                mwc.g(objK);
                return objK;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = kj1Var2.c;
        list = kj1Var2.b;
        hj1Var = kj1Var2.a;
        mwc.g(objK);
        List list2 = list;
        boolean zBooleanValue = ((Boolean) objK).booleanValue();
        long j = zBooleanValue ? 5000000000L : 1000000000L;
        if (zBooleanValue || i == 0) {
            kj1Var2.a = null;
            kj1Var2.b = null;
            kj1Var2.f = 2;
            Object objD = d(hj1Var, j, i, list2, kj1Var2);
            if (objD != obj) {
                return objD;
            }
        } else {
            kj1Var2.a = null;
            kj1Var2.b = null;
            kj1Var2.f = 3;
            Object objF2 = f(hj1Var, i, list2, kj1Var2);
            if (objF2 != obj) {
                return objF2;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:52:0x00de  */
    /* JADX WARN: Code duplicated, block: B:53:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:60:0x0102  */
    /* JADX WARN: Code duplicated, block: B:63:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object f(hj1 hj1Var, int i, List list, kf3 kf3Var) {
        mj1 mj1Var;
        int i2;
        hk1 hk1Var;
        hj1 hj1Var2;
        List list2;
        jf3 jf3Var;
        Object objM;
        if (kf3Var instanceof mj1) {
            mj1Var = (mj1) kf3Var;
            int i3 = mj1Var.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mj1Var.g = i3 - Integer.MIN_VALUE;
            } else {
                mj1Var = new mj1(this, kf3Var);
            }
        } else {
            mj1Var = new mj1(this, kf3Var);
        }
        Object obj = mj1Var.e;
        int i4 = mj1Var.g;
        if (i4 == 0) {
            mwc.g(obj);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#defaultNoFlashCapture");
            }
            i2 = i == 0 ? 1 : 0;
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
            }
            if (list.contains(ij1.a)) {
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                }
                if (i2 != 0) {
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#defaultNoFlashCapture: Locking 3A");
                    }
                    mj1Var.b = this;
                    mj1Var.c = list;
                    mj1Var.d = hj1Var;
                    mj1Var.a = i2;
                    mj1Var.g = 1;
                    Object objL = l(1000000000L, false, mj1Var);
                    zh3 zh3Var = zh3.a;
                    if (objL == zh3Var) {
                        return zh3Var;
                    }
                    hk1Var = this;
                    hj1Var2 = hj1Var;
                    list2 = list;
                } else {
                    hk1Var = this;
                    hj1Var2 = hj1Var;
                    list2 = list;
                }
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                }
            } else {
                hk1Var = this;
                hj1Var2 = hj1Var;
                list2 = list;
            }
            jf3Var = null;
            if (list2.contains(ij1.b)) {
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                }
                if (hj1Var2 != null) {
                    oq3.j("Required value was null.");
                    return null;
                }
                objM = hk1Var.n(hj1Var2);
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                }
            } else {
                objM = kv2.m(zif.a(null));
            }
            if (list2.contains(ij1.c)) {
                return objM;
            }
            cf3 cf3Var = hk1Var.e.e;
            boolean z = i2 != 0;
            Object obj2 = objM;
            wye.e(cf3Var, null, null, new lj1(obj2, jf3Var, z, this, 0), 3);
            return obj2;
        }
        if (i4 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i5 = mj1Var.a;
        hj1Var2 = mj1Var.d;
        List list3 = mj1Var.c;
        hk1Var = mj1Var.b;
        mwc.g(obj);
        i2 = i5;
        list2 = list3;
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "CapturePipeline#defaultNoFlashCapture: Locking 3A done");
        }
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
        }
        jf3Var = null;
        if (list2.contains(ij1.b)) {
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
            }
            if (hj1Var2 != null) {
                oq3.j("Required value was null.");
                return null;
            }
            objM = hk1Var.n(hj1Var2);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
            }
        } else {
            objM = kv2.m(zif.a(null));
        }
        if (list2.contains(ij1.c)) {
            return objM;
        }
        cf3 cf3Var2 = hk1Var.e.e;
        if (i2 != 0) {
        }
        Object obj3 = objM;
        wye.e(cf3Var2, null, null, new lj1(obj3, jf3Var, z, this, 0), 3);
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x006b, please report this as an issue */
    public final Object g(kf3 kf3Var) {
        sj1 sj1Var;
        hk1 hk1Var;
        if (kf3Var instanceof sj1) {
            sj1Var = (sj1) kf3Var;
            int i = sj1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                sj1Var.d = i - Integer.MIN_VALUE;
            } else {
                sj1Var = new sj1(this, kf3Var);
            }
        } else {
            sj1Var = new sj1(this, kf3Var);
        }
        Object objR = sj1Var.b;
        int i2 = sj1Var.d;
        if (i2 == 0) {
            mwc.g(objR);
            if (this.m == null) {
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "getFrameMetadata: waiting for result");
                }
                sj1Var.a = this;
                sj1Var.d = 1;
                objR = r(1000000000L, new tq0(16), sj1Var);
                zh3 zh3Var = zh3.a;
                if (objR == zh3Var) {
                    return zh3Var;
                }
                hk1Var = this;
            }
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "getFrameMetadata: frameMetadata = " + this.m);
            }
            return this.m;
        }
        if (i2 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hk1Var = sj1Var.a;
        mwc.g(objR);
        o95 o95Var = (o95) objR;
        hk1Var.m = o95Var != null ? o95Var.e() : null;
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "getFrameMetadata: frameMetadata = " + this.m);
        }
        return this.m;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(List list, int i, int i2, int i3, hj1 hj1Var, kf3 kf3Var) {
        tj1 tj1Var;
        Object objJ;
        if (kf3Var instanceof tj1) {
            tj1Var = (tj1) kf3Var;
            int i4 = tj1Var.g;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tj1Var.g = i4 - Integer.MIN_VALUE;
            } else {
                tj1Var = new tj1(this, kf3Var);
            }
        } else {
            tj1Var = new tj1(this, kf3Var);
        }
        Object obj = tj1Var.e;
        int i5 = tj1Var.g;
        int i6 = 2;
        jf3 jf3Var = null;
        Object obj2 = zh3.a;
        if (i5 == 0) {
            mwc.g(obj);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#invokeCaptureTasks: tasks = " + list + ", captureMode = " + i + ", flashMode = " + i2 + ", flashType = " + i3);
            }
            this.m = null;
            if (list.contains(ij1.b) && hj1Var == null) {
                oq3.j("Must not be null for PipelineType.MAIN_CAPTURE");
                return null;
            }
            if (i2 == 3) {
                tj1Var.g = 1;
                Object objM = m(hj1Var, i, list, tj1Var);
                if (objM != obj2) {
                    return objM;
                }
            } else {
                tj1Var.a = list;
                tj1Var.b = hj1Var;
                tj1Var.c = i;
                tj1Var.d = i2;
                tj1Var.g = 2;
                if (this.l == 3 || i3 == 1) {
                    objJ = Boolean.TRUE;
                } else {
                    objJ = this.g.j(new fa(this, jf3Var, i6), tj1Var);
                }
                obj = objJ;
                if (obj != obj2) {
                }
            }
            return obj2;
        }
        if (i5 == 1) {
            mwc.g(obj);
            return obj;
        }
        if (i5 != 2) {
            if (i5 == 3) {
                mwc.g(obj);
                return obj;
            }
            if (i5 == 4) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i2 = tj1Var.d;
        i = tj1Var.c;
        hj1Var = tj1Var.b;
        list = tj1Var.a;
        mwc.g(obj);
        List list2 = list;
        hj1 hj1Var2 = hj1Var;
        if (((Boolean) obj).booleanValue()) {
            tj1Var.a = null;
            tj1Var.b = null;
            tj1Var.g = 3;
            Object objP = p(hj1Var2, i, i2, list2, tj1Var);
            if (objP != obj2) {
                return objP;
            }
        } else {
            tj1 tj1Var2 = tj1Var;
            tj1Var2.a = null;
            tj1Var2.b = null;
            tj1Var2.g = 4;
            Object objE = e(hj1Var2, i, i2, list2, tj1Var2);
            if (objE != obj2) {
                return objE;
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0081 A[Catch: all -> 0x0087, TryCatch #1 {all -> 0x0087, blocks: (B:33:0x0078, B:35:0x0081, B:41:0x0090), top: B:56:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x008f  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2 A[Catch: all -> 0x0033, TRY_LEAVE, TryCatch #0 {all -> 0x0033, blocks: (B:14:0x002e, B:45:0x009c, B:47:0x00a2), top: B:54:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(int i, kf3 kf3Var) {
        uj1 uj1Var;
        int i2;
        AutoCloseable autoCloseable;
        Throwable th;
        AutoCloseable autoCloseable2;
        re1 re1Var;
        if (kf3Var instanceof uj1) {
            uj1Var = (uj1) kf3Var;
            int i3 = uj1Var.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                uj1Var.e = i3 - Integer.MIN_VALUE;
            } else {
                uj1Var = new uj1(this, kf3Var);
            }
        } else {
            uj1Var = new uj1(this, kf3Var);
        }
        Object objC = uj1Var.c;
        int i4 = uj1Var.e;
        boolean z = true;
        zh3 zh3Var = zh3.a;
        if (i4 == 0) {
            mwc.g(objC);
            uj1Var.a = i;
            uj1Var.e = 1;
            if (this.b.f(uj1Var) != zh3Var) {
            }
            return zh3Var;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                autoCloseable2 = uj1Var.b;
                try {
                    mwc.g(objC);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "screenFlashPostCapture: Unlocking 3A done");
                    }
                    u0e.i(autoCloseable2, null);
                    return iic.a;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        u0e.i(autoCloseable2, th);
                        throw th3;
                    }
                }
            }
            i2 = uj1Var.a;
            mwc.g(objC);
            autoCloseable = (AutoCloseable) objC;
            try {
                re1Var = (re1) autoCloseable;
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "screenFlashPostCapture: Unlocking 3A");
                }
                if (i2 == 0) {
                    z = false;
                }
                uj1Var.b = autoCloseable;
                uj1Var.e = 3;
                if (re1Var.s(z) != zh3Var) {
                    autoCloseable2 = autoCloseable;
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "screenFlashPostCapture: Unlocking 3A done");
                    }
                    u0e.i(autoCloseable2, null);
                    return iic.a;
                }
                return zh3Var;
            } catch (Throwable th4) {
                th = th4;
                autoCloseable2 = autoCloseable;
                throw th;
            }
        }
        i = uj1Var.a;
        mwc.g(objC);
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "screenFlashPostCapture: Acquiring session for unlocking 3A");
        }
        oe1 oe1VarA = this.i.a();
        uj1Var.a = i;
        uj1Var.e = 2;
        objC = oe1VarA.c(uj1Var);
        if (objC != zh3Var) {
            i2 = i;
            autoCloseable = (AutoCloseable) objC;
            re1Var = (re1) autoCloseable;
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "screenFlashPostCapture: Unlocking 3A");
            }
            if (i2 == 0) {
                z = false;
            }
            uj1Var.b = autoCloseable;
            uj1Var.e = 3;
            if (re1Var.s(z) != zh3Var) {
                autoCloseable2 = autoCloseable;
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "screenFlashPostCapture: Unlocking 3A done");
                }
                u0e.i(autoCloseable2, null);
                return iic.a;
            }
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0081 A[Catch: all -> 0x0087, TryCatch #0 {all -> 0x0087, blocks: (B:34:0x0078, B:36:0x0081, B:42:0x0091), top: B:58:0x0078 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:41:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
    
        if (r15 == r9) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [hk1] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v14, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r13v20 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(int r14, defpackage.kf3 r15) {
        /*
            Method dump skipped, instruction units count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hk1.j(int, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(int i, kf3 kf3Var) {
        wj1 wj1Var;
        if (kf3Var instanceof wj1) {
            wj1Var = (wj1) kf3Var;
            int i2 = wj1Var.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wj1Var.c = i2 - Integer.MIN_VALUE;
            } else {
                wj1Var = new wj1(this, kf3Var);
            }
        } else {
            wj1Var = new wj1(this, kf3Var);
        }
        Object objG = wj1Var.a;
        int i3 = wj1Var.c;
        boolean z = false;
        if (i3 == 0) {
            mwc.g(objG);
            if (i == 0) {
                wj1Var.c = 1;
                objG = g(wj1Var);
                Object obj = zh3.a;
                if (objG == obj) {
                    return obj;
                }
            } else if (i == 1) {
                z = true;
            } else if (i != 2 && i != 3) {
                throw new AssertionError(i);
            }
            return Boolean.valueOf(z);
        }
        if (i3 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objG);
        an anVar = (an) objG;
        if (anVar != null) {
            CaptureResult.Key key = CaptureResult.CONTROL_AE_STATE;
            key.getClass();
            Integer num = (Integer) anVar.a.get(key);
            if (num != null && num.intValue() == 4) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.AutoCloseable, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final Object l(long j, boolean z, kf3 kf3Var) {
        xj1 xj1Var;
        long j2;
        boolean z2;
        long j3;
        AutoCloseable autoCloseable;
        AutoCloseable autoCloseable2;
        ?? r2;
        zh3 zh3Var;
        xj1 xj1Var2;
        Throwable th;
        Object objAwait;
        if (kf3Var instanceof xj1) {
            xj1Var = (xj1) kf3Var;
            int i = xj1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xj1Var.f = i - Integer.MIN_VALUE;
            } else {
                xj1Var = new xj1(this, kf3Var);
            }
        } else {
            xj1Var = new xj1(this, kf3Var);
        }
        Object objC = xj1Var.d;
        int i2 = xj1Var.f;
        int i3 = 1;
        zh3 zh3Var2 = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                oe1 oe1VarA = this.i.a();
                j2 = j;
                xj1Var.a = j2;
                z2 = z;
                xj1Var.b = z2;
                xj1Var.f = 1;
                objC = oe1VarA.c(xj1Var);
                if (objC == zh3Var2) {
                    return zh3Var2;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            mwc.g(objC);
                            return objC;
                        }
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    autoCloseable2 = xj1Var.c;
                    try {
                        mwc.g(objC);
                        xj1Var2 = xj1Var;
                        r2 = 0;
                        zh3Var = zh3Var2;
                        wx3 wx3Var = (wx3) objC;
                        u0e.i(autoCloseable2, r2);
                        xj1Var2.c = r2;
                        xj1Var2.f = 3;
                        objAwait = wx3Var.await(xj1Var2);
                        if (objAwait == zh3Var) {
                            return zh3Var;
                        }
                        return objAwait;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        try {
                            throw th;
                        } catch (Throwable th3) {
                            u0e.i(autoCloseable2, th);
                            throw th3;
                        }
                    }
                }
                z2 = xj1Var.b;
                j2 = xj1Var.a;
                mwc.g(objC);
            }
            sh7 sh7Var = new sh7(2);
            ho0 ho0Var = new ho0(this, z2, i3);
            xj1Var.c = autoCloseable;
            xj1Var.f = 2;
            xj1 xj1Var3 = xj1Var;
            r2 = 0;
            zh3Var = zh3Var2;
            Object objC2 = re1.c((re1) autoCloseable, null, null, null, null, sh7Var, null, null, ho0Var, j3, 1000000000L, xj1Var3, 6719);
            xj1Var2 = xj1Var3;
            if (objC2 == zh3Var) {
                return zh3Var;
            }
            autoCloseable2 = autoCloseable;
            objC = objC2;
            wx3 wx3Var2 = (wx3) objC;
            u0e.i(autoCloseable2, r2);
            xj1Var2.c = r2;
            xj1Var2.f = 3;
            objAwait = wx3Var2.await(xj1Var2);
            if (objAwait == zh3Var) {
                return zh3Var;
            }
            return objAwait;
        } catch (Throwable th4) {
            th = th4;
            autoCloseable2 = autoCloseable;
            th = th;
            throw th;
        }
        j3 = j2;
        autoCloseable = (AutoCloseable) objC;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(hj1 hj1Var, int i, List list, kf3 kf3Var) {
        yj1 yj1Var;
        hk1 hk1Var;
        List listM;
        if (kf3Var instanceof yj1) {
            yj1Var = (yj1) kf3Var;
            int i2 = yj1Var.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yj1Var.g = i2 - Integer.MIN_VALUE;
            } else {
                yj1Var = new yj1(this, kf3Var);
            }
        } else {
            yj1Var = new yj1(this, kf3Var);
        }
        Object obj = yj1Var.e;
        int i3 = yj1Var.g;
        if (i3 == 0) {
            mwc.g(obj);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#screenFlashCapture");
            }
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
            }
            if (list.contains(ij1.a)) {
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                }
                yj1Var.b = this;
                yj1Var.c = list;
                yj1Var.d = hj1Var;
                yj1Var.a = i;
                yj1Var.g = 1;
                Object objJ = j(i, yj1Var);
                zh3 zh3Var = zh3.a;
                if (objJ == zh3Var) {
                    return zh3Var;
                }
                hk1Var = this;
            } else {
                hk1Var = this;
            }
            if (list.contains(ij1.b)) {
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                }
                if (hj1Var != null) {
                    oq3.j("Required value was null.");
                    return null;
                }
                listM = hk1Var.n(hj1Var);
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                }
            } else {
                listM = kv2.m(zif.a(null));
            }
            if (list.contains(ij1.c)) {
                wye.e(hk1Var.e.e, null, null, new a8(listM, (jf3) null, this, i), 3);
            }
            return listM;
        }
        if (i3 != 1) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = yj1Var.a;
        hj1Var = yj1Var.d;
        list = yj1Var.c;
        hk1Var = yj1Var.b;
        mwc.g(obj);
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
        }
        if (list.contains(ij1.b)) {
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
            }
            if (hj1Var != null) {
                oq3.j("Required value was null.");
                return null;
            }
            listM = hk1Var.n(hj1Var);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
            }
        } else {
            listM = kv2.m(zif.a(null));
        }
        if (list.contains(ij1.c)) {
            wye.e(hk1Var.e.e, null, null, new a8(listM, (jf3) null, this, i), 3);
        }
        return listM;
    }

    public final ArrayList n(hj1 hj1Var) {
        List list = hj1Var.a;
        if (s9f.n(3, "CXCP")) {
            Log.d("CXCP", "CapturePipeline#submitRequestInternal; Submitting " + list + " with CameraPipe");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            us9 us9VarA = null;
            if (!it.hasNext()) {
                break;
            }
            xi1 xi1Var = (xi1) it.next();
            i13 i13VarB = zif.b();
            arrayList.add(i13VarB);
            try {
                us9VarA = this.a.a(xi1Var, hj1Var.b, hj1Var.c, kv2.m(new zj1(i13VarB)));
            } catch (IllegalStateException e) {
                if (s9f.n(4, "CXCP")) {
                    Log.i("CXCP", "CapturePipeline#submitRequestInternal: configAdapter.mapToRequest failed!", e);
                }
                i13VarB.g0(new ImageCaptureException(2, "Capture request failed with reason " + e.getMessage(), e));
            }
            if (us9VarA != null) {
                arrayList2.add(us9VarA);
            }
        }
        if (arrayList2.isEmpty()) {
            return arrayList;
        }
        wye.e(this.e.e, null, null, new qn((jf3) null, this, arrayList, arrayList2), 3);
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0244  */
    /* JADX WARN: Code duplicated, block: B:105:0x0251  */
    /* JADX WARN: Code duplicated, block: B:107:0x0258  */
    /* JADX WARN: Code duplicated, block: B:109:0x0260  */
    /* JADX WARN: Code duplicated, block: B:113:0x0282  */
    /* JADX WARN: Code duplicated, block: B:116:0x028f  */
    /* JADX WARN: Code duplicated, block: B:117:0x0295  */
    /* JADX WARN: Code duplicated, block: B:120:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:125:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:129:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:132:0x02da  */
    /* JADX WARN: Code duplicated, block: B:134:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:137:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:139:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:140:0x0300  */
    /* JADX WARN: Code duplicated, block: B:142:0x0303  */
    /* JADX WARN: Code duplicated, block: B:143:0x0305  */
    /* JADX WARN: Code duplicated, block: B:146:0x0310  */
    /* JADX WARN: Code duplicated, block: B:57:0x014c  */
    /* JADX WARN: Code duplicated, block: B:60:0x015f  */
    /* JADX WARN: Code duplicated, block: B:62:0x0165  */
    /* JADX WARN: Code duplicated, block: B:66:0x018a  */
    /* JADX WARN: Code duplicated, block: B:70:0x019b  */
    /* JADX WARN: Code duplicated, block: B:71:0x019e  */
    /* JADX WARN: Code duplicated, block: B:73:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:78:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:94:0x021b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:95:0x021d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x021f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0226  */
    /* JADX WARN: Instruction removed from duplicated block: B:86:0x01fa, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v34 */
    public final Object o(hj1 hj1Var, int i, long j, List list, boolean z, kf3 kf3Var) {
        ck1 ck1Var;
        Throwable th;
        ?? r7;
        int i2;
        hj1 hj1Var2;
        boolean z2;
        int i3;
        List list2;
        hk1 hk1Var;
        int i4;
        boolean z3;
        hj1 hj1Var3;
        long j2;
        List list3;
        int i5;
        int i6;
        hj1 hj1Var4;
        h6 h6Var;
        hk1 hk1Var2;
        Object objC;
        hk1 hk1Var3;
        int i7;
        int i8;
        long j3;
        hj1 hj1Var5;
        List list4;
        AutoCloseable autoCloseable;
        boolean z4;
        boolean z5;
        int i9;
        i13 i13VarF;
        AutoCloseable autoCloseable2;
        hk1 hk1Var4;
        hk1 hk1Var5;
        hj1 hj1Var6;
        List list5;
        hv9 hv9Var;
        List listM;
        int i10;
        boolean z6;
        boolean z7;
        int i11 = i;
        if (kf3Var instanceof ck1) {
            ck1Var = (ck1) kf3Var;
            int i12 = ck1Var.z1;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                ck1Var.z1 = i12 - Integer.MIN_VALUE;
            } else {
                ck1Var = new ck1(this, kf3Var);
            }
        } else {
            ck1Var = new ck1(this, kf3Var);
        }
        Object objAwait = ck1Var.Z;
        int i13 = ck1Var.z1;
        ?? r8 = 2;
        int i14 = 3;
        zh3 zh3Var = zh3.a;
        try {
            switch (i13) {
                case 0:
                    mwc.g(objAwait);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture");
                    }
                    gac gacVar = this.c;
                    Integer num = (Integer) gacVar.e.d();
                    int i15 = (num != null && num.intValue() == 0) ? 1 : 0;
                    i2 = (i15 != 0 || i11 == 0) ? 1 : 0;
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: tasks = " + list);
                    }
                    if (list.contains(ij1.a)) {
                        if (s9f.n(3, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting PRE_CAPTURE");
                        }
                        if (i15 != 0) {
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Setting torch");
                            }
                            i13 i13VarA = gacVar.a(2, true, (6 & 4) == 0);
                            ck1Var.f = this;
                            ck1Var.g = list;
                            hj1Var3 = hj1Var;
                            ck1Var.X = hj1Var3;
                            ck1Var.a = i11;
                            j2 = j;
                            ck1Var.d = j2;
                            ck1Var.e = z;
                            ck1Var.b = i15;
                            ck1Var.c = i2;
                            ck1Var.z1 = 1;
                            if (i13VarA.join(ck1Var) != zh3Var) {
                                list3 = list;
                                i4 = i15;
                                z3 = z;
                                hk1Var = this;
                                if (s9f.n(3, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#torchApplyCapture: Setting torch done");
                                }
                                if (!z3) {
                                    if (s9f.n(3, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture");
                                    }
                                    oe1 oe1VarA = this.i.a();
                                    ck1Var.f = hk1Var;
                                    ck1Var.g = list3;
                                    ck1Var.X = hj1Var3;
                                    ck1Var.a = i11;
                                    ck1Var.d = j2;
                                    ck1Var.e = z3;
                                    ck1Var.b = i4;
                                    ck1Var.c = i2;
                                    ck1Var.z1 = 2;
                                    objC = oe1VarA.c(ck1Var);
                                    if (objC != zh3Var) {
                                        hk1Var3 = hk1Var;
                                        objAwait = objC;
                                        hj1 hj1Var7 = hj1Var3;
                                        i7 = i11;
                                        i8 = i2;
                                        j3 = j2;
                                        hj1Var5 = hj1Var7;
                                        list4 = list3;
                                        autoCloseable = (AutoCloseable) objAwait;
                                        try {
                                            re1 re1Var = (re1) autoCloseable;
                                            if (i7 == 0) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            if (i7 == 0) {
                                                z5 = true;
                                            } else {
                                                z5 = false;
                                            }
                                            ck1Var.f = hk1Var3;
                                            ck1Var.g = list4;
                                            ck1Var.X = hj1Var5;
                                            ck1Var.Y = autoCloseable;
                                            ck1Var.a = i7;
                                            ck1Var.e = z3;
                                            ck1Var.b = i4;
                                            ck1Var.c = i8;
                                            ck1Var.z1 = 3;
                                            i9 = i8;
                                            i13VarF = re1.f(re1Var, z4, z5, j3);
                                            if (i13VarF != zh3Var) {
                                                autoCloseable2 = autoCloseable;
                                                i5 = i7;
                                                hk1Var4 = hk1Var3;
                                                objAwait = i13VarF;
                                                i6 = i9;
                                                ck1Var.f = hk1Var4;
                                                ck1Var.g = list4;
                                                ck1Var.X = hj1Var5;
                                                ck1Var.Y = autoCloseable2;
                                                ck1Var.a = i5;
                                                ck1Var.e = z3;
                                                ck1Var.b = i4;
                                                ck1Var.c = i6;
                                                ck1Var.z1 = 4;
                                                objAwait = ((wx3) objAwait).await(ck1Var);
                                                if (objAwait == zh3Var) {
                                                    hk1Var5 = hk1Var4;
                                                    hj1Var6 = hj1Var5;
                                                    list5 = list4;
                                                    r8 = autoCloseable2;
                                                    hv9Var = (hv9) objAwait;
                                                    u0e.i(r8, null);
                                                    if (s9f.n(3, "CXCP")) {
                                                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                                                    }
                                                    hk1Var = hk1Var5;
                                                    hj1Var4 = hj1Var6;
                                                    list2 = list5;
                                                    i14 = 3;
                                                    z2 = true;
                                                    if (s9f.n(i14, "CXCP")) {
                                                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                                                    }
                                                    hj1Var2 = hj1Var4;
                                                    i3 = i5;
                                                    i2 = i6;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            r7 = autoCloseable;
                                            try {
                                                throw th;
                                            } catch (Throwable th3) {
                                                u0e.i(r7, th);
                                                throw th3;
                                            }
                                        }
                                    }
                                } else {
                                    if (i2 == 0) {
                                        i14 = 3;
                                        z2 = true;
                                        int i16 = i2;
                                        i5 = i11;
                                        i6 = i16;
                                        hj1Var4 = hj1Var3;
                                        list2 = list3;
                                    } else if (i11 == 0) {
                                        if (s9f.n(3, "CXCP")) {
                                            Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A");
                                        }
                                        ck1Var.f = hk1Var;
                                        ck1Var.g = list3;
                                        ck1Var.X = hj1Var3;
                                        ck1Var.a = i11;
                                        ck1Var.e = z3;
                                        ck1Var.b = i4;
                                        ck1Var.c = i2;
                                        ck1Var.z1 = 5;
                                        z2 = true;
                                        if (l(j2, true, ck1Var) != zh3Var) {
                                            int i17 = i2;
                                            i5 = i11;
                                            i6 = i17;
                                            hk1Var2 = hk1Var;
                                            hj1Var4 = hj1Var3;
                                            list2 = list3;
                                            i14 = 3;
                                            if (s9f.n(i14, "CXCP")) {
                                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A done");
                                            }
                                            hk1Var = hk1Var2;
                                        }
                                    } else {
                                        z2 = true;
                                        if (s9f.n(3, "CXCP")) {
                                            Log.d("CXCP", "CapturePipeline#torchApplyCapture: Awaiting 3A convergence");
                                        }
                                        h6Var = new h6(this, 2);
                                        ck1Var.f = hk1Var;
                                        ck1Var.g = list3;
                                        ck1Var.X = hj1Var3;
                                        ck1Var.a = i11;
                                        ck1Var.e = z3;
                                        ck1Var.b = i4;
                                        ck1Var.c = i2;
                                        ck1Var.z1 = 6;
                                        if (r(j2, h6Var, ck1Var) != zh3Var) {
                                            int i18 = i2;
                                            i5 = i11;
                                            i6 = i18;
                                            hk1Var2 = hk1Var;
                                            hj1Var4 = hj1Var3;
                                            list2 = list3;
                                            i14 = 3;
                                            if (s9f.n(i14, "CXCP")) {
                                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                                            }
                                            hk1Var = hk1Var2;
                                        }
                                    }
                                    if (s9f.n(i14, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                                    }
                                    hj1Var2 = hj1Var4;
                                    i3 = i5;
                                    i2 = i6;
                                }
                            }
                        } else {
                            hj1Var3 = hj1Var;
                            j2 = j;
                            list3 = list;
                            i4 = i15;
                            z3 = z;
                            hk1Var = this;
                            if (!z3) {
                                if (s9f.n(3, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture");
                                }
                                oe1 oe1VarA2 = this.i.a();
                                ck1Var.f = hk1Var;
                                ck1Var.g = list3;
                                ck1Var.X = hj1Var3;
                                ck1Var.a = i11;
                                ck1Var.d = j2;
                                ck1Var.e = z3;
                                ck1Var.b = i4;
                                ck1Var.c = i2;
                                ck1Var.z1 = 2;
                                objC = oe1VarA2.c(ck1Var);
                                if (objC != zh3Var) {
                                    hk1Var3 = hk1Var;
                                    objAwait = objC;
                                    hj1 hj1Var8 = hj1Var3;
                                    i7 = i11;
                                    i8 = i2;
                                    j3 = j2;
                                    hj1Var5 = hj1Var8;
                                    list4 = list3;
                                    autoCloseable = (AutoCloseable) objAwait;
                                    re1 re1Var2 = (re1) autoCloseable;
                                    if (i7 == 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (i7 == 0) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    ck1Var.f = hk1Var3;
                                    ck1Var.g = list4;
                                    ck1Var.X = hj1Var5;
                                    ck1Var.Y = autoCloseable;
                                    ck1Var.a = i7;
                                    ck1Var.e = z3;
                                    ck1Var.b = i4;
                                    ck1Var.c = i8;
                                    ck1Var.z1 = 3;
                                    i9 = i8;
                                    i13VarF = re1.f(re1Var2, z4, z5, j3);
                                    if (i13VarF != zh3Var) {
                                        autoCloseable2 = autoCloseable;
                                        i5 = i7;
                                        hk1Var4 = hk1Var3;
                                        objAwait = i13VarF;
                                        i6 = i9;
                                        ck1Var.f = hk1Var4;
                                        ck1Var.g = list4;
                                        ck1Var.X = hj1Var5;
                                        ck1Var.Y = autoCloseable2;
                                        ck1Var.a = i5;
                                        ck1Var.e = z3;
                                        ck1Var.b = i4;
                                        ck1Var.c = i6;
                                        ck1Var.z1 = 4;
                                        objAwait = ((wx3) objAwait).await(ck1Var);
                                        if (objAwait == zh3Var) {
                                            hk1Var5 = hk1Var4;
                                            hj1Var6 = hj1Var5;
                                            list5 = list4;
                                            r8 = autoCloseable2;
                                            hv9Var = (hv9) objAwait;
                                            u0e.i(r8, null);
                                            if (s9f.n(3, "CXCP")) {
                                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                                            }
                                            hk1Var = hk1Var5;
                                            hj1Var4 = hj1Var6;
                                            list2 = list5;
                                            i14 = 3;
                                            z2 = true;
                                            if (s9f.n(i14, "CXCP")) {
                                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                                            }
                                            hj1Var2 = hj1Var4;
                                            i3 = i5;
                                            i2 = i6;
                                        }
                                    }
                                }
                            } else {
                                if (i2 == 0) {
                                    i14 = 3;
                                    z2 = true;
                                    int i19 = i2;
                                    i5 = i11;
                                    i6 = i19;
                                    hj1Var4 = hj1Var3;
                                    list2 = list3;
                                } else if (i11 == 0) {
                                    if (s9f.n(3, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A");
                                    }
                                    ck1Var.f = hk1Var;
                                    ck1Var.g = list3;
                                    ck1Var.X = hj1Var3;
                                    ck1Var.a = i11;
                                    ck1Var.e = z3;
                                    ck1Var.b = i4;
                                    ck1Var.c = i2;
                                    ck1Var.z1 = 5;
                                    z2 = true;
                                    if (l(j2, true, ck1Var) != zh3Var) {
                                        int i110 = i2;
                                        i5 = i11;
                                        i6 = i110;
                                        hk1Var2 = hk1Var;
                                        hj1Var4 = hj1Var3;
                                        list2 = list3;
                                        i14 = 3;
                                        if (s9f.n(i14, "CXCP")) {
                                            Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A done");
                                        }
                                        hk1Var = hk1Var2;
                                    }
                                } else {
                                    z2 = true;
                                    if (s9f.n(3, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Awaiting 3A convergence");
                                    }
                                    h6Var = new h6(this, 2);
                                    ck1Var.f = hk1Var;
                                    ck1Var.g = list3;
                                    ck1Var.X = hj1Var3;
                                    ck1Var.a = i11;
                                    ck1Var.e = z3;
                                    ck1Var.b = i4;
                                    ck1Var.c = i2;
                                    ck1Var.z1 = 6;
                                    if (r(j2, h6Var, ck1Var) != zh3Var) {
                                        int i111 = i2;
                                        i5 = i11;
                                        i6 = i111;
                                        hk1Var2 = hk1Var;
                                        hj1Var4 = hj1Var3;
                                        list2 = list3;
                                        i14 = 3;
                                        if (s9f.n(i14, "CXCP")) {
                                            Log.d("CXCP", "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                                        }
                                        hk1Var = hk1Var2;
                                    }
                                }
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                                }
                                hj1Var2 = hj1Var4;
                                i3 = i5;
                                i2 = i6;
                            }
                        }
                        return zh3Var;
                    }
                    hj1Var2 = hj1Var;
                    z2 = true;
                    i3 = i11;
                    list2 = list;
                    hk1Var = this;
                    i4 = i15;
                    z3 = z;
                    if (list2.contains(ij1.b)) {
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 != null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        listM = hk1Var.n(hj1Var2);
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listM = kv2.m(zif.a(null));
                    }
                    if (list2.contains(ij1.c)) {
                        return listM;
                    }
                    cf3 cf3Var = hk1Var.e.e;
                    i10 = i4;
                    List list6 = listM;
                    if (i10 != 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    if (i2 != 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    wye.e(cf3Var, null, null, new bk1(list6, null, z6, this, z3, z7, i3), 3);
                    return list6;
                case 1:
                    int i20 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    j2 = ck1Var.d;
                    int i21 = ck1Var.a;
                    hj1 hj1Var9 = ck1Var.X;
                    list3 = ck1Var.g;
                    hk1 hk1Var6 = ck1Var.f;
                    mwc.g(objAwait);
                    hk1Var = hk1Var6;
                    i2 = i20;
                    i11 = i21;
                    hj1Var3 = hj1Var9;
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Setting torch done");
                    }
                    if (!z3) {
                        if (i2 == 0) {
                            i14 = 3;
                            z2 = true;
                            int i112 = i2;
                            i5 = i11;
                            i6 = i112;
                            hj1Var4 = hj1Var3;
                            list2 = list3;
                        } else if (i11 == 0) {
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A");
                            }
                            ck1Var.f = hk1Var;
                            ck1Var.g = list3;
                            ck1Var.X = hj1Var3;
                            ck1Var.a = i11;
                            ck1Var.e = z3;
                            ck1Var.b = i4;
                            ck1Var.c = i2;
                            ck1Var.z1 = 5;
                            z2 = true;
                            if (l(j2, true, ck1Var) != zh3Var) {
                                int i113 = i2;
                                i5 = i11;
                                i6 = i113;
                                hk1Var2 = hk1Var;
                                hj1Var4 = hj1Var3;
                                list2 = list3;
                                i14 = 3;
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A done");
                                }
                                hk1Var = hk1Var2;
                            }
                        } else {
                            z2 = true;
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Awaiting 3A convergence");
                            }
                            h6Var = new h6(this, 2);
                            ck1Var.f = hk1Var;
                            ck1Var.g = list3;
                            ck1Var.X = hj1Var3;
                            ck1Var.a = i11;
                            ck1Var.e = z3;
                            ck1Var.b = i4;
                            ck1Var.c = i2;
                            ck1Var.z1 = 6;
                            if (r(j2, h6Var, ck1Var) != zh3Var) {
                                int i114 = i2;
                                i5 = i11;
                                i6 = i114;
                                hk1Var2 = hk1Var;
                                hj1Var4 = hj1Var3;
                                list2 = list3;
                                i14 = 3;
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                                }
                                hk1Var = hk1Var2;
                            }
                        }
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                        }
                        hj1Var2 = hj1Var4;
                        i3 = i5;
                        i2 = i6;
                        if (list2.contains(ij1.b)) {
                            if (s9f.n(i14, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                            }
                            if (hj1Var2 != null) {
                                oq3.j("Required value was null.");
                                return null;
                            }
                            listM = hk1Var.n(hj1Var2);
                            if (s9f.n(i14, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                            }
                        } else {
                            listM = kv2.m(zif.a(null));
                        }
                        if (list2.contains(ij1.c)) {
                            return listM;
                        }
                        cf3 cf3Var2 = hk1Var.e.e;
                        i10 = i4;
                        List list7 = listM;
                        if (i10 != 0) {
                            z6 = z2;
                        } else {
                            z6 = false;
                        }
                        if (i2 != 0) {
                            z7 = z2;
                        } else {
                            z7 = false;
                        }
                        wye.e(cf3Var2, null, null, new bk1(list7, null, z6, this, z3, z7, i3), 3);
                        return list7;
                    }
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture");
                    }
                    oe1 oe1VarA3 = this.i.a();
                    ck1Var.f = hk1Var;
                    ck1Var.g = list3;
                    ck1Var.X = hj1Var3;
                    ck1Var.a = i11;
                    ck1Var.d = j2;
                    ck1Var.e = z3;
                    ck1Var.b = i4;
                    ck1Var.c = i2;
                    ck1Var.z1 = 2;
                    objC = oe1VarA3.c(ck1Var);
                    if (objC != zh3Var) {
                        hk1Var3 = hk1Var;
                        objAwait = objC;
                        hj1 hj1Var10 = hj1Var3;
                        i7 = i11;
                        i8 = i2;
                        j3 = j2;
                        hj1Var5 = hj1Var10;
                        list4 = list3;
                        autoCloseable = (AutoCloseable) objAwait;
                        re1 re1Var3 = (re1) autoCloseable;
                        if (i7 == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ck1Var.f = hk1Var3;
                        ck1Var.g = list4;
                        ck1Var.X = hj1Var5;
                        ck1Var.Y = autoCloseable;
                        ck1Var.a = i7;
                        ck1Var.e = z3;
                        ck1Var.b = i4;
                        ck1Var.c = i8;
                        ck1Var.z1 = 3;
                        i9 = i8;
                        i13VarF = re1.f(re1Var3, z4, z5, j3);
                        if (i13VarF != zh3Var) {
                            autoCloseable2 = autoCloseable;
                            i5 = i7;
                            hk1Var4 = hk1Var3;
                            objAwait = i13VarF;
                            i6 = i9;
                            ck1Var.f = hk1Var4;
                            ck1Var.g = list4;
                            ck1Var.X = hj1Var5;
                            ck1Var.Y = autoCloseable2;
                            ck1Var.a = i5;
                            ck1Var.e = z3;
                            ck1Var.b = i4;
                            ck1Var.c = i6;
                            ck1Var.z1 = 4;
                            objAwait = ((wx3) objAwait).await(ck1Var);
                            if (objAwait == zh3Var) {
                                hk1Var5 = hk1Var4;
                                hj1Var6 = hj1Var5;
                                list5 = list4;
                                r8 = autoCloseable2;
                                hv9Var = (hv9) objAwait;
                                u0e.i(r8, null);
                                if (s9f.n(3, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                                }
                                hk1Var = hk1Var5;
                                hj1Var4 = hj1Var6;
                                list2 = list5;
                                i14 = 3;
                                z2 = true;
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                                }
                                hj1Var2 = hj1Var4;
                                i3 = i5;
                                i2 = i6;
                                if (list2.contains(ij1.b)) {
                                    if (s9f.n(i14, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                                    }
                                    if (hj1Var2 != null) {
                                        oq3.j("Required value was null.");
                                        return null;
                                    }
                                    listM = hk1Var.n(hj1Var2);
                                    if (s9f.n(i14, "CXCP")) {
                                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                                    }
                                } else {
                                    listM = kv2.m(zif.a(null));
                                }
                                if (list2.contains(ij1.c)) {
                                    return listM;
                                }
                                cf3 cf3Var3 = hk1Var.e.e;
                                i10 = i4;
                                List list8 = listM;
                                if (i10 != 0) {
                                    z6 = z2;
                                } else {
                                    z6 = false;
                                }
                                if (i2 != 0) {
                                    z7 = z2;
                                } else {
                                    z7 = false;
                                }
                                wye.e(cf3Var3, null, null, new bk1(list8, null, z6, this, z3, z7, i3), 3);
                                return list8;
                            }
                        }
                    }
                    return zh3Var;
                case 2:
                    i8 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    j3 = ck1Var.d;
                    i7 = ck1Var.a;
                    hj1Var5 = ck1Var.X;
                    list4 = ck1Var.g;
                    hk1Var3 = ck1Var.f;
                    mwc.g(objAwait);
                    autoCloseable = (AutoCloseable) objAwait;
                    re1 re1Var4 = (re1) autoCloseable;
                    if (i7 == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (i7 == 0) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    ck1Var.f = hk1Var3;
                    ck1Var.g = list4;
                    ck1Var.X = hj1Var5;
                    ck1Var.Y = autoCloseable;
                    ck1Var.a = i7;
                    ck1Var.e = z3;
                    ck1Var.b = i4;
                    ck1Var.c = i8;
                    ck1Var.z1 = 3;
                    i9 = i8;
                    i13VarF = re1.f(re1Var4, z4, z5, j3);
                    if (i13VarF != zh3Var) {
                        autoCloseable2 = autoCloseable;
                        i5 = i7;
                        hk1Var4 = hk1Var3;
                        objAwait = i13VarF;
                        i6 = i9;
                        ck1Var.f = hk1Var4;
                        ck1Var.g = list4;
                        ck1Var.X = hj1Var5;
                        ck1Var.Y = autoCloseable2;
                        ck1Var.a = i5;
                        ck1Var.e = z3;
                        ck1Var.b = i4;
                        ck1Var.c = i6;
                        ck1Var.z1 = 4;
                        objAwait = ((wx3) objAwait).await(ck1Var);
                        if (objAwait == zh3Var) {
                            hk1Var5 = hk1Var4;
                            hj1Var6 = hj1Var5;
                            list5 = list4;
                            r8 = autoCloseable2;
                            hv9Var = (hv9) objAwait;
                            u0e.i(r8, null);
                            if (s9f.n(3, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                            }
                            hk1Var = hk1Var5;
                            hj1Var4 = hj1Var6;
                            list2 = list5;
                            i14 = 3;
                            z2 = true;
                            if (s9f.n(i14, "CXCP")) {
                                Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                            }
                            hj1Var2 = hj1Var4;
                            i3 = i5;
                            i2 = i6;
                            if (list2.contains(ij1.b)) {
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                                }
                                if (hj1Var2 != null) {
                                    oq3.j("Required value was null.");
                                    return null;
                                }
                                listM = hk1Var.n(hj1Var2);
                                if (s9f.n(i14, "CXCP")) {
                                    Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                                }
                            } else {
                                listM = kv2.m(zif.a(null));
                            }
                            if (list2.contains(ij1.c)) {
                                return listM;
                            }
                            cf3 cf3Var4 = hk1Var.e.e;
                            i10 = i4;
                            List list9 = listM;
                            if (i10 != 0) {
                                z6 = z2;
                            } else {
                                z6 = false;
                            }
                            if (i2 != 0) {
                                z7 = z2;
                            } else {
                                z7 = false;
                            }
                            wye.e(cf3Var4, null, null, new bk1(list9, null, z6, this, z3, z7, i3), 3);
                            return list9;
                        }
                    }
                    return zh3Var;
                case 3:
                    i6 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    i5 = ck1Var.a;
                    AutoCloseable autoCloseable3 = ck1Var.Y;
                    hj1Var5 = ck1Var.X;
                    list4 = ck1Var.g;
                    hk1Var4 = ck1Var.f;
                    mwc.g(objAwait);
                    autoCloseable2 = autoCloseable3;
                    ck1Var.f = hk1Var4;
                    ck1Var.g = list4;
                    ck1Var.X = hj1Var5;
                    ck1Var.Y = autoCloseable2;
                    ck1Var.a = i5;
                    ck1Var.e = z3;
                    ck1Var.b = i4;
                    ck1Var.c = i6;
                    ck1Var.z1 = 4;
                    objAwait = ((wx3) objAwait).await(ck1Var);
                    if (objAwait == zh3Var) {
                        return zh3Var;
                    }
                    hk1Var5 = hk1Var4;
                    hj1Var6 = hj1Var5;
                    list5 = list4;
                    r8 = autoCloseable2;
                    hv9Var = (hv9) objAwait;
                    u0e.i(r8, null);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                    }
                    hk1Var = hk1Var5;
                    hj1Var4 = hj1Var6;
                    list2 = list5;
                    i14 = 3;
                    z2 = true;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    hj1Var2 = hj1Var4;
                    i3 = i5;
                    i2 = i6;
                    if (list2.contains(ij1.b)) {
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 != null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        listM = hk1Var.n(hj1Var2);
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listM = kv2.m(zif.a(null));
                    }
                    if (list2.contains(ij1.c)) {
                        return listM;
                    }
                    cf3 cf3Var5 = hk1Var.e.e;
                    i10 = i4;
                    List list10 = listM;
                    if (i10 != 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    if (i2 != 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    wye.e(cf3Var5, null, null, new bk1(list10, null, z6, this, z3, z7, i3), 3);
                    return list10;
                case 4:
                    i6 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    i5 = ck1Var.a;
                    AutoCloseable autoCloseable4 = ck1Var.Y;
                    hj1Var6 = ck1Var.X;
                    list5 = ck1Var.g;
                    hk1Var5 = ck1Var.f;
                    mwc.g(objAwait);
                    r8 = autoCloseable4;
                    hv9Var = (hv9) objAwait;
                    u0e.i(r8, null);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A for capture done, result3A = " + hv9Var);
                    }
                    hk1Var = hk1Var5;
                    hj1Var4 = hj1Var6;
                    list2 = list5;
                    i14 = 3;
                    z2 = true;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    hj1Var2 = hj1Var4;
                    i3 = i5;
                    i2 = i6;
                    if (list2.contains(ij1.b)) {
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 != null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        listM = hk1Var.n(hj1Var2);
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listM = kv2.m(zif.a(null));
                    }
                    if (list2.contains(ij1.c)) {
                        return listM;
                    }
                    cf3 cf3Var6 = hk1Var.e.e;
                    i10 = i4;
                    List list11 = listM;
                    if (i10 != 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    if (i2 != 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    wye.e(cf3Var6, null, null, new bk1(list11, null, z6, this, z3, z7, i3), 3);
                    return list11;
                case 5:
                    i6 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    i5 = ck1Var.a;
                    hj1Var4 = ck1Var.X;
                    list2 = ck1Var.g;
                    hk1Var2 = ck1Var.f;
                    mwc.g(objAwait);
                    z2 = true;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: Locking 3A done");
                    }
                    hk1Var = hk1Var2;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    hj1Var2 = hj1Var4;
                    i3 = i5;
                    i2 = i6;
                    if (list2.contains(ij1.b)) {
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 != null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        listM = hk1Var.n(hj1Var2);
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listM = kv2.m(zif.a(null));
                    }
                    if (list2.contains(ij1.c)) {
                        return listM;
                    }
                    cf3 cf3Var7 = hk1Var.e.e;
                    i10 = i4;
                    List list12 = listM;
                    if (i10 != 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    if (i2 != 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    wye.e(cf3Var7, null, null, new bk1(list12, null, z6, this, z3, z7, i3), 3);
                    return list12;
                case 6:
                    i6 = ck1Var.c;
                    i4 = ck1Var.b;
                    z3 = ck1Var.e;
                    i5 = ck1Var.a;
                    hj1Var4 = ck1Var.X;
                    list2 = ck1Var.g;
                    hk1Var2 = ck1Var.f;
                    mwc.g(objAwait);
                    z2 = true;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#torchApplyCapture: 3A convergence waiting done");
                    }
                    hk1Var = hk1Var2;
                    if (s9f.n(i14, "CXCP")) {
                        Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: PRE_CAPTURE completed");
                    }
                    hj1Var2 = hj1Var4;
                    i3 = i5;
                    i2 = i6;
                    if (list2.contains(ij1.b)) {
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: starting MAIN_CAPTURE");
                        }
                        if (hj1Var2 != null) {
                            oq3.j("Required value was null.");
                            return null;
                        }
                        listM = hk1Var.n(hj1Var2);
                        if (s9f.n(i14, "CXCP")) {
                            Log.d("CXCP", "CapturePipeline#List<PipelineTask>.invoke: MAIN_CAPTURE completed");
                        }
                    } else {
                        listM = kv2.m(zif.a(null));
                    }
                    if (list2.contains(ij1.c)) {
                        return listM;
                    }
                    cf3 cf3Var8 = hk1Var.e.e;
                    i10 = i4;
                    List list13 = listM;
                    if (i10 != 0) {
                        z6 = z2;
                    } else {
                        z6 = false;
                    }
                    if (i2 != 0) {
                        z7 = z2;
                    } else {
                        z7 = false;
                    }
                    wye.e(cf3Var8, null, null, new bk1(list13, null, z6, this, z3, z7, i3), 3);
                    return list13;
                default:
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th4) {
            th = th4;
            r7 = r8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object p(hj1 hj1Var, int i, int i2, List list, kf3 kf3Var) {
        dk1 dk1Var;
        Object objF;
        boolean z;
        if (kf3Var instanceof dk1) {
            dk1Var = (dk1) kf3Var;
            int i3 = dk1Var.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dk1Var.f = i3 - Integer.MIN_VALUE;
            } else {
                dk1Var = new dk1(this, kf3Var);
            }
        } else {
            dk1Var = new dk1(this, kf3Var);
        }
        dk1 dk1Var2 = dk1Var;
        Object objK = dk1Var2.d;
        Object obj = zh3.a;
        int i4 = dk1Var2.f;
        if (i4 == 0) {
            mwc.g(objK);
            if (s9f.n(3, "CXCP")) {
                Log.d("CXCP", "CapturePipeline#torchAsFlashCapture");
            }
            if (((Boolean) this.j.getValue()).booleanValue()) {
                dk1Var2.a = hj1Var;
                dk1Var2.b = list;
                dk1Var2.c = i;
                dk1Var2.f = 1;
                objK = k(i2, dk1Var2);
                if (objK != obj) {
                }
            } else {
                dk1Var2.a = null;
                dk1Var2.b = null;
                dk1Var2.f = 3;
                objF = f(hj1Var, i, list, dk1Var2);
                if (objF == obj) {
                    return objF;
                }
            }
            return obj;
        }
        if (i4 != 1) {
            if (i4 == 2) {
                mwc.g(objK);
                return objK;
            }
            if (i4 == 3) {
                mwc.g(objK);
                return objK;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = dk1Var2.c;
        list = dk1Var2.b;
        hj1Var = dk1Var2.a;
        mwc.g(objK);
        if (((Boolean) objK).booleanValue()) {
            if (!this.g.h()) {
                int i5 = this.d.a.a;
                if (s9f.n(3, "CXCP")) {
                    ih1.p(i5, "isInVideoUsage: videoUsage = ", "CXCP");
                }
                z = i5 <= 0;
            }
            boolean z2 = z;
            dk1Var2.a = null;
            dk1Var2.b = null;
            dk1Var2.f = 2;
            Object objO = o(hj1Var, i, 5000000000L, list, z2, dk1Var2);
            if (objO != obj) {
                return objO;
            }
        } else {
            dk1Var2.a = null;
            dk1Var2.b = null;
            dk1Var2.f = 3;
            objF = f(hj1Var, i, list, dk1Var2);
            if (objF == obj) {
                return objF;
            }
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0079 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [hk1] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final Object q(long j, kf3 kf3Var) {
        ek1 ek1Var;
        Object objAwait;
        if (kf3Var instanceof ek1) {
            ek1Var = (ek1) kf3Var;
            int i = ek1Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ek1Var.e = i - Integer.MIN_VALUE;
            } else {
                ek1Var = new ek1(this, kf3Var);
            }
        } else {
            ek1Var = new ek1(this, kf3Var);
        }
        Object objC = ek1Var.c;
        int i2 = ek1Var.e;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                oe1 oe1VarA = this.i.a();
                ek1Var.a = j;
                ek1Var.e = 1;
                objC = oe1VarA.c(ek1Var);
                if (objC != zh3Var) {
                }
                return zh3Var;
            }
            if (i2 == 1) {
                j = ek1Var.a;
                mwc.g(objC);
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        mwc.g(objC);
                        return objC;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AutoCloseable autoCloseable = ek1Var.b;
                mwc.g(objC);
                this = autoCloseable;
            }
            wx3 wx3Var = (wx3) objC;
            u0e.i(this, null);
            ek1Var.b = null;
            ek1Var.e = 3;
            objAwait = wx3Var.await(ek1Var);
            if (objAwait != zh3Var) {
                return zh3Var;
            }
            return objAwait;
            AutoCloseable autoCloseable2 = (AutoCloseable) objC;
            ek1Var.b = autoCloseable2;
            ek1Var.e = 2;
            objC = re1.p((re1) autoCloseable2, j, 29);
            this = autoCloseable2;
            if (objC != zh3Var) {
                wx3 wx3Var2 = (wx3) objC;
                u0e.i(this, null);
                ek1Var.b = null;
                ek1Var.e = 3;
                objAwait = wx3Var2.await(ek1Var);
                if (objAwait != zh3Var) {
                    return objAwait;
                }
            }
            return zh3Var;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                u0e.i(this, th);
                throw th2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(long j, Function1 function1, kf3 kf3Var) {
        fk1 fk1Var;
        lv9 lv9Var;
        if (kf3Var instanceof fk1) {
            fk1Var = (fk1) kf3Var;
            int i = fk1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                fk1Var.d = i - Integer.MIN_VALUE;
            } else {
                fk1Var = new fk1(this, kf3Var);
            }
        } else {
            fk1Var = new fk1(this, kf3Var);
        }
        Object obj = fk1Var.b;
        int i2 = fk1Var.d;
        jf3 jf3Var = null;
        yw2 yw2Var = this.f;
        if (i2 == 0) {
            mwc.g(obj);
            lv9 lv9Var2 = new lv9(j, function1);
            plc plcVar = this.e;
            yw2Var.a(lv9Var2, plcVar.d);
            wye.e(plcVar.e, null, null, new gk1(lv9Var2, this, jf3Var, 0), 3);
            db dbVar = new db(lv9Var2, jf3Var, 14);
            fk1Var.a = lv9Var2;
            fk1Var.d = 1;
            Object objG = sbf.g(j / 1000000, dbVar, fk1Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
            obj = objG;
            lv9Var = lv9Var2;
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            lv9Var = fk1Var.a;
            mwc.g(obj);
        }
        if (((o95) obj) == null) {
            yw2Var.b(lv9Var);
        }
        return obj;
    }
}
