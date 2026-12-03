package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$1;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal._HeadersCommonKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class enc {
    public static final ud8 a(Response response) {
        q21 q21VarM0;
        int i = response.d;
        long j = response.z1;
        long j2 = response.A1;
        Headers headers = response.f;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<lr8> it = headers.iterator();
        while (true) {
            x2 x2Var = (x2) it;
            if (!x2Var.hasNext()) {
                break;
            }
            lr8 lr8Var = (lr8) x2Var.next();
            String str = (String) lr8Var.a;
            String str2 = (String) lr8Var.b;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(str2);
        }
        od8 od8Var = new od8(jq7.p(linkedHashMap));
        ResponseBody responseBody = response.g;
        return new ud8(i, j, j2, od8Var, (responseBody == null || (q21VarM0 = responseBody.m0()) == null) ? null : new ihb(q21VarM0), response);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX WARN: Code duplicated, block: B:26:0x008a A[LOOP:1: B:24:0x0084->B:26:0x008a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Request b(td8 td8Var, kf3 kf3Var) {
        bnc bncVar;
        Request.Builder builder;
        String str;
        Request.Builder builder2;
        td8 td8Var2;
        RequestBody$Companion$toRequestBody$1 requestBody$Companion$toRequestBody$1;
        Headers.Builder builder3;
        String str2;
        if (kf3Var instanceof bnc) {
            bncVar = (bnc) kf3Var;
            int i = bncVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                bncVar.b = i - Integer.MIN_VALUE;
            } else {
                bncVar = new bnc(kf3Var);
            }
        } else {
            bncVar = new bnc(kf3Var);
        }
        Object obj = bncVar.a;
        int i2 = bncVar.b;
        Request.Builder builder4 = null;
        if (i2 != 0) {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            e51 e51Var = (e51) obj;
            if (e51Var != null) {
                int i3 = RequestBody.a;
                requestBody$Companion$toRequestBody$1 = new RequestBody$Companion$toRequestBody$1(null, e51Var);
                td8Var2 = null;
                builder2 = null;
                str = null;
            } else {
                td8Var = null;
                builder = null;
                builder2 = null;
                str = null;
            }
            builder4.b(str, requestBody$Companion$toRequestBody$1);
            od8 od8Var = td8Var2.c;
            builder3 = new Headers.Builder();
            for (Map.Entry entry : od8Var.a.entrySet()) {
                str2 = (String) entry.getKey();
                for (String str3 : (List) entry.getValue()) {
                    str2.getClass();
                    str3.getClass();
                    _HeadersCommonKt.f(str2);
                    _HeadersCommonKt.a(builder3, str2, str3);
                }
            }
            Headers headersB = _HeadersCommonKt.b(builder3);
            builder2.getClass();
            builder2.c = _HeadersCommonKt.d(headersB);
            return new Request(builder2);
        }
        mwc.g(obj);
        builder = new Request.Builder();
        builder.c(td8Var.a);
        str = td8Var.b;
        builder2 = builder;
        Request.Builder builder5 = builder;
        td8Var2 = td8Var;
        requestBody$Companion$toRequestBody$1 = null;
        builder4 = builder5;
        builder4.b(str, requestBody$Companion$toRequestBody$1);
        od8 od8Var2 = td8Var2.c;
        builder3 = new Headers.Builder();
        while (r5.hasNext()) {
            str2 = (String) entry.getKey();
            while (r1.hasNext()) {
                str2.getClass();
                str3.getClass();
                _HeadersCommonKt.f(str2);
                _HeadersCommonKt.a(builder3, str2, str3);
            }
        }
        Headers headersB2 = _HeadersCommonKt.b(builder3);
        builder2.getClass();
        builder2.c = _HeadersCommonKt.d(headersB2);
        return new Request(builder2);
    }
}
