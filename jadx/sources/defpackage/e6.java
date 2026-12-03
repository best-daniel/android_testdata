package defpackage;

import com.pickle.client.protocol.account.AccountApiRequestError;
import java.io.Serializable;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$3;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class e6 {
    public static final List e = kv2.n(Double.valueOf(1.0d), Double.valueOf(2.0d), Double.valueOf(4.0d), Double.valueOf(8.0d));
    public static final Set f = x40.O(new String[]{"POST", "PUT", "PATCH"});
    public final HttpUrl a;
    public final bk7 b;
    public final d6 c;
    public Function1 d;

    public e6(HttpUrl httpUrl, bk7 bk7Var) {
        httpUrl.getClass();
        this.a = httpUrl;
        this.b = bk7Var;
        this.c = new d6(2, null, 0);
    }

    public static byte[] a(Map map) {
        map.getClass();
        return new hp6(map).a();
    }

    public static /* synthetic */ Object d(e6 e6Var, String str, HttpUrl httpUrl, byte[] bArr, Map map, Double d, kf3 kf3Var, int i) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        if ((i & 8) != 0) {
            map = cn4.a;
        }
        if ((i & 16) != 0) {
            d = null;
        }
        return e6Var.c(str, httpUrl, bArr, map, d, kf3Var);
    }

    public static /* synthetic */ Serializable f(e6 e6Var, String str, HttpUrl httpUrl, byte[] bArr, LinkedHashMap linkedHashMap, kf3 kf3Var, int i) {
        if ((i & 4) != 0) {
            bArr = null;
        }
        byte[] bArr2 = bArr;
        Map map = linkedHashMap;
        if ((i & 8) != 0) {
            map = cn4.a;
        }
        return e6Var.e(str, httpUrl, bArr2, map, kf3Var);
    }

    public final Object b(int i, kf3 kf3Var, String str) {
        Function1 function1;
        wx3 wx3Var;
        Object objAwait;
        if (200 <= i && i < 300 && str != null) {
            int i2 = 0;
            List listX = sob.X(str, new char[]{','}, 6);
            ArrayList arrayList = new ArrayList(kv2.d(listX, 10));
            Iterator it = listX.iterator();
            while (it.hasNext()) {
                arrayList.add(sob.k0((String) it.next()).toString());
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                if (((String) obj).length() > 0) {
                    arrayList2.add(obj);
                }
            }
            if (!arrayList2.isEmpty() && (function1 = this.d) != null && (wx3Var = (wx3) function1.invoke(arrayList2)) != null && (objAwait = wx3Var.await(kf3Var)) == zh3.a) {
                return objAwait;
            }
        }
        return iic.a;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object c(String str, HttpUrl httpUrl, byte[] bArr, Map map, Double d, kf3 kf3Var) throws AccountApiRequestError {
        a6 a6Var;
        RequestBody$Companion$toRequestBody$3 requestBody$Companion$toRequestBody$3A;
        OkHttpClient okHttpClient;
        z5 z5Var;
        int i;
        String strA;
        if (kf3Var instanceof a6) {
            a6Var = (a6) kf3Var;
            int i2 = a6Var.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a6Var.d = i2 - Integer.MIN_VALUE;
            } else {
                a6Var = new a6(this, kf3Var);
            }
        } else {
            a6Var = new a6(this, kf3Var);
        }
        Object objF = a6Var.b;
        int i3 = a6Var.d;
        int i4 = 0;
        Object obj = zh3.a;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    mwc.g(objF);
                } else {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            oq3.j("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z5 z5Var2 = a6Var.a;
                        mwc.g(objF);
                        return z5Var2;
                    }
                    mwc.g(objF);
                }
                z5Var = (z5) objF;
                i = z5Var.a;
                strA = z5Var.b.a("Screen-Data-Changed");
                a6Var.a = z5Var;
                a6Var.d = 3;
                if (b(i, a6Var, strA) != obj) {
                    return obj;
                }
                return z5Var;
            }
            mwc.g(objF);
            Request.Builder builder = new Request.Builder();
            httpUrl.getClass();
            builder.a = httpUrl;
            for (Map.Entry entry : map.entrySet()) {
                builder.a((String) entry.getKey(), (String) entry.getValue());
            }
            kp9 kp9Var = MediaType.d;
            String str2 = (String) map.get("Content-Type");
            if (str2 == null) {
                str2 = "application/json";
            }
            MediaType mediaTypeA = MediaType.Companion.a(str2);
            if (bArr != null) {
                int i5 = RequestBody.a;
                requestBody$Companion$toRequestBody$3A = RequestBody.Companion.a(6, mediaTypeA, bArr);
            } else if (f.contains(str)) {
                int i6 = RequestBody.a;
                requestBody$Companion$toRequestBody$3A = RequestBody.Companion.a(6, mediaTypeA, new byte[0]);
            } else {
                requestBody$Companion$toRequestBody$3A = null;
            }
            builder.b(str, requestBody$Companion$toRequestBody$3A);
            xze.o(a6Var.getContext());
            bk7 bk7Var = this.b;
            if (d != null) {
                double dDoubleValue = d.doubleValue();
                OkHttpClient.Builder builderC = bk7Var.f.c();
                Duration durationOfMillis = Duration.ofMillis((long) (dDoubleValue * 1000.0d));
                durationOfMillis.getClass();
                builderC.c(durationOfMillis);
                okHttpClient = new OkHttpClient(builderC);
            } else {
                okHttpClient = null;
            }
            Request request = new Request(builder);
            a6Var.a = null;
            a6Var.d = 1;
            objF = s6.f(bk7Var, request, okHttpClient, a6Var, 4);
            if (objF == obj) {
            }
            return obj;
            y5 y5Var = new y5(i4);
            a6Var.a = null;
            a6Var.d = 2;
            objF = s6.c((Response) objF, y5Var, a6Var);
            if (objF != obj) {
                z5Var = (z5) objF;
                i = z5Var.a;
                strA = z5Var.b.a("Screen-Data-Changed");
                a6Var.a = z5Var;
                a6Var.d = 3;
                if (b(i, a6Var, strA) != obj) {
                    return z5Var;
                }
            }
            return obj;
        } catch (AccountApiRequestError e2) {
            throw e2;
        } catch (Exception unused) {
            throw new AccountApiRequestError("transport", null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r10v1, types: [byte[], java.io.Serializable] */
    public final Serializable e(String str, HttpUrl httpUrl, byte[] bArr, Map map, kf3 kf3Var) throws AccountApiRequestError {
        b6 b6Var;
        if (kf3Var instanceof b6) {
            b6Var = (b6) kf3Var;
            int i = b6Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                b6Var.c = i - Integer.MIN_VALUE;
            } else {
                b6Var = new b6(this, kf3Var);
            }
        } else {
            b6Var = new b6(this, kf3Var);
        }
        b6 b6Var2 = b6Var;
        Object objD = b6Var2.a;
        int i2 = b6Var2.c;
        if (i2 == 0) {
            mwc.g(objD);
            b6Var2.c = 1;
            objD = d(this, str, httpUrl, bArr, map, null, b6Var2, 16);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        z5 z5Var = (z5) objD;
        int i3 = z5Var.a;
        ?? r10 = z5Var.c;
        if (200 > i3 || i3 >= 300) {
            throw e50.c(r10, i3);
        }
        return r10;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(3:(1:(3:12|13|35)(2:14|15))(4:16|40|17|18)|28|(2:30|(1:32)(1:36))(1:37))(1:21)|38|22|(1:34)(1:25)) */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0072, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        r5 = r6;
        r6 = r2;
        r2 = r5;
        r5 = r3;
        r3 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00bc, code lost:
    
        if (r18.c.invoke(r0, r2) == r10) goto L34;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00bc -> B:13:0x0035). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object g(java.lang.String r19, okhttp3.HttpUrl r20, byte[] r21, defpackage.kf3 r22) throws com.pickle.client.protocol.account.AccountApiRequestError {
        /*
            r18 = this;
            r1 = r18
            r0 = r22
            boolean r2 = r0 instanceof defpackage.c6
            if (r2 == 0) goto L17
            r2 = r0
            c6 r2 = (defpackage.c6) r2
            int r3 = r2.g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.g = r3
            goto L1c
        L17:
            c6 r2 = new c6
            r2.<init>(r1, r0)
        L1c:
            java.lang.Object r0 = r2.e
            int r3 = r2.g
            r8 = 2
            r9 = 1
            zh3 r10 = defpackage.zh3.a
            if (r3 == 0) goto L51
            if (r3 == r9) goto L43
            if (r3 != r8) goto L3c
            int r3 = r2.d
            byte[] r4 = r2.c
            okhttp3.HttpUrl r5 = r2.b
            java.lang.String r6 = r2.a
            defpackage.mwc.g(r0)
        L35:
            r17 = r6
            r6 = r2
            r2 = r17
            goto Lbf
        L3c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r0)
            r0 = 0
            return r0
        L43:
            int r3 = r2.d
            byte[] r4 = r2.c
            okhttp3.HttpUrl r5 = r2.b
            java.lang.String r6 = r2.a
            defpackage.mwc.g(r0)     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L4f
            return r0
        L4f:
            r0 = move-exception
            goto L78
        L51:
            defpackage.mwc.g(r0)
            r0 = 0
            r3 = r20
            r4 = r21
            r11 = r0
            r6 = r2
            r2 = r19
        L5d:
            r6.a = r2     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            r6.b = r3     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            r6.c = r4     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            r6.d = r11     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            r6.g = r9     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            r5 = 0
            r7 = 8
            java.io.Serializable r0 = f(r1, r2, r3, r4, r5, r6, r7)     // Catch: com.pickle.client.protocol.account.AccountApiRequestError -> L72
            if (r0 != r10) goto L71
            goto Lbe
        L71:
            return r0
        L72:
            r0 = move-exception
            r5 = r6
            r6 = r2
            r2 = r5
            r5 = r3
            r3 = r11
        L78:
            java.lang.String r7 = r0.a
            java.lang.String r11 = "core_starting"
            boolean r7 = defpackage.rg6.d(r7, r11)
            if (r7 == 0) goto Lc4
            java.util.List r7 = defpackage.e6.e
            int r11 = r7.size()
            if (r3 >= r11) goto Lc3
            java.lang.Object r0 = r7.get(r3)
            java.lang.Number r0 = (java.lang.Number) r0
            double r11 = r0.doubleValue()
            il9 r0 = defpackage.jl9.a
            double r13 = r0.c()
            r15 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r13 = r13 * r15
            r15 = 4605380978949069210(0x3fe999999999999a, double:0.8)
            double r13 = r13 + r15
            double r13 = r13 * r11
            java.lang.Double r0 = new java.lang.Double
            r0.<init>(r13)
            r2.a = r6
            r2.b = r5
            r2.c = r4
            r2.d = r3
            r2.g = r8
            d6 r7 = r1.c
            java.lang.Object r0 = r7.invoke(r0, r2)
            if (r0 != r10) goto L35
        Lbe:
            return r10
        Lbf:
            int r11 = r3 + 1
            r3 = r5
            goto L5d
        Lc3:
            throw r0
        Lc4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e6.g(java.lang.String, okhttp3.HttpUrl, byte[], kf3):java.lang.Object");
    }

    public final HttpUrl h(String str, Map map) {
        str.getClass();
        map.getClass();
        HttpUrl.Builder builderF = this.a.f();
        builderF.b(sob.n0(str, '/'));
        for (Map.Entry entry : map.entrySet()) {
            builderF.d((String) entry.getKey(), (String) entry.getValue());
        }
        return builderF.e();
    }
}
