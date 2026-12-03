package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.Arrays;
import java.util.concurrent.Executor;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class edf {
    public static final qu6 a = new qu6(6);

    public static final void a(z23 z23Var, ma5 ma5Var, Modifier modifier, boolean z, xv7 xv7Var, eq8 eq8Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1325192924);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(z23Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(ma5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.g(modifier) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.i(null) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= qc5Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= qc5Var.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= qc5Var.g(xv7Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= qc5Var.g(eq8Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= qc5Var.g(null) ? 67108864 : 33554432;
        }
        if (qc5Var.V(i2 & 1, (38347923 & i2) != 38347922)) {
            Modifier modifierG = xbf.g(m8b.o(m8b.d(n5e.c(modifier, null, bx9.a(0.0f, 6, 0L, true), z, null, ma5Var, 24), 1.0f), 112.0f, 48.0f, 280.0f, 8), eq8Var);
            z1a z1aVarA = y1a.a(kjd.a, mm5.y1, qc5Var, 48);
            int iB = cjf.b(qc5Var);
            gx8 gx8VarM = qc5Var.m();
            Modifier modifierF = gjf.f(qc5Var, modifierG);
            m43.r.getClass();
            f63 f63Var = l43.b;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(l43.f, qc5Var, z1aVarA);
            bjf.j(l43.e, qc5Var, gx8VarM);
            nr nrVar = l43.g;
            if (qc5Var.S || !rg6.d(qc5Var.S(), Integer.valueOf(iB))) {
                hh3.v(iB, qc5Var, iB, nrVar);
            }
            bjf.j(l43.d, qc5Var, modifierF);
            c5c.a(((yfc) qc5Var.k(agc.a)).m, xse.k(865999929, new ew7(xv7Var, z, z23Var), qc5Var), qc5Var, 48);
            qc5Var.q(true);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new hr0(z23Var, ma5Var, modifier, z, xv7Var, eq8Var, i);
        }
    }

    public static int b(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 90) {
            return 1;
        }
        if (i == 180) {
            return 2;
        }
        if (i == 270) {
            return 3;
        }
        oq3.n(oe9.j(i, "Invalid rotation: "));
        return 0;
    }

    public static ColorStateList c(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!e(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i = typedValue.type;
        if (i == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i >= 28 && i <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = ew2.a;
        try {
            return ew2.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    public static jn d(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) {
        jn jnVarI;
        if (e(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            int i2 = typedValue.type;
            if (i2 >= 28 && i2 <= 31) {
                return new jn((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                jnVarI = jn.i(typedArray.getResourceId(i, 0), theme, typedArray.getResources());
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                jnVarI = null;
            }
            if (jnVarI != null) {
                return jnVarI;
            }
        }
        return new jn((Shader) null, (ColorStateList) null, 0);
    }

    public static boolean e(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static void f(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static TypedArray g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0188 A[Catch: all -> 0x0185, TRY_ENTER, TryCatch #23 {all -> 0x0185, blocks: (B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d), top: B:271:0x0164, outer: #34 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0199 A[Catch: IllegalStateException -> 0x017f, IOException -> 0x0181, FileNotFoundException -> 0x0183, TRY_LEAVE, TryCatch #34 {FileNotFoundException -> 0x0183, IOException -> 0x0181, IllegalStateException -> 0x017f, blocks: (B:86:0x015c, B:91:0x017a, B:109:0x0199, B:107:0x0196, B:106:0x0193, B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d, B:103:0x018e), top: B:293:0x015c, inners: #23, #31 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x01af  */
    /* JADX WARN: Code duplicated, block: B:126:0x01d9 A[Catch: all -> 0x01e7, TRY_LEAVE, TryCatch #8 {all -> 0x01e7, blocks: (B:124:0x01cd, B:126:0x01d9, B:135:0x01ea), top: B:256:0x01cd, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01ea A[Catch: all -> 0x01e7, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x01e7, blocks: (B:124:0x01cd, B:126:0x01d9, B:135:0x01ea), top: B:256:0x01cd, outer: #36 }] */
    /* JADX WARN: Code duplicated, block: B:146:0x0207  */
    /* JADX WARN: Code duplicated, block: B:150:0x0211  */
    /* JADX WARN: Code duplicated, block: B:151:0x0215  */
    /* JADX WARN: Code duplicated, block: B:160:0x0237 A[Catch: all -> 0x0275, TryCatch #17 {all -> 0x0275, blocks: (B:158:0x0231, B:160:0x0237, B:161:0x023b, B:163:0x0241), top: B:266:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0241 A[Catch: all -> 0x0275, TRY_LEAVE, TryCatch #17 {all -> 0x0275, blocks: (B:158:0x0231, B:160:0x0237, B:161:0x023b, B:163:0x0241), top: B:266:0x0231 }] */
    /* JADX WARN: Code duplicated, block: B:229:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:233:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:240:0x02de  */
    /* JADX WARN: Code duplicated, block: B:265:0x0107 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0231 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:271:0x0164 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x0219 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x01c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:0x0246 A[EDGE_INSN: B:294:0x0246->B:165:0x0246 BREAK  A[LOOP:0: B:161:0x023b->B:295:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:55:0x0111 A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_LEAVE, TryCatch #15 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:265:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x012d A[Catch: all -> 0x0126, IllegalStateException -> 0x0129, IOException -> 0x012b, TRY_ENTER, TryCatch #15 {IOException -> 0x012b, blocks: (B:53:0x0107, B:55:0x0111, B:66:0x012d, B:67:0x0132), top: B:265:0x0107, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0170 A[Catch: all -> 0x0185, TRY_LEAVE, TryCatch #23 {all -> 0x0185, blocks: (B:88:0x0164, B:90:0x0170, B:101:0x0188, B:102:0x018d), top: B:271:0x0164, outer: #34 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.io.ByteArrayOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v27, types: [int] */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v30 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v44 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48 */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.FileInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v50 */
    /* JADX WARN: Type inference failed for: r7v51 */
    /* JADX WARN: Type inference failed for: r7v52 */
    /* JADX WARN: Type inference failed for: r7v53 */
    /* JADX WARN: Type inference failed for: r7v54 */
    /* JADX WARN: Type inference failed for: r7v55 */
    /* JADX WARN: Type inference failed for: r7v56 */
    /* JADX WARN: Type inference failed for: r7v57 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v62 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v16 */
    public static void h(Context context, Executor executor, eb9 eb9Var, boolean z) {
        boolean z2;
        ?? C;
        byte[] bArr;
        a44[] a44VarArrN;
        a44[] a44VarArr;
        eb9 eb9Var2;
        a44[] a44VarArr2;
        byte[] bArr2;
        ?? r7;
        byte[] bArr3;
        ?? r8;
        boolean z3;
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        FileOutputStream fileOutputStream;
        Throwable th2;
        FileChannel channel;
        FileLock fileLockTryLock;
        byte[] bArr4;
        int i;
        ?? r9;
        boolean z4;
        ?? byteArrayOutputStream;
        ?? r10;
        r34 r34Var;
        ?? r11;
        FileInputStream fileInputStreamC;
        ?? r12;
        ?? r13;
        boolean z5;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j = dataInputStream.readLong();
                            dataInputStream.close();
                            z5 = j == packageInfo.lastUpdateTime;
                            if (z5) {
                                eb9Var.f(2, null);
                            }
                        } catch (Throwable th3) {
                            try {
                                dataInputStream.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (IOException unused) {
                        z5 = false;
                    }
                } else {
                    z5 = false;
                }
                if (z5) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    oc9.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            r34 r34Var2 = new r34(assets, executor, eb9Var, name, file2);
            byte[] bArr5 = (byte[]) r34Var2.e;
            if (bArr5 != null) {
                if (!file2.exists()) {
                    try {
                        if (file2.createNewFile()) {
                            r34Var2.b = true;
                            C = r34Var2.c(assets, "dexopt/baseline.prof");
                            bArr = idf.a;
                            if (C != 0) {
                                if (Arrays.equals(bArr, xpf.b(C, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                a44VarArrN = idf.n(C, xpf.b(C, 4), (String) r34Var2.h);
                                C.close();
                                r34Var2.i = a44VarArrN;
                            }
                            a44VarArr = (a44[]) r34Var2.i;
                            if (a44VarArr != null) {
                                C = "dexopt/baseline.profm";
                                fileInputStreamC = r34Var2.c(assets, "dexopt/baseline.profm");
                                r11 = C;
                                if (fileInputStreamC == null) {
                                    if (fileInputStreamC != null) {
                                        fileInputStreamC.close();
                                        r11 = C;
                                    }
                                    r34Var = null;
                                    C = r11;
                                } else {
                                    if (Arrays.equals(idf.b, xpf.b(fileInputStreamC, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    byte[] bArrB = xpf.b(fileInputStreamC, 4);
                                    r34Var2.i = idf.k(fileInputStreamC, bArrB, bArr5, a44VarArr);
                                    fileInputStreamC.close();
                                    r34Var = r34Var2;
                                    C = bArrB;
                                }
                                if (r34Var != null) {
                                    r34Var2 = r34Var;
                                }
                            }
                            eb9Var2 = (eb9) r34Var2.d;
                            a44VarArr2 = (a44[]) r34Var2.i;
                            bArr2 = (byte[]) r34Var2.e;
                            r7 = C;
                            r7 = C;
                            if (a44VarArr2 != null) {
                                byteArrayOutputStream = r34Var2.b;
                                if (byteArrayOutputStream != 0) {
                                    oq3.j("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                byteArrayOutputStream.write(bArr);
                                byteArrayOutputStream.write(bArr2);
                                if (idf.s(byteArrayOutputStream, bArr2, a44VarArr2)) {
                                    r34Var2.f = byteArrayOutputStream.toByteArray();
                                    byteArrayOutputStream.close();
                                    r10 = byteArrayOutputStream;
                                    r34Var2.i = null;
                                    r7 = r10;
                                } else {
                                    eb9Var2.f(5, null);
                                    r34Var2.i = null;
                                    byteArrayOutputStream.close();
                                    r7 = byteArrayOutputStream;
                                }
                            }
                            bArr3 = (byte[]) r34Var2.f;
                            if (bArr3 != null) {
                                if (r34Var2.b) {
                                    oq3.j("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                fileOutputStream = new FileOutputStream((File) r34Var2.g);
                                channel = fileOutputStream.getChannel();
                                fileLockTryLock = channel.tryLock();
                                if (fileLockTryLock != null) {
                                    if (fileLockTryLock.isValid()) {
                                        bArr4 = new byte[512];
                                        while (true) {
                                            i = byteArrayInputStream.read(bArr4);
                                            if (i > 0) {
                                                break;
                                                break;
                                            }
                                            fileOutputStream.write(bArr4, 0, i);
                                        }
                                        r9 = 1;
                                        r34Var2.d(1, null);
                                        fileLockTryLock.close();
                                        channel.close();
                                        fileOutputStream.close();
                                        byteArrayInputStream.close();
                                        r34Var2.f = null;
                                        r34Var2.i = null;
                                        z3 = true;
                                    }
                                }
                                throw new IOException("Unable to acquire a lock on the underlying file channel.");
                            }
                            z3 = false;
                            r9 = 1;
                            if (z3) {
                                f(packageInfo, filesDir);
                            }
                            z4 = z3;
                            r12 = r9;
                        } else {
                            r34Var2.d(4, null);
                        }
                    } catch (IOException unused2) {
                        z2 = true;
                        r34Var2.d(4, null);
                    }
                } else if (file2.canWrite()) {
                    r34Var2.b = true;
                    try {
                        C = r34Var2.c(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e) {
                        eb9Var.f(6, e);
                        C = 0;
                    } catch (IOException e2) {
                        eb9Var.f(7, e2);
                        C = 0;
                    }
                    bArr = idf.a;
                    try {
                        if (C != 0) {
                            try {
                                try {
                                    if (Arrays.equals(bArr, xpf.b(C, 4))) {
                                        throw new IllegalStateException("Invalid magic");
                                    }
                                    a44VarArrN = idf.n(C, xpf.b(C, 4), (String) r34Var2.h);
                                    try {
                                        C.close();
                                    } catch (IOException e3) {
                                        eb9Var.f(7, e3);
                                    }
                                    r34Var2.i = a44VarArrN;
                                } catch (IOException e4) {
                                    eb9Var.f(7, e4);
                                    try {
                                        C.close();
                                    } catch (IOException e5) {
                                        eb9Var.f(7, e5);
                                    }
                                    a44VarArrN = null;
                                }
                            } catch (IllegalStateException e6) {
                                eb9Var.f(8, e6);
                                C.close();
                                a44VarArrN = null;
                            }
                        }
                        a44VarArr = (a44[]) r34Var2.i;
                        if (a44VarArr != null && (C = Build.VERSION.SDK_INT) >= 31) {
                            try {
                                C = "dexopt/baseline.profm";
                                fileInputStreamC = r34Var2.c(assets, "dexopt/baseline.profm");
                                r11 = C;
                                if (fileInputStreamC == null) {
                                    try {
                                        if (Arrays.equals(idf.b, xpf.b(fileInputStreamC, 4))) {
                                            throw new IllegalStateException("Invalid magic");
                                        }
                                        byte[] bArrB2 = xpf.b(fileInputStreamC, 4);
                                        r34Var2.i = idf.k(fileInputStreamC, bArrB2, bArr5, a44VarArr);
                                        fileInputStreamC.close();
                                        r34Var = r34Var2;
                                        C = bArrB2;
                                    } catch (Throwable th5) {
                                        try {
                                            fileInputStreamC.close();
                                            throw th5;
                                        } catch (Throwable th6) {
                                            th5.addSuppressed(th6);
                                            throw th5;
                                        }
                                    }
                                } else {
                                    if (fileInputStreamC != null) {
                                        fileInputStreamC.close();
                                        r11 = C;
                                    }
                                    r34Var = null;
                                    C = r11;
                                }
                            } catch (FileNotFoundException e7) {
                                eb9Var.f(9, e7);
                                r11 = C;
                                r34Var = null;
                                C = r11;
                            } catch (IOException e8) {
                                eb9Var.f(7, e8);
                                r11 = C;
                                r34Var = null;
                                C = r11;
                            } catch (IllegalStateException e9) {
                                r34Var2.i = null;
                                eb9Var.f(8, e9);
                                r11 = C;
                                r34Var = null;
                                C = r11;
                            }
                            if (r34Var != null) {
                                r34Var2 = r34Var;
                            }
                        }
                        eb9Var2 = (eb9) r34Var2.d;
                        a44VarArr2 = (a44[]) r34Var2.i;
                        bArr2 = (byte[]) r34Var2.e;
                        r7 = C;
                        r7 = C;
                        if (a44VarArr2 != null && bArr2 != null) {
                            byteArrayOutputStream = r34Var2.b;
                            if (byteArrayOutputStream != 0) {
                                oq3.j("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                return;
                            }
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byteArrayOutputStream.write(bArr);
                                    byteArrayOutputStream.write(bArr2);
                                    if (idf.s(byteArrayOutputStream, bArr2, a44VarArr2)) {
                                        eb9Var2.f(5, null);
                                        r34Var2.i = null;
                                        byteArrayOutputStream.close();
                                        r7 = byteArrayOutputStream;
                                    } else {
                                        r34Var2.f = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.close();
                                        r10 = byteArrayOutputStream;
                                        r34Var2.i = null;
                                        r7 = r10;
                                    }
                                } catch (Throwable th7) {
                                    try {
                                        byteArrayOutputStream.close();
                                        throw th7;
                                    } catch (Throwable th8) {
                                        th7.addSuppressed(th8);
                                        throw th7;
                                    }
                                }
                            } catch (IOException e10) {
                                eb9Var2.f(7, e10);
                                r10 = byteArrayOutputStream;
                            } catch (IllegalStateException e11) {
                                eb9Var2.f(8, e11);
                                r10 = byteArrayOutputStream;
                            }
                        }
                        bArr3 = (byte[]) r34Var2.f;
                        if (bArr3 != null) {
                            z3 = false;
                            r9 = 1;
                        } else {
                            try {
                                if (r34Var2.b) {
                                    oq3.j("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                    return;
                                }
                                try {
                                    try {
                                        byteArrayInputStream = new ByteArrayInputStream(bArr3);
                                        try {
                                            try {
                                                fileOutputStream = new FileOutputStream((File) r34Var2.g);
                                                try {
                                                    try {
                                                        channel = fileOutputStream.getChannel();
                                                        try {
                                                            fileLockTryLock = channel.tryLock();
                                                            try {
                                                                try {
                                                                    if (fileLockTryLock != null) {
                                                                        try {
                                                                            if (fileLockTryLock.isValid()) {
                                                                                bArr4 = new byte[512];
                                                                                while (true) {
                                                                                    i = byteArrayInputStream.read(bArr4);
                                                                                    if (i > 0) {
                                                                                        break;
                                                                                    } else {
                                                                                        fileOutputStream.write(bArr4, 0, i);
                                                                                    }
                                                                                }
                                                                                r9 = 1;
                                                                                r34Var2.d(1, null);
                                                                                fileLockTryLock.close();
                                                                                channel.close();
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                r34Var2.f = null;
                                                                                r34Var2.i = null;
                                                                                z3 = true;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            Throwable th10 = th;
                                                                            if (fileLockTryLock == null) {
                                                                                throw th10;
                                                                            }
                                                                            try {
                                                                                fileLockTryLock.close();
                                                                                throw th10;
                                                                            } catch (Throwable th11) {
                                                                                th10.addSuppressed(th11);
                                                                                throw th10;
                                                                            }
                                                                        }
                                                                    }
                                                                    throw new IOException("Unable to acquire a lock on the underlying file channel.");
                                                                } catch (Throwable th12) {
                                                                    th = th12;
                                                                    Throwable th13 = th;
                                                                    if (channel == null) {
                                                                        throw th13;
                                                                    }
                                                                    try {
                                                                        channel.close();
                                                                        throw th13;
                                                                    } catch (Throwable th14) {
                                                                        th13.addSuppressed(th14);
                                                                        throw th13;
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                        }
                                                    } catch (Throwable th17) {
                                                        th = th17;
                                                        th2 = th;
                                                        try {
                                                            fileOutputStream.close();
                                                            throw th2;
                                                        } catch (Throwable th18) {
                                                            th2.addSuppressed(th18);
                                                            throw th2;
                                                        }
                                                    }
                                                } catch (Throwable th19) {
                                                    th = th19;
                                                    th2 = th;
                                                    fileOutputStream.close();
                                                    throw th2;
                                                }
                                            } catch (Throwable th20) {
                                                th = th20;
                                                th = th;
                                                try {
                                                    byteArrayInputStream.close();
                                                    throw th;
                                                } catch (Throwable th21) {
                                                    th.addSuppressed(th21);
                                                    throw th;
                                                }
                                            }
                                        } catch (Throwable th22) {
                                            th = th22;
                                            th = th;
                                            byteArrayInputStream.close();
                                            throw th;
                                        }
                                    } catch (FileNotFoundException e12) {
                                        e = e12;
                                        r34Var2.d(6, e);
                                        r8 = r7;
                                        r34Var2.f = null;
                                        r34Var2.i = null;
                                        z3 = false;
                                        r9 = r8;
                                    } catch (IOException e13) {
                                        e = e13;
                                        r34Var2.d(7, e);
                                        r8 = r7;
                                        r34Var2.f = null;
                                        r34Var2.i = null;
                                        z3 = false;
                                        r9 = r8;
                                    }
                                } catch (FileNotFoundException e14) {
                                    e = e14;
                                    r7 = 1;
                                    r34Var2.d(6, e);
                                    r8 = r7;
                                    r34Var2.f = null;
                                    r34Var2.i = null;
                                    z3 = false;
                                    r9 = r8;
                                } catch (IOException e15) {
                                    e = e15;
                                    r7 = 1;
                                    r34Var2.d(7, e);
                                    r8 = r7;
                                    r34Var2.f = null;
                                    r34Var2.i = null;
                                    z3 = false;
                                    r9 = r8;
                                }
                            } catch (Throwable th23) {
                                r34Var2.f = null;
                                r34Var2.i = null;
                                throw th23;
                            }
                        }
                        if (z3) {
                            f(packageInfo, filesDir);
                        }
                        z4 = z3;
                        r12 = r9;
                    } catch (Throwable th24) {
                        try {
                            C.close();
                            throw th24;
                        } catch (IOException e16) {
                            eb9Var.f(7, e16);
                            throw th24;
                        }
                    }
                } else {
                    r34Var2.d(4, null);
                }
                if (z4 || !z) {
                    r13 = 0;
                } else {
                    r13 = r12;
                }
                oc9.c(context, r13);
            }
            r34Var2.d(3, Integer.valueOf(Build.VERSION.SDK_INT));
            z2 = true;
            z4 = false;
            r12 = z2;
            if (z4) {
                r13 = 0;
            } else {
                r13 = 0;
            }
            oc9.c(context, r13);
        } catch (PackageManager.NameNotFoundException e17) {
            eb9Var.f(7, e17);
            oc9.c(context, false);
        }
    }
}
