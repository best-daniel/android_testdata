package defpackage;

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a05 implements df5, hf5 {
    public EGLSurface B;
    public final Context a;
    public final EGLDisplay d;
    public final EGLContext e;
    public final EGLSurface f;
    public final tv2 g;
    public final dqc h;
    public final Executor i;
    public final gqc j;
    public final j l;
    public final nk0 m;
    public final nk0 n;
    public final gf5 o;
    public final boolean p;
    public int q;
    public int r;
    public lv3 s;
    public boolean t;
    public a8b v;
    public hxa w;
    public boolean x;
    public boolean y;
    public atb z;
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public bf5 u = new ike(26);
    public final ConcurrentLinkedQueue k = new ConcurrentLinkedQueue();
    public long A = -9223372036854775807L;

    public a05(Context context, EGLDisplay eGLDisplay, EGLContext eGLContext, EGLSurface eGLSurface, tv2 tv2Var, dqc dqcVar, Executor executor, gqc gqcVar, gf5 gf5Var, int i, boolean z) {
        this.a = context;
        this.d = eGLDisplay;
        this.e = eGLContext;
        this.f = eGLSurface;
        this.g = tv2Var;
        this.h = dqcVar;
        this.i = executor;
        this.j = gqcVar;
        this.o = gf5Var;
        this.p = z;
        this.l = new j(tv2.h(tv2Var), i);
        this.m = new nk0(i);
        this.n = new nk0(i);
    }

    @Override // defpackage.df5
    public final void a() {
        this.h.h();
        if (!this.k.isEmpty()) {
            crf.q(!this.p);
            this.t = true;
        } else {
            hxa hxaVar = this.w;
            hxaVar.getClass();
            hxaVar.G();
            this.t = false;
        }
    }

    @Override // defpackage.df5
    public final void b(b20 b20Var) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.df5
    public final void c(we5 we5Var, ff5 ff5Var, final long j) {
        this.h.h();
        long j2 = this.A;
        Object[] objArr = 0;
        Executor executor = this.i;
        if (j2 == -9223372036854775807L) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            executor.execute(new Runnable(this) { // from class: zz4
                public final /* synthetic */ a05 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i = objArr2;
                    long j3 = j;
                    a05 a05Var = this.b;
                    switch (i) {
                        case 0:
                            a05Var.j.c(j3, false);
                            break;
                        default:
                            a05Var.j.c(j3, true);
                            break;
                    }
                }
            });
        }
        final int i = 1;
        if (this.o != null) {
            crf.q(this.l.g() > 0);
            i(we5Var, ff5Var, j, j * 1000);
            return;
        }
        if (this.p) {
            i(we5Var, ff5Var, j, j * 1000);
        } else {
            x7c x7cVar = new x7c(ff5Var, j);
            ConcurrentLinkedQueue concurrentLinkedQueue = this.k;
            concurrentLinkedQueue.add(x7cVar);
            long j3 = this.A;
            if (j3 != -9223372036854775807L) {
                if (j == j3) {
                    this.A = -9223372036854775807L;
                    executor.execute(new Runnable(this) { // from class: zz4
                        public final /* synthetic */ a05 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i2 = i;
                            long j4 = j;
                            a05 a05Var = this.b;
                            switch (i2) {
                                case 0:
                                    a05Var.j.c(j4, false);
                                    break;
                                default:
                                    a05Var.j.c(j4, true);
                                    break;
                            }
                        }
                    });
                    i(we5Var, ff5Var, j, System.nanoTime());
                    concurrentLinkedQueue.clear();
                } else {
                    this.u.m(ff5Var);
                }
            }
        }
        this.u.k();
    }

    @Override // defpackage.df5
    public final void d(ff5 ff5Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.hf5
    public final void e(long j) {
        this.h.f(new vw3(this, j, 2), true);
    }

    @Override // defpackage.df5
    public final void f(Executor executor, cx3 cx3Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.df5
    public final void flush() {
        this.h.h();
        this.k.clear();
        int i = 0;
        this.t = false;
        this.A = -9223372036854775807L;
        lv3 lv3Var = this.s;
        if (lv3Var != null) {
            lv3Var.flush();
        }
        this.u.o();
        gf5 gf5Var = this.o;
        if (gf5Var != null) {
            return;
        }
        while (true) {
            if (i >= (gf5Var == null ? 1 : this.l.g())) {
                return;
            }
            this.u.k();
            i++;
        }
    }

    @Override // defpackage.df5
    public final void g(bf5 bf5Var) {
        this.h.h();
        this.u = bf5Var;
        int i = 0;
        while (true) {
            if (i >= (this.o == null ? 1 : this.l.g())) {
                return;
            }
            bf5Var.k();
            i++;
        }
    }

    public final boolean h(we5 we5Var, int i, int i2) throws VideoFrameProcessingException, GlUtil$GlException {
        boolean z = (this.q == i && this.r == i2 && this.v != null) ? false : true;
        ArrayList arrayList = this.b;
        if (z) {
            this.q = i;
            this.r = i2;
            a8b a8bVarD = b9f.d(i, i2, arrayList);
            if (!Objects.equals(this.v, a8bVarD)) {
                this.v = a8bVarD;
                this.i.execute(new uv3(16, this, a8bVarD));
            }
        }
        this.v.getClass();
        atb atbVar = this.z;
        lv3 lv3Var = null;
        gf5 gf5Var = this.o;
        if (atbVar == null && gf5Var == null) {
            crf.q(this.B == null);
            lv3 lv3Var2 = this.s;
            if (lv3Var2 != null) {
                lv3Var2.release();
                this.s = null;
            }
            q8f.B("FinalShaderWrapper", "Output surface and size not set, dropping frame.");
            return false;
        }
        int i3 = atbVar == null ? this.v.a : atbVar.b;
        int i4 = atbVar == null ? this.v.b : atbVar.c;
        tv2 tv2Var = this.g;
        if (atbVar != null && this.B == null) {
            this.B = we5Var.m(this.d, atbVar.a, tv2Var.c, atbVar.e);
        }
        if (gf5Var != null) {
            this.l.f(we5Var, i3, i4);
        }
        lv3 lv3Var3 = this.s;
        if (lv3Var3 == null || !(this.y || z || this.x)) {
            lv3Var = lv3Var3;
        } else {
            lv3Var3.release();
            this.s = null;
        }
        if (lv3Var == null) {
            atb atbVar2 = this.z;
            int i5 = atbVar2 == null ? 0 : atbVar2.d;
            x56 x56Var = new x56(4);
            x56Var.d(arrayList);
            if (i5 != 0) {
                float f = i5 % 360.0f;
                if (f < 0.0f) {
                    f += 360.0f;
                }
                x56Var.b(new iaa(f));
            }
            x56Var.b(m79.g(i3, i4, 0));
            lv3 lv3VarJ = lv3.j(this.a, x56Var.g(), this.c, tv2Var, 0);
            a8b a8bVarD2 = b9f.d(this.q, this.r, lv3VarJ.i);
            atb atbVar3 = this.z;
            if (atbVar3 != null) {
                crf.q(a8bVarD2.a == atbVar3.b);
                crf.q(a8bVarD2.b == atbVar3.c);
            }
            this.s = lv3VarJ;
            this.y = false;
            this.x = false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v2, types: [ff5] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v3, types: [bf5] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void i(we5 we5Var, ff5 ff5Var, long j, long j2) {
        ?? r7;
        long j3;
        a05 a05Var;
        ?? r8;
        a05 a05Var2;
        try {
            if (j2 != -2) {
                try {
                    if (h(we5Var, ff5Var.c, ff5Var.d)) {
                        long j4 = this.A;
                        if (!(j4 != -9223372036854775807L) || j == j4) {
                            if (this.z != null) {
                                a05 a05Var3 = this;
                                j3 = j;
                                try {
                                    a05Var3.j(ff5Var, j3, j2);
                                    r8 = ff5Var;
                                    a05Var2 = a05Var3;
                                } catch (VideoFrameProcessingException | GlUtil$GlException e) {
                                    e = e;
                                    r7 = ff5Var;
                                    a05Var = a05Var3;
                                    a05Var.i.execute(new hc1(a05Var, e, j3, 3));
                                    a05Var2 = a05Var;
                                    r8 = r7;
                                }
                            } else {
                                a05 a05Var4 = this;
                                ff5 ff5Var2 = ff5Var;
                                gf5 gf5Var = a05Var4.o;
                                a05Var2 = a05Var4;
                                r8 = ff5Var2;
                                if (gf5Var != null) {
                                    a05Var4.k(ff5Var2, j);
                                    a05Var2 = a05Var4;
                                    r8 = ff5Var2;
                                }
                            }
                            a05Var2.u.m(r8);
                            return;
                        }
                    }
                } catch (VideoFrameProcessingException | GlUtil$GlException e2) {
                    e = e2;
                    a05Var = this;
                    r7 = ff5Var;
                    j3 = j;
                }
            }
            this.u.m(ff5Var);
            if (j2 == -2) {
                this.w.getClass();
            }
        } catch (VideoFrameProcessingException | GlUtil$GlException e3) {
            e = e3;
            this = this;
        }
    }

    public final void j(ff5 ff5Var, long j, long j2) throws VideoFrameProcessingException, GlUtil$GlException {
        EGLSurface eGLSurface = this.B;
        eGLSurface.getClass();
        atb atbVar = this.z;
        atbVar.getClass();
        lv3 lv3Var = this.s;
        lv3Var.getClass();
        int i = atbVar.b;
        int i2 = atbVar.c;
        EGLDisplay eGLDisplay = this.d;
        u2f.q(eGLDisplay, this.e, eGLSurface, i, i2);
        u2f.i();
        lv3Var.h(ff5Var.a, j);
        if (j2 == -3) {
            crf.q(j != -9223372036854775807L);
            j2 = 1000 * j;
        }
        EGLExt.eglPresentationTimeANDROID(eGLDisplay, eGLSurface, j2);
        EGL14.eglSwapBuffers(eGLDisplay, eGLSurface);
        this.w.getClass();
        mq3.a();
    }

    public final void k(ff5 ff5Var, long j) throws VideoFrameProcessingException, GlUtil$GlException {
        ff5 ff5VarL = this.l.l();
        this.m.a(j);
        u2f.r(ff5VarL.b, ff5VarL.c, ff5VarL.d);
        u2f.i();
        lv3 lv3Var = this.s;
        lv3Var.getClass();
        lv3Var.h(ff5Var.a, j);
        this.n.a(u2f.n());
        gf5 gf5Var = this.o;
        gf5Var.getClass();
        gf5Var.b(this, ff5VarL, j);
    }

    @Override // defpackage.df5
    public final void release() throws VideoFrameProcessingException {
        this.h.h();
        lv3 lv3Var = this.s;
        if (lv3Var != null) {
            lv3Var.release();
            this.s = null;
        }
        try {
            try {
                this.l.e();
                u2f.p(this.d, this.B);
                u2f.g();
                this.B = null;
            } catch (GlUtil$GlException e) {
                throw new VideoFrameProcessingException(e);
            }
        } catch (Throwable th) {
            this.B = null;
            throw th;
        }
    }
}
