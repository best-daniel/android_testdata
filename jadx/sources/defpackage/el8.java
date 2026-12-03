package defpackage;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class el8 implements qoc {
    public Object A1;
    public Object X;
    public Object Y;
    public Object Z;
    public int a;
    public int[] b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object y1;
    public Object z1;

    public el8() {
        this.c = new AtomicBoolean(false);
        this.d = new HashMap();
        this.f = EGL14.EGL_NO_DISPLAY;
        this.g = EGL14.EGL_NO_CONTEXT;
        this.b = ec5.a;
        this.Y = EGL14.EGL_NO_SURFACE;
        this.y1 = Collections.EMPTY_MAP;
        this.z1 = null;
        this.A1 = bc5.a;
        this.a = -1;
    }

    public void c(of4 of4Var, qi0 qi0Var) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.f = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            oq3.j("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize((EGLDisplay) this.f, iArr, 0, iArr, 1)) {
            this.f = EGL14.EGL_NO_DISPLAY;
            oq3.j("Unable to initialize EGL14");
            return;
        }
        if (qi0Var != null) {
            qi0Var.b = iArr[0] + "." + iArr[1];
        }
        int i = of4Var.a() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig((EGLDisplay) this.f, new int[]{12324, i, 12323, i, 12322, i, 12321, of4Var.a() ? 2 : 8, 12325, 0, 12326, 0, 12352, of4Var.a() ? 64 : 4, 12610, of4Var.a() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            oq3.j("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext((EGLDisplay) this.f, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, of4Var.a() ? 3 : 2, 12344}, 0);
        ec5.a("eglCreateContext");
        this.X = eGLConfig;
        this.g = eGLContextEglCreateContext;
        int[] iArr2 = new int[1];
        EGL14.eglQueryContext((EGLDisplay) this.f, eGLContextEglCreateContext, 12440, iArr2, 0);
        Log.d("OpenGlRenderer", "EGLContext created, client version " + iArr2[0]);
    }

    public gj0 d(Surface surface) {
        try {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLConfig eGLConfig = (EGLConfig) this.X;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceI = ec5.i(eGLDisplay, eGLConfig, surface, this.b);
            EGLDisplay eGLDisplay2 = (EGLDisplay) this.f;
            int[] iArr = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12375, iArr, 0);
            int i = iArr[0];
            int[] iArr2 = new int[1];
            EGL14.eglQuerySurface(eGLDisplay2, eGLSurfaceI, 12374, iArr2, 0);
            Size size = new Size(i, iArr2[0]);
            return new gj0(eGLSurfaceI, size.getWidth(), size.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            s9f.s("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public void e() {
        EGLDisplay eGLDisplay = (EGLDisplay) this.f;
        EGLConfig eGLConfig = (EGLConfig) this.X;
        Objects.requireNonNull(eGLConfig);
        int[] iArr = ec5.a;
        EGLSurface eGLSurfaceEglCreatePbufferSurface = EGL14.eglCreatePbufferSurface(eGLDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344}, 0);
        ec5.a("eglCreatePbufferSurface");
        if (eGLSurfaceEglCreatePbufferSurface != null) {
            this.Y = eGLSurfaceEglCreatePbufferSurface;
        } else {
            oq3.j("surface was null");
        }
    }

    public int f(int i) {
        int i2;
        n58 n58Var = (n58) this.c;
        int i3 = n58Var.b;
        int i4 = 0;
        if (i3 <= 0) {
            rr3.g("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = n58Var.a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    public float g(int i, int i2, boolean z) {
        nh4 nh4Var;
        float f;
        n58 n58Var = (n58) this.c;
        if (i >= n58Var.b - 1) {
            f = i2;
        } else {
            int iC = n58Var.c(i);
            int iC2 = n58Var.c(i + 1);
            if (i2 != iC) {
                int i3 = iC2 - iC;
                toc tocVar = (toc) ((o58) this.d).b(iC);
                if (tocVar == null || (nh4Var = tocVar.b) == null) {
                    nh4Var = (nh4) this.e;
                }
                float f2 = i3;
                float fC = nh4Var.c((i2 - iC) / f2);
                return z ? fC : ((f2 * fC) + iC) / 1000.0f;
            }
            f = iC;
        }
        return f / 1000.0f;
    }

    public mr8 h(of4 of4Var) {
        ec5.d((AtomicBoolean) this.c, false);
        try {
            c(of4Var, null);
            e();
            l((EGLSurface) this.Y);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString((EGLDisplay) this.f, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new mr8(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            s9f.s("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new mr8("", "");
        } finally {
            o();
        }
    }

    @Override // defpackage.ooc
    public mu i(long j, mu muVar, mu muVar2, mu muVar3) {
        long j2 = j / 1000000;
        int[] iArr = poc.a;
        long j3 = this.a;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return muVar3;
        }
        k(muVar, muVar2, muVar3);
        mu muVar4 = (mu) this.X;
        muVar4.getClass();
        int i = 0;
        if (((h9d) this.A1) != poc.c) {
            int i2 = (int) j4;
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.z1;
            u30[][] u30VarArr = (u30[][]) ((h9d) this.A1).b;
            float f = u30VarArr[0][0].a;
            float f2 = u30VarArr[u30VarArr.length - 1][0].b;
            if (fG < f) {
                fG = f;
            }
            if (fG <= f2) {
                f2 = fG;
            }
            int length = fArr.length;
            boolean z = false;
            for (u30[] u30VarArr2 : u30VarArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    u30 u30Var = u30VarArr2[i4];
                    if (f2 <= u30Var.b) {
                        if (u30Var.p) {
                            fArr[i3] = u30Var.q;
                            fArr[i3 + 1] = u30Var.r;
                        } else {
                            u30Var.c(f2);
                            fArr[i3] = u30Var.a();
                            fArr[i3 + 1] = u30Var.b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                muVar4.e(i, fArr[i]);
                i++;
            }
        } else {
            mu muVarR = r((j4 - 1) * 1000000, muVar, muVar2, muVar3);
            mu muVarR2 = r(j4 * 1000000, muVar, muVar2, muVar3);
            int iB = muVarR.b();
            while (i < iB) {
                muVar4.e(i, (muVarR.a(i) - muVarR2.a(i)) * 1000.0f);
                i++;
            }
        }
        return muVar4;
    }

    public ri0 j(of4 of4Var) {
        Map map = Collections.EMPTY_MAP;
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
        ec5.d(atomicBoolean, false);
        qi0 qi0Var = new qi0();
        qi0Var.a = "0.0";
        qi0Var.b = "0.0";
        qi0Var.c = "";
        qi0Var.d = "";
        try {
            if (of4Var.a()) {
                mr8 mr8VarH = h(of4Var);
                String str = (String) mr8VarH.a;
                String str2 = (String) mr8VarH.b;
                if (!str.contains("GL_EXT_YUV_target")) {
                    s9f.r("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    of4Var = of4.d;
                }
                this.b = ec5.f(str2, of4Var);
                qi0Var.c = str;
                qi0Var.d = str2;
            }
            c(of4Var, qi0Var);
            e();
            l((EGLSurface) this.Y);
            qi0Var.a = ec5.j();
            this.y1 = ec5.g(of4Var);
            int iH = ec5.h();
            this.a = iH;
            u(iH);
            this.e = Thread.currentThread();
            atomicBoolean.set(true);
            if ("".isEmpty()) {
                return new ri0(qi0Var.a, qi0Var.b, qi0Var.c, qi0Var.d);
            }
            oq3.j("Missing required properties:".concat(""));
            return null;
        } catch (IllegalArgumentException | IllegalStateException e) {
            o();
            throw e;
        }
    }

    public void k(mu muVar, mu muVar2, mu muVar3) {
        float[] fArr;
        o58 o58Var = (o58) this.d;
        n58 n58Var = (n58) this.c;
        boolean z = ((h9d) this.A1) != poc.c;
        if (((mu) this.g) == null) {
            this.g = muVar.c();
            this.X = muVar3.c();
            int i = n58Var.b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = n58Var.c(i2) / 1000.0f;
            }
            this.f = fArr2;
            int i3 = n58Var.b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.b = iArr;
        }
        if (z) {
            if (((h9d) this.A1) != poc.c && rg6.d((mu) this.Y, muVar) && rg6.d((mu) this.Z, muVar2)) {
                return;
            }
            this.Y = muVar;
            this.Z = muVar2;
            int iB = muVar.b() + (muVar.b() % 2);
            this.y1 = new float[iB];
            this.z1 = new float[iB];
            int i5 = n58Var.b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iC = n58Var.c(i6);
                toc tocVar = (toc) o58Var.b(iC);
                if (iC == 0 && tocVar == null) {
                    fArr = new float[iB];
                    for (int i7 = 0; i7 < iB; i7++) {
                        fArr[i7] = muVar.a(i7);
                    }
                } else if (iC == this.a && tocVar == null) {
                    fArr = new float[iB];
                    for (int i8 = 0; i8 < iB; i8++) {
                        fArr[i8] = muVar2.a(i8);
                    }
                } else {
                    tocVar.getClass();
                    mu muVar4 = tocVar.a;
                    float[] fArr4 = new float[iB];
                    for (int i9 = 0; i9 < iB; i9++) {
                        fArr4[i9] = muVar4.a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.A1 = new h9d(this.b, (float[]) this.f, fArr3);
        }
    }

    public void l(EGLSurface eGLSurface) {
        ((EGLDisplay) this.f).getClass();
        ((EGLContext) this.g).getClass();
        if (EGL14.eglMakeCurrent((EGLDisplay) this.f, eGLSurface, eGLSurface, (EGLContext) this.g)) {
            return;
        }
        oq3.j("eglMakeCurrent failed");
    }

    @Override // defpackage.qoc
    public int m() {
        return 0;
    }

    public void n(Surface surface) {
        ec5.d((AtomicBoolean) this.c, true);
        ec5.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        if (map.containsKey(surface)) {
            return;
        }
        map.put(surface, ec5.j);
    }

    public void o() {
        HashMap map = (HashMap) this.d;
        Iterator it = ((Map) this.y1).values().iterator();
        while (it.hasNext()) {
            GLES20.glDeleteProgram(((cc5) it.next()).a);
        }
        this.y1 = Collections.EMPTY_MAP;
        this.z1 = null;
        if (!Objects.equals((EGLDisplay) this.f, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = (EGLDisplay) this.f;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (gj0 gj0Var : map.values()) {
                if (!Objects.equals(gj0Var.a, EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface((EGLDisplay) this.f, gj0Var.a)) {
                    try {
                        ec5.a("eglDestroySurface");
                    } catch (IllegalStateException e) {
                        s9f.j("GLUtils", e.toString(), e);
                    }
                }
            }
            map.clear();
            if (!Objects.equals((EGLSurface) this.Y, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface((EGLDisplay) this.f, (EGLSurface) this.Y);
                this.Y = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals((EGLContext) this.g, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext((EGLDisplay) this.f, (EGLContext) this.g);
                this.g = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate((EGLDisplay) this.f);
            this.f = EGL14.EGL_NO_DISPLAY;
        }
        this.X = null;
        this.a = -1;
        this.A1 = bc5.a;
        this.Z = null;
        this.e = null;
    }

    public void p(Surface surface, boolean z) {
        if (((Surface) this.Z) == surface) {
            this.Z = null;
            l((EGLSurface) this.Y);
        }
        HashMap map = (HashMap) this.d;
        gj0 gj0Var = z ? (gj0) map.remove(surface) : (gj0) map.put(surface, ec5.j);
        if (gj0Var == null || gj0Var == ec5.j) {
            return;
        }
        try {
            EGL14.eglDestroySurface((EGLDisplay) this.f, gj0Var.a);
        } catch (RuntimeException e) {
            s9f.s("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    @Override // defpackage.qoc
    public int q() {
        return this.a;
    }

    @Override // defpackage.ooc
    public mu r(long j, mu muVar, mu muVar2, mu muVar3) {
        mu muVar4;
        mu muVar5;
        mu muVar6 = muVar;
        mu muVar7 = muVar2;
        n58 n58Var = (n58) this.c;
        long j2 = j / 1000000;
        int[] iArr = poc.a;
        int i = this.a;
        long j3 = i;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i2 = (int) j3;
        o58 o58Var = (o58) this.d;
        toc tocVar = (toc) o58Var.b(i2);
        if (tocVar != null) {
            return tocVar.a;
        }
        if (i2 >= i) {
            return muVar7;
        }
        if (i2 <= 0) {
            return muVar6;
        }
        k(muVar6, muVar7, muVar3);
        mu muVar8 = (mu) this.g;
        muVar8.getClass();
        int i3 = 0;
        if (((h9d) this.A1) != poc.c) {
            float fG = g(f(i2), i2, false);
            float[] fArr = (float[]) this.y1;
            u30[][] u30VarArr = (u30[][]) ((h9d) this.A1).b;
            int length = u30VarArr.length - 1;
            float f = u30VarArr[0][0].a;
            float f2 = u30VarArr[length][0].b;
            int length2 = fArr.length;
            if (fG < f || fG > f2) {
                if (fG > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f3 = fG - f;
                int i4 = 0;
                int i5 = 0;
                while (i4 < length2 - 1) {
                    u30 u30Var = u30VarArr[length][i5];
                    boolean z = u30Var.p;
                    float f4 = u30Var.r;
                    float f5 = u30Var.q;
                    if (z) {
                        float f6 = u30Var.a;
                        float f7 = u30Var.k;
                        float f8 = u30Var.c;
                        fArr[i4] = (f5 * f3) + hh3.c(u30Var.e, f8, (f - f6) * f7, f8);
                        float f9 = (f - f6) * f7;
                        float f10 = u30Var.d;
                        fArr[i4 + 1] = (f4 * f3) + hh3.c(u30Var.f, f10, f9, f10);
                    } else {
                        u30Var.c(f);
                        fArr[i4] = (u30Var.a() * f3) + (u30Var.n * u30Var.h) + f5;
                        fArr[i4 + 1] = (u30Var.b() * f3) + (u30Var.o * u30Var.i) + f4;
                    }
                    i4 += 2;
                    i5++;
                    u30VarArr = u30VarArr;
                }
            } else {
                int length3 = u30VarArr.length;
                int i6 = 0;
                boolean z2 = false;
                while (i6 < length3) {
                    int i7 = i3;
                    int i8 = i7;
                    while (i7 < length2 - 1) {
                        u30 u30Var2 = u30VarArr[i6][i8];
                        if (fG <= u30Var2.b) {
                            if (u30Var2.p) {
                                float f11 = u30Var2.a;
                                float f12 = u30Var2.k;
                                float f13 = u30Var2.c;
                                fArr[i7] = hh3.c(u30Var2.e, f13, (fG - f11) * f12, f13);
                                float f14 = u30Var2.d;
                                fArr[i7 + 1] = hh3.c(u30Var2.f, f14, (fG - f11) * f12, f14);
                            } else {
                                u30Var2.c(fG);
                                fArr[i7] = (u30Var2.n * u30Var2.h) + u30Var2.q;
                                fArr[i7 + 1] = (u30Var2.o * u30Var2.i) + u30Var2.r;
                            }
                            z2 = true;
                        }
                        i7 += 2;
                        i8++;
                    }
                    if (z2) {
                        break;
                    }
                    i6++;
                    i3 = 0;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                muVar8.e(i9, fArr[i9]);
            }
        } else {
            int iF = f(i2);
            float fG2 = g(iF, i2, true);
            toc tocVar2 = (toc) o58Var.b(n58Var.c(iF));
            if (tocVar2 != null && (muVar5 = tocVar2.a) != null) {
                muVar6 = muVar5;
            }
            toc tocVar3 = (toc) o58Var.b(n58Var.c(iF + 1));
            if (tocVar3 != null && (muVar4 = tocVar3.a) != null) {
                muVar7 = muVar4;
            }
            int iB = muVar8.b();
            for (int i10 = 0; i10 < iB; i10++) {
                muVar8.e(i10, (muVar7.a(i10) * fG2) + ((1.0f - fG2) * muVar6.a(i10)));
            }
        }
        return muVar8;
    }

    public void t(long j, float[] fArr, Surface surface) {
        ec5.d((AtomicBoolean) this.c, true);
        ec5.c((Thread) this.e);
        HashMap map = (HashMap) this.d;
        frf.e("The surface is not registered.", map.containsKey(surface));
        gj0 gj0VarD = (gj0) map.get(surface);
        Objects.requireNonNull(gj0VarD);
        if (gj0VarD == ec5.j) {
            gj0VarD = d(surface);
            if (gj0VarD == null) {
                return;
            } else {
                map.put(surface, gj0VarD);
            }
        }
        int i = gj0VarD.c;
        int i2 = gj0VarD.b;
        EGLSurface eGLSurface = gj0VarD.a;
        if (surface != ((Surface) this.Z)) {
            l(eGLSurface);
            this.Z = surface;
            GLES20.glViewport(0, 0, i2, i);
            GLES20.glScissor(0, 0, i2, i);
        }
        cc5 cc5Var = (cc5) this.z1;
        cc5Var.getClass();
        if (cc5Var instanceof dc5) {
            GLES20.glUniformMatrix4fv(((dc5) cc5Var).f, 1, false, fArr, 0);
            ec5.b("glUniformMatrix4fv");
        }
        GLES20.glDrawArrays(5, 0, 4);
        ec5.b("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID((EGLDisplay) this.f, eGLSurface, j);
        if (EGL14.eglSwapBuffers((EGLDisplay) this.f, eGLSurface)) {
            return;
        }
        s9f.r("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        p(surface, false);
    }

    public void u(int i) {
        cc5 cc5Var = (cc5) ((Map) this.y1).get((bc5) this.A1);
        if (cc5Var == null) {
            lb8.v((bc5) this.A1, "Unable to configure program for input format: ");
            return;
        }
        if (((cc5) this.z1) != cc5Var) {
            this.z1 = cc5Var;
            cc5Var.b();
            Log.d("OpenGlRenderer", "Using program for input format " + ((bc5) this.A1) + ": " + ((cc5) this.z1));
        }
        GLES20.glActiveTexture(33984);
        ec5.b("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        ec5.b("glBindTexture");
    }

    public el8(n58 n58Var, o58 o58Var, int i, nh4 nh4Var) {
        this.c = n58Var;
        this.d = o58Var;
        this.a = i;
        this.e = nh4Var;
        this.b = poc.a;
        float[] fArr = poc.b;
        this.f = fArr;
        this.y1 = fArr;
        this.z1 = fArr;
        this.A1 = poc.c;
    }
}
