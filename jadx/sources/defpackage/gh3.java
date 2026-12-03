package defpackage;

import android.util.Log;
import androidx.camera.core.ImageCaptureException;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.VideoFrameProcessingException;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.encoders.EncodingException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gh3 implements o91, ob, OnSuccessListener, l46, r67, bqc, c15, rs0, m36, gs9 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gh3(v7 v7Var, mcc mccVar) {
        this.a = 24;
        this.b = v7Var;
    }

    @Override // defpackage.bqc
    public void a(VideoFrameProcessingException videoFrameProcessingException) {
        i58 i58Var = (i58) ((r26) this.b).b;
        i58Var.e.execute(new dn7(9, i58Var, videoFrameProcessingException));
    }

    @Override // defpackage.ob
    public void b(Object obj) {
        ((Function1) ((y68) this.b).getValue()).invoke(obj);
    }

    @Override // defpackage.rs0
    public long c(long j) {
        s15 s15Var = (s15) this.b;
        return mmc.h((j * ((long) s15Var.e)) / 1000000, 0L, s15Var.j - 1);
    }

    @Override // defpackage.c15
    public void d(float f) {
        nqc nqcVar = ((iqc) this.b).b;
        if (nqcVar.f == f) {
            return;
        }
        nqcVar.f = f;
        nqcVar.c(false);
    }

    @Override // defpackage.gs9
    public void e(long j, os8 os8Var) {
        j3f.c(j, os8Var, ((e95) this.b).I);
    }

    @Override // defpackage.m36
    public void f() {
        ((i13) this.b).S(iic.a);
    }

    @Override // defpackage.l46
    public void g(m46 m46Var) throws Exception {
        x7a x7aVar = (x7a) this.b;
        try {
            h46 h46VarB = m46Var.b();
            StringBuilder sb = new StringBuilder("OnImageAvailableListener: mCurrentRequest ID = ");
            ta9 ta9Var = (ta9) x7aVar.a;
            sb.append(ta9Var == null ? null : Integer.valueOf(ta9Var.a));
            sb.append(", image.isNull = ");
            sb.append(h46VarB == null);
            s9f.g("CaptureNode", sb.toString());
            if (h46VarB != null) {
                x7aVar.O(h46VarB);
                return;
            }
            ta9 ta9Var2 = (ta9) x7aVar.a;
            if (ta9Var2 != null) {
                x7aVar.a0(new ck0(ta9Var2.a, new ImageCaptureException(2, "Failed to acquire latest image", null)));
            }
        } catch (IllegalStateException e) {
            ta9 ta9Var3 = (ta9) x7aVar.a;
            if (ta9Var3 != null) {
                x7aVar.a0(new ck0(ta9Var3.a, new ImageCaptureException(2, "Failed to acquire latest image", e)));
            }
        }
    }

    public kn1 h(hxa hxaVar) {
        String str;
        ln1 ln1Var = (ln1) this.b;
        URL url = (URL) hxaVar.c;
        String strConcat = "TRuntime.".concat("CctTransportBackend");
        if (Log.isLoggable(strConcat, 4)) {
            Log.i(strConcat, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = (String) hxaVar.b;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = (String) hxaVar.e;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    nn6 nn6Var = ln1Var.a;
                    th0 th0Var = (th0) hxaVar.d;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    pn6 pn6Var = (pn6) nn6Var.a;
                    kp6 kp6Var = new kp6(bufferedWriter, pn6Var.a, pn6Var.b, pn6Var.c, pn6Var.d);
                    kp6Var.f(th0Var);
                    kp6Var.h();
                    kp6Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strConcat2 = "TRuntime.".concat("CctTransportBackend");
                    if (Log.isLoggable(strConcat2, 4)) {
                        Log.i(strConcat2, String.format("Status Code: %d", numValueOf));
                    }
                    u9f.i("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    u9f.i("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new kn1(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, (String) null);
                    }
                    if (responseCode != 200) {
                        return new kn1(responseCode, (URL) null, 0L, (String) null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long j = dj0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).a;
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField == null) {
                                str = null;
                                break;
                            }
                            String[] strArrSplit = headerField.split(";");
                            int length = strArrSplit.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    str = null;
                                    break;
                                }
                                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 2);
                                if (strArrSplit2.length == 2) {
                                    String str4 = strArrSplit2[0];
                                    str = strArrSplit2[1];
                                    if (str4.equals("NID")) {
                                        break;
                                    }
                                }
                                i++;
                            }
                            kn1 kn1Var = new kn1(responseCode, (URL) null, j, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return kn1Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (EncodingException | IOException e) {
            u9f.j("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new kn1(400, (URL) null, 0L, (String) null);
        } catch (ConnectException | UnknownHostException e2) {
            u9f.j("CctTransportBackend", "Couldn't open connection, returning with 500", e2);
            return new kn1(500, (URL) null, 0L, (String) null);
        }
    }

    public void i() {
        gh8 gh8Var = (gh8) this.b;
        gh8Var.c.j(null);
        ekb ekbVar = gh8Var.d;
        if (ekbVar != null) {
            ekbVar.cancel(null);
        }
        gh8Var.b.invoke(gh8Var);
    }

    @Override // defpackage.r67
    public void invoke(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 13:
                ((cu7) ((ni) obj)).o = (PlaybackException) obj2;
                break;
            case 14:
                fr3 fr3Var = (fr3) obj2;
                cu7 cu7Var = (cu7) ((ni) obj);
                cu7Var.y += fr3Var.g;
                cu7Var.z += fr3Var.e;
                break;
            case 15:
            case 16:
            default:
                ((v7) obj2).getClass();
                ((bsc) obj).getClass();
                break;
            case 17:
                ((n39) obj).t((au7) obj2);
                break;
            case 18:
                ((n39) obj).f((qbc) obj2);
                break;
            case 19:
                ((n39) obj).e((ad0) obj2);
                break;
            case 20:
                ((n39) obj).q((xk3) obj2);
                break;
            case 21:
                ((n39) obj).t(((yt4) obj2).a.f2);
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                ((n39) obj).h((zx7) obj2);
                break;
        }
    }

    public boolean j(Object obj) {
        q66 q66Var = (q66) this.b;
        obj.getClass();
        return ((ms2) q66Var.b.b).h(obj);
    }

    public void k(String str, Map map) {
        Double dH;
        s0c o0cVar;
        zh1 zh1Var = ((w10) this.b).j;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            b bVar = (b) entry.getValue();
            d dVar = bVar instanceof d ? (d) bVar : null;
            if (dVar == null) {
                o0cVar = new r0c(bVar.toString());
            } else {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                Boolean boolB = kob.b(dVar.a());
                o0cVar = boolB != null ? new o0c(boolB.booleanValue()) : (dVar.c() || (dH = yob.h(dVar.a())) == null) ? new r0c(dVar.a()) : new p0c(dH.doubleValue());
            }
            linkedHashMap.put(key, o0cVar);
        }
        zh1Var.i(str, linkedHashMap);
    }

    @Override // defpackage.o91
    public Object l(androidx.concurrent.futures.b bVar) {
        n67 n67VarB;
        int i = this.a;
        int i2 = 17;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((qm6) obj).invokeOnCompletion(new ze2(bVar, i2));
                return "Job.asListenableFuture";
            case 6:
                ng1 ng1Var = (ng1) obj;
                synchronized (ng1Var.a) {
                    ng1Var.e = bVar;
                    break;
                }
                return "CameraRepository-deinit";
            default:
                bi1 bi1Var = (bi1) obj;
                bi1Var.n.f();
                if (bi1Var.o.d()) {
                    m1a m1aVar = (m1a) bi1Var.o.getValue();
                    synchronized (m1aVar.a) {
                        m1aVar.b.disable();
                        m1aVar.c.clear();
                        m1aVar.d = -1;
                    }
                }
                ng1 ng1Var2 = bi1Var.a;
                synchronized (ng1Var2.a) {
                    try {
                        boolean zIsEmpty = ng1Var2.b.isEmpty();
                        n67VarB = ng1Var2.d;
                        if (!zIsEmpty) {
                            if (n67VarB == null) {
                                n67VarB = i0f.b(new gh3(ng1Var2, 6));
                                ng1Var2.d = n67VarB;
                            }
                            ng1Var2.c.addAll(ng1Var2.b.values());
                            for (af1 af1Var : ng1Var2.b.values()) {
                                af1Var.release().a(new ql(15, ng1Var2, af1Var), o74.a());
                            }
                            ng1Var2.b.clear();
                        } else if (n67VarB == null) {
                            n67VarB = o56.c;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                n67VarB.a(new ql(i2, bi1Var, bVar), bi1Var.d);
                return "CameraX shutdownInternal";
        }
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        int i = this.a;
        Object obj2 = this.b;
        switch (i) {
            case 2:
                ((yy) obj2).invoke(obj);
                break;
            case 12:
                CredentialProviderPlayServicesImpl.onClearCredential$lambda$0((qj3) obj2, obj);
                break;
            default:
                ((l83) obj2).invoke(obj);
                break;
        }
    }

    public /* synthetic */ gh3(mi miVar, Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ gh3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }
}
