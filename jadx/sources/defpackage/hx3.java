package defpackage;

import android.content.Context;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.Pair;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hx3 implements fqc {
    public boolean a;
    public we5 b;
    public ExecutorService c;
    public gf5 d;
    public int e;
    public boolean f;
    public boolean g;

    public hx3(boolean z, we5 we5Var, ExecutorService executorService, gf5 gf5Var, int i, boolean z2, boolean z3) {
        this.a = z;
        this.b = we5Var;
        this.c = executorService;
        this.d = gf5Var;
        this.e = i;
        this.f = z2;
        this.g = z3;
    }

    public hx3 a() {
        hx3 hx3Var = new hx3();
        hx3Var.c = this.c;
        hx3Var.b = this.b;
        hx3Var.d = this.d;
        hx3Var.e = this.e;
        hx3Var.a = !this.a;
        hx3Var.f = this.f;
        hx3Var.g = this.g;
        return hx3Var;
    }

    public ix3 b(final Context context, final tv2 tv2Var, final boolean z, final Executor executor, final gqc gqcVar) throws VideoFrameProcessingException {
        ExecutorService executorServiceNewSingleThreadExecutor;
        ExecutorService executorService = this.c;
        if (executorService == null) {
            String str = mmc.a;
            executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new m63("Effect:DefaultVideoFrameProcessor:GlThread", 1));
        } else {
            executorServiceNewSingleThreadExecutor = executorService;
        }
        final dqc dqcVar = new dqc(executorServiceNewSingleThreadExecutor, executorService == null, new cx3(gqcVar, 1));
        we5 hs3Var = this.b;
        final boolean z2 = hs3Var == null || executorService == null;
        if (hs3Var == null) {
            hs3Var = new hs3(6);
        }
        final we5 we5Var = hs3Var;
        try {
            return (ix3) executorServiceNewSingleThreadExecutor.submit(new Callable() { // from class: gx3
                @Override // java.util.concurrent.Callable
                public final Object call() throws GlUtil$GlException {
                    Pair pairCreate;
                    we5 we5Var2 = we5Var;
                    hx3 hx3Var = this.a;
                    gf5 gf5Var = hx3Var.d;
                    int i = hx3Var.e;
                    boolean z3 = hx3Var.a;
                    boolean z4 = hx3Var.f;
                    boolean z5 = hx3Var.g;
                    int i2 = ix3.y;
                    EGLDisplay eGLDisplayT = u2f.t();
                    tv2 tv2Var2 = tv2Var;
                    boolean zH = tv2.h(tv2Var2);
                    int[] iArr = zH ? u2f.b : u2f.a;
                    try {
                        EGLContext eGLContextG = we5Var2.g(eGLDisplayT, 3, iArr);
                        pairCreate = Pair.create(eGLContextG, we5Var2.p(eGLContextG, eGLDisplayT));
                    } catch (GlUtil$GlException unused) {
                        EGLContext eGLContextG2 = we5Var2.g(eGLDisplayT, 2, iArr);
                        pairCreate = Pair.create(eGLContextG2, we5Var2.p(eGLContextG2, eGLDisplayT));
                    }
                    Pair pair = pairCreate;
                    sv2 sv2VarA = tv2Var2.a();
                    sv2VarA.c = 1;
                    sv2VarA.e = null;
                    tv2 tv2VarA = sv2VarA.a();
                    if (!zH) {
                        tv2VarA = tv2Var2;
                    }
                    gqc gqcVar2 = gqcVar;
                    cx3 cx3Var = new cx3(gqcVar2, 0);
                    Context context2 = context;
                    dqc dqcVar2 = dqcVar;
                    Executor executor2 = executor;
                    ss1 ss1Var = new ss1(context2, tv2VarA, we5Var2, dqcVar2, executor2, cx3Var, z3, z4, z5);
                    EGLContext eGLContext = (EGLContext) pair.first;
                    EGLSurface eGLSurface = (EGLSurface) pair.second;
                    boolean z6 = z;
                    return new ix3(context2, we5Var2, z2, eGLDisplayT, ss1Var, dqcVar2, gqcVar2, executor2, new a05(context2, eGLDisplayT, eGLContext, eGLSurface, tv2Var2, dqcVar2, executor2, gqcVar2, gf5Var, i, z6), z6, tv2Var2, null);
                }
            }).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new VideoFrameProcessingException(e);
        } catch (ExecutionException e2) {
            throw new VideoFrameProcessingException(e2);
        }
    }
}
