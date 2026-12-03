package defpackage;

import android.app.Application;
import android.app.LocaleManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.metrics.LogSessionId;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.runtime.j;
import androidx.media3.common.b;
import androidx.media3.exoplayer.source.UnrecognizedInputFormatException;
import androidx.startup.StartupException;
import com.bumptech.glide.Registry$NoModelLoaderAvailableException;
import com.linecorp.linesdk.internal.security.encryption.EncryptionException;
import com.pickle.client.R;
import io.jsonwebtoken.JwtParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.ref.ReferenceQueue;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b20 implements yt2, bf5, cf5 {
    public static final um6 B1;
    public static final vm6 C1;
    public static final za6 X;
    public static final za6 Y;
    public static volatile b20 d;
    public static volatile b20 g;
    public Object a;
    public Object b;
    public Object c;
    public static final Object e = new Object();
    public static final gj4 f = new gj4(26);
    public static final c05[] Z = new c05[0];
    public static final b05[] y1 = new b05[0];
    public static final b05[][] z1 = new b05[0][];
    public static final jic A1 = new jic(2);

    static {
        long j = -9223372036854775807L;
        X = new za6(2, j);
        Y = new za6(3, j);
        int i = 17;
        B1 = new um6(i);
        C1 = new vm6(i);
    }

    public b20(Context context, int i) {
        long jB;
        switch (i) {
            case 1:
                context.getClass();
                this.c = new Object();
                StringBuilder sb = new StringBuilder();
                int i2 = Build.VERSION.SDK_INT;
                sb.append(i2);
                sb.append('_');
                sb.append(Build.TIME);
                String string = sb.toString();
                try {
                    jB = i2 >= 33 ? k5.b(context) : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
                } catch (PackageManager.NameNotFoundException unused) {
                    jB = 1;
                }
                this.b = string + JwtParser.SEPARATOR_CHAR + jB;
                Context contextCreateDeviceProtectedStorageContext = context.isDeviceProtectedStorage() ? context : null;
                File file = new File(((contextCreateDeviceProtectedStorageContext == null && (contextCreateDeviceProtectedStorageContext = context.createDeviceProtectedStorageContext()) == null) ? context : contextCreateDeviceProtectedStorageContext).getCacheDir(), "emoji_picker");
                this.a = file;
                if (!file.exists()) {
                    file.mkdir();
                }
                break;
            default:
                this.c = context.getApplicationContext();
                this.b = new HashSet();
                this.a = new HashMap();
                break;
        }
    }

    public static b20 G(Context context) {
        if (d == null) {
            synchronized (e) {
                try {
                    if (d == null) {
                        d = new b20(context, 0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public static ArrayList S(File file) throws IOException {
        if (!file.isFile()) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), zq1.a), 8192);
        try {
            List listG = zua.g(new lc3(new pv2(bufferedReader, 1)));
            bufferedReader.close();
            ArrayList arrayList = new ArrayList(kv2.d(listG, 10));
            Iterator it = listG.iterator();
            while (it.hasNext()) {
                arrayList.add(sob.Y((String) it.next(), new String[]{","}, 6));
            }
            ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                List list = (List) obj;
                arrayList2.add(new um4((String) jv2.N(list), jv2.J(list, 1)));
            }
            return arrayList2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fcf.e(bufferedReader, th);
                throw th2;
            }
        }
    }

    public static List e0(File file, a31 a31Var) throws IOException {
        List<um4> list = (List) a31Var.invoke();
        if (file.exists() && !file.delete()) {
            Log.wtf("emojipicker.FileCache", "Can't delete file: " + file);
        }
        if (!file.createNewFile()) {
            omc.h(file, "Can't create file: ");
            return null;
        }
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), zq1.a), 8192);
        try {
            for (um4 um4Var : list) {
                bufferedWriter.write(um4Var.a);
                Iterator it = um4Var.b.iterator();
                while (it.hasNext()) {
                    bufferedWriter.write(',' + ((String) it.next()));
                }
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
            return list;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fcf.e(bufferedWriter, th);
                throw th2;
            }
        }
    }

    public static float t(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static boolean z(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i >= 7) {
            float f2 = i / 7.0f;
            float f3 = f2 / 2.0f;
            if (Math.abs(f2 - iArr[0]) < f3 && Math.abs(f2 - iArr[1]) < f3 && Math.abs((f2 * 3.0f) - iArr[2]) < 3.0f * f3 && Math.abs(f2 - iArr[3]) < f3 && Math.abs(f2 - iArr[4]) < f3) {
                return true;
            }
        }
        return false;
    }

    public xb6 A() {
        long jLongValue;
        long jLongValue2;
        zw9 zw9Var = (zw9) this.b;
        Context context = (Context) this.c;
        String str = (String) this.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        try {
            String string = sharedPreferences.getString("accessToken", null);
            String strA = string == null ? null : zw9Var.A(context, string);
            String string2 = sharedPreferences.getString("expiresIn", null);
            if (string2 == null) {
                jLongValue = -1;
            } else {
                try {
                    jLongValue = Long.valueOf(zw9Var.A(context, string2)).longValue();
                } catch (NumberFormatException unused) {
                    jLongValue = -1;
                }
            }
            String string3 = sharedPreferences.getString("issuedClientTime", null);
            if (string3 == null) {
                jLongValue2 = -1;
            } else {
                try {
                    jLongValue2 = Long.valueOf(zw9Var.A(context, string3)).longValue();
                } catch (NumberFormatException unused2) {
                    jLongValue2 = -1;
                }
            }
            if (TextUtils.isEmpty(strA) || jLongValue == -1 || jLongValue2 == -1) {
                return null;
            }
            String string4 = sharedPreferences.getString("refreshToken", null);
            String strA2 = string4 != null ? zw9Var.A(context, string4) : null;
            if (strA2 == null) {
                strA2 = "";
            }
            return new xb6(strA, jLongValue, jLongValue2, strA2);
        } catch (EncryptionException e2) {
            context.getSharedPreferences(str, 0).edit().clear().apply();
            throw e2;
        }
    }

    public qi1 B() {
        return ((si1) this.c).a.c;
    }

    public qg7 C() {
        LocaleList localeList = LocaleList.getDefault();
        synchronized (((sm6) this.c)) {
            try {
                qg7 qg7Var = (qg7) this.b;
                if (qg7Var != null && localeList == ((LocaleList) this.a)) {
                    return qg7Var;
                }
                int size = localeList.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(new pg7(localeList.get(i)));
                }
                qg7 qg7Var2 = new qg7(arrayList);
                this.a = localeList;
                this.b = qg7Var2;
                return qg7Var2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public long D() {
        et3 et3Var = (et3) this.c;
        if (et3Var != null) {
            return et3Var.d;
        }
        return -1L;
    }

    public synchronized ArrayList E(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) this.a;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            l48 l48Var = (l48) obj;
            if (!arrayList.contains(l48Var.b) && l48Var.a.isAssignableFrom(cls)) {
                arrayList.add(l48Var.b);
            }
        }
        return arrayList;
    }

    public p24 F() {
        return ((si1) this.c).a.a;
    }

    public vv6 H() {
        return ((si1) this.c).a.b;
    }

    public hn2 I() {
        return (hn2) ((tbb) ((y68) this.b)).getValue();
    }

    public cy7 J(String str) {
        if (!((ConcurrentHashMap) this.c).containsKey(str)) {
            synchronized (this) {
                try {
                    if (!((ConcurrentHashMap) this.c).containsKey(str)) {
                        try {
                            for (yy8 yy8Var : jy7.a(((iy7) this.a).l(str))) {
                                pz0 pz0Var = (pz0) this.b;
                                b85 b85Var = (b85) pz0Var.c;
                                if (((String) ((bo7) b85Var.c).b(yy8Var)).equals("001")) {
                                    ((b85) pz0Var.b).e(yy8Var);
                                } else {
                                    b85Var.e(yy8Var);
                                }
                            }
                            ((ConcurrentHashMap) this.c).put(str, str);
                        } catch (IllegalArgumentException | IllegalStateException e2) {
                            throw new IllegalStateException("Failed to read file ".concat(str), e2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (pz0) this.b;
    }

    public in2 K() {
        return (in2) ((tbb) ((y68) this.a)).getValue();
    }

    public long L() {
        return ((si1) this.c).a.d;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:72:0x0113 A[ADDED_TO_REGION, LOOP:10: B:72:0x0113->B:77:0x011f, LOOP_START, PHI: r12
      0x0113: PHI (r12v5 int) = (r12v4 int), (r12v20 int) binds: [B:70:0x010d, B:77:0x011f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [int] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [int] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:72:0x0113
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public boolean M(int r20, int r21, int[] r22) {
        /*
            Method dump skipped, instruction units count: 811
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b20.M(int, int, int[]):boolean");
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0053  */
    public void N(kp3 kp3Var, Uri uri, Map map, long j, long j2, cd9 cd9Var) throws UnrecognizedInputFormatException {
        iw4 iw4Var;
        et3 et3Var = new et3(kp3Var, j, j2);
        this.c = et3Var;
        if (((iw4) this.b) != null) {
            return;
        }
        iw4[] iw4VarArrD = ((lw4) this.a).d(uri, map);
        x56 x56VarP = b66.p(iw4VarArrD.length);
        boolean z = true;
        int i = 0;
        if (iw4VarArrD.length == 1) {
            iw4Var = iw4VarArrD[0];
            this.b = iw4Var;
        } else {
            for (iw4 iw4Var2 : iw4VarArrD) {
                try {
                    if (iw4Var2.b(et3Var)) {
                        this.b = iw4Var2;
                        et3Var.f = 0;
                        break;
                    }
                    x56VarP.d(iw4Var2.d());
                    boolean z2 = ((iw4) this.b) != null || et3Var.d == j;
                    crf.q(z2);
                    et3Var.f = 0;
                } catch (EOFException unused) {
                    if (((iw4) this.b) != null || et3Var.d == j) {
                    }
                } catch (Throwable th) {
                    if (((iw4) this.b) == null && et3Var.d != j) {
                        z = false;
                    }
                    crf.q(z);
                    et3Var.f = 0;
                    throw th;
                }
                crf.q(z2);
                et3Var.f = 0;
            }
            iw4 iw4Var3 = (iw4) this.b;
            if (iw4Var3 == null) {
                String str = "None of the available extractors (" + new nf(", ").f(q8f.z(b66.r(iw4VarArrD), new b31(i))) + ") could read the stream.";
                uri.getClass();
                throw new UnrecognizedInputFormatException(str, x56VarP.g());
            }
            iw4Var = iw4Var3;
        }
        iw4Var.e(cd9Var);
    }

    public boolean O() {
        return ((zd7) this.b) != null;
    }

    public boolean P(int i, zc3 zc3Var, jd9 jd9Var) {
        oq0 oq0Var = (oq0) this.b;
        int[] iArr = zc3Var.o0;
        int[] iArr2 = zc3Var.t;
        oq0Var.a = iArr[0];
        oq0Var.b = iArr[1];
        oq0Var.c = zc3Var.o();
        oq0Var.d = zc3Var.i();
        oq0Var.i = false;
        oq0Var.j = i;
        boolean z = oq0Var.a == 3;
        boolean z2 = oq0Var.b == 3;
        boolean z3 = z && zc3Var.V > 0.0f;
        boolean z4 = z2 && zc3Var.V > 0.0f;
        if (z3 && iArr2[0] == 4) {
            oq0Var.a = 1;
        }
        if (z4 && iArr2[1] == 4) {
            oq0Var.b = 1;
        }
        jd9Var.d(zc3Var, oq0Var);
        zc3Var.K(oq0Var.e);
        zc3Var.H(oq0Var.f);
        zc3Var.E = oq0Var.h;
        int i2 = oq0Var.g;
        zc3Var.Z = i2;
        zc3Var.E = i2 > 0;
        oq0Var.j = 0;
        return oq0Var.i;
    }

    public ArrayList Q() {
        String languageTags = c0().toLanguageTags();
        languageTags.getClass();
        List listX = sob.X(languageTags, new char[]{','}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public String R() {
        LocaleList applicationLocales;
        Locale locale;
        if (Build.VERSION.SDK_INT < 33) {
            return (String) ((wi2) this.a).invoke();
        }
        LocaleManager localeManagerB = h5.b(((Context) this.c).getSystemService(h5.h()));
        if (localeManagerB == null || (applicationLocales = localeManagerB.getApplicationLocales()) == null || applicationLocales.isEmpty() || (locale = applicationLocales.get(0)) == null) {
            return null;
        }
        return locale.toLanguageTag();
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:49:0x0139  */
    /* JADX WARN: Code duplicated, block: B:52:0x016b  */
    /* JADX WARN: Code duplicated, block: B:55:0x018a  */
    /* JADX WARN: Code duplicated, block: B:56:0x018d  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:60:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x021d A[LOOP:0: B:30:0x00c7->B:65:0x021d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00f0 -> B:39:0x00f2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0126 -> B:48:0x012f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x0139 -> B:50:0x0149). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:36:0x00ed
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public java.lang.Object T(java.lang.String r32, defpackage.kf3 r33) {
        /*
            Method dump skipped, instruction units count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b20.T(java.lang.String, kf3):java.lang.Object");
    }

    public void U(xb6 xb6Var) {
        ((Context) this.c).getSharedPreferences((String) this.a, 0).edit().putString("accessToken", y(xb6Var.a)).putString("expiresIn", x(xb6Var.b)).putString("issuedClientTime", x(xb6Var.c)).putString("refreshToken", y(xb6Var.d)).apply();
    }

    public void V(String str) {
        if (str != null) {
            this.a = str;
        } else {
            s16.u("Null backendName");
        }
    }

    public void W(qi1 qi1Var) {
        ((si1) this.c).a.c = qi1Var;
    }

    public void X(p24 p24Var) {
        ((si1) this.c).a.a = p24Var;
    }

    public void Y(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i * 8)));
        }
        this.a = Integer.valueOf(i);
    }

    public void Z(vv6 vv6Var) {
        ((si1) this.c).a.b = vv6Var;
    }

    @Override // defpackage.yt2
    public boolean a() {
        return ((yt2) this.a).a();
    }

    public void a0(long j) {
        ((si1) this.c).a.d = j;
    }

    @Override // defpackage.yt2
    public ks3 b(b bVar, LogSessionId logSessionId) {
        ks3 ks3VarB = ((yt2) this.a).b(bVar, logSessionId);
        this.c = ks3VarB.d.getCanonicalName();
        return ks3VarB;
    }

    public void b0(ad3 ad3Var, int i, int i2, int i3) {
        int i4 = ad3Var.a0;
        int i5 = ad3Var.b0;
        ad3Var.a0 = 0;
        ad3Var.b0 = 0;
        ad3Var.K(i2);
        ad3Var.H(i3);
        if (i4 < 0) {
            ad3Var.a0 = 0;
        } else {
            ad3Var.a0 = i4;
        }
        if (i5 < 0) {
            ad3Var.b0 = 0;
        } else {
            ad3Var.b0 = i5;
        }
        ad3 ad3Var2 = (ad3) this.c;
        ad3Var2.s0 = i;
        ad3Var2.Q();
    }

    @Override // defpackage.yt2
    public boolean c() {
        return ((yt2) this.a).c();
    }

    public LocaleList c0() {
        LocaleManager localeManagerB;
        LocaleList systemLocales;
        if (Build.VERSION.SDK_INT >= 33 && (localeManagerB = h5.b(((Context) this.c).getSystemService(h5.h()))) != null && (systemLocales = localeManagerB.getSystemLocales()) != null) {
            return systemLocales;
        }
        LocaleList localeList = LocaleList.getDefault();
        localeList.getClass();
        return localeList;
    }

    @Override // defpackage.yt2
    public ks3 d(b bVar, LogSessionId logSessionId) {
        ks3 ks3VarD = ((yt2) this.a).d(bVar, logSessionId);
        this.b = ks3VarD.d.getCanonicalName();
        return ks3VarD;
    }

    public void d0(ad3 ad3Var) {
        ArrayList arrayList = (ArrayList) this.a;
        arrayList.clear();
        int size = ad3Var.p0.size();
        for (int i = 0; i < size; i++) {
            zc3 zc3Var = (zc3) ad3Var.p0.get(i);
            int[] iArr = zc3Var.o0;
            if (iArr[0] == 3 || iArr[1] == 3) {
                arrayList.add(zc3Var);
            }
        }
        ad3Var.r0.b = true;
    }

    public synchronized void e(rq6 rq6Var, sp4 sp4Var) {
        hb hbVar = (hb) ((HashMap) this.a).put(rq6Var, new hb(rq6Var, sp4Var, (ReferenceQueue) this.b));
        if (hbVar != null) {
            hbVar.c = null;
            hbVar.clear();
        }
    }

    public yd f() throws GeneralSecurityException {
        z86 z86Var;
        f51 f51VarA;
        fe feVar = (fe) this.a;
        if (feVar == null || (z86Var = (z86) this.b) == null) {
            s16.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (feVar.c != ((f51) z86Var.a).a.length) {
            s16.m("Key size mismatch");
            return null;
        }
        ee eeVar = feVar.e;
        ee eeVar2 = ee.f;
        if (eeVar != eeVar2 && ((Integer) this.c) == null) {
            s16.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (eeVar == eeVar2 && ((Integer) this.c) != null) {
            s16.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (eeVar == eeVar2) {
            f51VarA = f51.a(new byte[0]);
        } else if (eeVar == ee.e || eeVar == ee.d) {
            f51VarA = f51.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.c).intValue()).array());
        } else {
            if (eeVar != ee.c) {
                lb8.v(((fe) this.a).e, "Unknown AesCmacParametersParameters.Variant: ");
                return null;
            }
            f51VarA = f51.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.c).intValue()).array());
        }
        return new yd((fe) this.a, f51VarA);
    }

    public fe g() {
        Integer num = (Integer) this.a;
        if (num == null) {
            s16.m("key size not set");
            return null;
        }
        if (((Integer) this.b) == null) {
            s16.m("tag size not set");
            return null;
        }
        if (((ee) this.c) != null) {
            return new fe(num.intValue(), ((Integer) this.b).intValue(), (ee) this.c);
        }
        s16.m("variant not set");
        return null;
    }

    public ye h() throws GeneralSecurityException {
        z86 z86Var;
        cf cfVar = (cf) this.a;
        if (cfVar == null || (z86Var = (z86) this.b) == null) {
            s16.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (cfVar.c != ((f51) z86Var.a).a.length) {
            s16.m("Key size mismatch");
            return null;
        }
        bf bfVar = cfVar.f;
        bf bfVar2 = bf.e;
        if (bfVar != bfVar2 && ((Integer) this.c) == null) {
            s16.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (bfVar == bfVar2 && ((Integer) this.c) != null) {
            s16.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (bfVar == bfVar2) {
            f51.a(new byte[0]);
        } else if (bfVar == bf.d) {
            f51.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.c).intValue()).array());
        } else {
            if (bfVar != bf.c) {
                lb8.v(((cf) this.a).f, "Unknown AesEaxParameters.Variant: ");
                return null;
            }
            f51.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.c).intValue()).array());
        }
        return new ye();
    }

    @Override // defpackage.cf5
    public synchronized void i() {
        ((rbc) this.b).T();
    }

    public kf j() throws GeneralSecurityException {
        z86 z86Var;
        of ofVar = (of) this.a;
        if (ofVar == null || (z86Var = (z86) this.b) == null) {
            s16.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (ofVar.c != ((f51) z86Var.a).a.length) {
            s16.m("Key size mismatch");
            return null;
        }
        nf nfVar = ofVar.f;
        nf nfVar2 = nf.e;
        if (nfVar != nfVar2 && ((Integer) this.c) == null) {
            s16.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (nfVar == nfVar2 && ((Integer) this.c) != null) {
            s16.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (nfVar == nfVar2) {
            f51.a(new byte[0]);
        } else if (nfVar == nf.d) {
            f51.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.c).intValue()).array());
        } else {
            if (nfVar != nf.c) {
                lb8.v(((of) this.a).f, "Unknown AesGcmParameters.Variant: ");
                return null;
            }
            f51.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.c).intValue()).array());
        }
        return new kf();
    }

    @Override // defpackage.bf5
    public synchronized void k() {
        ((rbc) this.b).k();
    }

    public tf l() throws GeneralSecurityException {
        z86 z86Var;
        xf xfVar = (xf) this.a;
        if (xfVar == null || (z86Var = (z86) this.b) == null) {
            s16.m("Cannot build without parameters and/or key material");
            return null;
        }
        if (xfVar.c != ((f51) z86Var.a).a.length) {
            s16.m("Key size mismatch");
            return null;
        }
        wf wfVar = xfVar.d;
        wf wfVar2 = wf.e;
        if (wfVar != wfVar2 && ((Integer) this.c) == null) {
            s16.m("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (wfVar == wfVar2 && ((Integer) this.c) != null) {
            s16.m("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        if (wfVar == wfVar2) {
            f51.a(new byte[0]);
        } else if (wfVar == wf.d) {
            f51.a(ByteBuffer.allocate(5).put((byte) 0).putInt(((Integer) this.c).intValue()).array());
        } else {
            if (wfVar != wf.c) {
                lb8.v(((xf) this.a).d, "Unknown AesGcmSivParameters.Variant: ");
                return null;
            }
            f51.a(ByteBuffer.allocate(5).put((byte) 1).putInt(((Integer) this.c).intValue()).array());
        }
        return new tf();
    }

    @Override // defpackage.bf5
    public void m(ff5 ff5Var) {
        ((dqc) this.c).f(new no1(0, this, ff5Var), true);
    }

    public zp n() {
        Object objO;
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList == null || arrayList.isEmpty()) {
            oq3.n("Details of the products must be provided.");
            return null;
        }
        ArrayList arrayList2 = (ArrayList) this.b;
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                if (((ms0) obj) == null) {
                    oq3.n("ProductDetailsParams cannot be null.");
                    return null;
                }
            }
        }
        zp zpVar = new zp();
        zpVar.a = !((ms0) ((ArrayList) this.b).get(0)).a.b.optString("packageName").isEmpty();
        zpVar.b = (String) this.a;
        d76 d76Var = (d76) this.c;
        d76Var.getClass();
        boolean z = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
        boolean zIsEmpty = TextUtils.isEmpty(null);
        if (z && !zIsEmpty) {
            oq3.n("Please provide Old SKU purchase information(token/id) or original external transaction id, not both.");
            return null;
        }
        if (!d76Var.b && !z && zIsEmpty) {
            oq3.n("Old SKU purchase information(token/id) or original external transaction id must be provided.");
            return null;
        }
        zpVar.c = new mnf(14);
        zpVar.e = new ArrayList();
        ArrayList arrayList3 = (ArrayList) this.b;
        if (arrayList3 != null) {
            objO = l4e.o(arrayList3);
        } else {
            b2e b2eVar = l4e.b;
            objO = obe.e;
        }
        zpVar.d = objO;
        return zpVar;
    }

    @Override // defpackage.bf5
    public synchronized void o() {
        ((rbc) this.b).o();
        dqc dqcVar = (dqc) this.c;
        df5 df5Var = (df5) this.a;
        Objects.requireNonNull(df5Var);
        dqcVar.f(new oo1(df5Var, 0), true);
    }

    public fk0 p() {
        String strConcat = ((String) this.a) == null ? " backendName" : "";
        if (((ba9) this.c) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new fk0((String) this.a, (byte[]) this.b, (ba9) this.c);
        }
        oq3.j("Missing required properties:".concat(strConcat));
        return null;
    }

    public synchronized k08 q(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.a;
            int size = arrayList2.size();
            boolean z = false;
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                l48 l48Var = (l48) obj;
                if (((HashSet) this.b).contains(l48Var)) {
                    z = true;
                } else if (l48Var.a.isAssignableFrom(cls) && l48Var.b.isAssignableFrom(cls2)) {
                    ((HashSet) this.b).add(l48Var);
                    arrayList.add(l48Var.c.p(this));
                    ((HashSet) this.b).remove(l48Var);
                }
            }
            if (arrayList.size() > 1) {
                return new d60(2, arrayList, (zr2) this.c);
            }
            if (arrayList.size() == 1) {
                return (k08) arrayList.get(0);
            }
            if (z) {
                return A1;
            }
            throw new Registry$NoModelLoaderAvailableException("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        } catch (Throwable th) {
            ((HashSet) this.b).clear();
            throw th;
        }
    }

    @Override // defpackage.cf5
    public synchronized void r(ff5 ff5Var, long j) {
        ((rbc) this.b).D(ff5Var, j);
    }

    public synchronized ArrayList s(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) this.a;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                l48 l48Var = (l48) obj;
                if (!((HashSet) this.b).contains(l48Var) && l48Var.a.isAssignableFrom(cls)) {
                    ((HashSet) this.b).add(l48Var);
                    arrayList.add(l48Var.c.p(this));
                    ((HashSet) this.b).remove(l48Var);
                }
            }
        } catch (Throwable th) {
            ((HashSet) this.b).clear();
            throw th;
        }
        return arrayList;
    }

    public void u(hb hbVar) {
        fu9 fu9Var;
        synchronized (this) {
            ((HashMap) this.a).remove(hbVar.a);
            if (hbVar.b && (fu9Var = hbVar.c) != null) {
                ((ep4) this.c).e(hbVar.a, new sp4(fu9Var, true, false, hbVar.a, (ep4) this.c));
            }
        }
    }

    public void v(Bundle bundle) {
        HashSet hashSet = (HashSet) this.b;
        String string = ((Context) this.c).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (j86.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    w((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        }
    }

    public Object w(Class cls, HashSet hashSet) {
        Object objB;
        HashMap map = (HashMap) this.a;
        if (Trace.isEnabled()) {
            try {
                dcf.a(cls.getSimpleName());
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objB = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                j86 j86Var = (j86) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listA = j86Var.a();
                if (!listA.isEmpty()) {
                    for (Class cls2 : listA) {
                        if (!map.containsKey(cls2)) {
                            w(cls2, hashSet);
                        }
                    }
                }
                objB = j86Var.b((Context) this.c);
                hashSet.remove(cls);
                map.put(cls, objB);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return objB;
    }

    public String x(long j) {
        return ((zw9) this.b).B((Context) this.c, String.valueOf(j));
    }

    public String y(String str) {
        return ((zw9) this.b).B((Context) this.c, str);
    }

    public b20(int i) {
        int i2 = 12;
        switch (i) {
            case 7:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new gb(0));
                this.a = new HashMap();
                this.b = new ReferenceQueue();
                executorServiceNewSingleThreadExecutor.execute(new i6(this, 1));
                break;
            case 13:
                this.c = new sm6(i2);
                break;
            case 16:
                this.a = new s9b(16);
                long[] jArr = qaa.a;
                this.b = new q68();
                this.c = new sm6(i2);
                break;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                this.a = j.f(null);
                this.b = j.f(null);
                this.c = j.f(Double.valueOf(0.0d));
                break;
            default:
                this.a = new HashMap();
                this.b = new HashMap();
                this.c = null;
                break;
        }
    }

    public b20(Application application, zh1 zh1Var, rz rzVar) {
        zh1Var.getClass();
        this.a = application;
        this.b = zh1Var;
        this.c = rzVar;
    }

    public b20(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        zw9 zw9Var = ao4.a;
        this.c = applicationContext;
        this.a = ch0.i("com.linecorp.linesdk.accesstoken.", str);
        this.b = zw9Var;
    }

    public b20(we5 we5Var, df5 df5Var, df5 df5Var2, dqc dqcVar) {
        crf.h(df5Var != df5Var2, "Creating a self loop in the chain: %s", df5Var);
        this.a = df5Var;
        this.b = new rbc(we5Var, df5Var2, dqcVar);
        this.c = dqcVar;
    }

    public /* synthetic */ b20(Object obj) {
        this.a = obj;
    }

    public b20(String str, ma5 ma5Var, ma5 ma5Var2) {
        ma5Var.getClass();
        ma5Var2.getClass();
        this.a = str;
        this.b = ma5Var;
        this.c = ma5Var2;
    }
}
