package defpackage;

import java.util.UUID;
import kotlin.jvm.functions.Function1;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RealInterceptorChain;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class h30 implements Interceptor {
    public static final h30 a = new h30();

    /* JADX WARN: Code duplicated, block: B:15:0x0048  */
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        String strConcat;
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Request request = realInterceptorChain.e;
        g30 g30Var = (g30) request.b(g30.class);
        if (g30Var != null) {
            String str = g30Var.b;
            if (rg6.d(request.c.a("Authorization"), g30Var.a)) {
                ij7 ij7Var = g30Var.c;
                String str2 = request.b;
                HttpUrl httpUrl = request.a;
                httpUrl.getClass();
                String strB = httpUrl.b();
                String strD = httpUrl.d();
                if (strD == null) {
                    strConcat = "";
                } else {
                    if (strD.length() <= 0) {
                        strD = null;
                    }
                    if (strD != null) {
                        strConcat = "?".concat(strD);
                    } else {
                        strConcat = "";
                    }
                }
                String strConcat2 = strB.concat(strConcat);
                Function1 function1 = ij7Var.a;
                String str3 = ij7Var.b;
                String str4 = ij7Var.c;
                str2.getClass();
                str.getClass();
                String string = UUID.randomUUID().toString();
                string.getClass();
                String strQ = zob.q(string, "-", "");
                str3.getClass();
                str4.getClass();
                StringBuilder sb = new StringBuilder("pickle-app-request-v2\n");
                sb.append(str2);
                sb.append("\n");
                sb.append(strConcat2);
                qq6.o(sb, "\n", str3, "\n", str);
                sb.append("\n");
                sb.append(strQ);
                sb.append("\n");
                sb.append(str4);
                String str5 = (String) function1.invoke(zob.j(sb.toString()));
                StringBuilder sbO = ch0.o("v2:", strQ, ":", str4, ":");
                sbO.append(str5);
                String string2 = sbO.toString();
                Request.Builder builderA = request.a();
                builderA.a("X-Pickle-App-Signature", string2);
                builderA.a("X-Pickle-Content-SHA256", str);
                return realInterceptorChain.b(new Request(builderA));
            }
        }
        return realInterceptorChain.b(request);
    }
}
