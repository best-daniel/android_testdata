package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.media.AudioDeviceInfo;
import android.media.Spatializer;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.util.Size;
import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import androidx.compose.runtime.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class id0 {
    public boolean a;
    public final Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;
    public Object k;

    public id0(Context context, gh3 gh3Var, ad0 ad0Var, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.b = applicationContext;
        this.c = gh3Var;
        this.k = ad0Var;
        this.j = audioDeviceInfo;
        String str = mmc.a;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper, null);
        this.d = handler;
        this.e = new gd0(this, 0);
        this.f = new dx(this, 1);
        up9 up9Var = fd0.e;
        String str2 = Build.MANUFACTURER;
        Uri uriFor = (str2.equals("Amazon") || str2.equals("Xiaomi")) ? Settings.Global.getUriFor("external_surround_sound_enabled") : null;
        this.g = uriFor != null ? new hd0(this, handler, applicationContext.getContentResolver(), uriFor) : null;
    }

    public static id0 l(id0 id0Var, int i) {
        Function1 function1 = (Function1) id0Var.e;
        bb5 bb5Var = (i & 2) != 0 ? (bb5) id0Var.g : null;
        function1.getClass();
        return new id0((Map) id0Var.b, (Map) id0Var.c, (a73) id0Var.d, function1, (nx1) id0Var.f, bb5Var, (eb5) id0Var.h, (yc0) id0Var.i, (ud2) id0Var.j, null, id0Var.a);
    }

    public o90 a(String str) {
        zbb zbbVar = (zbb) this.k;
        str.getClass();
        String str2 = (String) ((Function1) this.h).invoke(str);
        if (str2 == null) {
            return null;
        }
        if (str2.equals("character")) {
            return d();
        }
        o90 o90Var = (o90) zbbVar.get(str);
        if (o90Var != null) {
            return o90Var;
        }
        o90 o90Var2 = (o90) ((ma5) this.g).invoke();
        o90Var2.getClass();
        o90Var2.r = mb0.BLOBS;
        zbbVar.put(str, o90Var2);
        return o90Var2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object b(kf3 kf3Var) {
        sx1 sx1Var;
        Executor o84Var;
        y68 y68Var = (y68) this.g;
        if (kf3Var instanceof sx1) {
            sx1Var = (sx1) kf3Var;
            int i = sx1Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                sx1Var.c = i - Integer.MIN_VALUE;
            } else {
                sx1Var = new sx1(this, kf3Var);
            }
        } else {
            sx1Var = new sx1(this, kf3Var);
        }
        Object objS = sx1Var.a;
        int i2 = sx1Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objS);
                if (g() != rx1.b || ((Boolean) ((tbb) y68Var).getValue()).booleanValue()) {
                    return null;
                }
                ((tbb) y68Var).setValue(Boolean.TRUE);
                xx1 xx1Var = (xx1) this.k;
                boolean zE = e();
                sx1Var.c = 1;
                n36 n36Var = (n36) xx1Var.e;
                if (n36Var != null) {
                    n36Var.J(zE ? 1 : 2);
                    if (((b99) xx1Var.g) == null) {
                        objS = null;
                    } else {
                        ji1 ji1Var = new ji1(1, kxe.j(sx1Var));
                        ji1Var.u();
                        fv3 fv3Var = q84.a;
                        fv3 fv3Var2 = fv3Var != null ? fv3Var : null;
                        if (fv3Var2 == null || (o84Var = fv3Var2.u()) == null) {
                            o84Var = new o84(fv3Var);
                        }
                        n36Var.K(o84Var, new vx1(ji1Var, 0));
                        objS = ji1Var.s();
                    }
                } else {
                    objS = null;
                }
                zh3 zh3Var = zh3.a;
                if (objS == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i2 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(objS);
            }
            ((tbb) y68Var).setValue(Boolean.FALSE);
            return objS;
        } catch (Throwable th) {
            ((tbb) y68Var).setValue(Boolean.FALSE);
            throw th;
        }
    }

    public ArrayList c() {
        List listM = kv2.m(new wh2("", d()));
        List<Map.Entry> listM0 = jv2.m0(((zbb) this.k).b, new p55(14));
        ArrayList arrayList = new ArrayList(kv2.d(listM0, 10));
        for (Map.Entry entry : listM0) {
            arrayList.add(new wh2((String) entry.getKey(), (o90) entry.getValue()));
        }
        return jv2.e0(listM, arrayList);
    }

    public o90 d() {
        return (o90) ((xub) this.j).getValue();
    }

    public boolean e() {
        return ((Boolean) ((tbb) ((y68) this.e)).getValue()).booleanValue();
    }

    public List f() {
        m30 m30Var;
        Spatializer spatializer;
        int i = Build.VERSION.SDK_INT;
        if (i < 32 || (m30Var = (m30) this.h) == null) {
            f45 f45Var = b66.b;
            return up9.e;
        }
        Spatializer spatializer2 = (Spatializer) m30Var.c;
        if (spatializer2 == null || !m30Var.b || !spatializer2.isAvailable() || (spatializer = (Spatializer) m30Var.c) == null || !spatializer.isEnabled()) {
            f45 f45Var2 = b66.b;
            return up9.e;
        }
        if (i < 36) {
            return b66.u(252);
        }
        Spatializer spatializer3 = (Spatializer) m30Var.c;
        spatializer3.getClass();
        return g5.d(spatializer3).getSpatializedChannelMasks();
    }

    public rx1 g() {
        return (rx1) ((tbb) ((y68) this.c)).getValue();
    }

    public void h(fd0 fd0Var) {
        if (!this.a || fd0Var.equals((fd0) this.i)) {
            return;
        }
        this.i = fd0Var;
        bg0 bg0Var = (bg0) ((gh3) this.c).b;
        bg0Var.f();
        fd0 fd0Var2 = bg0Var.g;
        if (fd0Var2 == null || fd0Var.equals(fd0Var2)) {
            return;
        }
        bg0Var.g = fd0Var;
        u67 u67Var = bg0Var.e;
        if (u67Var != null) {
            u67Var.h(-1, new oq3(21));
        }
    }

    public jn2 i(String str) {
        cf3 cf3Var = (cf3) this.b;
        str.getClass();
        HashMap map = (HashMap) this.i;
        jn2 jn2Var = (jn2) map.get(str);
        if (jn2Var != null) {
            return jn2Var;
        }
        o90 o90VarA = a(str);
        jf3 jf3Var = null;
        if (o90VarA == null) {
            return null;
        }
        jn2 jn2Var2 = new jn2(cf3Var, (String) this.e, o90VarA, (ez) this.c);
        jn2Var2.b.n((String) this.f);
        map.put(str, jn2Var2);
        wye.e(cf3Var, null, null, new gk1(jn2Var2, this, jf3Var, 22), 3);
        return jn2Var2;
    }

    public uc2 j(String str) {
        Map map = (Map) this.c;
        str.getClass();
        String str2 = (String) ((Map) this.b).get(str);
        if (str2 != null) {
            Set set = uc2.o;
            return t8f.h(str2, (m32) map.get(str2));
        }
        if (!zob.t(str, "attachments/", false)) {
            return null;
        }
        Set set2 = uc2.o;
        return t8f.h(str, (m32) map.get(str));
    }

    public h46 k(mj0 mj0Var) throws Exception {
        hj0 hj0VarC;
        StringBuilder sb = new StringBuilder("processInMemoryCapture: request ID = ");
        ta9 ta9Var = mj0Var.a;
        sb.append(ta9Var.a);
        s9f.g("ProcessingNode", sb.toString());
        hj0 hj0Var = (hj0) ((ir6) this.d).apply(mj0Var);
        Object obj = hj0Var.a;
        ArrayList arrayList = ((lj0) this.c).d;
        frf.b(!arrayList.isEmpty());
        int iIntValue = ((Integer) arrayList.get(0)).intValue();
        int i = hj0Var.c;
        if ((i == 35 || this.a) && iIntValue == 256) {
            d26 d26Var = (d26) this.e;
            ui0 ui0Var = new ui0(hj0Var, ta9Var.e);
            d26Var.getClass();
            try {
                if (i == 35) {
                    hj0VarC = d26.C(ui0Var);
                } else {
                    if (i != 256 && i != 4101) {
                        throw new IllegalArgumentException("Unexpected format: " + i);
                    }
                    hj0VarC = d26Var.B(ui0Var, i);
                }
                ((h46) obj).close();
                Size size = hj0VarC.d;
                ((um6) this.i).getClass();
                q34 q34Var = new q34(fte.b(size.getWidth(), size.getHeight(), 256, 2));
                h46 h46VarB = ImageProcessingUtil.b(q34Var, (byte[]) hj0VarC.a);
                q34Var.p();
                Objects.requireNonNull(h46VarB);
                ns4 ns4Var = hj0VarC.b;
                Objects.requireNonNull(ns4Var);
                Rect rect = hj0VarC.e;
                int i2 = hj0VarC.f;
                Matrix matrix = hj0VarC.g;
                qc1 qc1Var = hj0VarC.h;
                p75 p75Var = (p75) h46VarB;
                Size size2 = new Size(p75Var.getWidth(), p75Var.getHeight());
                p75Var.getFormat();
                hj0Var = new hj0(h46VarB, ns4Var, p75Var.getFormat(), size2, rect, i2, matrix, qc1Var);
            } catch (Throwable th) {
                ((h46) obj).close();
                throw th;
            }
        }
        ((vm6) this.h).getClass();
        h46 h46Var = (h46) hj0Var.a;
        r2b r2bVar = new r2b(h46Var, hj0Var.d, new vi0(h46Var.T().d(), h46Var.T().g(), hj0Var.f, hj0Var.g, h46Var.T().f()));
        r2bVar.c(hj0Var.e);
        if (arrayList.size() > 1) {
            ta9Var.b.b(r2bVar.getFormat());
        }
        return r2bVar;
    }

    public void m() {
        String str = (String) this.b;
        if (this.a) {
            return;
        }
        if (!((vo2) this.c).invoke().equals(str)) {
            this.a = true;
            return;
        }
        d2b d2bVar = (d2b) ((z63) this.e).invoke();
        d2b d2bVar2 = (d2b) this.j;
        if (d2bVar2 == null) {
            d2bVar2 = ((z63) this.d).b.r;
        }
        if (d2bVar.equals(d2bVar2)) {
            return;
        }
        this.j = d2bVar;
        eu1 eu1Var = (eu1) this.h;
        jp6.Companion.getClass();
        eu1Var.invoke(new zmb(2, str, zob.j(ep6.b.d(d2b.Companion.serializer(), d2bVar))));
    }

    public void n(boolean z) {
        boolean z2 = z && !this.a;
        this.a = z;
        if (z2) {
            for (Object obj : ((HashMap) this.i).values()) {
                obj.getClass();
                b12 b12Var = ((jn2) obj).b;
                if (b12Var.j() && b12Var.m) {
                    b12Var.m = false;
                    if (!b12Var.g && b12Var.g().n == null) {
                        b12Var.q.clear();
                        b12Var.q();
                        b12Var.e();
                    }
                }
            }
        }
    }

    public void o(String str) {
        str.getClass();
        this.f = str;
        for (Object obj : ((HashMap) this.i).values()) {
            obj.getClass();
            ((jn2) obj).b.n(str);
        }
    }

    public void p(m8 m8Var) {
        this.g = m8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r12 == r8) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(android.content.Context r10, defpackage.a37 r11, defpackage.kf3 r12) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.c
            y68 r0 = (defpackage.y68) r0
            java.lang.Object r1 = r9.k
            xx1 r1 = (defpackage.xx1) r1
            boolean r2 = r12 instanceof defpackage.tx1
            if (r2 == 0) goto L1b
            r2 = r12
            tx1 r2 = (defpackage.tx1) r2
            int r3 = r2.e
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L1b
            int r3 = r3 - r4
            r2.e = r3
            goto L20
        L1b:
            tx1 r2 = new tx1
            r2.<init>(r9, r12)
        L20:
            java.lang.Object r12 = r2.c
            int r3 = r2.e
            r4 = 0
            r5 = 2
            r6 = 1
            iic r7 = defpackage.iic.a
            zh3 r8 = defpackage.zh3.a
            if (r3 == 0) goto L43
            if (r3 == r6) goto L3b
            if (r3 != r5) goto L35
            defpackage.mwc.g(r12)
            goto L8e
        L35:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r9)
            return r4
        L3b:
            a37 r11 = r2.b
            android.content.Context r10 = r2.a
            defpackage.mwc.g(r12)
            goto L60
        L43:
            defpackage.mwc.g(r12)
            rx1 r12 = r9.g()
            rx1 r3 = defpackage.rx1.a
            if (r12 == r3) goto L4f
            goto L74
        L4f:
            java.lang.Object r12 = r9.b
            j73 r12 = (defpackage.j73) r12
            r2.a = r10
            r2.b = r11
            r2.e = r6
            java.lang.Object r12 = r12.invoke(r2)
            if (r12 != r8) goto L60
            goto L8d
        L60:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L70
            rx1 r9 = defpackage.rx1.c
            tbb r0 = (defpackage.tbb) r0
            r0.setValue(r9)
            return r7
        L70:
            boolean r12 = r9.a
            if (r12 == 0) goto L75
        L74:
            return r7
        L75:
            java.lang.Object r12 = r9.d
            y68 r12 = (defpackage.y68) r12
            tbb r12 = (defpackage.tbb) r12
            java.lang.Object r12 = r12.getValue()
            qx1 r12 = (defpackage.qx1) r12
            r2.a = r4
            r2.b = r4
            r2.e = r5
            java.lang.Object r12 = r1.e(r10, r11, r12, r2)
            if (r12 != r8) goto L8e
        L8d:
            return r8
        L8e:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r10 = r12.booleanValue()
            boolean r9 = r9.a
            if (r9 == 0) goto Lae
            r1.a = r6
            java.lang.Object r9 = r1.b     // Catch: java.lang.Throwable -> La5
            la9 r9 = (defpackage.la9) r9     // Catch: java.lang.Throwable -> La5
            if (r9 == 0) goto La5
            bh1 r9 = r9.a     // Catch: java.lang.Throwable -> La5
            r9.n()     // Catch: java.lang.Throwable -> La5
        La5:
            r1.c = r4
            r1.d = r4
            r1.e = r4
            r1.g = r4
            return r7
        Lae:
            if (r10 == 0) goto Lb3
            rx1 r9 = defpackage.rx1.b
            goto Lb5
        Lb3:
            rx1 r9 = defpackage.rx1.d
        Lb5:
            tbb r0 = (defpackage.tbb) r0
            r0.setValue(r9)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.id0.q(android.content.Context, a37, kf3):java.lang.Object");
    }

    public jn2 r(String str) {
        str.getClass();
        return (jn2) ((HashMap) this.i).get(str);
    }

    public void s() {
        for (Object obj : ((HashMap) this.i).values()) {
            obj.getClass();
            jn2 jn2Var = (jn2) obj;
            jn2Var.b.r();
            jn2Var.c.i();
            oe9.q((obb) jn2Var.f, 1);
        }
    }

    public void t() {
        List listF = f();
        Context context = (Context) this.b;
        ad0 ad0Var = (ad0) this.k;
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) this.j;
        up9 up9Var = fd0.e;
        h(fd0.b(context, context.registerReceiver(null, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG")), ad0Var, audioDeviceInfo, listF));
    }

    public id0(cf3 cf3Var, ez ezVar, ez ezVar2) {
        this.b = cf3Var;
        this.c = ezVar;
        this.d = ezVar2;
        this.e = "";
        this.f = "";
        final int i = 0;
        this.g = new ma5(this) { // from class: kn2
            public final /* synthetic */ id0 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i2 = i;
                id0 id0Var = this.b;
                switch (i2) {
                    case 0:
                        return new o90(20, (cf3) id0Var.b);
                    default:
                        return (o90) ((ma5) id0Var.g).invoke();
                }
            }
        };
        this.h = new sc2(13);
        this.i = new HashMap();
        final int i2 = 1;
        this.j = new xub(new ma5(this) { // from class: kn2
            public final /* synthetic */ id0 b;

            {
                this.b = this;
            }

            @Override // defpackage.ma5
            public final Object invoke() {
                int i3 = i2;
                id0 id0Var = this.b;
                switch (i3) {
                    case 0:
                        return new o90(20, (cf3) id0Var.b);
                    default:
                        return (o90) ((ma5) id0Var.g).invoke();
                }
            }
        });
        this.k = new zbb();
    }

    public id0(j73 j73Var) {
        this.b = j73Var;
        this.c = j.f(rx1.a);
        this.d = j.f(qx1.a);
        Boolean bool = Boolean.FALSE;
        this.e = j.f(bool);
        this.f = j.f(bool);
        this.g = j.f(bool);
        this.h = j.f(bool);
        this.i = j.f(null);
        this.j = j.f(0);
        this.k = new xx1();
    }

    public id0(Executor executor, CameraCharacteristics cameraCharacteristics) {
        ui9 ui9Var = t34.a;
        if (t34.a.b(LowMemoryQuirk.class) != null) {
            this.b = new eva(executor);
        } else {
            this.b = executor;
        }
        this.k = ui9Var;
        this.a = ui9Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public id0(Map map, Map map2, a73 a73Var, Function1 function1, nx1 nx1Var, bb5 bb5Var, eb5 eb5Var, yc0 yc0Var, ud2 ud2Var, Function1 function2, boolean z) {
        map.getClass();
        map2.getClass();
        function1.getClass();
        nx1Var.getClass();
        this.b = map;
        this.c = map2;
        this.d = a73Var;
        this.e = function1;
        this.f = nx1Var;
        this.g = bb5Var;
        this.h = eb5Var;
        this.i = yc0Var;
        this.j = ud2Var;
        this.k = function2;
        this.a = z;
    }

    public id0(String str, vo2 vo2Var, z63 z63Var, z63 z63Var2, z63 z63Var3, j73 j73Var, eu1 eu1Var, cf3 cf3Var) {
        cf3Var.getClass();
        this.b = str;
        this.c = vo2Var;
        this.d = z63Var;
        this.e = z63Var2;
        this.f = z63Var3;
        this.g = j73Var;
        this.h = eu1Var;
        this.i = cf3Var;
    }
}
