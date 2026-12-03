package com.pickle.client.platform.audio;

import android.net.Uri;
import defpackage.a4f;
import defpackage.am9;
import defpackage.anf;
import defpackage.bk7;
import defpackage.cf3;
import defpackage.clb;
import defpackage.cn4;
import defpackage.d70;
import defpackage.fn4;
import defpackage.fv3;
import defpackage.hp6;
import defpackage.ip6;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.jv2;
import defpackage.kf3;
import defpackage.kv2;
import defpackage.l21;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.o1;
import defpackage.oh3;
import defpackage.oq3;
import defpackage.p1;
import defpackage.q84;
import defpackage.qj1;
import defpackage.rg6;
import defpackage.s6;
import defpackage.ut3;
import defpackage.v6;
import defpackage.vr0;
import defpackage.vve;
import defpackage.wr0;
import defpackage.wy;
import defpackage.wye;
import defpackage.xh3;
import defpackage.xr0;
import defpackage.z63;
import defpackage.zh1;
import defpackage.zh3;
import defpackage.zr0;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final Uri n;
    public final HttpUrl a;
    public final File b;
    public final wy c;
    public final zh1 d;
    public final xh3 e;
    public final OkHttpClient f;
    public final v6 g;
    public final clb h;
    public final am9 i;
    public z63 j;
    public final HashMap k;
    public final l21 l;
    public final oh3 m;

    static {
        Uri uri = Uri.parse("asset:///bgm/default.mp3");
        uri.getClass();
        n = uri;
    }

    public a(HttpUrl httpUrl, File file, wy wyVar, zh1 zh1Var, cf3 cf3Var, OkHttpClient okHttpClient, bk7 bk7Var) {
        httpUrl.getClass();
        zh1Var.getClass();
        cf3Var.getClass();
        okHttpClient.getClass();
        this.a = httpUrl;
        this.b = file;
        this.c = wyVar;
        this.d = zh1Var;
        this.e = cf3Var;
        this.f = okHttpClient;
        this.g = bk7Var;
        fn4 fn4Var = fn4.a;
        cn4 cn4Var = cn4.a;
        clb clbVarA = anf.a(new xr0(false, cn4Var, cn4Var, fn4Var));
        this.h = clbVarA;
        this.i = qj1.c(clbVarA);
        this.k = new HashMap();
        jf3 jf3Var = null;
        this.l = a4f.a(-1, null, null, 6);
        fv3 fv3Var = q84.a;
        ut3 ut3Var = ut3.c;
        this.m = ut3Var.t(1);
        wye.e(cf3Var, null, null, new p1(this, jf3Var, 14), 3);
        wye.e(cf3Var, ut3Var, null, new p1(this, jf3Var, 15), 2);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6381. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object a(java.lang.String r24, java.lang.String r25, defpackage.kf3 r26) {
        /*
            Method dump skipped, instruction units count: 638
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.platform.audio.a.a(java.lang.String, java.lang.String, kf3):java.lang.Object");
    }

    public final Map b() {
        return ((xr0) this.h.getValue()).b;
    }

    public final Uri c(String str, String str2) {
        str.getClass();
        if (str.equals("default")) {
            return n;
        }
        wr0 wr0Var = (wr0) b().get(str);
        if (wr0Var == null) {
            return null;
        }
        if (str2 == null || rg6.d(wr0Var.a, str2)) {
            return Uri.fromFile(new File(this.b, wr0Var.b));
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x015b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0169 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:16:0x0043, B:67:0x0161, B:69:0x0169, B:70:0x016b, B:72:0x0182, B:74:0x0193, B:76:0x019f, B:78:0x01a6, B:79:0x01a9, B:73:0x018a, B:82:0x01b4, B:83:0x01b6, B:48:0x010e, B:51:0x0115, B:52:0x0117, B:55:0x012f, B:57:0x0133), top: B:98:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0182 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:16:0x0043, B:67:0x0161, B:69:0x0169, B:70:0x016b, B:72:0x0182, B:74:0x0193, B:76:0x019f, B:78:0x01a6, B:79:0x01a9, B:73:0x018a, B:82:0x01b4, B:83:0x01b6, B:48:0x010e, B:51:0x0115, B:52:0x0117, B:55:0x012f, B:57:0x0133), top: B:98:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:73:0x018a A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:16:0x0043, B:67:0x0161, B:69:0x0169, B:70:0x016b, B:72:0x0182, B:74:0x0193, B:76:0x019f, B:78:0x01a6, B:79:0x01a9, B:73:0x018a, B:82:0x01b4, B:83:0x01b6, B:48:0x010e, B:51:0x0115, B:52:0x0117, B:55:0x012f, B:57:0x0133), top: B:98:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a6 A[Catch: all -> 0x0048, TryCatch #2 {all -> 0x0048, blocks: (B:16:0x0043, B:67:0x0161, B:69:0x0169, B:70:0x016b, B:72:0x0182, B:74:0x0193, B:76:0x019f, B:78:0x01a6, B:79:0x01a9, B:73:0x018a, B:82:0x01b4, B:83:0x01b6, B:48:0x010e, B:51:0x0115, B:52:0x0117, B:55:0x012f, B:57:0x0133), top: B:98:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:82:0x01b4 A[Catch: all -> 0x0048, TRY_ENTER, TryCatch #2 {all -> 0x0048, blocks: (B:16:0x0043, B:67:0x0161, B:69:0x0169, B:70:0x016b, B:72:0x0182, B:74:0x0193, B:76:0x019f, B:78:0x01a6, B:79:0x01a9, B:73:0x018a, B:82:0x01b4, B:83:0x01b6, B:48:0x010e, B:51:0x0115, B:52:0x0117, B:55:0x012f, B:57:0x0133), top: B:98:0x002f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v3, types: [int] */
    public final Comparable d(String str, String str2, kf3 kf3Var) {
        zr0 zr0Var;
        Response response;
        String str3;
        String str4;
        String str5;
        String strA;
        File file;
        wr0 wr0Var;
        String str6;
        Object objG;
        File file2;
        String str7;
        String str8;
        File file3;
        String str9;
        String str10;
        clb clbVar;
        Object value;
        xr0 xr0Var;
        Map map;
        wr0 wr0Var2;
        Map mapSingletonMap;
        z63 z63Var;
        String str11 = str;
        String str12 = str2;
        if (kf3Var instanceof zr0) {
            zr0Var = (zr0) kf3Var;
            int i = zr0Var.Y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zr0Var.Y = i - Integer.MIN_VALUE;
            } else {
                zr0Var = new zr0(this, kf3Var);
            }
        } else {
            zr0Var = new zr0(this, kf3Var);
        }
        zr0 zr0Var2 = zr0Var;
        Object objB = zr0Var2.g;
        File file4 = zr0Var2.Y;
        zh3 zh3Var = zh3.a;
        try {
            try {
                if (file4 == 0) {
                    mwc.g(objB);
                    HttpUrl.Builder builderF = this.a.f();
                    builderF.c("api/bgm/audio", false);
                    builderF.d("track", str11);
                    HttpUrl httpUrlE = builderF.e();
                    Request.Builder builder = new Request.Builder();
                    builder.a = httpUrlE;
                    Request request = new Request(builder);
                    v6 v6Var = this.g;
                    if (v6Var != null) {
                        OkHttpClient okHttpClient = this.f;
                        zr0Var2.a = str11;
                        zr0Var2.b = str12;
                        zr0Var2.Y = 1;
                        objB = s6.g(0L, v6Var, zr0Var2, okHttpClient, request);
                        if (objB != zh3Var) {
                            response = (Response) objB;
                        }
                    } else {
                        String str13 = (String) this.c.invoke();
                        if (str13 == null) {
                            throw BgmLibraryStore$DownloadError.NoToken.a;
                        }
                        OkHttpClient okHttpClient2 = this.f;
                        Request.Builder builderA = request.a();
                        builderA.a("Authorization", "Bearer ".concat(str13));
                        Request request2 = new Request(builderA);
                        okHttpClient2.getClass();
                        RealCall realCall = new RealCall(okHttpClient2, request2, false);
                        zr0Var2.a = str11;
                        zr0Var2.b = str12;
                        zr0Var2.Y = 2;
                        objB = s6.b(realCall, zr0Var2);
                        if (objB != zh3Var) {
                            response = (Response) objB;
                        }
                    }
                    return zh3Var;
                }
                if (file4 == 1) {
                    String str14 = zr0Var2.b;
                    String str15 = zr0Var2.a;
                    mwc.g(objB);
                    str12 = str14;
                    str11 = str15;
                    response = (Response) objB;
                } else if (file4 == 2) {
                    String str16 = zr0Var2.b;
                    String str17 = zr0Var2.a;
                    mwc.g(objB);
                    str12 = str16;
                    str11 = str17;
                    response = (Response) objB;
                } else if (file4 == 3) {
                    str4 = zr0Var2.b;
                    String str18 = zr0Var2.a;
                    mwc.g(objB);
                    str3 = str18;
                    lr8 lr8Var = (lr8) objB;
                    file4 = (File) lr8Var.a;
                    str5 = (String) lr8Var.b;
                    if (str4 != null && !rg6.d(str5, str4)) {
                        throw BgmLibraryStore$DownloadError.HashMismatch.a;
                    }
                    try {
                        strA = vve.a(str3, str5);
                        file = new File(this.b, strA);
                        wr0Var = (wr0) b().get(str3);
                        if (wr0Var != null || (str10 = wr0Var.b) == null || str10.equals(strA)) {
                            str6 = null;
                        } else {
                            str6 = str10;
                        }
                        oh3 oh3Var = this.m;
                        try {
                            d70 d70Var = new d70(file, file4, str6, this, null, 1);
                            zr0Var2.a = str3;
                            zr0Var2.b = null;
                            zr0Var2.c = file4;
                            zr0Var2.d = str5;
                            zr0Var2.e = strA;
                            zr0Var2.f = file;
                            zr0Var2.Y = 4;
                            objG = wye.g(oh3Var, d70Var, zr0Var2);
                            if (objG != zh3Var) {
                                file2 = file4;
                                str7 = str3;
                                str8 = str5;
                                objB = objG;
                                file3 = file;
                                str9 = strA;
                            }
                            return zh3Var;
                        } catch (Throwable th) {
                            th = th;
                            file4 = file4;
                            file4.delete();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } else {
                    if (file4 != 4) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    file3 = zr0Var2.f;
                    str9 = zr0Var2.e;
                    str8 = zr0Var2.d;
                    File file5 = zr0Var2.c;
                    str7 = zr0Var2.a;
                    mwc.g(objB);
                    file2 = file5;
                }
                if (((Boolean) objB).booleanValue()) {
                    throw BgmLibraryStore$DownloadError.Storage.a;
                }
                clbVar = this.h;
                do {
                    value = clbVar.getValue();
                    xr0Var = (xr0) value;
                    map = xr0Var.b;
                    wr0Var2 = new wr0(str8, str9);
                    map.getClass();
                    if (map.isEmpty()) {
                        mapSingletonMap = Collections.singletonMap(str7, wr0Var2);
                        mapSingletonMap.getClass();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                        linkedHashMap.put(str7, wr0Var2);
                        mapSingletonMap = linkedHashMap;
                    }
                } while (!clbVar.a(value, xr0.a(xr0Var, mapSingletonMap, null, null, 13)));
                e();
                z63Var = this.j;
                if (z63Var != null) {
                    z63Var.invoke();
                }
                Uri uriFromFile = Uri.fromFile(file3);
                uriFromFile.getClass();
                file2.delete();
                return uriFromFile;
                o1 o1Var = new o1(12, this, str11);
                zr0Var2.a = str11;
                zr0Var2.b = str12;
                zr0Var2.Y = 3;
                objB = s6.c(response, o1Var, zr0Var2);
                if (objB != zh3Var) {
                    str3 = str11;
                    str4 = str12;
                    lr8 lr8Var2 = (lr8) objB;
                    file4 = (File) lr8Var2.a;
                    str5 = (String) lr8Var2.b;
                    if (str4 != null) {
                        throw BgmLibraryStore$DownloadError.HashMismatch.a;
                    }
                    strA = vve.a(str3, str5);
                    file = new File(this.b, strA);
                    wr0Var = (wr0) b().get(str3);
                    if (wr0Var != null) {
                        str6 = null;
                    } else {
                        str6 = null;
                    }
                    oh3 oh3Var2 = this.m;
                    d70 d70Var2 = new d70(file, file4, str6, this, null, 1);
                    zr0Var2.a = str3;
                    zr0Var2.b = null;
                    zr0Var2.c = file4;
                    zr0Var2.d = str5;
                    zr0Var2.e = strA;
                    zr0Var2.f = file;
                    zr0Var2.Y = 4;
                    objG = wye.g(oh3Var2, d70Var2, zr0Var2);
                    if (objG != zh3Var) {
                        file2 = file4;
                        str7 = str3;
                        str8 = str5;
                        objB = objG;
                        file3 = file;
                        str9 = strA;
                        if (((Boolean) objB).booleanValue()) {
                            throw BgmLibraryStore$DownloadError.Storage.a;
                        }
                        clbVar = this.h;
                        do {
                            value = clbVar.getValue();
                            xr0Var = (xr0) value;
                            map = xr0Var.b;
                            wr0Var2 = new wr0(str8, str9);
                            map.getClass();
                            if (map.isEmpty()) {
                                mapSingletonMap = Collections.singletonMap(str7, wr0Var2);
                                mapSingletonMap.getClass();
                            } else {
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap(map);
                                linkedHashMap2.put(str7, wr0Var2);
                                mapSingletonMap = linkedHashMap2;
                            }
                        } while (!clbVar.a(value, xr0.a(xr0Var, mapSingletonMap, null, null, 13)));
                        e();
                        z63Var = this.j;
                        if (z63Var != null) {
                            z63Var.invoke();
                        }
                        Uri uriFromFile2 = Uri.fromFile(file3);
                        uriFromFile2.getClass();
                        file2.delete();
                        return uriFromFile2;
                    }
                }
                return zh3Var;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (UnknownHostException unused) {
            throw BgmLibraryStore$DownloadError.Offline.a;
        } catch (IOException unused2) {
            throw BgmLibraryStore$DownloadError.Transport.a;
        }
    }

    public final void e() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : b().entrySet()) {
            String str = (String) entry.getKey();
            wr0 wr0Var = (wr0) entry.getValue();
            linkedHashMap.put(str, new hp6(jq7.g(new lr8("sha256", new ip6(wr0Var.a)), new lr8("file", new ip6(wr0Var.b)))));
        }
        this.l.m(new hp6(linkedHashMap).a());
    }

    public final ArrayList f() {
        Map mapB = b();
        List<String> listL0 = jv2.l0(mapB.keySet());
        ArrayList arrayList = new ArrayList(kv2.d(listL0, 10));
        for (String str : listL0) {
            arrayList.add(new vr0(str, ((wr0) jq7.e(str, mapB)).a));
        }
        return arrayList;
    }
}
