package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.internal._HeadersCommonKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ci8 implements x61 {
    public Throwable X;
    public boolean Y;
    public final ft9 a;
    public final Object b;
    public final Object[] c;
    public final Call.Factory d;
    public final hg3 e;
    public volatile boolean f;
    public Call g;

    public ci8(ft9 ft9Var, Object obj, Object[] objArr, Call.Factory factory, hg3 hg3Var) {
        this.a = ft9Var;
        this.b = obj;
        this.c = objArr;
        this.d = factory;
        this.e = hg3Var;
    }

    @Override // defpackage.x61
    public final synchronized Request a() {
        try {
        } catch (IOException e) {
            throw new RuntimeException("Unable to create request.", e);
        }
        return d().a();
    }

    public final Call b() {
        HttpUrl.Builder builder;
        HttpUrl httpUrlE;
        ft9 ft9Var = this.a;
        rof[] rofVarArr = ft9Var.k;
        Object[] objArr = this.c;
        int length = objArr.length;
        if (length != rofVarArr.length) {
            oq3.n(ch0.h(rofVarArr.length, ")", px3.m(length, "Argument count (", ") doesn't match expected count (")));
            return null;
        }
        xs9 xs9Var = new xs9(ft9Var.d, ft9Var.c, ft9Var.e, ft9Var.f, ft9Var.g, ft9Var.h, ft9Var.i, ft9Var.j);
        if (ft9Var.l) {
            length--;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            arrayList.add(objArr[i]);
            rofVarArr[i].a(xs9Var, objArr[i]);
        }
        HttpUrl.Builder builder2 = xs9Var.d;
        if (builder2 != null) {
            httpUrlE = builder2.e();
        } else {
            String str = xs9Var.c;
            HttpUrl httpUrl = xs9Var.b;
            httpUrl.getClass();
            str.getClass();
            try {
                builder = new HttpUrl.Builder();
                builder.g(httpUrl, str);
            } catch (IllegalArgumentException unused) {
                builder = null;
            }
            httpUrlE = builder != null ? builder.e() : null;
            if (httpUrlE == null) {
                StringBuilder sb = new StringBuilder("Malformed URL. Base: ");
                sb.append(httpUrl);
                g8a.o(sb, ", Relative: ", xs9Var.c);
                return null;
            }
        }
        RequestBody ws9Var = xs9Var.k;
        if (ws9Var == null) {
            FormBody.Builder builder3 = xs9Var.j;
            if (builder3 != null) {
                ws9Var = new FormBody(builder3.a, builder3.b);
            } else {
                MultipartBody.Builder builder4 = xs9Var.i;
                if (builder4 != null) {
                    ArrayList arrayList2 = builder4.c;
                    if (arrayList2.isEmpty()) {
                        oq3.j("Multipart body must have at least one part.");
                        return null;
                    }
                    ws9Var = new MultipartBody(builder4.a, builder4.b, _UtilJvmKt.j(arrayList2));
                } else if (xs9Var.h) {
                    int i2 = RequestBody.a;
                    _UtilCommonKt.a(0L, 0L, 0L);
                    ws9Var = new RequestBody$Companion$toRequestBody$3(0, null, new byte[0]);
                }
            }
        }
        MediaType mediaType = xs9Var.g;
        Headers.Builder builder5 = xs9Var.f;
        if (mediaType != null) {
            if (ws9Var != null) {
                ws9Var = new ws9(ws9Var, mediaType);
            } else {
                builder5.a("Content-Type", mediaType.a);
            }
        }
        Request.Builder builder6 = xs9Var.e;
        builder6.a = httpUrlE;
        builder5.getClass();
        builder6.c = _HeadersCommonKt.d(_HeadersCommonKt.b(builder5));
        builder6.b(xs9Var.a, ws9Var);
        builder6.e = builder6.e.b(yo9.a(dh6.class), new dh6(ft9Var.a, this.b, ft9Var.b, arrayList));
        return this.d.a(new Request(builder6));
    }

    @Override // defpackage.x61
    public final zu9 c() {
        Call callD;
        synchronized (this) {
            if (this.Y) {
                throw new IllegalStateException("Already executed.");
            }
            this.Y = true;
            callD = d();
        }
        if (this.f) {
            callD.cancel();
        }
        return e(callD.c());
    }

    @Override // defpackage.x61
    public final void cancel() {
        Call call;
        this.f = true;
        synchronized (this) {
            call = this.g;
        }
        if (call != null) {
            call.cancel();
        }
    }

    @Override // defpackage.x61
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public final x61 mo2clone() {
        return new ci8(this.a, this.b, this.c, this.d, this.e);
    }

    public final Call d() throws IOException {
        Call call = this.g;
        if (call != null) {
            return call;
        }
        Throwable th = this.X;
        if (th != null) {
            if (th instanceof IOException) {
                throw ((IOException) th);
            }
            if (th instanceof RuntimeException) {
                throw ((RuntimeException) th);
            }
            throw ((Error) th);
        }
        try {
            Call callB = b();
            this.g = callB;
            return callB;
        } catch (IOException | Error | RuntimeException e) {
            lof.p(e);
            this.X = e;
            throw e;
        }
    }

    public final zu9 e(Response response) throws IOException {
        ResponseBody responseBody = response.g;
        Response.Builder builderC = response.c();
        builderC.g = new bi8(responseBody.f(), responseBody.c());
        Response responseA = builderC.a();
        boolean z = responseA.D1;
        int i = responseA.d;
        if (i < 200 || i >= 300) {
            try {
                z11 z11Var = new z11();
                responseBody.m0().F(z11Var);
                ResponseBody$Companion$asResponseBody$1 responseBody$Companion$asResponseBody$1 = new ResponseBody$Companion$asResponseBody$1(responseBody.f(), responseBody.c(), z11Var);
                if (z) {
                    throw new IllegalArgumentException("rawResponse should not be successful response");
                }
                zu9 zu9Var = new zu9(responseA, null, responseBody$Companion$asResponseBody$1);
                responseBody.close();
                return zu9Var;
            } catch (Throwable th) {
                responseBody.close();
                throw th;
            }
        }
        if (i == 204 || i == 205) {
            responseBody.close();
            if (z) {
                return new zu9(responseA, null, null);
            }
            oq3.n("rawResponse must be successful response");
            return null;
        }
        ai8 ai8Var = new ai8(responseBody);
        try {
            Object objD = this.e.d(ai8Var);
            if (z) {
                return new zu9(responseA, objD, null);
            }
            throw new IllegalArgumentException("rawResponse must be successful response");
        } catch (RuntimeException e) {
            IOException iOException = ai8Var.d;
            if (iOException == null) {
                throw e;
            }
            throw iOException;
        }
    }

    @Override // defpackage.x61
    public final boolean f() {
        boolean z = true;
        if (this.f) {
            return true;
        }
        synchronized (this) {
            try {
                Call call = this.g;
                if (call == null || !call.f()) {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    @Override // defpackage.x61
    public final void p(l91 l91Var) {
        Call call;
        Throwable th;
        synchronized (this) {
            try {
                if (this.Y) {
                    throw new IllegalStateException("Already executed.");
                }
                this.Y = true;
                call = this.g;
                th = this.X;
                if (call == null && th == null) {
                    try {
                        Call callB = b();
                        this.g = callB;
                        call = callB;
                    } catch (Throwable th2) {
                        th = th2;
                        lof.p(th);
                        this.X = th;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (th != null) {
            l91Var.f(this, th);
            return;
        }
        if (this.f) {
            call.cancel();
        }
        call.l(new n08(this, l91Var, false, 7));
    }

    public final Object clone() {
        return new ci8(this.a, this.b, this.c, this.d, this.e);
    }
}
