package com.dokar.quickjs;

import com.dokar.quickjs.binding.JsFunction;
import com.dokar.quickjs.binding.JsProperty;
import defpackage.bb5;
import defpackage.bt0;
import defpackage.dm6;
import defpackage.efc;
import defpackage.ekb;
import defpackage.ffc;
import defpackage.hh3;
import defpackage.iic;
import defpackage.iq8;
import defpackage.jf3;
import defpackage.ji9;
import defpackage.jkf;
import defpackage.l78;
import defpackage.lb8;
import defpackage.li9;
import defpackage.lr8;
import defpackage.mb5;
import defpackage.mi9;
import defpackage.mnf;
import defpackage.mwc;
import defpackage.n78;
import defpackage.ni9;
import defpackage.oe9;
import defpackage.oh3;
import defpackage.oi9;
import defpackage.oq3;
import defpackage.ov2;
import defpackage.ph3;
import defpackage.pi9;
import defpackage.q70;
import defpackage.qkf;
import defpackage.rg6;
import defpackage.ug8;
import defpackage.ur;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.yo9;
import defpackage.zh3;
import java.io.Closeable;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.UByteArray;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class QuickJs implements Closeable {
    public static final ji9 Companion = new ji9();
    private final List<dm6> asyncJobs;
    private long context;
    private final xh3 coroutineScope;
    private Throwable evalException;
    private final ph3 exceptionHandler;
    private final Map<String, bt0> globalFunctions;
    private long globals;
    private boolean isClosed;
    private final oh3 jobDispatcher;
    private final l78 jobsMutex;
    private final l78 jsMutex;
    private final l78 jsResultMutex;
    private long maxStackSize;
    private long memoryLimit;
    private final List<byte[]> modules;
    private final Map<Long, ug8> objectBindings;
    private long runtime;
    private final ffc typeConverters;

    static {
        synchronized (mnf.g) {
            String property = System.getProperty("com.dokar.quickjs.library.path");
            String property2 = System.getProperty("com.dokar.quickjs.library.name");
            if (property == null || property2 == null) {
                System.loadLibrary("quickjs");
                return;
            }
            File file = new File(property, property2);
            if (file.exists()) {
                System.load(file.getAbsolutePath());
                return;
            }
            throw new IllegalStateException(("Cannot find a suitable QuickJS binary at the configured path (com.dokar.quickjs.library.path = " + property + "). File " + file + " does not exist.").toString());
        }
    }

    private QuickJs(oh3 oh3Var) throws QuickJsException {
        this.jobDispatcher = oh3Var;
        this.objectBindings = new LinkedHashMap();
        this.globalFunctions = new LinkedHashMap();
        this.modules = new ArrayList();
        pi9 pi9Var = new pi9(this);
        this.exceptionHandler = pi9Var;
        oh3Var.getClass();
        this.coroutineScope = qkf.a(jkf.u(oh3Var, pi9Var));
        this.jsMutex = new n78();
        this.jsResultMutex = new n78();
        this.jobsMutex = new n78();
        this.asyncJobs = new ArrayList();
        this.typeConverters = new ffc();
        this.memoryLimit = -1L;
        this.maxStackSize = 262144L;
        try {
            long jNewRuntime = newRuntime();
            this.runtime = jNewRuntime;
            this.context = newContext(jNewRuntime);
            this.globals = initGlobals(this.runtime, new Class[]{iic.class, UByteArray.class});
        } catch (QuickJsException e) {
            close();
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x006d  */
    /* JADX WARN: Code duplicated, block: B:35:0x008e A[Catch: all -> 0x009f, TryCatch #1 {all -> 0x009f, blocks: (B:32:0x007d, B:33:0x0088, B:35:0x008e, B:37:0x009b), top: B:54:0x007d }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:54:0x007d A[EXC_TOP_SPLITTER, PHI: r1
      0x007d: PHI (r1v6 l78) = (r1v17 l78), (r1v18 l78) binds: [B:30:0x007a, B:16:0x0038] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x009b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00b7 -> B:29:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object awaitAsyncJobs(defpackage.jf3<? super defpackage.iic> r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof defpackage.ki9
            if (r0 == 0) goto L13
            r0 = r12
            ki9 r0 = (defpackage.ki9) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            ki9 r0 = new ki9
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.b
            int r1 = r0.d
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            zh3 r6 = defpackage.zh3.a
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3e
            if (r1 == r3) goto L38
            if (r1 != r2) goto L32
            l78 r1 = r0.a
            java.util.List r1 = (java.util.List) r1
            defpackage.mwc.g(r12)
            goto L6d
        L32:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r11)
            return r5
        L38:
            l78 r1 = r0.a
            defpackage.mwc.g(r12)
            goto L7d
        L3e:
            l78 r1 = r0.a
            defpackage.mwc.g(r12)
            goto L57
        L44:
            defpackage.mwc.g(r12)
            l78 r12 = r11.jsMutex
            r0.a = r12
            r0.d = r4
            r1 = r12
            n78 r1 = (defpackage.n78) r1
            java.lang.Object r12 = r1.f(r0)
            if (r12 != r6) goto L57
            goto Lb9
        L57:
            boolean r12 = r11.isClosed     // Catch: java.lang.Throwable -> L66
            if (r12 != 0) goto L68
        L5b:
            long r7 = r11.context     // Catch: java.lang.Throwable -> L66
            long r9 = r11.globals     // Catch: java.lang.Throwable -> L66
            boolean r12 = r11.executePendingJob(r7, r9)     // Catch: java.lang.Throwable -> L66
            if (r12 != 0) goto L5b
            goto L68
        L66:
            r11 = move-exception
            goto Lc0
        L68:
            n78 r1 = (defpackage.n78) r1
            r1.h(r5)
        L6d:
            l78 r12 = r11.jobsMutex
            r0.a = r12
            r0.d = r3
            r1 = r12
            n78 r1 = (defpackage.n78) r1
            java.lang.Object r12 = r1.f(r0)
            if (r12 != r6) goto L7d
            goto Lb9
        L7d:
            java.util.List<dm6> r12 = r11.asyncJobs     // Catch: java.lang.Throwable -> L9f
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L9f
            r4.<init>()     // Catch: java.lang.Throwable -> L9f
            java.util.Iterator r12 = r12.iterator()     // Catch: java.lang.Throwable -> L9f
        L88:
            boolean r7 = r12.hasNext()     // Catch: java.lang.Throwable -> L9f
            if (r7 == 0) goto La1
            java.lang.Object r7 = r12.next()     // Catch: java.lang.Throwable -> L9f
            r8 = r7
            dm6 r8 = (defpackage.dm6) r8     // Catch: java.lang.Throwable -> L9f
            boolean r8 = r8.isActive()     // Catch: java.lang.Throwable -> L9f
            if (r8 == 0) goto L88
            r4.add(r7)     // Catch: java.lang.Throwable -> L9f
            goto L88
        L9f:
            r11 = move-exception
            goto Lba
        La1:
            n78 r1 = (defpackage.n78) r1
            r1.h(r5)
            boolean r12 = r4.isEmpty()
            if (r12 == 0) goto Laf
            iic r11 = defpackage.iic.a
            return r11
        Laf:
            r0.a = r5
            r0.d = r2
            java.lang.Object r12 = defpackage.xse.i(r4, r0)
            if (r12 != r6) goto L6d
        Lb9:
            return r6
        Lba:
            n78 r1 = (defpackage.n78) r1
            r1.h(r5)
            throw r11
        Lc0:
            n78 r1 = (defpackage.n78) r1
            r1.h(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dokar.quickjs.QuickJs.awaitAsyncJobs(jf3):java.lang.Object");
    }

    private final void clearHandledPromiseRejection() {
        if (this.isClosed) {
            return;
        }
        this.evalException = null;
    }

    private final native byte[] compile(long j, long j2, String str, String str2, boolean z);

    public static /* synthetic */ byte[] compile$default(QuickJs quickJs, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "main.js";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        return quickJs.compile(str, str2, z);
    }

    /* JADX INFO: renamed from: defineBinding-NW8rdx8$default, reason: not valid java name */
    public static long m3defineBindingNW8rdx8$default(QuickJs quickJs, String str, ug8 ug8Var, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = -1;
        }
        return quickJs.m4defineBindingNW8rdx8(str, ug8Var, j);
    }

    private final native void defineFunction(long j, long j2, String str, boolean z);

    private final native long defineObject(long j, long j2, long j3, String str, JsProperty[] jsPropertyArr, JsFunction[] jsFunctionArr);

    private final void ensureNotClosed() throws QuickJsException {
        if (this.isClosed || this.runtime == 0 || this.context == 0 || this.globals == 0) {
            throw new QuickJsException("Already closed.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:56:0x0118  */
    /* JADX WARN: Code duplicated, block: B:59:0x011d A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #5 {all -> 0x0133, blocks: (B:57:0x0119, B:59:0x011d, B:65:0x0135, B:66:0x013c), top: B:89:0x0119, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0135 A[Catch: all -> 0x0133, TRY_ENTER, TryCatch #5 {all -> 0x0133, blocks: (B:57:0x0119, B:59:0x011d, B:65:0x0135, B:66:0x013c), top: B:89:0x0119, outer: #3 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, jf3, li9] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r10v17, types: [n78] */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v4, types: [n78] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v5, types: [n78] */
    /* JADX WARN: Type inference failed for: r11v6, types: [l78] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15, types: [l78] */
    /* JADX WARN: Type inference failed for: r5v16, types: [l78] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v5, types: [l78] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v2, types: [l78] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [l78] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r8v3, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r9v0, types: [com.dokar.quickjs.QuickJs] */
    public final Object evalAndAwait(Function1 function1, jf3<Object> jf3Var) throws Throwable {
        ?? li9Var;
        ?? r11;
        Function1 function2;
        int i;
        ?? r12;
        ?? r10;
        ?? r7;
        int i2;
        int i3;
        ?? r5;
        int i4;
        ?? r8;
        int i5;
        ?? r6;
        int i6;
        ?? r9;
        ?? r13;
        ?? r14;
        ?? r15;
        ?? r16;
        if (jf3Var instanceof li9) {
            li9 li9Var2 = (li9) jf3Var;
            int i7 = li9Var2.Y;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                li9Var2.Y = i7 - Integer.MIN_VALUE;
                li9Var = li9Var2;
            } else {
                li9Var = new li9(this, jf3Var);
            }
        } else {
            li9Var = new li9(this, jf3Var);
        }
        Object obj = li9Var.g;
        int i8 = li9Var.Y;
        zh3 zh3Var = zh3.a;
        try {
            switch (i8) {
                case 0:
                    mwc.g(obj);
                    ensureNotClosed();
                    this.evalException = null;
                    li9Var.a = function1;
                    li9Var.Y = 1;
                    if (loadModules(li9Var) != zh3Var) {
                        l78 l78Var = this.jsResultMutex;
                        li9Var.a = function1;
                        li9Var.b = l78Var;
                        li9Var.d = 0;
                        li9Var.Y = 2;
                        r11 = (n78) l78Var;
                        if (r11.f(li9Var) != zh3Var) {
                            function2 = function1;
                            i = 0;
                            r12 = r11;
                            try {
                                l78 l78Var2 = this.jsMutex;
                                li9Var.a = function2;
                                li9Var.b = r12;
                                li9Var.c = l78Var2;
                                li9Var.d = i;
                                li9Var.e = 0;
                                li9Var.f = 0;
                                li9Var.Y = 3;
                                r10 = (n78) l78Var2;
                                if (r10.f(li9Var) != zh3Var) {
                                    r7 = r12;
                                    i2 = 0;
                                    i3 = i;
                                    r5 = r10;
                                    i4 = 0;
                                    r8 = function2;
                                    try {
                                        li9Var.a = null;
                                        li9Var.b = r7;
                                        li9Var.c = r5;
                                        li9Var.d = i3;
                                        li9Var.e = i2;
                                        li9Var.f = i4;
                                        li9Var.Y = 4;
                                        if (r8.invoke(li9Var) != zh3Var) {
                                            i5 = i2;
                                            r6 = r7;
                                            i6 = i3;
                                            r13 = r5;
                                            try {
                                                ((n78) r13).h(null);
                                                li9Var.a = null;
                                                li9Var.b = r6;
                                                li9Var.c = null;
                                                li9Var.d = i6;
                                                li9Var.e = i5;
                                                li9Var.Y = 5;
                                                if (awaitAsyncJobs(li9Var) != zh3Var) {
                                                    r14 = r6;
                                                    l78 l78Var3 = this.jsMutex;
                                                    li9Var.a = null;
                                                    li9Var.b = r14;
                                                    li9Var.c = l78Var3;
                                                    li9Var.d = i6;
                                                    li9Var.e = i5;
                                                    li9Var.f = 0;
                                                    li9Var.Y = 6;
                                                    r15 = (n78) l78Var3;
                                                    if (r15.f(li9Var) != zh3Var) {
                                                        li9Var = r14;
                                                        r16 = r15;
                                                        try {
                                                            if (this.isClosed) {
                                                                throw new CancellationException("Already closed.");
                                                            }
                                                            Object evaluateResult = getEvaluateResult(this.context, this.globals);
                                                            ((n78) r16).h(null);
                                                            ((n78) li9Var).h(null);
                                                            handleException();
                                                            return evaluateResult;
                                                        } catch (Throwable th) {
                                                            ((n78) r16).h(null);
                                                            throw th;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                li9Var = r6;
                                                ((n78) li9Var).h(null);
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        r9 = r5;
                                        ((n78) r9).h(null);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                li9Var = r12;
                                ((n78) li9Var).h(null);
                                throw th;
                            }
                        }
                    }
                    return zh3Var;
                case 1:
                    function1 = li9Var.a;
                    mwc.g(obj);
                    l78 l78Var4 = this.jsResultMutex;
                    li9Var.a = function1;
                    li9Var.b = l78Var4;
                    li9Var.d = 0;
                    li9Var.Y = 2;
                    r11 = (n78) l78Var4;
                    if (r11.f(li9Var) != zh3Var) {
                        function2 = function1;
                        i = 0;
                        r12 = r11;
                        l78 l78Var5 = this.jsMutex;
                        li9Var.a = function2;
                        li9Var.b = r12;
                        li9Var.c = l78Var5;
                        li9Var.d = i;
                        li9Var.e = 0;
                        li9Var.f = 0;
                        li9Var.Y = 3;
                        r10 = (n78) l78Var5;
                        if (r10.f(li9Var) != zh3Var) {
                            r7 = r12;
                            i2 = 0;
                            i3 = i;
                            r5 = r10;
                            i4 = 0;
                            r8 = function2;
                            li9Var.a = null;
                            li9Var.b = r7;
                            li9Var.c = r5;
                            li9Var.d = i3;
                            li9Var.e = i2;
                            li9Var.f = i4;
                            li9Var.Y = 4;
                            if (r8.invoke(li9Var) != zh3Var) {
                                i5 = i2;
                                r6 = r7;
                                i6 = i3;
                                r13 = r5;
                                ((n78) r13).h(null);
                                li9Var.a = null;
                                li9Var.b = r6;
                                li9Var.c = null;
                                li9Var.d = i6;
                                li9Var.e = i5;
                                li9Var.Y = 5;
                                if (awaitAsyncJobs(li9Var) != zh3Var) {
                                    r14 = r6;
                                    l78 l78Var6 = this.jsMutex;
                                    li9Var.a = null;
                                    li9Var.b = r14;
                                    li9Var.c = l78Var6;
                                    li9Var.d = i6;
                                    li9Var.e = i5;
                                    li9Var.f = 0;
                                    li9Var.Y = 6;
                                    r15 = (n78) l78Var6;
                                    if (r15.f(li9Var) != zh3Var) {
                                        li9Var = r14;
                                        r16 = r15;
                                        if (this.isClosed) {
                                            throw new CancellationException("Already closed.");
                                        }
                                        Object evaluateResult2 = getEvaluateResult(this.context, this.globals);
                                        ((n78) r16).h(null);
                                        ((n78) li9Var).h(null);
                                        handleException();
                                        return evaluateResult2;
                                    }
                                }
                            }
                        }
                    }
                    return zh3Var;
                case 2:
                    int i9 = li9Var.d;
                    l78 l78Var7 = li9Var.b;
                    Function1 function3 = li9Var.a;
                    mwc.g(obj);
                    r12 = l78Var7;
                    function2 = function3;
                    i = i9;
                    l78 l78Var8 = this.jsMutex;
                    li9Var.a = function2;
                    li9Var.b = r12;
                    li9Var.c = l78Var8;
                    li9Var.d = i;
                    li9Var.e = 0;
                    li9Var.f = 0;
                    li9Var.Y = 3;
                    r10 = (n78) l78Var8;
                    if (r10.f(li9Var) != zh3Var) {
                        r7 = r12;
                        i2 = 0;
                        i3 = i;
                        r5 = r10;
                        i4 = 0;
                        r8 = function2;
                        li9Var.a = null;
                        li9Var.b = r7;
                        li9Var.c = r5;
                        li9Var.d = i3;
                        li9Var.e = i2;
                        li9Var.f = i4;
                        li9Var.Y = 4;
                        if (r8.invoke(li9Var) != zh3Var) {
                            i5 = i2;
                            r6 = r7;
                            i6 = i3;
                            r13 = r5;
                            ((n78) r13).h(null);
                            li9Var.a = null;
                            li9Var.b = r6;
                            li9Var.c = null;
                            li9Var.d = i6;
                            li9Var.e = i5;
                            li9Var.Y = 5;
                            if (awaitAsyncJobs(li9Var) != zh3Var) {
                                r14 = r6;
                                l78 l78Var9 = this.jsMutex;
                                li9Var.a = null;
                                li9Var.b = r14;
                                li9Var.c = l78Var9;
                                li9Var.d = i6;
                                li9Var.e = i5;
                                li9Var.f = 0;
                                li9Var.Y = 6;
                                r15 = (n78) l78Var9;
                                if (r15.f(li9Var) != zh3Var) {
                                    li9Var = r14;
                                    r16 = r15;
                                    if (this.isClosed) {
                                        throw new CancellationException("Already closed.");
                                    }
                                    Object evaluateResult3 = getEvaluateResult(this.context, this.globals);
                                    ((n78) r16).h(null);
                                    ((n78) li9Var).h(null);
                                    handleException();
                                    return evaluateResult3;
                                }
                            }
                        }
                    }
                    return zh3Var;
                case 3:
                    i4 = li9Var.f;
                    i2 = li9Var.e;
                    int i10 = li9Var.d;
                    l78 l78Var10 = li9Var.c;
                    l78 l78Var11 = li9Var.b;
                    Function1 function4 = li9Var.a;
                    try {
                        mwc.g(obj);
                        i3 = i10;
                        r5 = l78Var10;
                        r7 = l78Var11;
                        r8 = function4;
                        li9Var.a = null;
                        li9Var.b = r7;
                        li9Var.c = r5;
                        li9Var.d = i3;
                        li9Var.e = i2;
                        li9Var.f = i4;
                        li9Var.Y = 4;
                        if (r8.invoke(li9Var) != zh3Var) {
                            i5 = i2;
                            r6 = r7;
                            i6 = i3;
                            r13 = r5;
                            ((n78) r13).h(null);
                            li9Var.a = null;
                            li9Var.b = r6;
                            li9Var.c = null;
                            li9Var.d = i6;
                            li9Var.e = i5;
                            li9Var.Y = 5;
                            if (awaitAsyncJobs(li9Var) != zh3Var) {
                                r14 = r6;
                                l78 l78Var12 = this.jsMutex;
                                li9Var.a = null;
                                li9Var.b = r14;
                                li9Var.c = l78Var12;
                                li9Var.d = i6;
                                li9Var.e = i5;
                                li9Var.f = 0;
                                li9Var.Y = 6;
                                r15 = (n78) l78Var12;
                                if (r15.f(li9Var) != zh3Var) {
                                    li9Var = r14;
                                    r16 = r15;
                                    if (this.isClosed) {
                                        throw new CancellationException("Already closed.");
                                    }
                                    Object evaluateResult4 = getEvaluateResult(this.context, this.globals);
                                    ((n78) r16).h(null);
                                    ((n78) li9Var).h(null);
                                    handleException();
                                    return evaluateResult4;
                                }
                            }
                        }
                        return zh3Var;
                    } catch (Throwable th5) {
                        th = th5;
                        li9Var = l78Var11;
                        ((n78) li9Var).h(null);
                        throw th;
                    }
                case 4:
                    i5 = li9Var.e;
                    i6 = li9Var.d;
                    l78 l78Var13 = li9Var.c;
                    l78 l78Var14 = li9Var.b;
                    try {
                        mwc.g(obj);
                        r13 = l78Var13;
                        r6 = l78Var14;
                        ((n78) r13).h(null);
                        li9Var.a = null;
                        li9Var.b = r6;
                        li9Var.c = null;
                        li9Var.d = i6;
                        li9Var.e = i5;
                        li9Var.Y = 5;
                        if (awaitAsyncJobs(li9Var) != zh3Var) {
                            r14 = r6;
                            l78 l78Var15 = this.jsMutex;
                            li9Var.a = null;
                            li9Var.b = r14;
                            li9Var.c = l78Var15;
                            li9Var.d = i6;
                            li9Var.e = i5;
                            li9Var.f = 0;
                            li9Var.Y = 6;
                            r15 = (n78) l78Var15;
                            if (r15.f(li9Var) != zh3Var) {
                                li9Var = r14;
                                r16 = r15;
                                if (this.isClosed) {
                                    throw new CancellationException("Already closed.");
                                }
                                Object evaluateResult5 = getEvaluateResult(this.context, this.globals);
                                ((n78) r16).h(null);
                                ((n78) li9Var).h(null);
                                handleException();
                                return evaluateResult5;
                            }
                        }
                        return zh3Var;
                    } catch (Throwable th6) {
                        th = th6;
                        r9 = l78Var13;
                        ((n78) r9).h(null);
                        throw th;
                    }
                case 5:
                    i5 = li9Var.e;
                    i6 = li9Var.d;
                    r14 = li9Var.b;
                    try {
                        mwc.g(obj);
                        r14 = r14;
                        l78 l78Var16 = this.jsMutex;
                        li9Var.a = null;
                        li9Var.b = r14;
                        li9Var.c = l78Var16;
                        li9Var.d = i6;
                        li9Var.e = i5;
                        li9Var.f = 0;
                        li9Var.Y = 6;
                        r15 = (n78) l78Var16;
                        if (r15.f(li9Var) != zh3Var) {
                            li9Var = r14;
                            r16 = r15;
                            if (this.isClosed) {
                                throw new CancellationException("Already closed.");
                            }
                            Object evaluateResult6 = getEvaluateResult(this.context, this.globals);
                            ((n78) r16).h(null);
                            ((n78) li9Var).h(null);
                            handleException();
                            return evaluateResult6;
                        }
                        return zh3Var;
                    } catch (Throwable th7) {
                        th = th7;
                        li9Var = r14;
                        ((n78) li9Var).h(null);
                        throw th;
                    }
                case 6:
                    l78 l78Var17 = li9Var.c;
                    l78 l78Var18 = li9Var.b;
                    mwc.g(obj);
                    li9Var = l78Var18;
                    r16 = l78Var17;
                    if (this.isClosed) {
                        throw new CancellationException("Already closed.");
                    }
                    Object evaluateResult7 = getEvaluateResult(this.context, this.globals);
                    ((n78) r16).h(null);
                    ((n78) li9Var).h(null);
                    handleException();
                    return evaluateResult7;
                default:
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
            }
        } catch (Throwable th8) {
            th = th8;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object evaluate(long j, long j2, String str, String str2, boolean z);

    public static Object evaluate$default(QuickJs quickJs, String str, String str2, boolean z, jf3 jf3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "main.js";
        }
        if ((i & 4) != 0) {
            z = false;
        }
        quickJs.evaluateInternal(str, str2, z, jf3Var);
        rg6.k();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native Object evaluateBytecode(long j, long j2, byte[] bArr);

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean executePendingJob(long j, long j2);

    private final native void gc(long j, long j2);

    private final native Object getEvaluateResult(long j, long j2);

    private final native MemoryUsage getMemoryUsage(long j, long j2);

    private final void handleException() throws Throwable {
        Throwable th = this.evalException;
        if (th == null) {
            return;
        }
        this.evalException = null;
        throw th;
    }

    private final native long initGlobals(long j, Class<?>[] clsArr);

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic invokeAsyncFunction$lambda$1(QuickJs quickJs, dm6 dm6Var, Throwable th) {
        l78 l78Var = quickJs.jobsMutex;
        do {
            try {
            } catch (Throwable th2) {
                ((n78) l78Var).h(null);
                throw th2;
            }
        } while (!((n78) l78Var).g());
        quickJs.asyncJobs.remove(dm6Var);
        ((n78) l78Var).h(null);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void invokeJsFunction(long j, long j2, long j3, Object[] objArr);

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadModules(jf3<? super iic> jf3Var) {
        oi9 oi9Var;
        n78 n78Var;
        l78 l78Var;
        if (jf3Var instanceof oi9) {
            oi9Var = (oi9) jf3Var;
            int i = oi9Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                oi9Var.d = i - Integer.MIN_VALUE;
            } else {
                oi9Var = new oi9(this, jf3Var);
            }
        } else {
            oi9Var = new oi9(this, jf3Var);
        }
        Object obj = oi9Var.b;
        int i2 = oi9Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            l78 l78Var2 = this.jsMutex;
            oi9Var.a = l78Var2;
            oi9Var.d = 1;
            n78Var = (n78) l78Var2;
            Object objF = n78Var.f(oi9Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                l78Var = n78Var;
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l78 l78Var3 = oi9Var.a;
            mwc.g(obj);
            l78Var = l78Var3;
        }
        try {
            l78Var = n78Var;
            Iterator<byte[]> it = this.modules.iterator();
            while (it.hasNext()) {
                QuickJs quickJs = this;
                quickJs.evaluateBytecode(this.context, this.globals, it.next());
                this = quickJs;
            }
            this.modules.clear();
            return iic.a;
        } finally {
            ((n78) l78Var).h(null);
        }
    }

    private final native String nativeGetVersion();

    private final native long newContext(long j);

    private final native long newRuntime();

    private final Object onCallFunction(long j, String str, Object[] objArr) throws QuickJsException {
        ensureNotClosed();
        if (j != -1) {
            if (this.objectBindings.get(Long.valueOf(j)) == null) {
                throw new QuickJsException(oe9.m("JavaScript called function '", str, "' on an unknown binding"));
            }
            lb8.a();
            return null;
        }
        bt0 bt0Var = this.globalFunctions.get(str);
        if (bt0Var == null) {
            throw new QuickJsException(oe9.m("'", str, "()' does not found in global functions."));
        }
        if (bt0Var instanceof mb5) {
            return ((mb5) bt0Var).a(objArr);
        }
        x21.d();
        return null;
    }

    private final Object onCallGetter(long j, String str) throws QuickJsException {
        ensureNotClosed();
        if (this.objectBindings.get(Long.valueOf(j)) == null) {
            throw new QuickJsException(oe9.m("JavaScript called getter of '", str, "' on an unknown binding"));
        }
        throw new ClassCastException();
    }

    private final void onCallSetter(long j, String str, Object obj) throws QuickJsException {
        ensureNotClosed();
        if (this.objectBindings.get(Long.valueOf(j)) != null) {
            throw new ClassCastException();
        }
        throw new QuickJsException(oe9.m("JavaScript called setter of '", str, "' on an unknown binding"));
    }

    private final lr8 promiseHandlesFromArgs(Object[] objArr) {
        if (objArr.length < 2) {
            oq3.n("Invoking async functions requires resolve and reject handles.");
            return null;
        }
        Object obj = objArr[0];
        if (!(obj instanceof Long)) {
            oq3.m(oe9.m("Unexpected resolve handle type ", obj != null ? yo9.a(obj.getClass()).f() : null, ", expected: Long"));
            return null;
        }
        Object obj2 = objArr[1];
        if (obj2 instanceof Long) {
            return new lr8(obj, obj2);
        }
        oq3.m(oe9.m("Unexpected reject handle type ", obj2 != null ? yo9.a(obj2.getClass()).f() : null, ", expected: Long"));
        return null;
    }

    private final native void releaseContext(long j);

    private final native void releaseGlobals(long j, long j2);

    private final native void releaseRuntime(long j);

    private final void setEvalException(Throwable th) throws QuickJsException {
        ensureNotClosed();
        this.evalException = th;
    }

    private final native void setMaxStackSize(long j, long j2, long j3);

    private final native void setMemoryLimit(long j, long j2, long j3);

    private final void setUnhandledPromiseRejection(Object obj) {
        if (this.isClosed) {
            return;
        }
        if (this.evalException == null) {
            Throwable quickJsException = obj instanceof Throwable ? (Throwable) obj : null;
            if (quickJsException == null) {
                quickJsException = new QuickJsException(String.valueOf(obj));
            }
            this.evalException = quickJsException;
        }
        l78 l78Var = this.jobsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        Iterator<T> it = this.asyncJobs.iterator();
        while (it.hasNext()) {
            ((dm6) it.next()).cancel(null);
        }
        ((n78) l78Var).h(null);
    }

    public final void addModule(String str, String str2) throws QuickJsException {
        str.getClass();
        str2.getClass();
        ensureNotClosed();
        this.modules.add(compile(str2, str, true));
    }

    public final void addTypeConverters(efc... efcVarArr) {
        efcVarArr.getClass();
        ffc ffcVar = this.typeConverters;
        efc[] efcVarArr2 = (efc[]) Arrays.copyOf(efcVarArr, efcVarArr.length);
        ffcVar.getClass();
        ArrayList arrayList = ffcVar.a;
        ov2.z(arrayList, efcVarArr2);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.isClosed) {
            return;
        }
        this.isClosed = true;
        l78 l78Var = this.jobsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        Iterator<T> it = this.asyncJobs.iterator();
        while (it.hasNext()) {
            ((dm6) it.next()).cancel(null);
        }
        this.asyncJobs.clear();
        ((n78) l78Var).h(null);
        l78 l78Var2 = this.jsMutex;
        do {
            try {
            } catch (Throwable th2) {
                ((n78) l78Var2).h(null);
                throw th2;
            }
        } while (!((n78) l78Var2).g());
        this.objectBindings.clear();
        this.globalFunctions.clear();
        this.modules.clear();
        long j = this.globals;
        if (j != 0) {
            releaseGlobals(this.context, j);
            this.globals = 0L;
        }
        long j2 = this.context;
        if (j2 != 0) {
            releaseContext(j2);
            this.context = 0L;
        }
        long j3 = this.runtime;
        if (j3 != 0) {
            releaseRuntime(j3);
            this.runtime = 0L;
        }
        ((n78) l78Var2).h(null);
    }

    public final byte[] compile(String str, String str2, boolean z) throws QuickJsException {
        str.getClass();
        str2.getClass();
        ensureNotClosed();
        l78 l78Var = this.jsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        byte[] bArrCompile = compile(this.context, this.globals, str2, str, z);
        ((n78) l78Var).h(null);
        return bArrCompile;
    }

    public final <R> void defineBinding(String str, mb5 mb5Var) {
        str.getClass();
        mb5Var.getClass();
        l78 l78Var = this.jsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        ensureNotClosed();
        defineFunction(this.globals, this.context, str, false);
        this.globalFunctions.put(str, mb5Var);
        ((n78) l78Var).h(null);
    }

    /* JADX INFO: renamed from: defineBinding-NW8rdx8, reason: not valid java name */
    public final long m4defineBindingNW8rdx8(String str, ug8 ug8Var, long j) {
        str.getClass();
        ug8Var.getClass();
        l78 l78Var = this.jsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        ensureNotClosed();
        long jDefineObject = defineObject(this.globals, this.context, j, str, (JsProperty[]) ug8Var.b().toArray(new JsProperty[0]), (JsFunction[]) ug8Var.c().toArray(new JsFunction[0]));
        if (jDefineObject >= 0) {
            this.objectBindings.put(Long.valueOf(jDefineObject), ug8Var);
            ((n78) l78Var).h(null);
            return jDefineObject;
        }
        throw new QuickJsException("Failed to define object '" + str + "'.");
    }

    public final <T> Object evaluate(byte[] bArr, jf3<? super T> jf3Var) {
        evaluateInternal(bArr, jf3Var);
        rg6.k();
        throw null;
    }

    public final Object evaluateInternal(String str, String str2, boolean z, jf3<Object> jf3Var) {
        return evalAndAwait(new mi9(this, str2, str, z, null), jf3Var);
    }

    public final void gc() throws QuickJsException {
        ensureNotClosed();
        gc(this.runtime, this.globals);
    }

    public final long getMaxStackSize() {
        return this.maxStackSize;
    }

    public final long getMemoryLimit() {
        return this.memoryLimit;
    }

    public final MemoryUsage getMemoryUsage() throws QuickJsException {
        ensureNotClosed();
        getMemoryUsage(this.runtime, this.globals);
        return null;
    }

    public final ffc getTypeConverters() {
        return this.typeConverters;
    }

    public final String getVersion() {
        return nativeGetVersion();
    }

    public final void invokeAsyncFunction$quickjs_release(Object[] objArr, bb5 bb5Var) {
        objArr.getClass();
        bb5Var.getClass();
        if (this.isClosed) {
            return;
        }
        lr8 lr8VarPromiseHandlesFromArgs = promiseHandlesFromArgs(objArr);
        ekb ekbVarE = wye.e(this.coroutineScope, null, null, new ni9(bb5Var, objArr, this, ((Number) lr8VarPromiseHandlesFromArgs.a).longValue(), ((Number) lr8VarPromiseHandlesFromArgs.b).longValue(), null), 3);
        l78 l78Var = this.jobsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        this.asyncJobs.add(ekbVarE);
        ((n78) l78Var).h(null);
        ekbVarE.invokeOnCompletion(new iq8(10, this, ekbVarE));
    }

    public final boolean isClosed() {
        return this.isClosed;
    }

    public final void setMaxStackSize(long j) throws QuickJsException {
        ensureNotClosed();
        this.maxStackSize = j;
        setMaxStackSize(this.runtime, this.globals, j);
    }

    public final void setMemoryLimit(long j) throws QuickJsException {
        ensureNotClosed();
        this.memoryLimit = j;
        setMemoryLimit(this.runtime, this.globals, j);
    }

    public final <T> Object evaluate(String str, String str2, boolean z, jf3<? super T> jf3Var) {
        evaluateInternal(str, str2, z, jf3Var);
        rg6.k();
        throw null;
    }

    public final Object evaluateInternal(byte[] bArr, jf3<Object> jf3Var) {
        return evalAndAwait(new ur(this, bArr, null, 4), jf3Var);
    }

    public static /* synthetic */ void getTypeConverters$annotations() {
    }

    public final void addModule(byte[] bArr) throws QuickJsException {
        bArr.getClass();
        ensureNotClosed();
        this.modules.add(bArr);
    }

    public final <R> void defineBinding(String str, q70 q70Var) {
        str.getClass();
        q70Var.getClass();
        l78 l78Var = this.jsMutex;
        do {
            try {
            } catch (Throwable th) {
                ((n78) l78Var).h(null);
                throw th;
            }
        } while (!((n78) l78Var).g());
        ensureNotClosed();
        defineFunction(this.globals, this.context, str, true);
        this.globalFunctions.put(str, q70Var);
        ((n78) l78Var).h(null);
    }

    public /* synthetic */ QuickJs(oh3 oh3Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(oh3Var);
    }
}
