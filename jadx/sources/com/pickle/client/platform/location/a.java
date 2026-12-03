package com.pickle.client.platform.location;

import com.pickle.client.protocol.account.AccountApiRequestError;
import defpackage.ah7;
import defpackage.bh7;
import defpackage.bm1;
import defpackage.ch7;
import defpackage.cn4;
import defpackage.cp6;
import defpackage.dp6;
import defpackage.e6;
import defpackage.ep6;
import defpackage.hg7;
import defpackage.ip6;
import defpackage.jp6;
import defpackage.jq7;
import defpackage.kf3;
import defpackage.kp9;
import defpackage.kv2;
import defpackage.lh7;
import defpackage.lr8;
import defpackage.ma5;
import defpackage.mwc;
import defpackage.nh7;
import defpackage.oh7;
import defpackage.oq3;
import defpackage.p9f;
import defpackage.s6;
import defpackage.t8;
import defpackage.x40;
import defpackage.yg7;
import defpackage.zg7;
import defpackage.zh3;
import defpackage.zob;
import defpackage.zp;
import java.io.Serializable;
import java.security.GeneralSecurityException;
import java.security.ProviderException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final MediaType e;
    public static final Set f;
    public final e6 a;
    public final OkHttpClient b;
    public final zp c;
    public ma5 d;

    static {
        kp9 kp9Var = MediaType.d;
        e = MediaType.Companion.a("application/json");
        f = x40.O(new String[]{"invalid_token", "stale_activation"});
    }

    public a(e6 e6Var, OkHttpClient okHttpClient, zp zpVar) {
        e6Var.getClass();
        okHttpClient.getClass();
        this.a = e6Var;
        this.b = okHttpClient;
        this.c = zpVar;
        this.d = new bm1(10);
    }

    public static String a(byte[] bArr) {
        String strE;
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null) {
            return zob.i(bArr);
        }
        jp6 jp6VarH = jp6VarC.h("detail");
        if (jp6VarH != null && (strE = jp6VarH.e()) != null) {
            return strE;
        }
        jp6 jp6VarH2 = jp6VarC.h("error");
        String strE2 = jp6VarH2 != null ? jp6VarH2.e() : null;
        return strE2 == null ? "" : strE2;
    }

    public final String b() {
        String str;
        zp zpVar = this.c;
        synchronized (zpVar.d) {
            try {
                if (!zpVar.a) {
                    String strD = ((t8) zpVar.b).d("location.collection_token");
                    String strI = null;
                    if (strD != null) {
                        try {
                            byte[] bArrDecode = Base64.getDecoder().decode(strD);
                            if (bArrDecode.length > 12) {
                                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                                cipher.init(2, p9f.i(), new GCMParameterSpec(128, bArrDecode, 0, 12));
                                byte[] bArrDoFinal = cipher.doFinal(bArrDecode, 12, bArrDecode.length - 12);
                                bArrDoFinal.getClass();
                                strI = zob.i(bArrDoFinal);
                            }
                        } catch (IllegalArgumentException | GeneralSecurityException | ProviderException unused) {
                        }
                    }
                    zpVar.e = strI;
                    zpVar.a = true;
                }
                str = (String) zpVar.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object c(kf3 kf3Var, String str, boolean z) throws LocationHttpClientError.Rejected, LocationHttpClientError.Transport, LocationHttpClientError.NoCredentials {
        zg7 zg7Var;
        a aVar;
        Boolean boolF;
        if (kf3Var instanceof zg7) {
            zg7Var = (zg7) kf3Var;
            int i = zg7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                zg7Var.c = i - Integer.MIN_VALUE;
            } else {
                zg7Var = new zg7(this, kf3Var);
            }
        } else {
            zg7Var = new zg7(this, kf3Var);
        }
        zg7 zg7Var2 = zg7Var;
        Object objF = zg7Var2.a;
        int i2 = zg7Var2.c;
        if (i2 == 0) {
            mwc.g(objF);
            Map mapG = jq7.g(new lr8("enabled", new dp6(z)), new lr8("device_id", new ip6(str)));
            this.a.getClass();
            byte[] bArrA = e6.a(mapG);
            zg7Var2.c = 1;
            aVar = this;
            objF = aVar.f("PUT", "api/device/location/settings", bArrA, false, zg7Var2);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objF);
            aVar = this;
        }
        yg7 yg7Var = (yg7) objF;
        int i3 = yg7Var.b;
        byte[] bArr = yg7Var.a;
        if (200 > i3 || i3 >= 300) {
            throw new LocationHttpClientError.Rejected(yg7Var.b, a(bArr));
        }
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null) {
            throw LocationHttpClientError.Transport.a;
        }
        jp6 jp6VarH = jp6VarC.h("enabled");
        if (jp6VarH == null || (boolF = jp6VarH.f()) == null) {
            throw LocationHttpClientError.Transport.a;
        }
        boolean zBooleanValue = boolF.booleanValue();
        jp6 jp6VarH2 = jp6VarC.h("collection_token");
        String strE = jp6VarH2 != null ? jp6VarH2.e() : null;
        zp zpVar = aVar.c;
        if (!zBooleanValue || strE == null) {
            zpVar.c();
            return boolF;
        }
        zpVar.g(strE);
        return boolF;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object d(String str, kf3 kf3Var) throws LocationHttpClientError.Rejected, LocationHttpClientError.Transport, LocationHttpClientError.NoCredentials {
        ah7 ah7Var;
        a aVar;
        jp6 jp6VarH;
        String strE;
        if (kf3Var instanceof ah7) {
            ah7Var = (ah7) kf3Var;
            int i = ah7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ah7Var.c = i - Integer.MIN_VALUE;
            } else {
                ah7Var = new ah7(this, kf3Var);
            }
        } else {
            ah7Var = new ah7(this, kf3Var);
        }
        ah7 ah7Var2 = ah7Var;
        Object objF = ah7Var2.a;
        int i2 = ah7Var2.c;
        if (i2 == 0) {
            mwc.g(objF);
            Map mapSingletonMap = Collections.singletonMap("device_id", new ip6(str));
            mapSingletonMap.getClass();
            this.a.getClass();
            byte[] bArrA = e6.a(mapSingletonMap);
            ah7Var2.c = 1;
            aVar = this;
            objF = aVar.f("POST", "api/device/location/token", bArrA, false, ah7Var2);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objF);
            aVar = this;
        }
        yg7 yg7Var = (yg7) objF;
        int i3 = yg7Var.b;
        byte[] bArr = yg7Var.a;
        if (i3 == 409) {
            return Boolean.FALSE;
        }
        if (200 > i3 || i3 >= 300) {
            throw new LocationHttpClientError.Rejected(yg7Var.b, a(bArr));
        }
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null || (jp6VarH = jp6VarC.h("collection_token")) == null || (strE = jp6VarH.e()) == null) {
            throw LocationHttpClientError.Transport.a;
        }
        aVar.c.g(strE);
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(kf3 kf3Var, String str, List list) throws LocationHttpClientError.Rejected, LocationHttpClientError.TokenRejected, LocationHttpClientError.Transport, LocationHttpClientError.NoCredentials {
        bh7 bh7Var;
        jp6 jp6VarH;
        List<jp6> listB;
        String strE;
        Boolean boolF;
        if (kf3Var instanceof bh7) {
            bh7Var = (bh7) kf3Var;
            int i = bh7Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bh7Var.c = i - Integer.MIN_VALUE;
            } else {
                bh7Var = new bh7(this, kf3Var);
            }
        } else {
            bh7Var = new bh7(this, kf3Var);
        }
        bh7 bh7Var2 = bh7Var;
        Object objF = bh7Var2.a;
        int i2 = bh7Var2.c;
        if (i2 == 0) {
            mwc.g(objF);
            lr8 lr8Var = new lr8("device_id", new ip6(str));
            ArrayList arrayList = new ArrayList(kv2.d(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((lh7) it.next()).a());
            }
            Map mapG = jq7.g(lr8Var, new lr8("observations", new cp6(arrayList)));
            this.a.getClass();
            byte[] bArrA = e6.a(mapG);
            bh7Var2.c = 1;
            objF = f("POST", "api/device/location", bArrA, true, bh7Var2);
            Object obj = zh3.a;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objF);
        }
        yg7 yg7Var = (yg7) objF;
        int i3 = yg7Var.b;
        byte[] bArr = yg7Var.a;
        if (200 > i3 || i3 >= 300) {
            String strA = a(bArr);
            if (i3 == 401 && yg7Var.c && f.contains(strA)) {
                throw new LocationHttpClientError.TokenRejected(strA);
            }
            throw new LocationHttpClientError.Rejected(i3, strA);
        }
        jp6.Companion.getClass();
        jp6 jp6VarC = ep6.c(bArr);
        if (jp6VarC == null || (jp6VarH = jp6VarC.h("results")) == null || (listB = jp6VarH.b()) == null) {
            throw LocationHttpClientError.Transport.a;
        }
        ArrayList arrayList2 = new ArrayList(kv2.d(listB, 10));
        for (jp6 jp6Var : listB) {
            jp6 jp6VarH2 = jp6Var.h("observation_id");
            if (jp6VarH2 == null || (strE = jp6VarH2.e()) == null) {
                strE = "";
            }
            jp6 jp6VarH3 = jp6Var.h("accepted");
            boolean zBooleanValue = (jp6VarH3 == null || (boolF = jp6VarH3.f()) == null) ? false : boolF.booleanValue();
            jp6 jp6VarH4 = jp6Var.h("reason");
            arrayList2.add(new oh7(strE, jp6VarH4 != null ? jp6VarH4.e() : null, zBooleanValue));
        }
        return new nh7(arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    public final Object f(String str, String str2, byte[] bArr, boolean z, kf3 kf3Var) throws LocationHttpClientError.NoCredentials, LocationHttpClientError.Transport {
        ch7 ch7Var;
        zh3 zh3Var;
        Object obj;
        boolean z2;
        Object objC;
        if (kf3Var instanceof ch7) {
            ch7Var = (ch7) kf3Var;
            int i = ch7Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ch7Var.d = i - Integer.MIN_VALUE;
            } else {
                ch7Var = new ch7(this, kf3Var);
            }
        } else {
            ch7Var = new ch7(this, kf3Var);
        }
        ch7 ch7Var2 = ch7Var;
        Object obj2 = ch7Var2.b;
        int i2 = ch7Var2.d;
        int i3 = 1;
        zh3 zh3Var2 = zh3.a;
        try {
            try {
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj2);
                        return new yg7(200, false, (byte[]) obj2);
                    }
                    if (i2 == 2) {
                        z2 = ch7Var2.a;
                        mwc.g(obj2);
                        obj = obj2;
                        zh3Var = zh3Var2;
                        hg7 hg7Var = new hg7(i3);
                        ch7Var2.a = z2;
                        ch7Var2.d = 3;
                        objC = s6.c((Response) obj, hg7Var, ch7Var2);
                        if (objC != zh3Var) {
                            obj2 = objC;
                        }
                        return zh3Var;
                    }
                    if (i2 != 3) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj2);
                    return (yg7) obj2;
                }
                mwc.g(obj2);
                boolean zBooleanValue = ((Boolean) this.d.invoke()).booleanValue();
                cn4 cn4Var = cn4.a;
                e6 e6Var = this.a;
                if (zBooleanValue) {
                    List list = e6.e;
                    HttpUrl httpUrlH = e6Var.h(str2, cn4Var);
                    ch7Var2.a = z;
                    ch7Var2.d = 1;
                    zh3Var = zh3Var2;
                    Serializable serializableF = e6.f(e6Var, str, httpUrlH, bArr, null, ch7Var2, 8);
                    if (serializableF != zh3Var) {
                        obj2 = serializableF;
                        return new yg7(200, false, (byte[]) obj2);
                    }
                } else {
                    zh3Var = zh3Var2;
                    String strB = z ? b() : null;
                    if (strB == null) {
                        throw LocationHttpClientError.NoCredentials.a;
                    }
                    Request.Builder builder = new Request.Builder();
                    List list2 = e6.e;
                    builder.a = e6Var.h(str2, cn4Var);
                    int i4 = RequestBody.a;
                    builder.b(str, RequestBody.Companion.a(6, e, bArr));
                    Request request = new Request(builder);
                    OkHttpClient okHttpClient = this.b;
                    String strConcat = "Bearer ".concat(strB);
                    ch7Var2.a = z;
                    ch7Var2.d = 2;
                    Object objH = s6.h(e6Var.b, okHttpClient, request, strConcat, null, null, ch7Var2);
                    ch7Var2 = ch7Var2;
                    if (objH != zh3Var) {
                        obj = objH;
                        z2 = z;
                        hg7 hg7Var2 = new hg7(i3);
                        ch7Var2.a = z2;
                        ch7Var2.d = 3;
                        objC = s6.c((Response) obj, hg7Var2, ch7Var2);
                        if (objC != zh3Var) {
                            obj2 = objC;
                            return (yg7) obj2;
                        }
                    }
                }
                return zh3Var;
            } catch (AccountApiRequestError e2) {
                Integer num = e2.b;
                if (num != null) {
                    return new yg7(num.intValue(), false, zob.j(e2.a));
                }
                throw LocationHttpClientError.Transport.a;
            }
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            throw LocationHttpClientError.Transport.a;
        }
    }
}
