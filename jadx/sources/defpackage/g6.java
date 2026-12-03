package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Log;
import android.view.textclassifier.TextClassificationContext;
import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import com.pickle.client.platform.audio.a;
import io.jsonwebtoken.JwtParser;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import okhttp3.CacheControl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.connection.RealCall;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g6 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6(jf3 jf3Var, dy3 dy3Var) {
        super(2, jf3Var);
        this.a = 14;
        this.b = dy3Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 0:
                return new g6((Request) obj2, jf3Var, 0);
            case 1:
                return new g6((n8) obj2, jf3Var, 1);
            case 2:
                return new g6((b00) obj2, jf3Var, 2);
            case 3:
                return new g6((r90) obj2, jf3Var, 3);
            case 4:
                return new g6((ea0) obj2, jf3Var, 4);
            case 5:
                return new g6((ec0) obj2, jf3Var, 5);
            case 6:
                return new g6((x9c) obj2, jf3Var, 6);
            case 7:
                return new g6((a) obj2, jf3Var, 7);
            case 8:
                return new g6((tk1) obj2, jf3Var, 8);
            case 9:
                return new g6((px1) obj2, jf3Var, 9);
            case 10:
                return new g6((y68) obj2, jf3Var, 10);
            case 11:
                return new g6((x23) obj2, jf3Var, 11);
            case 12:
                return new g6((Application) obj2, jf3Var, 12);
            case 13:
                return new g6((eo4) obj2, jf3Var, 13);
            case 14:
                return new g6(jf3Var, (dy3) obj2);
            case 15:
                return new g6((zr2) obj2, jf3Var, 15);
            case 16:
                return new g6((k84) obj2, jf3Var, 16);
            case 17:
                return new g6((z15) obj2, jf3Var, 17);
            case 18:
                return new g6((b45) obj2, jf3Var, 18);
            case 19:
                return new g6((uo5) obj2, jf3Var, 19);
            case 20:
                return new g6((ys5) obj2, jf3Var, 20);
            case 21:
                return new g6((wx5) obj2, jf3Var, 21);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new g6((tq5) obj2, jf3Var, 22);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new g6((jv5) obj2, jf3Var, 23);
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                return new g6((o26) obj2, jf3Var, 24);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                return new g6((Function1) obj2, jf3Var, 25);
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return new g6((uj6) obj2, jf3Var, 26);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                return new g6((zp) obj2, jf3Var, 27);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return new g6((bl8) obj2, jf3Var, 28);
            default:
                return new g6((o19) obj2, jf3Var, 29);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) throws IOException {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 1:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 2:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 3:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 4:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 5:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 6:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 7:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 8:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 9:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 10:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 11:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 12:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 13:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 14:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 15:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 16:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 17:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 18:
                ((g6) create((x25) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 19:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case 20:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case 21:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
                return iicVar;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((g6) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [jf3] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v6 */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws IOException {
        Object ev9Var;
        String strE;
        jp6 jp6VarH;
        String strE2;
        ywa ywaVar;
        String str;
        Long lA;
        byte[] bArrA;
        do4 do4VarB;
        String str2;
        cp6 cp6Var;
        String str3;
        int i = 1;
        ?? r6 = 0;
        do4Var = null;
        do4 do4Var = null;
        switch (this.a) {
            case 0:
                mwc.g(obj);
                am5 am5Var = new am5(new vu0());
                bm9 bm9Var = new bm9(am5Var);
                try {
                    RequestBody requestBody = ((Request) this.b).d;
                    if (requestBody != null) {
                        requestBody.d(bm9Var);
                        break;
                    }
                    bm9Var.close();
                    byte[] bArrDigest = am5Var.b.digest();
                    bArrDigest.getClass();
                    return new e51(bArrDigest).e();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fcf.e(bm9Var, th);
                        throw th2;
                    }
                }
            case 1:
                mwc.g(obj);
                sz4.h((File) ((n8) this.b).b);
                return iic.a;
            case 2:
                mwc.g(obj);
                g23 g23Var = ((b00) this.b).a.L;
                if (g23Var == null || ((c37) g23Var.getLifecycle()).d.compareTo(h27.e) < 0) {
                    return null;
                }
                return g23Var;
            case 3:
                mwc.g(obj);
                return ((r90) this.b).a;
            case 4:
                mwc.g(obj);
                sz4.h(((ea0) this.b).b);
                return iic.a;
            case 5:
                mwc.g(obj);
                ((ec0) this.b).a.delete();
                return iic.a;
            case 6:
                mwc.g(obj);
                ((x9c) this.b).a();
                return iic.a;
            case 7:
                mwc.g(obj);
                Uri uri = a.n;
                File file = ((a) this.b).b;
                cn4 cn4Var = cn4.a;
                File file2 = new File(file, "index.json");
                if (!file2.isFile()) {
                    return cn4Var;
                }
                try {
                    ep6 ep6Var = jp6.Companion;
                    byte[] bArrK = sz4.k(file2);
                    ep6Var.getClass();
                    jp6 jp6VarC = ep6.c(bArrK);
                    ev9Var = jp6VarC != null ? jp6VarC.d() : null;
                    break;
                } catch (Throwable th3) {
                    ev9Var = new ev9(th3);
                }
                Map map = (Map) (ev9Var instanceof ev9 ? 0 : ev9Var);
                if (map == null) {
                    return cn4Var;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str4 = (String) entry.getKey();
                    jp6 jp6Var = (jp6) entry.getValue();
                    jp6 jp6VarH2 = jp6Var.h("sha256");
                    if (jp6VarH2 == null || (strE = jp6VarH2.e()) == null || (jp6VarH = jp6Var.h("file")) == null || (strE2 = jp6VarH.e()) == null) {
                        return cn4Var;
                    }
                    linkedHashMap.put(str4, new wr0(strE, strE2));
                }
                return linkedHashMap;
            case 8:
                mwc.g(obj);
                ((tk1) this.b).f(true);
                return iic.a;
            case 9:
                mwc.g(obj);
                t73.i(((px1) this.b).a);
                return iic.a;
            case 10:
                mwc.g(obj);
                ((y68) this.b).setValue(Boolean.TRUE);
                return iic.a;
            case 11:
                mwc.g(obj);
                x23 x23Var = (x23) this.b;
                y68 y68Var = (y68) x23Var.e;
                if (x23Var.u() != null && ((rg2) ((tbb) y68Var).getValue()) == rg2.a) {
                    ((tbb) y68Var).setValue(rg2.b);
                    ekb ekbVar = (ekb) x23Var.g;
                    if (ekbVar != null) {
                        ekbVar.cancel(null);
                    }
                    x23Var.g = wye.e((xh3) x23Var.a, null, null, new sg2(x23Var, r6, i), 3);
                }
                return iic.a;
            case 12:
                mwc.g(obj);
                Application application = (Application) this.b;
                File cacheDir = application.getCacheDir();
                cacheDir.getClass();
                sz4.h(new File(cacheDir, "incoming-share"));
                sz4.h(new File(application.getCacheDir(), "chat-files"));
                return iic.a;
            case 13:
                zwa zwaVar = zwa.DEV;
                zwa zwaVar2 = zwa.PROD;
                mwc.g(obj);
                eo4 eo4Var = (eo4) this.b;
                String strV = jv2.V(jv2.n0(sob.X("1.1.22", new char[]{JwtParser.SEPARATOR_CHAR}, 6), 2), ".", null, null, null, 62);
                if (strV.equals("1.3")) {
                    ywaVar = new ywa(zwa.ALPHA, "n/a", "");
                } else if (strV.equals("1.2")) {
                    ywaVar = new ywa(zwaVar, "n/a", "");
                } else {
                    Long lA2 = fxe.a("480689");
                    if (lA2 != null) {
                        long jLongValue = lA2.longValue();
                        do4 do4VarA = eo4Var.a();
                        Long lA3 = (do4VarA == null || (str2 = do4VarA.d) == null) ? null : fxe.a(str2);
                        if (lA3 == null || jLongValue > lA3.longValue()) {
                            Request.Builder builder = new Request.Builder();
                            builder.c("https://pickle.com/api/backend-endpoints");
                            builder.b("GET", null);
                            CacheControl cacheControl = CacheControl.n;
                            cacheControl.getClass();
                            String string = cacheControl.toString();
                            if (string.length() == 0) {
                                builder.c.b("Cache-Control");
                            } else {
                                builder.a("Cache-Control", string);
                            }
                            Request request = new Request(builder);
                            OkHttpClient.Builder builderC = eo4Var.b.c();
                            Duration durationOfMillis = Duration.ofMillis(3000L);
                            durationOfMillis.getClass();
                            builderC.c(durationOfMillis);
                            try {
                                Response responseC = new RealCall(new OkHttpClient(builderC), request, false).c();
                                try {
                                    if (responseC.d == 200 && (do4VarB = co4.b((bArrA = responseC.g.a()))) != null) {
                                        z86 z86Var = eo4Var.a;
                                        long jLongValue2 = ((Number) eo4Var.d.invoke()).longValue();
                                        t8 t8Var = (t8) z86Var.a;
                                        t8Var.f("endpoint_resolver.payload", zob.i(bArrA));
                                        t8Var.f("endpoint_resolver.fetched_at", String.valueOf(jLongValue2));
                                        responseC.close();
                                        do4Var = do4VarB;
                                    } else {
                                        responseC.close();
                                    }
                                } catch (Throwable th4) {
                                    try {
                                        throw th4;
                                    } catch (Throwable th5) {
                                        fcf.e(responseC, th4);
                                        throw th5;
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (do4Var == null || (str = do4Var.d) == null || (lA = fxe.a(str)) == null) {
                                ywaVar = new ywa(zwaVar2, "none", "");
                            } else {
                                long jLongValue3 = lA.longValue();
                                if (jLongValue <= jLongValue3) {
                                    zwaVar = zwaVar2;
                                }
                                ywaVar = new ywa(zwaVar, "fresh", String.valueOf(jLongValue3));
                            }
                        } else {
                            ywaVar = new ywa(zwaVar2, "cache", String.valueOf(lA3.longValue()));
                        }
                    } else {
                        ywaVar = new ywa(zwaVar2, "none", "");
                    }
                }
                return ywaVar.a;
            case 14:
                mwc.g(obj);
                wkc wkcVar = ((dy3) this.b).c;
                if (wkcVar != null) {
                    wkcVar.close();
                }
                return iic.a;
            case 15:
                mwc.g(obj);
                return ((zr2) this.b).P();
            case 16:
                mwc.g(obj);
                k84 k84Var = (k84) this.b;
                synchronized (k84Var.X) {
                    if (!k84Var.A1 || k84Var.B1) {
                        return iic.a;
                    }
                    try {
                        k84Var.z();
                        break;
                    } catch (IOException unused2) {
                        k84Var.C1 = true;
                    }
                    try {
                        if (k84Var.Z >= 2000) {
                            k84Var.C();
                        }
                        break;
                    } catch (IOException unused3) {
                        k84Var.D1 = true;
                        k84Var.y1 = new bm9(new vu0());
                    }
                    return iic.a;
                }
            case 17:
                mwc.g(obj);
                l36 l36Var = ((z15) this.b).h;
                if (l36Var != null) {
                    l36Var.clear();
                }
                if (s9f.n(3, "CXCP")) {
                    Log.d("CXCP", "screenFlashPostCapture: ScreenFlash.clear() invoked");
                }
                return iic.a;
            case 18:
                mwc.g(obj);
                if (((b45) this.b).activeFlowCounter.a.incrementAndGet() <= 1) {
                    return iic.a;
                }
                oq3.j("Can not collect state more than once at the same time. Make sure theprevious collection is cancelled before starting a new one. Collecting state in parallel would lead to subtle bugs.");
                return null;
            case 19:
                mwc.g(obj);
                ((uo5) this.b).b();
                return iic.a;
            case 20:
                mwc.g(obj);
                return zt5.g((ys5) this.b, new q1(1, zt5.a, zt5.class, "backendReply", "backendReply(Lcom/pickle/client/platform/web/HtmlArtifactMiniAppAnswer;)Lcom/pickle/client/platform/web/HtmlArtifactBackendReply$Response;", 0, 26));
            case 21:
                mwc.g(obj);
                byte[] bArr = ((wx5) this.b).b;
                return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                mwc.g(obj);
                tq5 tq5Var = (tq5) this.b;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                if (tq5Var instanceof sq5) {
                    ih1.u("storage", linkedHashMap2, "pickleArtifact");
                    sq5 sq5Var = (sq5) tq5Var;
                    linkedHashMap2.put("id", new gp6(sq5Var.a));
                    ArrayList arrayList = sq5Var.b;
                    ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        sz5 sz5Var = (sz5) obj2;
                        if (sz5Var instanceof rz5) {
                            rz5 rz5Var = (rz5) sz5Var;
                            String[] strArr = {"set", rz5Var.a, rz5Var.b};
                            ArrayList arrayList3 = new ArrayList(3);
                            for (int i3 = 0; i3 < 3; i3++) {
                                arrayList3.add(new ip6(strArr[i3]));
                            }
                            cp6Var = new cp6(arrayList3);
                        } else if (sz5Var instanceof qz5) {
                            String[] strArr2 = {"remove", ((qz5) sz5Var).a};
                            ArrayList arrayList4 = new ArrayList(2);
                            for (int i4 = 0; i4 < 2; i4++) {
                                arrayList4.add(new ip6(strArr2[i4]));
                            }
                            cp6Var = new cp6(arrayList4);
                        } else {
                            if (!rg6.d(sz5Var, pz5.a)) {
                                x21.d();
                                return null;
                            }
                            ArrayList arrayList5 = new ArrayList(1);
                            arrayList5.add(new ip6(new String[]{"clear"}[0]));
                            cp6Var = new cp6(arrayList5);
                        }
                        arrayList2.add(cp6Var);
                    }
                    linkedHashMap2.put("ops", new cp6(arrayList2));
                } else if (tq5Var instanceof qq5) {
                    ih1.u("response", linkedHashMap2, "pickleArtifact");
                    qq5 qq5Var = (qq5) tq5Var;
                    linkedHashMap2.put("id", new gp6(qq5Var.a));
                    linkedHashMap2.put("status", new gp6(qq5Var.b));
                    linkedHashMap2.put("statusText", new ip6(qq5Var.c));
                    List<List> list = qq5Var.d;
                    ArrayList arrayList6 = new ArrayList(kv2.d(list, 10));
                    for (List list2 : list) {
                        ArrayList arrayList7 = new ArrayList(kv2.d(list2, 10));
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            arrayList7.add(new ip6((String) it.next()));
                        }
                        arrayList6.add(new cp6(arrayList7));
                    }
                    linkedHashMap2.put("headers", new cp6(arrayList6));
                    String strEncodeToString = Base64.getEncoder().encodeToString(qq5Var.e);
                    strEncodeToString.getClass();
                    linkedHashMap2.put("body", new ip6(strEncodeToString));
                } else if (tq5Var instanceof rq5) {
                    ih1.u("response", linkedHashMap2, "pickleArtifact");
                    linkedHashMap2.put("id", new gp6(((rq5) tq5Var).a));
                    linkedHashMap2.put("error", new ip6("network"));
                } else if (tq5Var instanceof oq5) {
                    ih1.u("position", linkedHashMap2, "pickleArtifact");
                    oq5 oq5Var = (oq5) tq5Var;
                    fu5 fu5Var = oq5Var.b;
                    linkedHashMap2.put("id", new gp6(oq5Var.a));
                    linkedHashMap2.put("timestamp", new gp6(fu5Var.h));
                    lr8 lr8Var = new lr8("latitude", new gp6(fu5Var.a));
                    lr8 lr8Var2 = new lr8("longitude", new gp6(fu5Var.b));
                    lr8 lr8Var3 = new lr8("accuracy", new gp6(fu5Var.c));
                    Double d = fu5Var.d;
                    lr8 lr8Var4 = new lr8("altitude", d != null ? new gp6(d.doubleValue()) : fp6.a);
                    Double d2 = fu5Var.e;
                    lr8 lr8Var5 = new lr8("altitudeAccuracy", d2 != null ? new gp6(d2.doubleValue()) : fp6.a);
                    Double d3 = fu5Var.f;
                    lr8 lr8Var6 = new lr8("heading", d3 != null ? new gp6(d3.doubleValue()) : fp6.a);
                    Double d4 = fu5Var.g;
                    linkedHashMap2.put("coords", new hp6(jq7.g(lr8Var, lr8Var2, lr8Var3, lr8Var4, lr8Var5, lr8Var6, new lr8("speed", d4 != null ? new gp6(d4.doubleValue()) : fp6.a))));
                } else if (tq5Var instanceof pq5) {
                    ih1.u("position", linkedHashMap2, "pickleArtifact");
                    pq5 pq5Var = (pq5) tq5Var;
                    linkedHashMap2.put("id", new gp6(pq5Var.a));
                    linkedHashMap2.put("error", new gp6(pq5Var.b));
                    linkedHashMap2.put("message", new ip6(pq5Var.c));
                } else if (tq5Var instanceof lq5) {
                    ih1.u("locating", linkedHashMap2, "pickleArtifact");
                    linkedHashMap2.put("id", new gp6(((lq5) tq5Var).a));
                } else if (tq5Var instanceof mq5) {
                    ih1.u("locating_paused", linkedHashMap2, "pickleArtifact");
                    linkedHashMap2.put("id", new gp6(((mq5) tq5Var).a));
                } else {
                    if (!tq5Var.equals(nq5.a)) {
                        x21.d();
                        return null;
                    }
                    ih1.u("pause", linkedHashMap2, "pickleArtifact");
                }
                return oe9.m("window.pickleArtifactDeliver&&window.pickleArtifactDeliver(", new hp6(linkedHashMap2).i(), ");");
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                mwc.g(obj);
                jv5 jv5Var = (jv5) this.b;
                fv5 fv5Var = fv5.a;
                Set set = jv5.u;
                jv5Var.e(fv5Var);
                return iic.a;
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                mwc.g(obj);
                sz4.h((File) ((o26) this.b).b);
                return iic.a;
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                mwc.g(obj);
                ((Function1) this.b).invoke(null);
                return iic.a;
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                mwc.g(obj);
                return zye.b(((uj6) this.b).a());
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                mwc.g(obj);
                ((t8) ((zp) this.b).b).f("location.collection_token", null);
                return iic.a;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                mwc.g(obj);
                return ((bl8) this.b).b.a();
            default:
                mwc.g(obj);
                o19 o19Var = (o19) this.b;
                Context context = o19Var.b;
                hsa hsaVar = o19Var.c;
                TextClassificationManager textClassificationManager = (TextClassificationManager) context.getSystemService(TextClassificationManager.class);
                int iOrdinal = hsaVar.ordinal();
                if (iOrdinal == 0) {
                    str3 = "edittext";
                } else {
                    if (iOrdinal != 1) {
                        x21.d();
                        return null;
                    }
                    str3 = "textview";
                }
                TextClassifier textClassifierCreateTextClassificationSession = textClassificationManager.createTextClassificationSession(new TextClassificationContext.Builder(context.getPackageName(), str3).build());
                o19Var.f = textClassifierCreateTextClassificationSession;
                return textClassifierCreateTextClassificationSession;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g6(Object obj, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.b = obj;
    }
}
