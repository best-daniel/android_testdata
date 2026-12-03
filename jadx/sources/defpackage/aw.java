package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import androidx.compose.runtime.c;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aw extends utb implements bb5 {
    public Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(Context context, View view, File file, String str, vd2 vd2Var, y68 y68Var, y68 y68Var2, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 5;
        this.e = context;
        this.f = view;
        this.g = file;
        this.c = str;
        this.X = vd2Var;
        this.d = y68Var;
        this.Y = y68Var2;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [dq7, java.lang.Object, u53] */
    private final Object h(Object obj) throws Throwable {
        ?? r0 = (dq7) this.g;
        int i = this.b;
        zh3 zh3Var = zh3.a;
        try {
            if (i == 0) {
                mwc.g(obj);
                this.e = r0;
                this.b = 1;
                k8a k8aVar = new k8a(kxe.j(this), zh3.b);
                ih5 ih5Var = new ih5(k8aVar);
                if (Looper.getMainLooper() != Looper.myLooper()) {
                    oq3.j("getMapAsync() must be called on the main thread");
                    return null;
                }
                aj0 aj0Var = r0.a;
                yaa yaaVar = (yaa) aj0Var.b;
                if (yaaVar != null) {
                    yaaVar.r(ih5Var);
                } else {
                    ((ArrayList) aj0Var.i).add(ih5Var);
                }
                obj = k8aVar.a();
                if (obj == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                    throw new KotlinNothingValueException();
                }
                mwc.g(obj);
            }
            b63 b63Var = new b63((c) this.c, new ao7((eh5) obj, r0, (ko7) this.X));
            b63Var.A(new z23(new zv3(5, (cq7) this.d, (bb5) this.Y), true, 704030801));
            this.e = null;
            this.f = b63Var;
            this.b = 2;
            zmf.b(this);
            return zh3Var;
        } catch (Throwable th) {
            r0.a();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    private final Object p(Object obj) {
        ac6 ac6Var;
        Function1 function1;
        l78 l78Var;
        Throwable th;
        ac6 ac6Var2;
        l78 l78Var2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        bc6 bc6Var = (bc6) this.d;
        ?? r1 = this.b;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (r1 == 0) {
                    mwc.g(obj);
                    xh3 xh3Var = (xh3) this.X;
                    f78 f78Var = (f78) this.c;
                    jh3 jh3Var = xh3Var.t().get(pt2.f);
                    jh3Var.getClass();
                    ac6Var = new ac6(f78Var, (dm6) jh3Var);
                    AtomicReference atomicReference3 = bc6Var.a;
                    loop2: while (true) {
                        ac6 ac6Var3 = (ac6) atomicReference3.get();
                        if (ac6Var3 != null && ac6Var.a.compareTo(ac6Var3.a) < 0) {
                            throw new CancellationException("Current mutation had a higher priority");
                        }
                        do {
                            if (atomicReference3.compareAndSet(ac6Var3, ac6Var)) {
                                if (ac6Var3 != null) {
                                    ac6Var3.b.cancel(null);
                                }
                                n78 n78Var = bc6Var.b;
                                function1 = (Function1) this.Y;
                                this.X = ac6Var;
                                this.e = n78Var;
                                this.f = function1;
                                this.g = bc6Var;
                                this.b = 1;
                                Object objF = n78Var.f(this);
                                l78Var = n78Var;
                                if (objF != zh3Var) {
                                    break loop2;
                                }
                                return zh3Var;
                            }
                        } while (atomicReference3.get() == ac6Var3);
                    }
                } else {
                    if (r1 != 1) {
                        if (r1 != 2) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        bc6Var = (bc6) this.f;
                        l78 l78Var3 = (l78) this.e;
                        ac6Var2 = (ac6) this.X;
                        try {
                            mwc.g(obj);
                            l78Var2 = l78Var3;
                            atomicReference2 = bc6Var.a;
                            while (!atomicReference2.compareAndSet(ac6Var2, null) && atomicReference2.get() == ac6Var2) {
                            }
                            ((n78) l78Var2).h(null);
                            return obj;
                        } catch (Throwable th2) {
                            th = th2;
                            atomicReference = bc6Var.a;
                            while (!atomicReference.compareAndSet(ac6Var2, null) && atomicReference.get() == ac6Var2) {
                            }
                            throw th;
                        }
                    }
                    bc6Var = (bc6) this.g;
                    Function1 function2 = (Function1) this.f;
                    l78 l78Var4 = (l78) this.e;
                    ac6 ac6Var4 = (ac6) this.X;
                    mwc.g(obj);
                    function1 = function2;
                    ac6Var = ac6Var4;
                    l78Var = l78Var4;
                }
                this.X = ac6Var;
                this.e = l78Var;
                this.f = bc6Var;
                this.g = null;
                this.b = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != zh3Var) {
                    l78 l78Var5 = l78Var;
                    obj = objInvoke;
                    ac6Var2 = ac6Var;
                    l78Var2 = l78Var5;
                    atomicReference2 = bc6Var.a;
                    while (!atomicReference2.compareAndSet(ac6Var2, null)) {
                    }
                    ((n78) l78Var2).h(null);
                    return obj;
                }
                return zh3Var;
            } catch (Throwable th3) {
                th = th3;
                ac6Var2 = ac6Var;
                atomicReference = bc6Var.a;
                while (!atomicReference.compareAndSet(ac6Var2, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((n78) r1).h(null);
            throw th4;
        }
    }

    private final Object q(Object obj) {
        LinkedHashMap linkedHashMap;
        x03 x03Var;
        xca xcaVar;
        b bVar;
        Object objC;
        b bVar2 = (b) this.X;
        int i = this.b;
        Object obj2 = this.Y;
        zh3 zh3Var = zh3.a;
        if (i == 0) {
            mwc.g(obj);
            x03 x03Var2 = (x03) this.c;
            linkedHashMap = (LinkedHashMap) this.d;
            String str = x03Var2.a;
            this.X = bVar2;
            xca xcaVar2 = zca.i;
            this.e = xcaVar2;
            this.f = x03Var2;
            this.g = linkedHashMap;
            this.b = 1;
            Object objInvoke = ((Function3) obj2).invoke(str, linkedHashMap, this);
            if (objInvoke != zh3Var) {
                x03Var = x03Var2;
                obj = objInvoke;
                xcaVar = xcaVar2;
            }
            bVar = objC;
            return zh3Var;
        }
        if (i != 1) {
            if (i == 2) {
                mwc.g(obj);
                return obj;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        linkedHashMap = (LinkedHashMap) this.g;
        x03Var = (x03) this.f;
        xca xcaVar3 = (xca) this.e;
        mwc.g(obj);
        xcaVar = xcaVar3;
        LinkedHashMap linkedHashMap2 = linkedHashMap;
        b bVar3 = (b) obj;
        b1 b1Var = new b1(bVar2, 9);
        Function3 function3 = (Function3) obj2;
        this.X = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.b = 2;
        xcaVar.getClass();
        bVar = bVar3;
        if (!x03Var.d) {
            objC = xcaVar.c(bVar3, b1Var, x03Var.a, linkedHashMap2, function3, this);
        }
        if (bVar == zh3Var) {
            bVar = objC;
            return zh3Var;
        }
        bVar = objC;
        return bVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    private final Object s(Object obj) {
        h78 h78Var;
        n78 n78Var;
        Function1 function1;
        l78 l78Var;
        Throwable th;
        h78 h78Var2;
        l78 l78Var2;
        AtomicReference atomicReference;
        AtomicReference atomicReference2;
        j78 j78Var = (j78) this.d;
        ?? r1 = this.b;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (r1 == 0) {
                    mwc.g(obj);
                    xh3 xh3Var = (xh3) this.X;
                    f78 f78Var = (f78) this.c;
                    jh3 jh3Var = xh3Var.t().get(pt2.f);
                    jh3Var.getClass();
                    h78Var = new h78(f78Var, (dm6) jh3Var);
                    j78Var.a(h78Var);
                    n78Var = j78Var.b;
                    function1 = (Function1) this.Y;
                    this.X = h78Var;
                    this.e = n78Var;
                    this.f = function1;
                    this.g = j78Var;
                    this.b = 1;
                    if (n78Var.f(this) != zh3Var) {
                    }
                    l78Var = n78Var;
                    return zh3Var;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    j78Var = (j78) this.f;
                    l78 l78Var3 = (l78) this.e;
                    h78Var2 = (h78) this.X;
                    try {
                        mwc.g(obj);
                        l78Var2 = l78Var3;
                        atomicReference2 = j78Var.a;
                        while (!atomicReference2.compareAndSet(h78Var2, null) && atomicReference2.get() == h78Var2) {
                        }
                        ((n78) l78Var2).h(null);
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        atomicReference = j78Var.a;
                        while (!atomicReference.compareAndSet(h78Var2, null) && atomicReference.get() == h78Var2) {
                        }
                        throw th;
                    }
                }
                j78Var = (j78) this.g;
                Function1 function2 = (Function1) this.f;
                l78 l78Var4 = (l78) this.e;
                h78 h78Var3 = (h78) this.X;
                mwc.g(obj);
                function1 = function2;
                h78Var = h78Var3;
                l78Var = l78Var4;
                l78Var = n78Var;
                this.X = h78Var;
                this.e = l78Var;
                this.f = j78Var;
                this.g = null;
                this.b = 2;
                Object objInvoke = function1.invoke(this);
                if (objInvoke != zh3Var) {
                    l78 l78Var5 = l78Var;
                    obj = objInvoke;
                    h78Var2 = h78Var;
                    l78Var2 = l78Var5;
                    atomicReference2 = j78Var.a;
                    while (!atomicReference2.compareAndSet(h78Var2, null)) {
                    }
                    ((n78) l78Var2).h(null);
                    return obj;
                }
                l78Var = n78Var;
                return zh3Var;
            } catch (Throwable th3) {
                th = th3;
                h78Var2 = h78Var;
                atomicReference = j78Var.a;
                while (!atomicReference.compareAndSet(h78Var2, null)) {
                }
                throw th;
            }
        } catch (Throwable th4) {
            ((n78) r1).h(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0091  */
    /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
    private final Object t(Object obj) {
        ge6 ge6Var;
        SnapshotStateList snapshotStateList;
        v3 v3Var = (v3) this.g;
        kc8 kc8Var = (kc8) this.X;
        u25 u25Var = (u25) this.f;
        int i = this.b;
        jf3 jf3Var = null;
        int i2 = 1;
        if (i != 0) {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ge6Var = (ge6) this.e;
            try {
                mwc.g(obj);
                if (((Boolean) ge6Var.invoke()).booleanValue()) {
                    snapshotStateList = (SnapshotStateList) ((b85) this.d).c;
                    if (!snapshotStateList.isEmpty()) {
                        snapshotStateList.remove(snapshotStateList.size() - 1);
                    }
                }
                return iic.a;
            } catch (CancellationException e) {
                e = e;
                if (((Boolean) ge6Var.invoke()).booleanValue()) {
                    ((tbb) kc8Var.f).setValue(Boolean.TRUE);
                    wye.e((xh3) this.c, null, null, new m64(kc8Var, jf3Var, 23), 3).invokeOnCompletion(new hc8(kc8Var, i2));
                }
                throw e;
            }
        }
        mwc.g(obj);
        bc8 bc8Var = (bc8) jv2.W(v3Var);
        kc8Var.c(false);
        ((tbb) kc8Var.c).setValue(bc8Var.c);
        bc8 bc8Var2 = (bc8) jv2.Q(v3Var.size() - 2, v3Var);
        ((tbb) kc8Var.h).setValue(bc8Var2 != null ? bc8Var2.c : null);
        ge6 ge6Var2 = new ge6(17, (y68) this.Y, bc8Var);
        try {
            xi xiVar = new xi(8, ge6Var2, kc8Var, bc8Var);
            this.f = null;
            this.e = ge6Var2;
            this.b = 1;
            Object objCollect = u25Var.collect(xiVar, this);
            zh3 zh3Var = zh3.a;
            if (objCollect == zh3Var) {
                return zh3Var;
            }
            ge6Var = ge6Var2;
            if (((Boolean) ge6Var.invoke()).booleanValue()) {
                snapshotStateList = (SnapshotStateList) ((b85) this.d).c;
                if (!snapshotStateList.isEmpty()) {
                    snapshotStateList.remove(snapshotStateList.size() - 1);
                }
            }
            return iic.a;
        } catch (CancellationException e2) {
            e = e2;
            ge6Var = ge6Var2;
            if (((Boolean) ge6Var.invoke()).booleanValue()) {
                ((tbb) kc8Var.f).setValue(Boolean.TRUE);
                wye.e((xh3) this.c, null, null, new m64(kc8Var, jf3Var, 23), 3).invokeOnCompletion(new hc8(kc8Var, i2));
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:24:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00b5, please report this as an issue */
    private final Object u(Object obj) {
        jo9 jo9Var;
        okc okcVar;
        kmb kmbVar;
        jo9 jo9Var2;
        mmb mmbVar;
        n78 n78Var;
        l78 l78Var;
        kmb kmbVar2;
        mmb mmbVar2 = (mmb) this.c;
        kmb kmbVar3 = (kmb) this.Y;
        int i = this.b;
        zh3 zh3Var = zh3.a;
        if (i != 0) {
            if (i == 1) {
                mmb mmbVar3 = (mmb) this.X;
                okc okcVar2 = (okc) this.g;
                kmb kmbVar4 = (kmb) this.f;
                jo9 jo9Var3 = (jo9) this.e;
                mwc.g(obj);
                mmbVar = mmbVar3;
                jo9Var2 = jo9Var3;
                okcVar = okcVar2;
                kmbVar = kmbVar4;
            } else {
                if (i != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kmb kmbVar5 = (kmb) this.g;
                mmb mmbVar4 = (mmb) this.f;
                l78Var = (l78) this.e;
                mwc.g(obj);
                kmbVar2 = kmbVar5;
                mmbVar2 = mmbVar4;
            }
            try {
                mmbVar2.e.add(kmbVar2);
                ((n78) l78Var).h(null);
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "StillCaptureRequestControl: failed to submit " + kmbVar3 + ", will be retried with a future UseCaseCamera");
                }
                return iic.a;
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        }
        mwc.g(obj);
        jo9Var = new jo9();
        jo9Var.a = true;
        okc okcVar3 = mmbVar2.d;
        if (okcVar3 == null || rg6.d((okc) this.d, okcVar3)) {
            if (jo9Var.a) {
                n78Var = mmbVar2.c;
                this.e = n78Var;
                this.f = mmbVar2;
                this.g = kmbVar3;
                this.X = null;
                this.b = 2;
                if (n78Var.f(this) != zh3Var) {
                    l78Var = n78Var;
                    kmbVar2 = kmbVar3;
                    mmbVar2.e.add(kmbVar2);
                    ((n78) l78Var).h(null);
                    if (s9f.n(3, "CXCP")) {
                        Log.d("CXCP", "StillCaptureRequestControl: failed to submit " + kmbVar3 + ", will be retried with a future UseCaseCamera");
                    }
                }
            }
            return iic.a;
        }
        this.e = jo9Var;
        this.f = kmbVar3;
        this.g = okcVar3;
        this.X = mmbVar2;
        this.b = 1;
        Object objA = mmbVar2.a(kmbVar3, okcVar3, this);
        if (objA != zh3Var) {
            okcVar = okcVar3;
            kmbVar = kmbVar3;
            obj = objA;
            jo9Var2 = jo9Var;
            mmbVar = mmbVar2;
        }
        return zh3Var;
        wx3 wx3Var = (wx3) obj;
        mmbVar.getClass();
        wx3Var.invokeOnCompletion(new sr(mmbVar, wx3Var, kmbVar, okcVar, 20));
        jo9Var2.a = false;
        jo9Var = jo9Var2;
        if (jo9Var.a) {
            n78Var = mmbVar2.c;
            this.e = n78Var;
            this.f = mmbVar2;
            this.g = kmbVar3;
            this.X = null;
            this.b = 2;
            if (n78Var.f(this) != zh3Var) {
                l78Var = n78Var;
                kmbVar2 = kmbVar3;
                mmbVar2.e.add(kmbVar2);
                ((n78) l78Var).h(null);
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "StillCaptureRequestControl: failed to submit " + kmbVar3 + ", will be retried with a future UseCaseCamera");
                }
            }
            return zh3Var;
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0096 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:8:0x002e, B:30:0x008e, B:32:0x0096, B:34:0x00a0), top: B:48:0x002e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d0 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00b5 -> B:10:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object v(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.v(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0080, code lost:
    
        if (r13 == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object w(java.lang.Object r13) {
        /*
            r12 = this;
            zh3 r0 = defpackage.zh3.a
            int r1 = r12.b
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1b
            if (r1 == r3) goto L17
            if (r1 != r2) goto L10
            defpackage.mwc.g(r13)
            goto L83
        L10:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r12)
            r12 = 0
            return r12
        L17:
            defpackage.mwc.g(r13)
            goto L56
        L1b:
            defpackage.mwc.g(r13)
            java.lang.Object r13 = r12.e
            r5 = r13
            yaa r5 = (defpackage.yaa) r5
            java.lang.Object r13 = r12.c
            r6 = r13
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r13 = r12.d
            java.lang.String r13 = (java.lang.String) r13
            java.lang.Object r1 = r12.f
            t04 r1 = (defpackage.t04) r1
            java.lang.String r1 = r1.a
            java.lang.String r4 = "images/"
            java.lang.String r7 = "/"
            java.lang.String r7 = defpackage.ch0.j(r4, r13, r7, r1)
            java.lang.Object r13 = r12.f
            t04 r13 = (defpackage.t04) r13
            java.lang.String r8 = r13.a
            r12.b = r3
            r5.getClass()
            fv3 r13 = defpackage.q84.a
            ut3 r13 = defpackage.ut3.c
            nfb r4 = new nfb
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r13 = defpackage.wye.g(r13, r4, r12)
            if (r13 != r0) goto L56
            goto L82
        L56:
            r7 = r13
            byte[] r7 = (byte[]) r7
            if (r7 != 0) goto L5e
            iic r12 = defpackage.iic.a
            return r12
        L5e:
            fv3 r13 = defpackage.q84.a
            ut3 r13 = defpackage.ut3.c
            ca0 r4 = new ca0
            java.lang.Object r1 = r12.Y
            r5 = r1
            java.io.File r5 = (java.io.File) r5
            java.lang.Object r1 = r12.X
            r6 = r1
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r1 = r12.g
            r8 = r1
            ohc r8 = (defpackage.ohc) r8
            r10 = 16
            r11 = 0
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r12.b = r2
            java.lang.Object r13 = defpackage.wye.g(r13, r4, r12)
            if (r13 != r0) goto L83
        L82:
            return r0
        L83:
            java.io.File r13 = (java.io.File) r13
            if (r13 != 0) goto L8a
            iic r12 = defpackage.iic.a
            return r12
        L8a:
            java.lang.Object r13 = r12.g
            ohc r13 = (defpackage.ohc) r13
            java.lang.Object r0 = r12.X
            java.lang.String r0 = (java.lang.String) r0
            monitor-enter(r13)
            java.util.LinkedHashSet r1 = r13.d     // Catch: java.lang.Throwable -> Lbd
            r1.remove(r0)     // Catch: java.lang.Throwable -> Lbd
            monitor-exit(r13)
            java.lang.Object r13 = r12.g
            ohc r13 = (defpackage.ohc) r13
            zbb r13 = r13.j
            java.lang.Object r12 = r12.X
            java.lang.String r12 = (java.lang.String) r12
            java.lang.Object r0 = r13.get(r12)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lb0
            int r0 = r0.intValue()
            goto Lb1
        Lb0:
            r0 = 0
        Lb1:
            int r0 = r0 + r3
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            r13.put(r12, r1)
            iic r12 = defpackage.iic.a
            return r12
        Lbd:
            r0 = move-exception
            r12 = r0
            monitor-exit(r13)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.w(java.lang.Object):java.lang.Object");
    }

    private final Object x(Object obj) {
        zh3 zh3Var = zh3.a;
        int i = this.b;
        if (i == 0) {
            mwc.g(obj);
            fv3 fv3Var = q84.a;
            ut3 ut3Var = ut3.c;
            d70 d70Var = new d70((ohc) this.e, (String) this.c, (String) this.d, (t04) this.f, (File) this.g, null, 9);
            this.b = 1;
            obj = wye.g(ut3Var, d70Var, this);
            if (obj == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        Bitmap bitmap = (Bitmap) obj;
        ohc ohcVar = (ohc) this.e;
        String str = (String) this.c;
        String str2 = (String) this.d;
        t04 t04Var = (t04) this.f;
        cy2 cy2Var = (cy2) this.X;
        yaa yaaVar = (yaa) this.Y;
        File file = (File) this.g;
        synchronized (ohcVar) {
            try {
                ohcVar.e.remove(str);
                if (bitmap == null) {
                    ohcVar.d.add(str);
                    ohcVar.c(str, str2, t04Var, cy2Var.m, yaaVar, file);
                } else {
                    ohcVar.c.put(str, new fn(bitmap));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        zbb zbbVar = ((ohc) this.e).j;
        String str3 = (String) this.c;
        Integer num = (Integer) zbbVar.get(str3);
        zbbVar.put(str3, new Integer((num != null ? num.intValue() : 0) + 1));
        return iic.a;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.Y;
        switch (i) {
            case 0:
                return new aw((z20) this.f, (ew) this.g, (ma5) this.X, (String) this.c, (String) this.d, (Long) obj2, jf3Var, 0);
            case 1:
                return new aw((String) this.c, (tb2) this.e, (fb0) this.f, (String) this.d, (sb0) this.g, (Function1) this.X, (String) obj2, jf3Var);
            case 2:
                return new aw((z91) this.e, (a71) this.f, (qq) this.g, (db) this.X, (e91) this.c, (e91) this.d, (d91) obj2, jf3Var, 2);
            case 3:
                return new aw((Context) this.e, (View) this.f, (vc2) this.g, (bb5) this.X, (vd2) this.c, (y68) this.d, (y68) obj2, jf3Var, 3);
            case 4:
                return new aw((Context) this.e, (View) this.f, (uc2) this.g, (bb5) this.X, (vd2) this.c, (y68) this.d, (y68) obj2, jf3Var, 4);
            case 5:
                return new aw((Context) this.e, (View) this.f, (File) this.g, (String) this.c, (vd2) this.X, (y68) this.d, (y68) obj2, jf3Var);
            case 6:
                return new aw((vy3) this.f, (i14) this.g, (xhc) this.X, (String) this.c, (wx3) this.d, (v8) obj2, jf3Var, 6);
            case 7:
                return new aw((mp4) this.e, (oo9) this.f, (oo9) this.g, (t46) this.X, this.c, (oo9) this.d, (ike) obj2, jf3Var, 7);
            case 8:
                return new aw((mp4) this.e, (t46) this.f, this.g, (vm8) this.X, (ike) this.c, (iv7) this.d, (q34) obj2, jf3Var, 8);
            case 9:
                return new aw((dq7) this.g, (ko7) this.X, (c) this.c, (cq7) this.d, (bb5) obj2, jf3Var, 9);
            case 10:
                aw awVar = new aw((f78) this.c, (bc6) this.d, (Function1) obj2, jf3Var, 10);
                awVar.X = obj;
                return awVar;
            case 11:
                aw awVar2 = new aw((x03) this.c, (LinkedHashMap) this.d, (Function3) obj2, jf3Var, 11);
                awVar2.X = obj;
                return awVar2;
            case 12:
                aw awVar3 = new aw((f78) this.c, (j78) this.d, (Function1) obj2, jf3Var, 12);
                awVar3.X = obj;
                return awVar3;
            case 13:
                aw awVar4 = new aw((v3) this.g, (kc8) this.X, (xh3) this.c, (b85) this.d, (y68) obj2, jf3Var, 13);
                awVar4.f = obj;
                return awVar4;
            case 14:
                return new aw((mmb) this.c, (okc) this.d, (kmb) obj2, jf3Var, 14);
            case 15:
                return new aw((mmb) obj2, jf3Var);
            case 16:
                return new aw(this.e, (String) this.c, (String) this.d, (t04) this.f, this.g, this.X, obj2, jf3Var, 16);
            case 17:
                return new aw(this.e, (String) this.c, (String) this.d, (t04) this.f, this.g, this.X, obj2, jf3Var, 17);
            default:
                aw awVar5 = new aw((ContentResolver) this.g, (Uri) this.X, (i1d) this.c, (l21) this.d, (Context) obj2, jf3Var, 18);
                awVar5.f = obj;
                return awVar5;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 2:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 5:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 6:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 7:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 9:
                ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return zh3.a;
            case 10:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 11:
                return ((aw) create((b) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 12:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 13:
                return ((aw) create((u25) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 15:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                return ((aw) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((aw) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:147:0x0301  */
    /* JADX WARN: Code duplicated, block: B:149:0x030e  */
    /* JADX WARN: Code duplicated, block: B:150:0x0311  */
    /* JADX WARN: Code duplicated, block: B:152:0x0315  */
    /* JADX WARN: Code duplicated, block: B:155:0x031f  */
    /* JADX WARN: Code duplicated, block: B:156:0x0321  */
    /* JADX WARN: Code duplicated, block: B:158:0x0329  */
    /* JADX WARN: Code duplicated, block: B:159:0x032c  */
    /* JADX WARN: Code duplicated, block: B:166:0x0357  */
    /* JADX WARN: Code duplicated, block: B:167:0x0359  */
    /* JADX WARN: Code duplicated, block: B:173:0x0379  */
    /* JADX WARN: Code duplicated, block: B:175:0x037c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0382  */
    /* JADX WARN: Code duplicated, block: B:178:0x0385  */
    /* JADX WARN: Code duplicated, block: B:180:0x038b  */
    /* JADX WARN: Code duplicated, block: B:182:0x0393  */
    /* JADX WARN: Code duplicated, block: B:185:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:188:0x03ad A[Catch: Exception -> 0x03c9, TryCatch #5 {Exception -> 0x03c9, blocks: (B:186:0x03a4, B:189:0x03b8, B:188:0x03ad), top: B:517:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:205:0x0416  */
    /* JADX WARN: Code duplicated, block: B:206:0x0418  */
    /* JADX WARN: Code duplicated, block: B:209:0x0426  */
    /* JADX WARN: Code duplicated, block: B:216:0x046a  */
    /* JADX WARN: Code duplicated, block: B:219:0x0474  */
    /* JADX WARN: Code duplicated, block: B:21:0x006c  */
    /* JADX WARN: Code duplicated, block: B:220:0x0477  */
    /* JADX WARN: Code duplicated, block: B:223:0x047f  */
    /* JADX WARN: Code duplicated, block: B:224:0x0484  */
    /* JADX WARN: Code duplicated, block: B:227:0x048f A[LOOP:0: B:226:0x048d->B:227:0x048f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:231:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:235:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:237:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:238:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:240:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:244:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:250:0x0500  */
    /* JADX WARN: Code duplicated, block: B:256:0x053c  */
    /* JADX WARN: Code duplicated, block: B:257:0x053f  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #11 {all -> 0x002f, blocks: (B:9:0x0029, B:19:0x0060, B:23:0x0072, B:25:0x007a, B:15:0x0042, B:18:0x0057), top: B:528:0x001b }] */
    /* JADX WARN: Code duplicated, block: B:260:0x0547  */
    /* JADX WARN: Code duplicated, block: B:261:0x054c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0554  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:427:0x0887  */
    /* JADX WARN: Code duplicated, block: B:433:0x0896  */
    /* JADX WARN: Code duplicated, block: B:454:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:460:0x08e7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:461:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:463:0x0904  */
    /* JADX WARN: Code duplicated, block: B:464:0x090b  */
    /* JADX WARN: Code duplicated, block: B:467:0x092b  */
    /* JADX WARN: Code duplicated, block: B:469:0x0932  */
    /* JADX WARN: Code duplicated, block: B:472:0x096c  */
    /* JADX WARN: Code duplicated, block: B:475:0x0978  */
    /* JADX WARN: Code duplicated, block: B:476:0x097d  */
    /* JADX WARN: Code duplicated, block: B:480:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:521:0x0537 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r37v0, types: [aw, jf3, kf3, utb] */
    /* JADX WARN: Type inference failed for: r37v10 */
    /* JADX WARN: Type inference failed for: r37v11 */
    /* JADX WARN: Type inference failed for: r37v12 */
    /* JADX WARN: Type inference failed for: r37v13 */
    /* JADX WARN: Type inference failed for: r37v14 */
    /* JADX WARN: Type inference failed for: r37v15 */
    /* JADX WARN: Type inference failed for: r37v2 */
    /* JADX WARN: Type inference failed for: r37v3 */
    /* JADX WARN: Type inference failed for: r37v4 */
    /* JADX WARN: Type inference failed for: r37v5 */
    /* JADX WARN: Type inference failed for: r37v6 */
    /* JADX WARN: Type inference failed for: r37v7 */
    /* JADX WARN: Type inference failed for: r37v8 */
    /* JADX WARN: Type inference failed for: r37v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00a2 -> B:19:0x0060). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.rp0
    public final java.lang.Object invokeSuspend(java.lang.Object r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2680
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aw.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(mmb mmbVar, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 15;
        this.Y = mmbVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw(Object obj, Object obj2, Object obj3, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.Y = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.g = obj;
        this.X = obj2;
        this.c = obj3;
        this.d = obj4;
        this.Y = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.e = obj;
        this.f = obj2;
        this.g = obj3;
        this.X = obj4;
        this.c = obj5;
        this.d = obj6;
        this.Y = obj7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw(Object obj, Object obj2, Object obj3, String str, Object obj4, Object obj5, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.f = obj;
        this.g = obj2;
        this.X = obj3;
        this.c = str;
        this.d = obj4;
        this.Y = obj5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ aw(Object obj, String str, String str2, t04 t04Var, Object obj2, Object obj3, Object obj4, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.e = obj;
        this.c = str;
        this.d = str2;
        this.f = t04Var;
        this.g = obj2;
        this.X = obj3;
        this.Y = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aw(String str, tb2 tb2Var, fb0 fb0Var, String str2, sb0 sb0Var, Function1 function1, String str3, jf3 jf3Var) {
        super(2, jf3Var);
        this.a = 1;
        this.c = str;
        this.e = tb2Var;
        this.f = fb0Var;
        this.d = str2;
        this.g = sb0Var;
        this.X = function1;
        this.Y = str3;
    }
}
