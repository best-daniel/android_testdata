package com.pickle.client.protocol.account;

import defpackage.b1;
import defpackage.bk7;
import defpackage.d6;
import defpackage.ef8;
import defpackage.ep6;
import defpackage.fv3;
import defpackage.ga0;
import defpackage.h1b;
import defpackage.ha0;
import defpackage.ia0;
import defpackage.iic;
import defpackage.ij7;
import defpackage.ja0;
import defpackage.jf3;
import defpackage.jkf;
import defpackage.jp6;
import defpackage.ka0;
import defpackage.kf3;
import defpackage.kp9;
import defpackage.kv2;
import defpackage.la0;
import defpackage.lh3;
import defpackage.lr8;
import defpackage.m8;
import defpackage.ma0;
import defpackage.mwc;
import defpackage.n6;
import defpackage.oq3;
import defpackage.q6;
import defpackage.q84;
import defpackage.rg6;
import defpackage.s6;
import defpackage.sob;
import defpackage.u6;
import defpackage.u90;
import defpackage.ua0;
import defpackage.ut3;
import defpackage.v6;
import defpackage.vp3;
import defpackage.vr;
import defpackage.wye;
import defpackage.x21;
import defpackage.xa0;
import defpackage.xub;
import defpackage.xze;
import defpackage.za0;
import defpackage.zh3;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final List f = kv2.n(Double.valueOf(0.5d), Double.valueOf(1.5d));
    public static final MediaType g;
    public final HttpUrl a;
    public final vr b;
    public final v6 c;
    public final d6 d;
    public final xub e;

    static {
        kp9 kp9Var = MediaType.d;
        g = MediaType.Companion.a("application/json");
    }

    public a(HttpUrl httpUrl, vr vrVar, bk7 bk7Var) {
        httpUrl.getClass();
        this.a = httpUrl;
        this.b = vrVar;
        this.c = bk7Var;
        this.d = new d6(2, null, 3);
        this.e = new xub(new b1(this, 14));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        ka0 ka0Var;
        if (kf3Var instanceof ka0) {
            ka0Var = (ka0) kf3Var;
            int i = ka0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ka0Var.c = i - Integer.MIN_VALUE;
            } else {
                ka0Var = new ka0(this, kf3Var);
            }
        } else {
            ka0Var = new ka0(this, kf3Var);
        }
        Object objC = ka0Var.a;
        int i2 = ka0Var.c;
        try {
            if (i2 == 0) {
                mwc.g(objC);
                v6 v6Var = this.c;
                if (v6Var != null) {
                    ka0Var.c = 1;
                    objC = ((bk7) v6Var).c(0L, ka0Var);
                    zh3 zh3Var = zh3.a;
                    if (objC == zh3Var) {
                        return zh3Var;
                    }
                }
                return null;
            }
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objC);
            return (String) objC;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, kf3 kf3Var) throws InterruptedException {
        la0 la0Var;
        if (kf3Var instanceof la0) {
            la0Var = (la0) kf3Var;
            int i = la0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                la0Var.c = i - Integer.MIN_VALUE;
            } else {
                la0Var = new la0(this, kf3Var);
            }
        } else {
            la0Var = new la0(this, kf3Var);
        }
        Object obj = la0Var.a;
        int i2 = la0Var.c;
        if (i2 == 0) {
            mwc.g(obj);
            la0Var.c = 1;
            Object objL = l("DELETE", "api/attachments/pending/" + str, null, la0Var);
            Object obj2 = zh3.a;
            if (objL == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(Response response, Function1 function1, kf3 kf3Var) throws IOException {
        ma0 ma0Var;
        if (kf3Var instanceof ma0) {
            ma0Var = (ma0) kf3Var;
            int i = ma0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ma0Var.e = i - Integer.MIN_VALUE;
            } else {
                ma0Var = new ma0(this, kf3Var);
            }
        } else {
            ma0Var = new ma0(this, kf3Var);
        }
        Object obj = ma0Var.c;
        int i2 = ma0Var.e;
        jf3 jf3Var = null;
        zh3 zh3Var = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                fv3 fv3Var = q84.a;
                ut3 ut3Var = ut3.c;
                m8 m8Var = new m8(7, response, function1);
                ma0Var.a = response;
                ma0Var.e = 1;
                Object objG = wye.g(ut3Var, new vp3(m8Var, jf3Var, 13), ma0Var);
                return objG == zh3Var ? zh3Var : objG;
            }
            if (i2 == 1) {
                Response response2 = ma0Var.a;
                mwc.g(obj);
                return obj;
            }
            if (i2 != 2) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            CancellationException cancellationException = ma0Var.b;
            mwc.g(obj);
            throw cancellationException;
        } catch (IOException e) {
            xze.o(ma0Var.getContext());
            throw e;
        } catch (CancellationException e2) {
            ef8 ef8Var = ef8.b;
            fv3 fv3Var2 = q84.a;
            ut3 ut3Var2 = ut3.c;
            ef8Var.getClass();
            lh3 lh3VarU = jkf.u(ef8Var, ut3Var2);
            n6 n6Var = new n6(response, null, 3);
            ma0Var.a = null;
            ma0Var.b = e2;
            ma0Var.e = 2;
            if (wye.g(lh3VarU, n6Var, ma0Var) != zh3Var) {
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005c, code lost:
    
        if (r8 == r5) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(boolean r7, defpackage.kf3 r8) throws java.lang.InterruptedException {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.na0
            if (r0 == 0) goto L13
            r0 = r8
            na0 r0 = (defpackage.na0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            na0 r0 = new na0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mwc.g(r8)
            goto L5f
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L31:
            boolean r7 = r0.a
            defpackage.mwc.g(r8)
            goto L45
        L37:
            defpackage.mwc.g(r8)
            r0.a = r7
            r0.d = r4
            java.lang.Object r8 = r6.a(r0)
            if (r8 != r5) goto L45
            goto L5e
        L45:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L4f
            ga0 r6 = new ga0
            r6.<init>(r8, r4)
            return r6
        L4f:
            if (r7 != 0) goto L52
            goto L70
        L52:
            r0.a = r7
            r0.d = r3
            vr r6 = r6.b
            java.lang.Object r8 = r6.invoke(r0)
            if (r8 != r5) goto L5f
        L5e:
            return r5
        L5f:
            java.lang.String r8 = (java.lang.String) r8
            if (r8 == 0) goto L70
            ga0 r6 = new ga0
            java.lang.String r7 = "Bearer "
            java.lang.String r7 = r7.concat(r8)
            r8 = 0
            r6.<init>(r7, r8)
            return r6
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.d(boolean, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a4, code lost:
    
        if (r12 == r9) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(java.lang.String r11, defpackage.kf3 r12) throws java.lang.InterruptedException, com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.NoToken, com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Transport {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.oa0
            if (r0 == 0) goto L14
            r0 = r12
            oa0 r0 = (defpackage.oa0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            oa0 r0 = new oa0
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.c
            int r0 = r6.e
            r7 = 3
            r1 = 2
            r2 = 1
            r8 = 0
            zh3 r9 = defpackage.zh3.a
            if (r0 == 0) goto L48
            if (r0 == r2) goto L42
            if (r0 == r1) goto L3d
            if (r0 != r7) goto L37
            oo9 r10 = r6.b
            defpackage.mwc.g(r12)     // Catch: java.lang.Throwable -> L33
            goto La7
        L33:
            r0 = move-exception
            r11 = r0
            goto Lab
        L37:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r10)
            return r8
        L3d:
            defpackage.mwc.g(r12)
            r1 = r10
            goto L8d
        L42:
            java.lang.String r11 = r6.a
            defpackage.mwc.g(r12)
            goto L60
        L48:
            defpackage.mwc.g(r12)
            r6.a = r11
            r6.e = r2
            r11.getClass()
            kp9 r12 = defpackage.h1b.l0
            boolean r12 = r12.e(r11)
            r12 = r12 ^ r2
            java.lang.Object r12 = r10.d(r12, r6)
            if (r12 != r9) goto L60
            goto La6
        L60:
            r4 = r12
            ga0 r4 = (defpackage.ga0) r4
            if (r4 == 0) goto Lbb
            okhttp3.Request$Builder r12 = new okhttp3.Request$Builder
            r12.<init>()
            ja0 r0 = defpackage.ja0.a
            okhttp3.HttpUrl r11 = r10.n(r11, r0)
            r12.a = r11
            okhttp3.Request r3 = new okhttp3.Request
            r3.<init>(r12)
            xub r11 = r10.e
            java.lang.Object r11 = r11.getValue()
            r2 = r11
            okhttp3.OkHttpClient r2 = (okhttp3.OkHttpClient) r2
            r6.a = r8
            r6.e = r1
            r5 = 0
            r1 = r10
            java.lang.Object r12 = r1.o(r2, r3, r4, r5, r6)
            if (r12 != r9) goto L8d
            goto La6
        L8d:
            okhttp3.Response r12 = (okhttp3.Response) r12
            oo9 r10 = new oo9
            r10.<init>()
            fa0 r11 = new fa0     // Catch: java.lang.Throwable -> L33
            r0 = 0
            r11.<init>(r10, r0)     // Catch: java.lang.Throwable -> L33
            r6.a = r8     // Catch: java.lang.Throwable -> L33
            r6.b = r10     // Catch: java.lang.Throwable -> L33
            r6.e = r7     // Catch: java.lang.Throwable -> L33
            java.lang.Object r12 = r1.c(r12, r11, r6)     // Catch: java.lang.Throwable -> L33
            if (r12 != r9) goto La7
        La6:
            return r9
        La7:
            r12.getClass()     // Catch: java.lang.Throwable -> L33
            return r12
        Lab:
            java.lang.Object r10 = r10.a
            java.io.File r10 = (java.io.File) r10
            if (r10 == 0) goto Lb4
            r10.delete()
        Lb4:
            boolean r10 = r11 instanceof java.io.IOException
            if (r10 == 0) goto Lba
            com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$Transport r11 = com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Transport.a
        Lba:
            throw r11
        Lbb:
            com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$NoToken r10 = com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.NoToken.a
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.e(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0050, code lost:
    
        if (r8 == r5) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(java.lang.String r7, defpackage.kf3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.pa0
            if (r0 == 0) goto L13
            r0 = r8
            pa0 r0 = (defpackage.pa0) r0
            int r1 = r0.d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.d = r1
            goto L18
        L13:
            pa0 r0 = new pa0
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.b
            int r1 = r0.d
            r2 = 0
            r3 = 2
            r4 = 1
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.mwc.g(r8)
            goto L53
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r2
        L31:
            java.lang.String r7 = r0.a
            defpackage.mwc.g(r8)     // Catch: java.lang.Exception -> L48 java.util.concurrent.CancellationException -> L56
            goto L45
        L37:
            defpackage.mwc.g(r8)
            r0.a = r7     // Catch: java.lang.Exception -> L48 java.util.concurrent.CancellationException -> L56
            r0.d = r4     // Catch: java.lang.Exception -> L48 java.util.concurrent.CancellationException -> L56
            java.lang.Object r8 = r6.e(r7, r0)     // Catch: java.lang.Exception -> L48 java.util.concurrent.CancellationException -> L56
            if (r8 != r5) goto L45
            goto L52
        L45:
            java.io.File r8 = (java.io.File) r8     // Catch: java.lang.Exception -> L48 java.util.concurrent.CancellationException -> L56
            return r8
        L48:
            r0.a = r2
            r0.d = r3
            java.lang.Object r8 = r6.e(r7, r0)
            if (r8 != r5) goto L53
        L52:
            return r5
        L53:
            java.io.File r8 = (java.io.File) r8
            return r8
        L56:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.f(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r0 == r4) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable g(okhttp3.OkHttpClient r6, okhttp3.Request r7, defpackage.ga0 r8, java.lang.String r9, defpackage.kf3 r10) throws com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Transport {
        /*
            r5 = this;
            boolean r0 = r10 instanceof defpackage.qa0
            if (r0 == 0) goto L14
            r0 = r10
            qa0 r0 = (defpackage.qa0) r0
            int r1 = r0.c
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.c = r1
        L12:
            r10 = r0
            goto L1a
        L14:
            qa0 r0 = new qa0
            r0.<init>(r5, r10)
            goto L12
        L1a:
            java.lang.Object r0 = r10.a
            int r1 = r10.c
            r2 = 2
            r3 = 1
            zh3 r4 = defpackage.zh3.a
            if (r1 == 0) goto L37
            if (r1 == r3) goto L33
            if (r1 != r2) goto L2c
            defpackage.mwc.g(r0)     // Catch: java.io.IOException -> L58
            goto L55
        L2c:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r5)
            r5 = 0
            return r5
        L33:
            defpackage.mwc.g(r0)
            goto L43
        L37:
            defpackage.mwc.g(r0)
            r10.c = r3
            java.lang.Object r0 = r5.o(r6, r7, r8, r9, r10)
            if (r0 != r4) goto L43
            goto L54
        L43:
            okhttp3.Response r0 = (okhttp3.Response) r0
            kz r6 = new kz     // Catch: java.io.IOException -> L58
            r7 = 23
            r6.<init>(r7)     // Catch: java.io.IOException -> L58
            r10.c = r2     // Catch: java.io.IOException -> L58
            java.lang.Object r0 = r5.c(r0, r6, r10)     // Catch: java.io.IOException -> L58
            if (r0 != r4) goto L55
        L54:
            return r4
        L55:
            lr8 r0 = (defpackage.lr8) r0     // Catch: java.io.IOException -> L58
            return r0
        L58:
            com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$Transport r5 = com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Transport.a
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.g(okhttp3.OkHttpClient, okhttp3.Request, ga0, java.lang.String, kf3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0086, code lost:
    
        if (r12 == r7) goto L27;
     */
    /* JADX WARN: Type inference failed for: r9v7, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable h(okhttp3.HttpUrl r9, java.lang.String r10, java.lang.String r11, defpackage.kf3 r12) throws com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Http, java.lang.InterruptedException, com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.NoToken, com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.Transport {
        /*
            r8 = this;
            boolean r0 = r12 instanceof defpackage.ra0
            if (r0 == 0) goto L14
            r0 = r12
            ra0 r0 = (defpackage.ra0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ra0 r0 = new ra0
            r0.<init>(r8, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.c
            int r0 = r6.e
            r1 = 2
            r2 = 1
            r3 = 0
            zh3 r7 = defpackage.zh3.a
            if (r0 == 0) goto L3b
            if (r0 == r2) goto L33
            if (r0 != r1) goto L2d
            defpackage.mwc.g(r12)
            goto L89
        L2d:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r8)
            return r3
        L33:
            java.lang.String r11 = r6.b
            okhttp3.HttpUrl r9 = r6.a
            defpackage.mwc.g(r12)
            goto L55
        L3b:
            defpackage.mwc.g(r12)
            r6.a = r9
            r6.b = r11
            r6.e = r2
            r10.getClass()
            kp9 r12 = defpackage.h1b.l0
            boolean r10 = r12.e(r10)
            r10 = r10 ^ r2
            java.lang.Object r12 = r8.d(r10, r6)
            if (r12 != r7) goto L55
            goto L88
        L55:
            r4 = r12
            ga0 r4 = (defpackage.ga0) r4
            if (r4 == 0) goto La6
            okhttp3.Request$Builder r10 = new okhttp3.Request$Builder
            r10.<init>()
            r9.getClass()
            r10.a = r9
            if (r11 == 0) goto L6b
            java.lang.String r9 = "Range"
            r10.a(r9, r11)
        L6b:
            xub r9 = r8.e
            java.lang.Object r9 = r9.getValue()
            r2 = r9
            okhttp3.OkHttpClient r2 = (okhttp3.OkHttpClient) r2
            r9 = r3
            okhttp3.Request r3 = new okhttp3.Request
            r3.<init>(r10)
            r6.a = r9
            r6.b = r9
            r6.e = r1
            r5 = 0
            r1 = r8
            java.io.Serializable r12 = r1.g(r2, r3, r4, r5, r6)
            if (r12 != r7) goto L89
        L88:
            return r7
        L89:
            lr8 r12 = (defpackage.lr8) r12
            java.lang.Object r8 = r12.a
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            java.lang.Object r9 = r12.b
            byte[] r9 = (byte[]) r9
            r10 = 200(0xc8, float:2.8E-43)
            if (r10 > r8) goto La0
            r10 = 300(0x12c, float:4.2E-43)
            if (r8 >= r10) goto La0
            return r9
        La0:
            com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$Http r9 = new com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$Http
            r9.<init>(r8)
            throw r9
        La6:
            com.pickle.client.protocol.account.AttachmentHttpClient$ClientError$NoToken r8 = com.pickle.client.protocol.account.AttachmentHttpClient$ClientError.NoToken.a
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.h(okhttp3.HttpUrl, java.lang.String, java.lang.String, kf3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        if (r10 == r5) goto L26;
     */
    /* JADX WARN: Type inference failed for: r10v4, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r10v7, types: [byte[], java.io.Serializable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable i(okhttp3.HttpUrl r7, java.lang.String r8, java.lang.String r9, defpackage.kf3 r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof defpackage.sa0
            if (r0 == 0) goto L13
            r0 = r10
            sa0 r0 = (defpackage.sa0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            sa0 r0 = new sa0
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            r4 = 0
            zh3 r5 = defpackage.zh3.a
            if (r1 == 0) goto L3b
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.mwc.g(r10)
            goto L5f
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r4
        L31:
            java.lang.String r9 = r0.c
            java.lang.String r8 = r0.b
            okhttp3.HttpUrl r7 = r0.a
            defpackage.mwc.g(r10)     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            goto L4d
        L3b:
            defpackage.mwc.g(r10)
            r0.a = r7     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            r0.b = r8     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            r0.c = r9     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            r0.f = r3     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            java.io.Serializable r10 = r6.h(r7, r8, r9, r0)     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            if (r10 != r5) goto L4d
            goto L5e
        L4d:
            byte[] r10 = (byte[]) r10     // Catch: java.lang.Exception -> L50 java.util.concurrent.CancellationException -> L62
            return r10
        L50:
            r0.a = r4
            r0.b = r4
            r0.c = r4
            r0.f = r2
            java.io.Serializable r10 = r6.h(r7, r8, r9, r0)
            if (r10 != r5) goto L5f
        L5e:
            return r5
        L5f:
            byte[] r10 = (byte[]) r10
            return r10
        L62:
            r6 = move-exception
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.i(okhttp3.HttpUrl, java.lang.String, java.lang.String, kf3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a4, code lost:
    
        if (r12 == r9) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object j(java.lang.String r11, defpackage.kf3 r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof defpackage.ta0
            if (r0 == 0) goto L14
            r0 = r12
            ta0 r0 = (defpackage.ta0) r0
            int r1 = r0.e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.e = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            ta0 r0 = new ta0
            r0.<init>(r10, r12)
            goto L12
        L1a:
            java.lang.Object r12 = r6.c
            int r0 = r6.e
            r7 = 3
            r1 = 2
            r2 = 1
            r8 = 0
            zh3 r9 = defpackage.zh3.a
            if (r0 == 0) goto L43
            if (r0 == r2) goto L3d
            if (r0 == r1) goto L37
            if (r0 != r7) goto L31
            defpackage.mwc.g(r12)     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad
            goto La7
        L31:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r10)
            return r8
        L37:
            com.pickle.client.protocol.account.a r10 = r6.b
            defpackage.mwc.g(r12)     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            goto L91
        L3d:
            java.lang.String r11 = r6.a
            defpackage.mwc.g(r12)
            goto L5b
        L43:
            defpackage.mwc.g(r12)
            r6.a = r11
            r6.e = r2
            r11.getClass()
            kp9 r12 = defpackage.h1b.l0
            boolean r12 = r12.e(r11)
            r12 = r12 ^ r2
            java.lang.Object r12 = r10.d(r12, r6)
            if (r12 != r9) goto L5b
            goto La6
        L5b:
            r4 = r12
            ga0 r4 = (defpackage.ga0) r4
            if (r4 != 0) goto L61
            return r8
        L61:
            okhttp3.Request$Builder r12 = new okhttp3.Request$Builder
            r12.<init>()
            ja0 r0 = defpackage.ja0.a
            okhttp3.HttpUrl r11 = r10.n(r11, r0)
            r12.a = r11
            java.lang.String r11 = "HEAD"
            r12.b(r11, r8)
            okhttp3.Request r3 = new okhttp3.Request
            r3.<init>(r12)
            xub r11 = r10.e     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            java.lang.Object r11 = r11.getValue()     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r2 = r11
            okhttp3.OkHttpClient r2 = (okhttp3.OkHttpClient) r2     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.a = r8     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.b = r10     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.e = r1     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r5 = 0
            r1 = r10
            java.lang.Object r12 = r1.o(r2, r3, r4, r5, r6)     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            if (r12 != r9) goto L90
            goto La6
        L90:
            r10 = r1
        L91:
            okhttp3.Response r12 = (okhttp3.Response) r12     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            kz r11 = new kz     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r0 = 24
            r11.<init>(r0)     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.a = r8     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.b = r8     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            r6.e = r7     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            java.lang.Object r12 = r10.c(r12, r11, r6)     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            if (r12 != r9) goto La7
        La6:
            return r9
        La7:
            java.lang.Long r12 = (java.lang.Long) r12     // Catch: java.util.concurrent.CancellationException -> Laa java.lang.Throwable -> Lad java.lang.Throwable -> Lad
            goto Lae
        Laa:
            r0 = move-exception
            r10 = r0
            goto Lbc
        Lad:
            r12 = r8
        Lae:
            if (r12 == 0) goto Lbb
            long r10 = r12.longValue()
            r0 = 0
            int r10 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r10 <= 0) goto Lbb
            r8 = r12
        Lbb:
            return r8
        Lbc:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.j(java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r5v3, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r5v6, types: [byte[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r7v7, types: [byte[], java.io.Serializable] */
    public final Serializable k(int i, kf3 kf3Var, String str) {
        ua0 ua0Var;
        if (kf3Var instanceof ua0) {
            ua0Var = (ua0) kf3Var;
            int i2 = ua0Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ua0Var.d = i2 - Integer.MIN_VALUE;
            } else {
                ua0Var = new ua0(this, kf3Var);
            }
        } else {
            ua0Var = new ua0(this, kf3Var);
        }
        Object objI = ua0Var.b;
        int i3 = ua0Var.d;
        try {
            if (i3 == 0) {
                mwc.g(objI);
                HttpUrl httpUrlN = n(str, ja0.a);
                String str2 = "bytes=0-" + (Math.max(i, 1) - 1);
                ua0Var.a = i;
                ua0Var.d = 1;
                objI = i(httpUrlN, str, str2, ua0Var);
                zh3 zh3Var = zh3.a;
                if (objI == zh3Var) {
                    return zh3Var;
                }
            } else {
                if (i3 != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = ua0Var.a;
                mwc.g(objI);
            }
            ?? r7 = (byte[]) objI;
            return r7.length > i ? Arrays.copyOf((byte[]) r7, i) : r7;
        } catch (AttachmentHttpClient$ClientError.Http e) {
            if (e.a == 416) {
                return new byte[0];
            }
            throw e;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c5, code lost:
    
        if (r14 == r9) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r11, java.lang.String r12, java.util.Map r13, defpackage.kf3 r14) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.l(java.lang.String, java.lang.String, java.util.Map, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0049  */
    /* JADX WARN: Code duplicated, block: B:22:0x007c  */
    /* JADX WARN: Code duplicated, block: B:26:0x0089 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0089 -> B:30:0x00b4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00b1 -> B:30:0x00b4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(java.lang.String r13, java.lang.String r14, defpackage.kf3 r15) {
        /*
            r12 = this;
            boolean r0 = r15 instanceof defpackage.wa0
            if (r0 == 0) goto L13
            r0 = r15
            wa0 r0 = (defpackage.wa0) r0
            int r1 = r0.f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f = r1
            goto L18
        L13:
            wa0 r0 = new wa0
            r0.<init>(r12, r15)
        L18:
            java.lang.Object r15 = r0.d
            int r1 = r0.f
            r2 = 2
            r3 = 1
            zh3 r4 = defpackage.zh3.a
            if (r1 == 0) goto L42
            if (r1 == r3) goto L38
            if (r1 != r2) goto L31
            int r13 = r0.c
            java.lang.String r14 = r0.b
            java.lang.String r1 = r0.a
            defpackage.mwc.g(r15)
            goto Lb4
        L31:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r12)
            r12 = 0
            return r12
        L38:
            int r13 = r0.c
            java.lang.String r14 = r0.b
            java.lang.String r1 = r0.a
            defpackage.mwc.g(r15)
            goto L80
        L42:
            defpackage.mwc.g(r15)
            r15 = 0
        L46:
            r1 = 3
            if (r15 >= r1) goto Lb8
            ip6 r1 = new ip6
            r1.<init>(r13)
            lr8 r5 = new lr8
            java.lang.String r6 = "upload_id"
            r5.<init>(r6, r1)
            ip6 r1 = new ip6
            r1.<init>(r14)
            lr8 r6 = new lr8
            java.lang.String r7 = "ref"
            r6.<init>(r7, r1)
            lr8[] r1 = new defpackage.lr8[]{r5, r6}
            java.util.Map r1 = defpackage.jq7.g(r1)
            r0.a = r13
            r0.b = r14
            r0.c = r15
            r0.f = r3
            java.lang.String r5 = "POST"
            java.lang.String r6 = "api/attachments/pending"
            java.lang.Object r1 = r12.l(r5, r6, r1, r0)
            if (r1 != r4) goto L7c
            goto Lb3
        L7c:
            r11 = r1
            r1 = r13
            r13 = r15
            r15 = r11
        L80:
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L89
            goto Lb8
        L89:
            if (r13 >= r2) goto Lb4
            il9 r15 = defpackage.jl9.a
            double r5 = r15.c()
            r7 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r5 = r5 * r7
            r9 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r5 = r5 + r9
            double r5 = r5 * r7
            java.lang.Double r15 = new java.lang.Double
            r15.<init>(r5)
            r0.a = r1
            r0.b = r14
            r0.c = r13
            r0.f = r2
            d6 r5 = r12.d
            java.lang.Object r15 = r5.invoke(r15, r0)
            if (r15 != r4) goto Lb4
        Lb3:
            return r4
        Lb4:
            int r15 = r13 + 1
            r13 = r1
            goto L46
        Lb8:
            iic r12 = defpackage.iic.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.m(java.lang.String, java.lang.String, kf3):java.lang.Object");
    }

    public final HttpUrl n(String str, ja0 ja0Var) {
        str.getClass();
        boolean zE = h1b.l0.e(str);
        int i = 0;
        HttpUrl httpUrl = this.a;
        if (zE) {
            HttpUrl.Builder builderF = httpUrl.f();
            builderF.c("api/blobs", false);
            builderF.a(str);
            int iOrdinal = ja0Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal == 1) {
                    builderF.a("thumb");
                } else {
                    if (iOrdinal != 2) {
                        x21.d();
                        return null;
                    }
                    builderF.a("animation");
                }
            }
            return builderF.e();
        }
        HttpUrl.Builder builderF2 = httpUrl.f();
        builderF2.c("api/attachments", false);
        List listX = sob.X(str, new char[]{'/'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            builderF2.a((String) obj2);
        }
        int iOrdinal2 = ja0Var.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                builderF2.a("thumbnail");
            } else {
                if (iOrdinal2 != 2) {
                    x21.d();
                    return null;
                }
                builderF2.a("animation");
            }
        }
        return builderF2.e();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object o(OkHttpClient okHttpClient, Request request, ga0 ga0Var, String str, kf3 kf3Var) throws AttachmentHttpClient$ClientError.Transport {
        xa0 xa0Var;
        if (kf3Var instanceof xa0) {
            xa0Var = (xa0) kf3Var;
            int i = xa0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xa0Var.c = i - Integer.MIN_VALUE;
            } else {
                xa0Var = new xa0(this, kf3Var);
            }
        } else {
            xa0Var = new xa0(this, kf3Var);
        }
        xa0 xa0Var2 = xa0Var;
        Object obj = xa0Var2.a;
        int i2 = xa0Var2.c;
        int i3 = 1;
        jf3 jf3Var = null;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    mwc.g(obj);
                    return (Response) obj;
                }
                if (i2 == 2) {
                    mwc.g(obj);
                    return (Response) obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            zh3 zh3Var = zh3.a;
            v6 v6Var = this.c;
            if (v6Var == null || !ga0Var.b) {
                Request.Builder builderA = request.a();
                builderA.a("Authorization", ga0Var.a);
                Request request2 = new Request(builderA);
                okHttpClient.getClass();
                RealCall realCall = new RealCall(okHttpClient, request2, false);
                xa0Var2.c = 2;
                Object objB = s6.b(realCall, xa0Var2);
                if (objB != zh3Var) {
                    obj = objB;
                    return (Response) obj;
                }
            } else {
                String str2 = ga0Var.a;
                q6 q6Var = new q6(v6Var, jf3Var, i3);
                xa0Var2.c = 1;
                Object objH = s6.h(v6Var, okHttpClient, request, str2, str, q6Var, xa0Var2);
                if (objH != zh3Var) {
                    obj = objH;
                    return (Response) obj;
                }
            }
            return zh3Var;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            throw AttachmentHttpClient$ClientError.Transport.a;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:61|26|27|59|28|(2:30|50)(1:31)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d3, code lost:
    
        r5 = r28;
        r13 = r29;
        r12 = r30;
        r3 = r31;
        r1 = r32;
        r8 = r33;
        r9 = r34;
        r2 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e3, code lost:
    
        r23 = r5;
        r5 = r3;
        r3 = r14;
        r14 = r23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ea, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00eb, code lost:
    
        r1 = r8;
        r8 = r9;
        r9 = r12;
        r12 = r5;
        r5 = r2;
        r2 = r13;
        r13 = r3;
        r3 = r6;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x0164 -> B:13:0x0053). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object p(java.lang.String r27, java.lang.String r28, java.lang.String r29, java.io.File r30, defpackage.ia0 r31, boolean r32, long r33, kotlin.jvm.functions.Function1 r35, defpackage.kf3 r36) throws com.pickle.client.protocol.account.AttachmentHttpClient$ClientError, java.lang.InterruptedException {
        /*
            Method dump skipped, instruction units count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.account.a.p(java.lang.String, java.lang.String, java.lang.String, java.io.File, ia0, boolean, long, kotlin.jvm.functions.Function1, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:124:0x028b  */
    /* JADX WARN: Code duplicated, block: B:125:0x028e  */
    /* JADX WARN: Code duplicated, block: B:57:0x0152  */
    /* JADX WARN: Code duplicated, block: B:59:0x015a A[PHI: r1 r2 r4 r6 r10 r11 r14 r15
      0x015a: PHI (r1v4 java.io.File) = (r1v2 java.io.File), (r1v8 java.io.File) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r2v6 ia0) = (r2v4 ia0), (r2v12 ia0) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r4v8 ga0) = (r4v6 ga0), (r4v11 ga0) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r6v6 okhttp3.MediaType) = (r6v3 okhttp3.MediaType), (r6v8 okhttp3.MediaType) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r10v2 int) = (r10v1 int), (r10v4 int) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r11v3 okhttp3.HttpUrl$Builder) = (r11v2 okhttp3.HttpUrl$Builder), (r11v6 okhttp3.HttpUrl$Builder) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r14v3 kotlin.jvm.functions.Function1) = (r14v1 kotlin.jvm.functions.Function1), (r14v6 kotlin.jvm.functions.Function1) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x015a: PHI (r15v3 boolean) = (r15v1 boolean), (r15v6 boolean) binds: [B:48:0x010a, B:56:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:61:0x015e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0161  */
    /* JADX WARN: Code duplicated, block: B:65:0x018d  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:73:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0212  */
    public final Object q(String str, String str2, String str3, File file, ia0 ia0Var, boolean z, Function1 function1, kf3 kf3Var) throws AttachmentHttpClient$ClientError.Http, InterruptedException, AttachmentHttpClient$ClientError.NoToken, AttachmentHttpClient$ClientError.TooLarge, AttachmentHttpClient$ClientError.Transport, AttachmentHttpClient$ClientError.InvalidResponse {
        za0 za0Var;
        String str4;
        String str5;
        Function1 function2;
        boolean z2;
        Object objD;
        ia0 ia0Var2;
        File file2;
        String str6;
        ga0 ga0Var;
        String str7;
        HttpUrl.Builder builderF;
        int i;
        MediaType mediaTypeA;
        ij7 ij7Var;
        ia0 ia0Var3;
        File file3;
        boolean z3;
        Function1 function3;
        ga0 ga0Var2;
        MediaType mediaType;
        HttpUrl.Builder builder;
        int i2;
        HttpUrl.Builder builder2;
        Function1 function4;
        File file4;
        ia0 ia0Var4;
        ga0 ga0Var3;
        boolean z4;
        ga0 ga0Var4;
        int i3;
        HttpUrl.Builder builder3;
        String str8;
        OkHttpClient okHttpClientA;
        String str9;
        ia0 ia0Var5;
        int iIntValue;
        Map mapD;
        String strE;
        String strE2;
        if (kf3Var instanceof za0) {
            za0Var = (za0) kf3Var;
            int i4 = za0Var.B1;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                za0Var.B1 = i4 - Integer.MIN_VALUE;
            } else {
                za0Var = new za0(this, kf3Var);
            }
        } else {
            za0Var = new za0(this, kf3Var);
        }
        Object objG = za0Var.z1;
        int i5 = za0Var.B1;
        v6 v6Var = this.c;
        ia0 ia0Var6 = ia0.a;
        Object obj = zh3.a;
        if (i5 == 0) {
            mwc.g(objG);
            boolean z5 = ia0Var == ia0Var6;
            za0Var.a = str;
            str4 = str2;
            za0Var.b = str4;
            str5 = str3;
            za0Var.c = str5;
            za0Var.d = file;
            za0Var.e = ia0Var;
            function2 = function1;
            za0Var.f = function2;
            z2 = z;
            za0Var.Z = z2;
            za0Var.B1 = 1;
            objD = d(z5, za0Var);
            if (objD != obj) {
                ia0Var2 = ia0Var;
                file2 = file;
                str6 = str;
            }
            return obj;
        }
        if (i5 == 1) {
            boolean z6 = za0Var.Z;
            Function1 function5 = za0Var.f;
            ia0 ia0Var7 = za0Var.e;
            File file5 = za0Var.d;
            String str10 = za0Var.c;
            String str11 = za0Var.b;
            str6 = za0Var.a;
            mwc.g(objG);
            z2 = z6;
            file2 = file5;
            str5 = str10;
            function2 = function5;
            objD = objG;
            ia0Var2 = ia0Var7;
            str4 = str11;
        } else {
            if (i5 == 2) {
                z3 = za0Var.Z;
                mediaType = za0Var.Y;
                builder = za0Var.X;
                ga0Var2 = za0Var.g;
                function3 = za0Var.f;
                ia0Var3 = za0Var.e;
                file3 = za0Var.d;
                mwc.g(objG);
                i = 0;
                ia0 ia0Var8 = ia0Var3;
                ij7Var = (ij7) objG;
                ia0Var2 = ia0Var8;
                builderF = builder;
                mediaTypeA = mediaType;
                ga0Var = ga0Var2;
                function2 = function3;
                z2 = z3;
                file2 = file3;
                if (ij7Var != null) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                builder2 = builderF;
                function4 = function2;
                file4 = file2;
                ia0Var4 = ia0Var2;
                ga0Var3 = ga0Var;
                z4 = z2;
                if (i2 == 0) {
                    builder3 = builder2;
                    str8 = null;
                    Request.Builder builder4 = new Request.Builder();
                    builder4.a = builder3.e();
                    builder4.b("POST", new ha0(file4, mediaTypeA, function4));
                    Request request = new Request(builder4);
                    if (v6Var != null) {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    } else {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    }
                    str9 = null;
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = null;
                    za0Var.e = ia0Var4;
                    za0Var.f = null;
                    za0Var.g = null;
                    za0Var.X = null;
                    za0Var.Y = null;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 4;
                    objG = g(okHttpClientA, request, ga0Var3, str8, za0Var);
                    if (objG != obj) {
                        ia0Var5 = ia0Var4;
                    }
                } else {
                    fv3 fv3Var = q84.a;
                    ut3 ut3Var = ut3.c;
                    u90 u90Var = new u90(file4, null, 2);
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = file4;
                    za0Var.e = ia0Var4;
                    za0Var.f = function4;
                    za0Var.g = ga0Var3;
                    za0Var.X = builder2;
                    za0Var.Y = mediaTypeA;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 3;
                    objG = wye.g(ut3Var, u90Var, za0Var);
                    if (objG != obj) {
                        int i6 = i2;
                        ga0Var4 = ga0Var3;
                        i3 = i6;
                        ga0 ga0Var5 = ga0Var4;
                        i2 = i3;
                        ga0Var3 = ga0Var5;
                        HttpUrl.Builder builder5 = builder2;
                        str8 = (String) objG;
                        builder3 = builder5;
                        Request.Builder builder6 = new Request.Builder();
                        builder6.a = builder3.e();
                        builder6.b("POST", new ha0(file4, mediaTypeA, function4));
                        Request request2 = new Request(builder6);
                        if (v6Var != null) {
                            v6.a.getClass();
                            okHttpClientA = u6.a();
                        } else {
                            v6.a.getClass();
                            okHttpClientA = u6.a();
                        }
                        str9 = null;
                        za0Var.a = null;
                        za0Var.b = null;
                        za0Var.c = null;
                        za0Var.d = null;
                        za0Var.e = ia0Var4;
                        za0Var.f = null;
                        za0Var.g = null;
                        za0Var.X = null;
                        za0Var.Y = null;
                        za0Var.Z = z4;
                        za0Var.y1 = i2;
                        za0Var.B1 = 4;
                        objG = g(okHttpClientA, request2, ga0Var3, str8, za0Var);
                        if (objG != obj) {
                            ia0Var5 = ia0Var4;
                        }
                    }
                }
                return obj;
            }
            if (i5 == 3) {
                i3 = za0Var.y1;
                z4 = za0Var.Z;
                mediaTypeA = za0Var.Y;
                builder2 = za0Var.X;
                ga0Var4 = za0Var.g;
                function4 = za0Var.f;
                ia0Var4 = za0Var.e;
                file4 = za0Var.d;
                mwc.g(objG);
                ga0 ga0Var6 = ga0Var4;
                i2 = i3;
                ga0Var3 = ga0Var6;
                HttpUrl.Builder builder7 = builder2;
                str8 = (String) objG;
                builder3 = builder7;
                Request.Builder builder8 = new Request.Builder();
                builder8.a = builder3.e();
                builder8.b("POST", new ha0(file4, mediaTypeA, function4));
                Request request3 = new Request(builder8);
                if (v6Var != null || (okHttpClientA = ((bk7) v6Var).f) == null) {
                    v6.a.getClass();
                    okHttpClientA = u6.a();
                }
                str9 = null;
                za0Var.a = null;
                za0Var.b = null;
                za0Var.c = null;
                za0Var.d = null;
                za0Var.e = ia0Var4;
                za0Var.f = null;
                za0Var.g = null;
                za0Var.X = null;
                za0Var.Y = null;
                za0Var.Z = z4;
                za0Var.y1 = i2;
                za0Var.B1 = 4;
                objG = g(okHttpClientA, request3, ga0Var3, str8, za0Var);
                if (objG != obj) {
                    ia0Var5 = ia0Var4;
                }
                return obj;
            }
            if (i5 != 4) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ia0Var5 = za0Var.e;
            mwc.g(objG);
            str9 = null;
        }
        lr8 lr8Var = (lr8) objG;
        iIntValue = ((Number) lr8Var.a).intValue();
        byte[] bArr = (byte[]) lr8Var.b;
        ia0Var5.getClass();
        bArr.getClass();
        if (200 <= iIntValue || iIntValue >= 300) {
            if (iIntValue == 413) {
                throw AttachmentHttpClient$ClientError.TooLarge.a;
            }
            throw new AttachmentHttpClient$ClientError.Http(iIntValue);
        }
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null || (mapD = jp6VarC.d()) == null) {
            throw AttachmentHttpClient$ClientError.InvalidResponse.a;
        }
        if (ia0Var5 == ia0.b) {
            jp6 jp6Var = (jp6) mapD.get("blob_ref");
            if (jp6Var != null && (strE2 = jp6Var.e()) != null) {
                String str12 = strE2.length() > 0 ? strE2 : str9;
                if (str12 != null) {
                    return str12;
                }
            }
            throw AttachmentHttpClient$ClientError.InvalidResponse.a;
        }
        jp6 jp6Var2 = (jp6) mapD.get("status");
        if (!rg6.d(jp6Var2 != null ? jp6Var2.e() : str9, "ok")) {
            throw AttachmentHttpClient$ClientError.InvalidResponse.a;
        }
        jp6 jp6Var3 = (jp6) mapD.get("ref");
        if (jp6Var3 != null && (strE = jp6Var3.e()) != null) {
            String str13 = strE.length() > 0 ? strE : str9;
            if (str13 != null) {
                return str13;
            }
        }
        throw AttachmentHttpClient$ClientError.InvalidResponse.a;
        ga0Var = (ga0) objD;
        if (ga0Var == null) {
            throw AttachmentHttpClient$ClientError.NoToken.a;
        }
        int iOrdinal = ia0Var2.ordinal();
        if (iOrdinal == 0) {
            str7 = "api/attachments";
        } else if (iOrdinal == 1) {
            str7 = "api/blobs";
        } else {
            if (iOrdinal != 2) {
                x21.d();
                return r12;
            }
            str7 = "api/issue-reports/attachments";
        }
        builderF = this.a.f();
        i = 0;
        builderF.c(str7, false);
        builderF.d("filename", str4);
        builderF.d("upload_id", str6);
        if (!z2 && ia0Var2 == ia0Var6) {
            builderF.d("pending", "0");
        }
        kp9 kp9Var = MediaType.d;
        if (str5.length() == 0) {
            str5 = "application/octet-stream";
        }
        mediaTypeA = MediaType.Companion.a(str5);
        if (!ga0Var.b) {
            i2 = i;
            builder2 = builderF;
            function4 = function2;
            file4 = file2;
            ia0Var4 = ia0Var2;
            ga0Var3 = ga0Var;
            z4 = z2;
            if (i2 == 0) {
                builder3 = builder2;
                str8 = null;
                Request.Builder builder9 = new Request.Builder();
                builder9.a = builder3.e();
                builder9.b("POST", new ha0(file4, mediaTypeA, function4));
                Request request4 = new Request(builder9);
                if (v6Var != null) {
                    v6.a.getClass();
                    okHttpClientA = u6.a();
                } else {
                    v6.a.getClass();
                    okHttpClientA = u6.a();
                }
                str9 = null;
                za0Var.a = null;
                za0Var.b = null;
                za0Var.c = null;
                za0Var.d = null;
                za0Var.e = ia0Var4;
                za0Var.f = null;
                za0Var.g = null;
                za0Var.X = null;
                za0Var.Y = null;
                za0Var.Z = z4;
                za0Var.y1 = i2;
                za0Var.B1 = 4;
                objG = g(okHttpClientA, request4, ga0Var3, str8, za0Var);
                if (objG != obj) {
                    ia0Var5 = ia0Var4;
                    lr8 lr8Var2 = (lr8) objG;
                    iIntValue = ((Number) lr8Var2.a).intValue();
                    byte[] bArr2 = (byte[]) lr8Var2.b;
                    ia0Var5.getClass();
                    bArr2.getClass();
                    if (200 <= iIntValue) {
                    }
                    if (iIntValue == 413) {
                        throw AttachmentHttpClient$ClientError.TooLarge.a;
                    }
                    throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                }
            } else {
                fv3 fv3Var2 = q84.a;
                ut3 ut3Var2 = ut3.c;
                u90 u90Var2 = new u90(file4, null, 2);
                za0Var.a = null;
                za0Var.b = null;
                za0Var.c = null;
                za0Var.d = file4;
                za0Var.e = ia0Var4;
                za0Var.f = function4;
                za0Var.g = ga0Var3;
                za0Var.X = builder2;
                za0Var.Y = mediaTypeA;
                za0Var.Z = z4;
                za0Var.y1 = i2;
                za0Var.B1 = 3;
                objG = wye.g(ut3Var2, u90Var2, za0Var);
                if (objG != obj) {
                    int i7 = i2;
                    ga0Var4 = ga0Var3;
                    i3 = i7;
                    ga0 ga0Var7 = ga0Var4;
                    i2 = i3;
                    ga0Var3 = ga0Var7;
                    HttpUrl.Builder builder10 = builder2;
                    str8 = (String) objG;
                    builder3 = builder10;
                    Request.Builder builder11 = new Request.Builder();
                    builder11.a = builder3.e();
                    builder11.b("POST", new ha0(file4, mediaTypeA, function4));
                    Request request5 = new Request(builder11);
                    if (v6Var != null) {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    } else {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    }
                    str9 = null;
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = null;
                    za0Var.e = ia0Var4;
                    za0Var.f = null;
                    za0Var.g = null;
                    za0Var.X = null;
                    za0Var.Y = null;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 4;
                    objG = g(okHttpClientA, request5, ga0Var3, str8, za0Var);
                    if (objG != obj) {
                        ia0Var5 = ia0Var4;
                        lr8 lr8Var3 = (lr8) objG;
                        iIntValue = ((Number) lr8Var3.a).intValue();
                        byte[] bArr3 = (byte[]) lr8Var3.b;
                        ia0Var5.getClass();
                        bArr3.getClass();
                        if (200 <= iIntValue) {
                        }
                        if (iIntValue == 413) {
                            throw AttachmentHttpClient$ClientError.TooLarge.a;
                        }
                        throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                    }
                }
            }
        } else if (v6Var != null) {
            String strS = sob.S(ga0Var.a, "Bearer ");
            za0Var.a = null;
            za0Var.b = null;
            za0Var.c = null;
            za0Var.d = file2;
            za0Var.e = ia0Var2;
            za0Var.f = function2;
            za0Var.g = ga0Var;
            za0Var.X = builderF;
            za0Var.Y = mediaTypeA;
            za0Var.Z = z2;
            za0Var.B1 = 2;
            Object objB = ((bk7) v6Var).b(strS, za0Var);
            if (objB != obj) {
                ia0Var3 = ia0Var2;
                objG = objB;
                file3 = file2;
                z3 = z2;
                function3 = function2;
                ga0Var2 = ga0Var;
                mediaType = mediaTypeA;
                builder = builderF;
                ia0 ia0Var9 = ia0Var3;
                ij7Var = (ij7) objG;
                ia0Var2 = ia0Var9;
                builderF = builder;
                mediaTypeA = mediaType;
                ga0Var = ga0Var2;
                function2 = function3;
                z2 = z3;
                file2 = file3;
                if (ij7Var != null) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                builder2 = builderF;
                function4 = function2;
                file4 = file2;
                ia0Var4 = ia0Var2;
                ga0Var3 = ga0Var;
                z4 = z2;
                if (i2 == 0) {
                    builder3 = builder2;
                    str8 = null;
                    Request.Builder builder12 = new Request.Builder();
                    builder12.a = builder3.e();
                    builder12.b("POST", new ha0(file4, mediaTypeA, function4));
                    Request request6 = new Request(builder12);
                    if (v6Var != null) {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    } else {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    }
                    str9 = null;
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = null;
                    za0Var.e = ia0Var4;
                    za0Var.f = null;
                    za0Var.g = null;
                    za0Var.X = null;
                    za0Var.Y = null;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 4;
                    objG = g(okHttpClientA, request6, ga0Var3, str8, za0Var);
                    if (objG != obj) {
                        ia0Var5 = ia0Var4;
                        lr8 lr8Var4 = (lr8) objG;
                        iIntValue = ((Number) lr8Var4.a).intValue();
                        byte[] bArr4 = (byte[]) lr8Var4.b;
                        ia0Var5.getClass();
                        bArr4.getClass();
                        if (200 <= iIntValue) {
                        }
                        if (iIntValue == 413) {
                            throw AttachmentHttpClient$ClientError.TooLarge.a;
                        }
                        throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                    }
                } else {
                    fv3 fv3Var3 = q84.a;
                    ut3 ut3Var3 = ut3.c;
                    u90 u90Var3 = new u90(file4, null, 2);
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = file4;
                    za0Var.e = ia0Var4;
                    za0Var.f = function4;
                    za0Var.g = ga0Var3;
                    za0Var.X = builder2;
                    za0Var.Y = mediaTypeA;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 3;
                    objG = wye.g(ut3Var3, u90Var3, za0Var);
                    if (objG != obj) {
                        int i8 = i2;
                        ga0Var4 = ga0Var3;
                        i3 = i8;
                        ga0 ga0Var8 = ga0Var4;
                        i2 = i3;
                        ga0Var3 = ga0Var8;
                        HttpUrl.Builder builder13 = builder2;
                        str8 = (String) objG;
                        builder3 = builder13;
                        Request.Builder builder14 = new Request.Builder();
                        builder14.a = builder3.e();
                        builder14.b("POST", new ha0(file4, mediaTypeA, function4));
                        Request request7 = new Request(builder14);
                        if (v6Var != null) {
                            v6.a.getClass();
                            okHttpClientA = u6.a();
                        } else {
                            v6.a.getClass();
                            okHttpClientA = u6.a();
                        }
                        str9 = null;
                        za0Var.a = null;
                        za0Var.b = null;
                        za0Var.c = null;
                        za0Var.d = null;
                        za0Var.e = ia0Var4;
                        za0Var.f = null;
                        za0Var.g = null;
                        za0Var.X = null;
                        za0Var.Y = null;
                        za0Var.Z = z4;
                        za0Var.y1 = i2;
                        za0Var.B1 = 4;
                        objG = g(okHttpClientA, request7, ga0Var3, str8, za0Var);
                        if (objG != obj) {
                            ia0Var5 = ia0Var4;
                            lr8 lr8Var5 = (lr8) objG;
                            iIntValue = ((Number) lr8Var5.a).intValue();
                            byte[] bArr5 = (byte[]) lr8Var5.b;
                            ia0Var5.getClass();
                            bArr5.getClass();
                            if (200 <= iIntValue) {
                            }
                            if (iIntValue == 413) {
                                throw AttachmentHttpClient$ClientError.TooLarge.a;
                            }
                            throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                        }
                    }
                }
            }
        } else {
            ij7Var = null;
            if (ij7Var != null) {
                i2 = 1;
            } else {
                i2 = i;
            }
            builder2 = builderF;
            function4 = function2;
            file4 = file2;
            ia0Var4 = ia0Var2;
            ga0Var3 = ga0Var;
            z4 = z2;
            if (i2 == 0) {
                builder3 = builder2;
                str8 = null;
                Request.Builder builder15 = new Request.Builder();
                builder15.a = builder3.e();
                builder15.b("POST", new ha0(file4, mediaTypeA, function4));
                Request request8 = new Request(builder15);
                if (v6Var != null) {
                    v6.a.getClass();
                    okHttpClientA = u6.a();
                } else {
                    v6.a.getClass();
                    okHttpClientA = u6.a();
                }
                str9 = null;
                za0Var.a = null;
                za0Var.b = null;
                za0Var.c = null;
                za0Var.d = null;
                za0Var.e = ia0Var4;
                za0Var.f = null;
                za0Var.g = null;
                za0Var.X = null;
                za0Var.Y = null;
                za0Var.Z = z4;
                za0Var.y1 = i2;
                za0Var.B1 = 4;
                objG = g(okHttpClientA, request8, ga0Var3, str8, za0Var);
                if (objG != obj) {
                    ia0Var5 = ia0Var4;
                    lr8 lr8Var6 = (lr8) objG;
                    iIntValue = ((Number) lr8Var6.a).intValue();
                    byte[] bArr6 = (byte[]) lr8Var6.b;
                    ia0Var5.getClass();
                    bArr6.getClass();
                    if (200 <= iIntValue) {
                    }
                    if (iIntValue == 413) {
                        throw AttachmentHttpClient$ClientError.TooLarge.a;
                    }
                    throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                }
            } else {
                fv3 fv3Var4 = q84.a;
                ut3 ut3Var4 = ut3.c;
                u90 u90Var4 = new u90(file4, null, 2);
                za0Var.a = null;
                za0Var.b = null;
                za0Var.c = null;
                za0Var.d = file4;
                za0Var.e = ia0Var4;
                za0Var.f = function4;
                za0Var.g = ga0Var3;
                za0Var.X = builder2;
                za0Var.Y = mediaTypeA;
                za0Var.Z = z4;
                za0Var.y1 = i2;
                za0Var.B1 = 3;
                objG = wye.g(ut3Var4, u90Var4, za0Var);
                if (objG != obj) {
                    int i9 = i2;
                    ga0Var4 = ga0Var3;
                    i3 = i9;
                    ga0 ga0Var9 = ga0Var4;
                    i2 = i3;
                    ga0Var3 = ga0Var9;
                    HttpUrl.Builder builder16 = builder2;
                    str8 = (String) objG;
                    builder3 = builder16;
                    Request.Builder builder17 = new Request.Builder();
                    builder17.a = builder3.e();
                    builder17.b("POST", new ha0(file4, mediaTypeA, function4));
                    Request request9 = new Request(builder17);
                    if (v6Var != null) {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    } else {
                        v6.a.getClass();
                        okHttpClientA = u6.a();
                    }
                    str9 = null;
                    za0Var.a = null;
                    za0Var.b = null;
                    za0Var.c = null;
                    za0Var.d = null;
                    za0Var.e = ia0Var4;
                    za0Var.f = null;
                    za0Var.g = null;
                    za0Var.X = null;
                    za0Var.Y = null;
                    za0Var.Z = z4;
                    za0Var.y1 = i2;
                    za0Var.B1 = 4;
                    objG = g(okHttpClientA, request9, ga0Var3, str8, za0Var);
                    if (objG != obj) {
                        ia0Var5 = ia0Var4;
                        lr8 lr8Var7 = (lr8) objG;
                        iIntValue = ((Number) lr8Var7.a).intValue();
                        byte[] bArr7 = (byte[]) lr8Var7.b;
                        ia0Var5.getClass();
                        bArr7.getClass();
                        if (200 <= iIntValue) {
                        }
                        if (iIntValue == 413) {
                            throw AttachmentHttpClient$ClientError.TooLarge.a;
                        }
                        throw new AttachmentHttpClient$ClientError.Http(iIntValue);
                    }
                }
            }
        }
        return obj;
    }
}
