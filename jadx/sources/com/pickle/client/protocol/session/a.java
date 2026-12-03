package com.pickle.client.protocol.session;

import defpackage.b1;
import defpackage.bk7;
import defpackage.foa;
import defpackage.h1b;
import defpackage.kf3;
import defpackage.kp9;
import defpackage.mwc;
import defpackage.nxa;
import defpackage.oq3;
import defpackage.s6;
import defpackage.v6;
import defpackage.wy;
import defpackage.zh3;
import java.time.Duration;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final MediaType h;
    public static final Duration i;
    public final HttpUrl a;
    public final v6 b;
    public final long c;
    public h1b d;
    public String e;
    public b1 f;
    public wy g;

    static {
        kp9 kp9Var = MediaType.d;
        h = MediaType.Companion.a("application/json");
        Duration durationOfSeconds = Duration.ofSeconds(10L);
        durationOfSeconds.getClass();
        i = durationOfSeconds;
    }

    public a(HttpUrl httpUrl, bk7 bk7Var, long j) {
        httpUrl.getClass();
        bk7Var.getClass();
        this.a = httpUrl;
        this.b = bk7Var;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c5, code lost:
    
        if (defpackage.s6.c((okhttp3.Response) r12, r6, r9) == r4) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r7, java.lang.String r8, java.lang.String r9, long r10, defpackage.jf3 r12) {
        /*
            Method dump skipped, instruction units count: 203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.session.a.a(java.lang.String, java.lang.String, java.lang.String, long, jf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0181, code lost:
    
        if (r2 == r4) goto L44;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.String r79, java.lang.String r80, defpackage.kf3 r81) {
        /*
            Method dump skipped, instruction units count: 835
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.session.a.b(java.lang.String, java.lang.String, kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:76:0x014f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:84:0x016a  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008b, code lost:
    
        if (r12 == r8) goto L24;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.kf3 r12) {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.protocol.session.a.c(kf3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(kf3 kf3Var) {
        nxa nxaVar;
        if (kf3Var instanceof nxa) {
            nxaVar = (nxa) kf3Var;
            int i2 = nxaVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nxaVar.c = i2 - Integer.MIN_VALUE;
            } else {
                nxaVar = new nxa(this, kf3Var);
            }
        } else {
            nxaVar = new nxa(this, kf3Var);
        }
        Object objF = nxaVar.a;
        int i3 = nxaVar.c;
        zh3 zh3Var = zh3.a;
        if (i3 == 0) {
            mwc.g(objF);
            Request.Builder builder = new Request.Builder();
            HttpUrl.Builder builderF = this.a.f();
            builderF.c("api/session/reconnect", false);
            builder.a = builderF.e();
            int i4 = RequestBody.a;
            builder.b("POST", RequestBody.Companion.a(6, null, new byte[0]));
            Request request = new Request(builder);
            nxaVar.c = 1;
            objF = s6.f(this.b, request, null, nxaVar, 4);
            if (objF != zh3Var) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                mwc.g(objF);
                return objF;
            }
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(objF);
        foa foaVar = new foa(15);
        nxaVar.c = 2;
        Object objC = s6.c((Response) objF, foaVar, nxaVar);
        return objC == zh3Var ? zh3Var : objC;
    }
}
