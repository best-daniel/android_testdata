package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.os.PersistableBundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.j;
import androidx.media3.common.b;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.a;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.pickle.client.R;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.ECPublicKeySpec;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.Executor;
import java.util.zip.Adler32;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class i46 implements j46, fh8, coa, qb5, rb5, e99, d9a {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public i46(m30 m30Var, bpc bpcVar, az7 az7Var) {
        f08 f08Var;
        int i;
        int i2;
        this.a = 12;
        this.b = m30Var;
        this.c = new ArrayList();
        az7 az7Var2 = az7Var;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            f08Var = f08.ECI;
            i = 1;
            if (az7Var2 == null) {
                break;
            }
            int i5 = az7Var2.c;
            int i6 = i3 + az7Var2.d;
            az7 az7Var3 = az7Var2.e;
            int i7 = i4;
            f08 f08Var2 = az7Var2.a;
            boolean z = (f08Var2 == f08.BYTE && az7Var3 == null && i5 != 0) || !(az7Var3 == null || i5 == az7Var3.c);
            i = z ? 1 : i7;
            if (az7Var3 == null || az7Var3.a != f08Var2 || z) {
                ((ArrayList) this.c).add(0, new bz7(this, f08Var2, az7Var2.b, i5, i6));
                i2 = 0;
            } else {
                i2 = i6;
            }
            if (z) {
                ((ArrayList) this.c).add(0, new bz7(this, f08Var, az7Var2.b, az7Var2.c, 0));
            }
            i4 = i;
            az7Var2 = az7Var3;
            i3 = i2;
        }
        int i8 = i4;
        boolean z2 = m30Var.b;
        rq4 rq4Var = (rq4) m30Var.e;
        if (z2) {
            bz7 bz7Var = (bz7) ((ArrayList) this.c).get(0);
            if (bz7Var != null && bz7Var.a != f08Var && i8 != 0) {
                ((ArrayList) this.c).add(0, new bz7(this, f08Var, 0, 0, 0));
            }
            ((ArrayList) this.c).add(((bz7) ((ArrayList) this.c).get(0)).a == f08Var ? 1 : 0, new bz7(this, f08.FNC1_FIRST_POSITION, 0, 0, 0));
        }
        int i9 = bpcVar.a;
        int i10 = 26;
        int iB = hh3.B(i9 <= 9 ? 1 : i9 <= 26 ? 2 : 3);
        if (iB == 0) {
            i10 = 9;
        } else if (iB != 1) {
            i = 27;
            i10 = 40;
        } else {
            i = 10;
        }
        int iW = w(bpcVar);
        while (i9 < i10 && !mn4.c(iW, bpc.c(i9), rq4Var)) {
            i9++;
        }
        while (i9 > i && mn4.c(iW, bpc.c(i9 - 1), rq4Var)) {
            i9--;
        }
        this.d = bpc.c(i9);
    }

    public static final i46 B(pm7 pm7Var, gf gfVar) throws GeneralSecurityException, IOException {
        byte[] bArr = new byte[0];
        ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) pm7Var.a;
        try {
            yn4 yn4VarZ = yn4.z(byteArrayInputStream, jv4.a());
            byteArrayInputStream.close();
            if (yn4VarZ.x().size() == 0) {
                s16.m("empty keyset");
                return null;
            }
            try {
                rt6 rt6VarE = rt6.E(gfVar.b(yn4VarZ.x().i(), bArr), jv4.a());
                if (rt6VarE.z() > 0) {
                    return m(rt6VarE);
                }
                throw new GeneralSecurityException("empty keyset");
            } catch (InvalidProtocolBufferException unused) {
                s16.m("invalid keyset, corrupted key material");
                return null;
            }
        } catch (Throwable th) {
            byteArrayInputStream.close();
            throw th;
        }
    }

    public static int C(i46 i46Var, int i, int i2, byte[] bArr, int i3, int i4) {
        int[] iArr = (int[]) i46Var.d;
        int i5 = 0;
        int i6 = 0;
        while (i5 < i2 && i6 < i3) {
            byte b = bArr[i6];
            int i7 = b & 15;
            i6++;
            int i8 = (b & 255) >> 4;
            if (i4 == 2) {
                if (i7 < 15) {
                    iArr[i + i5] = 2 - (i7 - (((i7 * 205) >> 10) * 5));
                    i5++;
                }
                if (i8 < 15 && i5 < i2) {
                    iArr[i + i5] = 2 - (i8 - (((i8 * 205) >> 10) * 5));
                    i5++;
                }
            } else if (i4 == 4) {
                if (i7 < 9) {
                    iArr[i + i5] = 4 - i7;
                    i5++;
                }
                if (i8 < 9 && i5 < i2) {
                    iArr[i + i5] = 4 - i8;
                    i5++;
                }
            }
        }
        return i5;
    }

    public static int D(i46 i46Var, int i, int i2, byte[] bArr, int i3) {
        int[] iArr = (int[]) i46Var.d;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            int i6 = i5 + 3;
            if (i6 > i3) {
                break;
            }
            int i7 = (((bArr[i5 + 2] & 255) << 16) | ((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255)) & 8388607;
            if (i7 < 8380417) {
                iArr[i + i4] = i7;
                i4++;
            }
            i5 = i6;
        }
        return i4;
    }

    public static byte[] h(BigInteger bigInteger) {
        List listH;
        byte[] byteArray = bigInteger.toByteArray();
        byteArray.getClass();
        int length = byteArray.length;
        if (32 >= length) {
            listH = x40.H(byteArray);
        } else {
            ArrayList arrayList = new ArrayList(32);
            for (int i = length - 32; i < length; i++) {
                arrayList.add(Byte.valueOf(byteArray[i]));
            }
            listH = arrayList;
        }
        byte[] bArrQ0 = jv2.q0(listH);
        return x40.E(new byte[32 - bArrQ0.length], bArrQ0);
    }

    public static final i46 m(rt6 rt6Var) throws GeneralSecurityException {
        if (rt6Var.z() <= 0) {
            s16.m("empty keyset");
            return null;
        }
        ArrayList arrayList = new ArrayList(rt6Var.z());
        for (qt6 qt6Var : rt6Var.A()) {
            qt6Var.getClass();
            try {
                try {
                    b1f b1fVarA = s68.b.a(ge9.a(qt6Var.x().z(), qt6Var.x().A(), qt6Var.x().y(), qt6Var.z(), qt6Var.z() == io8.RAW ? null : Integer.valueOf(qt6Var.y())));
                    int iOrdinal = qt6Var.A().ordinal();
                    if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                        throw new GeneralSecurityException("Unknown key status");
                    }
                    arrayList.add(new st6(b1fVarA));
                } catch (GeneralSecurityException unused) {
                    arrayList.add(null);
                }
            } catch (GeneralSecurityException e) {
                throw new TinkBugException("Creating a protokey serialization failed", e);
            }
        }
        return new i46(rt6Var, Collections.unmodifiableList(arrayList));
    }

    public void A(byte[] bArr, int i) {
        int[] iArr = (int[]) this.d;
        int i2 = ((gm7) this.b).d;
        int i3 = 0;
        if (i2 != 2) {
            if (i2 == 4) {
                while (i3 < 128) {
                    int i4 = i3 * 2;
                    byte b = bArr[i + i3];
                    iArr[i4] = b & 15;
                    int i5 = i4 + 1;
                    iArr[i5] = (b & 255) >> 4;
                    iArr[i4] = i2 - iArr[i4];
                    iArr[i5] = i2 - iArr[i5];
                    i3++;
                }
                return;
            }
            return;
        }
        while (i3 < 32) {
            int i6 = (i3 * 3) + i;
            int i7 = i3 * 8;
            byte b2 = bArr[i6];
            iArr[i7] = b2 & 7;
            int i8 = i7 + 1;
            int i9 = b2 & 255;
            iArr[i8] = (i9 >> 3) & 7;
            int i10 = i7 + 2;
            int i11 = bArr[i6 + 1] & 255;
            iArr[i10] = (i9 >> 6) | ((i11 << 2) & 7);
            int i12 = i7 + 3;
            iArr[i12] = (i11 >> 1) & 7;
            int i13 = i7 + 4;
            iArr[i13] = (i11 >> 4) & 7;
            int i14 = i7 + 5;
            int i15 = bArr[i6 + 2] & 255;
            iArr[i14] = (i11 >> 7) | ((i15 << 1) & 7);
            int i16 = i7 + 6;
            iArr[i16] = (i15 >> 2) & 7;
            int i17 = i7 + 7;
            iArr[i17] = (i15 >> 5) & 7;
            iArr[i7] = i2 - iArr[i7];
            iArr[i8] = i2 - iArr[i8];
            iArr[i10] = i2 - iArr[i10];
            iArr[i12] = i2 - iArr[i12];
            iArr[i13] = i2 - iArr[i13];
            iArr[i14] = i2 - iArr[i14];
            iArr[i16] = i2 - iArr[i16];
            iArr[i17] = i2 - iArr[i17];
            i3++;
        }
    }

    public void E(v79 v79Var) {
        if (((LinkedHashSet) this.d).remove(v79Var)) {
            Iterator it = ((LinkedHashMap) this.b).values().iterator();
            while (it.hasNext()) {
                ((w79) it.next()).b.remove(v79Var);
            }
        }
    }

    public void F(fg6 fg6Var) {
        fg6 fg6Var2 = fg6Var.h;
        fg6 fg6Var3 = fg6Var2.g;
        fg6Var.h = fg6Var3;
        fg6 fg6Var4 = (fg6) this.d;
        if (fg6Var3 != fg6Var4) {
            fg6Var3.i = fg6Var;
        }
        fg6Var2.i = fg6Var.i;
        fg6 fg6Var5 = fg6Var.i;
        if (fg6Var5 == fg6Var4) {
            this.b = fg6Var2;
        } else if (fg6Var5.g == fg6Var) {
            fg6Var5.g = fg6Var2;
        } else {
            fg6Var5.h = fg6Var2;
        }
        fg6Var2.g = fg6Var;
        fg6Var.i = fg6Var2;
        K(fg6Var);
    }

    public void G(fg6 fg6Var) {
        fg6 fg6Var2 = fg6Var.g;
        fg6 fg6Var3 = fg6Var2.h;
        fg6Var.g = fg6Var3;
        fg6 fg6Var4 = (fg6) this.d;
        if (fg6Var3 != fg6Var4) {
            fg6Var3.i = fg6Var;
        }
        fg6Var2.i = fg6Var.i;
        fg6 fg6Var5 = fg6Var.i;
        if (fg6Var5 == fg6Var4) {
            this.b = fg6Var2;
        } else if (fg6Var5.h == fg6Var) {
            fg6Var5.h = fg6Var2;
        } else {
            fg6Var5.g = fg6Var2;
        }
        fg6Var2.h = fg6Var;
        fg6Var.i = fg6Var2;
        K(fg6Var);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0110  */
    /* JADX WARN: Code duplicated, block: B:30:0x0116  */
    /* JADX WARN: Code duplicated, block: B:33:0x0122  */
    /* JADX WARN: Code duplicated, block: B:36:0x012d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0148  */
    /* JADX WARN: Code duplicated, block: B:42:0x017f  */
    public void H(fk0 fk0Var, int i, boolean z) {
        long j;
        JobInfo.Builder builder;
        Set set;
        boolean z2;
        PersistableBundle persistableBundle;
        Object[] objArr;
        String strConcat;
        o5a o5aVar = (o5a) this.b;
        Context context = (Context) this.d;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = fk0Var.a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        ba9 ba9Var = fk0Var.c;
        adler32.update(byteBufferAllocate.putInt(ea9.a(ba9Var)).array());
        byte[] bArr = fk0Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    u9f.i("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", fk0Var);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = o5aVar.a().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(ea9.a(ba9Var))});
        try {
            long jValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            Long l = jValueOf;
            long jLongValue = l.longValue();
            if (z) {
                j = jLongValue;
                boolean z3 = ((Boolean) o5aVar.f(new k5a(o5aVar, fk0Var, 0))).booleanValue();
                oj0 oj0Var = (oj0) this.c;
                builder = new JobInfo.Builder(value, componentName);
                ba9 ba9Var2 = fk0Var.c;
                boolean z4 = z3;
                long j2 = j;
                builder.setMinimumLatency(oj0Var.a(ba9Var2, j2, i, z4));
                set = ((pj0) oj0Var.b.get(ba9Var2)).c;
                if (set.contains(xaa.a)) {
                    builder.setRequiredNetworkType(2);
                    z2 = true;
                } else {
                    z2 = true;
                    builder.setRequiredNetworkType(1);
                }
                if (set.contains(xaa.c)) {
                    builder.setRequiresCharging(z2);
                }
                if (set.contains(xaa.b)) {
                    builder.setRequiresDeviceIdle(z2);
                }
                persistableBundle = new PersistableBundle();
                persistableBundle.putInt("attemptNumber", i);
                persistableBundle.putString("backendName", str);
                persistableBundle.putInt("priority", ea9.a(ba9Var));
                if (bArr != null) {
                    persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
                }
                builder.setExtras(persistableBundle);
                objArr = new Object[]{fk0Var, Integer.valueOf(value), Long.valueOf(((oj0) this.c).a(fk0Var.c, j2, i, z4)), l, Integer.valueOf(i)};
                strConcat = "TRuntime.".concat("JobInfoScheduler");
                if (Log.isLoggable(strConcat, 3)) {
                    Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
                }
                jobScheduler.schedule(builder.build());
            }
            j = jLongValue;
            oj0 oj0Var2 = (oj0) this.c;
            builder = new JobInfo.Builder(value, componentName);
            ba9 ba9Var3 = fk0Var.c;
            boolean z5 = z3;
            long j3 = j;
            builder.setMinimumLatency(oj0Var2.a(ba9Var3, j3, i, z5));
            set = ((pj0) oj0Var2.b.get(ba9Var3)).c;
            if (set.contains(xaa.a)) {
                builder.setRequiredNetworkType(2);
                z2 = true;
            } else {
                z2 = true;
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(xaa.c)) {
                builder.setRequiresCharging(z2);
            }
            if (set.contains(xaa.b)) {
                builder.setRequiresDeviceIdle(z2);
            }
            persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", ea9.a(ba9Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            objArr = new Object[]{fk0Var, Integer.valueOf(value), Long.valueOf(((oj0) this.c).a(fk0Var.c, j3, i, z5)), l, Integer.valueOf(i)};
            strConcat = "TRuntime.".concat("JobInfoScheduler");
            if (Log.isLoggable(strConcat, 3)) {
                Log.d(strConcat, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void J() {
        q68 q68Var = (q68) this.d;
        String str = (String) this.b;
        List list = (List) q68Var.k(str);
        if (list != null) {
            list.remove((ma5) this.c);
        }
        if (list == null || list.isEmpty()) {
            return;
        }
        q68Var.m(str, list);
    }

    public void K(fg6 fg6Var) {
        while (fg6Var != ((fg6) this.d)) {
            fg6Var.e = Math.min(fg6Var.a, Math.min(fg6Var.g.e, fg6Var.h.e));
            fg6Var.f = Math.max(fg6Var.b, Math.max(fg6Var.g.f, fg6Var.h.f));
            fg6Var = fg6Var.i;
        }
    }

    @Override // defpackage.coa
    public void a(os8 os8Var) {
        long jD;
        long j;
        ((l8c) this.b).getClass();
        String str = mmc.a;
        l8c l8cVar = (l8c) this.b;
        synchronized (l8cVar) {
            try {
                long j2 = l8cVar.c;
                jD = j2 != -9223372036854775807L ? j2 + l8cVar.b : l8cVar.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        l8c l8cVar2 = (l8c) this.b;
        synchronized (l8cVar2) {
            j = l8cVar2.b;
        }
        if (jD == -9223372036854775807L || j == -9223372036854775807L) {
            return;
        }
        b bVar = (b) this.d;
        if (j != bVar.u) {
            e75 e75VarA = bVar.a();
            e75VarA.t = j;
            b bVar2 = new b(e75VarA);
            this.d = bVar2;
            ((ibc) this.c).g(bVar2);
        }
        int iA = os8Var.a();
        ((ibc) this.c).e(iA, os8Var);
        ((ibc) this.c).a(jD, 1, iA, 0, null);
    }

    @Override // defpackage.e99
    public byte[] b(byte[] bArr, int i) throws GeneralSecurityException {
        byte[] bArrX;
        if (i > 16) {
            throw new InvalidAlgorithmParameterException("outputLength too large, max is 16 bytes");
        }
        if (!ksb.b(1)) {
            s16.m("Can not use AES-CMAC in FIPS-mode.");
            return null;
        }
        Cipher cipher = (Cipher) gp4.b.a.z("AES/ECB/NoPadding");
        cipher.init(1, (SecretKeySpec) this.d);
        int iMax = Math.max(1, (int) Math.ceil(((double) bArr.length) / 16.0d));
        if (iMax * 16 == bArr.length) {
            bArrX = xze.x((iMax - 1) * 16, 0, 16, bArr, (byte[]) this.b);
        } else {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, (iMax - 1) * 16, bArr.length);
            if (bArrCopyOfRange.length >= 16) {
                oq3.n("x must be smaller than a block.");
                return null;
            }
            byte[] bArrCopyOf = Arrays.copyOf(bArrCopyOfRange, 16);
            bArrCopyOf[bArrCopyOfRange.length] = -128;
            byte[] bArr2 = (byte[]) this.c;
            if (bArrCopyOf.length != bArr2.length) {
                oq3.n("The lengths of x and y should match.");
                return null;
            }
            bArrX = xze.x(0, 0, bArrCopyOf.length, bArrCopyOf, bArr2);
        }
        byte[] bArrDoFinal = new byte[16];
        for (int i2 = 0; i2 < iMax - 1; i2++) {
            bArrDoFinal = cipher.doFinal(xze.x(0, i2 * 16, 16, bArrDoFinal, bArr));
        }
        if (bArrX.length == bArrDoFinal.length) {
            return Arrays.copyOf(cipher.doFinal(xze.x(0, 0, bArrX.length, bArrX, bArrDoFinal)), i);
        }
        oq3.n("The lengths of x and y should match.");
        return null;
    }

    @Override // defpackage.coa
    public void c(l8c l8cVar, kw4 kw4Var, i3a i3aVar) {
        this.b = l8cVar;
        i3aVar.a();
        i3aVar.b();
        ibc ibcVarV = kw4Var.v(i3aVar.c, 5);
        this.c = ibcVarV;
        ibcVarV.g((b) this.d);
    }

    @Override // defpackage.fh8
    public void d(Executor executor, eh8 eh8Var) {
        synchronized (((HashMap) this.b)) {
            boolean zIsEmpty = ((HashMap) this.b).isEmpty();
            ((HashMap) this.b).put(eh8Var, executor);
            if (zIsEmpty) {
                ((dl5) pn7.e()).execute(new f77(this, 1));
            } else {
                executor.execute(new uv3(28, this, eh8Var));
            }
        }
    }

    @Override // defpackage.j46
    public int e() throws Throwable {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                a aVar = (a) ((r26) this.d).b;
                aVar.reset();
                return use.a(arrayList, aVar, (wx6) this.b);
            default:
                ArrayList arrayList2 = (ArrayList) this.c;
                com.bumptech.glide.load.data.a aVar2 = (com.bumptech.glide.load.data.a) this.d;
                wx6 wx6Var = (wx6) this.b;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    u36 u36Var = (u36) arrayList2.get(i);
                    a aVar3 = null;
                    try {
                        a aVar4 = new a(new FileInputStream(aVar2.a().getFileDescriptor()), wx6Var);
                        try {
                            int iB = u36Var.b(aVar4, wx6Var);
                            aVar4.c();
                            aVar2.a();
                            if (iB != -1) {
                                return iB;
                            }
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar4;
                            if (aVar3 != null) {
                                aVar3.c();
                            }
                            aVar2.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return -1;
        }
    }

    public boolean f(v79 v79Var) {
        ((LinkedHashSet) this.d).add(v79Var);
        y68 y68Var = (y68) this.c;
        if (!((Boolean) ((tbb) y68Var).getValue()).booleanValue()) {
            ((tbb) y68Var).setValue(Boolean.TRUE);
        }
        boolean z = false;
        for (w79 w79Var : ((LinkedHashMap) this.b).values()) {
            if (v79Var.b1(w79Var.a)) {
                w79Var.b.add(v79Var);
                z = true;
            }
        }
        return z;
    }

    @Override // defpackage.j46
    public Bitmap g(BitmapFactory.Options options) {
        switch (this.a) {
            case 0:
                a aVar = (a) ((r26) this.d).b;
                aVar.reset();
                return BitmapFactory.decodeStream(aVar, null, options);
            default:
                return BitmapFactory.decodeFileDescriptor(((com.bumptech.glide.load.data.a) this.d).a().getFileDescriptor(), null, options);
        }
    }

    public boolean i() {
        Object ev9Var;
        AudioManager audioManager = (AudioManager) this.d;
        int streamVolume = audioManager.getStreamVolume(0);
        try {
            ev9Var = Integer.valueOf(audioManager.getStreamMinVolume(0));
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = 0;
        }
        return streamVolume <= ((Number) ev9Var).intValue();
    }

    @Override // defpackage.qb5, defpackage.rb5
    public void j(Throwable th) {
        switch (this.a) {
            case 20:
                ((View) this.d).setVisibility(8);
                break;
            default:
                ((w89) this.b).e = null;
                ArrayList arrayList = (ArrayList) this.c;
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((ye1) ((ve1) this.d)).I((jc1) obj);
                    }
                    arrayList.clear();
                }
                break;
        }
    }

    @Override // defpackage.j46
    public void k() {
        switch (this.a) {
            case 0:
                a aVar = (a) ((r26) this.d).b;
                synchronized (aVar) {
                    aVar.c = aVar.a.length;
                }
                return;
            default:
                return;
        }
    }

    public dg6 l(float f, float f2) {
        fg6 fg6Var = (fg6) this.b;
        fg6 fg6Var2 = (fg6) this.d;
        if (fg6Var != fg6Var2 && fg6Var != fg6Var2) {
            ArrayList arrayList = (ArrayList) this.c;
            arrayList.add(fg6Var);
            while (arrayList.size() > 0) {
                fg6 fg6Var3 = (fg6) arrayList.remove(arrayList.size() - 1);
                if (fg6Var3.a <= f2 && fg6Var3.b >= f) {
                    return fg6Var3;
                }
                fg6 fg6Var4 = fg6Var3.g;
                if (fg6Var4 != fg6Var2 && fg6Var4.f >= f) {
                    arrayList.add(fg6Var4);
                }
                fg6 fg6Var5 = fg6Var3.h;
                if (fg6Var5 != fg6Var2 && fg6Var5.e <= f2) {
                    arrayList.add(fg6Var5);
                }
            }
            arrayList.clear();
        }
        return s5f.a;
    }

    @Override // defpackage.j46
    public ImageHeaderParser$ImageType n() throws Throwable {
        switch (this.a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.c;
                a aVar = (a) ((r26) this.d).b;
                aVar.reset();
                return use.b(arrayList, aVar, (wx6) this.b);
            default:
                ArrayList arrayList2 = (ArrayList) this.c;
                com.bumptech.glide.load.data.a aVar2 = (com.bumptech.glide.load.data.a) this.d;
                wx6 wx6Var = (wx6) this.b;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    u36 u36Var = (u36) arrayList2.get(i);
                    a aVar3 = null;
                    try {
                        a aVar4 = new a(new FileInputStream(aVar2.a().getFileDescriptor()), wx6Var);
                        try {
                            ImageHeaderParser$ImageType imageHeaderParser$ImageTypeC = u36Var.c(aVar4);
                            aVar4.c();
                            aVar2.a();
                            if (imageHeaderParser$ImageTypeC != ImageHeaderParser$ImageType.UNKNOWN) {
                                return imageHeaderParser$ImageTypeC;
                            }
                        } catch (Throwable th) {
                            th = th;
                            aVar3 = aVar4;
                            if (aVar3 != null) {
                                aVar3.c();
                            }
                            aVar2.a();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public int o() {
        if (s().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((qs7) jv2.N(s().a)).a) - ((long) s().h);
        if (j < 0) {
            j = 0;
        }
        return (int) j;
    }

    @Override // defpackage.qb5, defpackage.rb5
    public void onSuccess(Object obj) {
        switch (this.a) {
            case 20:
                View view = (View) obj;
                ViewGroup viewGroup = (ViewGroup) this.b;
                View view2 = (View) this.d;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams == null) {
                    oq3.j("The media route button placeholder missing layout params.");
                } else {
                    view.setId(R.id.exo_media_route_button_placeholder);
                    view.setLayoutParams(layoutParams);
                    int iIndexOfChild = viewGroup.indexOfChild(view2);
                    viewGroup.removeView(view2);
                    viewGroup.addView(view, iIndexOfChild);
                    view.setVisibility(0);
                    ((b49) this.c).a.h(view, true);
                }
                break;
            default:
                ((w89) this.b).e = null;
                break;
        }
    }

    public boolean p() {
        return !s().a.isEmpty();
    }

    @Override // defpackage.fh8
    public void q(eh8 eh8Var) {
        synchronized (((HashMap) this.b)) {
            ((HashMap) this.b).remove(eh8Var);
            if (((HashMap) this.b).isEmpty()) {
                ((dl5) pn7.e()).execute(new f77(this, 0));
            }
        }
    }

    public int r() {
        if (s().a.isEmpty()) {
            return -1;
        }
        long j = ((long) ((qs7) jv2.W(s().a)).a) + ((long) s().h);
        long jX = ((long) x()) - 1;
        if (j > jX) {
            j = jX;
        }
        return (int) j;
    }

    public vq8 s() {
        vq8 vq8Var = (vq8) this.b;
        if (vq8Var != null) {
            return vq8Var;
        }
        rg6.l("layoutInfo");
        throw null;
    }

    public int t() {
        if (s().a.isEmpty()) {
            return 0;
        }
        return Math.abs(((((qs7) jv2.W(s().a)).j + s().b) + s().c) - s().g);
    }

    public String toString() {
        int i = 0;
        switch (this.a) {
            case 8:
                return jmc.a((rt6) this.d).toString();
            case 12:
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList = (ArrayList) this.c;
                int size = arrayList.size();
                bz7 bz7Var = null;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    bz7 bz7Var2 = (bz7) obj;
                    if (bz7Var != null) {
                        sb.append(",");
                    }
                    sb.append(bz7Var2.toString());
                    bz7Var = bz7Var2;
                }
                return sb.toString();
            case 15:
                String str = (String) this.c;
                String str2 = (String) this.b;
                StringBuilder sb2 = new StringBuilder("NavDeepLinkRequest{");
                Uri uri = (Uri) this.d;
                if (uri != null) {
                    sb2.append(" uri=");
                    sb2.append(String.valueOf(uri));
                }
                if (str2 != null) {
                    sb2.append(" action=");
                    sb2.append(str2);
                }
                if (str != null) {
                    sb2.append(" mimetype=");
                    sb2.append(str);
                }
                sb2.append(" }");
                return sb2.toString();
            case 21:
                int[] iArr = (int[]) this.d;
                StringBuilder sb3 = new StringBuilder("[");
                while (i < iArr.length) {
                    sb3.append(iArr[i]);
                    if (i != iArr.length - 1) {
                        sb3.append(", ");
                    }
                    i++;
                }
                sb3.append("]");
                return sb3.toString();
            default:
                return super.toString();
        }
    }

    public int u() {
        if (s().a.isEmpty()) {
            return 0;
        }
        int i = ((qs7) jv2.N(s().a)).j + (-s().f);
        return Math.abs(i <= 0 ? i : 0);
    }

    public List v(byte[] bArr) {
        List list = (List) ((ConcurrentMap) this.d).get(new y99(bArr));
        return list != null ? list : Collections.EMPTY_LIST;
    }

    public int w(bpc bpcVar) {
        ArrayList arrayList = (ArrayList) this.c;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            bz7 bz7Var = (bz7) obj;
            int i3 = bz7Var.d;
            f08 f08Var = bz7Var.a;
            int iA = f08Var.a(bpcVar);
            int iQ = iA + 4;
            int iOrdinal = f08Var.ordinal();
            int i4 = 4;
            if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    iQ = qq6.q(i3, 2, 11, iQ) + (i3 % 2 != 1 ? 0 : 6);
                } else if (iOrdinal == 4) {
                    iQ += bz7Var.a() * 8;
                } else if (iOrdinal == 5) {
                    iQ = iA + 12;
                } else if (iOrdinal == 6) {
                    iQ += i3 * 13;
                }
            } else {
                int iQ2 = qq6.q(i3, 3, 10, iQ);
                int i5 = i3 % 3;
                if (i5 != 1) {
                    i4 = i5 == 2 ? 7 : 0;
                }
                iQ = iQ2 + i4;
            }
            i += iQ;
        }
        return i;
    }

    public int x() {
        return ((Number) ((em1) this.d).invoke()).intValue();
    }

    public String y(jp6 jp6Var, String str) throws BadPaddingException, InvalidKeySpecException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        java.util.Base64.Decoder decoder = java.util.Base64.getDecoder();
        jp6 jp6VarH = jp6Var.h("public_key");
        String strE = jp6VarH != null ? jp6VarH.e() : null;
        if (strE == null) {
            oq3.n("Required value was null.");
            return null;
        }
        byte[] bArrDecode = decoder.decode(strE);
        if (bArrDecode.length != 65 || bArrDecode[0] != 4) {
            oq3.n("Failed requirement.");
            return null;
        }
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new ECPublicKeySpec(new ECPoint(new BigInteger(1, x40.q(bArrDecode, 1, 33)), new BigInteger(1, x40.q(bArrDecode, 33, 65))), ((ECPublicKey) this.b).getParams()));
        KeyAgreement keyAgreement = KeyAgreement.getInstance("ECDH");
        keyAgreement.init(((KeyPair) this.d).getPrivate());
        keyAgreement.doPhase(publicKeyGeneratePublic, true);
        byte[] bArrGenerateSecret = keyAgreement.generateSecret();
        byte[] bArrJ = zob.j("pickle-room-key-v1\n".concat(str));
        bArrGenerateSecret.getClass();
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArrGenerateSecret);
        bArrDoFinal.getClass();
        byte[] bArrE = x40.E(bArrJ, new byte[]{1});
        Mac mac2 = Mac.getInstance("HmacSHA256");
        mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
        byte[] bArrDoFinal2 = mac2.doFinal(bArrE);
        bArrDoFinal2.getClass();
        java.util.Base64.Decoder decoder2 = java.util.Base64.getDecoder();
        jp6 jp6VarH2 = jp6Var.h("sealed");
        String strE2 = jp6VarH2 != null ? jp6VarH2.e() : null;
        if (strE2 == null) {
            oq3.n("Required value was null.");
            return null;
        }
        byte[] bArrDecode2 = decoder2.decode(strE2);
        if (bArrDecode2.length < 28) {
            oq3.n("Failed requirement.");
            return null;
        }
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArrDoFinal2, "AES"), new GCMParameterSpec(128, x40.q(bArrDecode2, 0, 12)));
        cipher.updateAAD(bArrJ);
        byte[] bArrDoFinal3 = cipher.doFinal(x40.q(bArrDecode2, 12, bArrDecode2.length));
        bArrDoFinal3.getClass();
        String strI = zob.i(bArrDoFinal3);
        if (strI.length() == 64) {
            return strI;
        }
        oq3.n("Failed requirement.");
        return null;
    }

    public void z(byte[] bArr, int i) {
        int[] iArr = (int[]) this.d;
        int i2 = ((gm7) this.b).d;
        byte[] bArr2 = new byte[8];
        if (i2 != 2) {
            if (i2 != 4) {
                ms4.h("Eta needs to be 2 or 4!");
                return;
            }
            for (int i3 = 0; i3 < 128; i3++) {
                int i4 = i3 * 2;
                byte b = (byte) (i2 - iArr[i4]);
                bArr2[0] = b;
                byte b2 = (byte) (i2 - iArr[i4 + 1]);
                bArr2[1] = b2;
                bArr[i + i3] = (byte) ((b2 << 4) | b);
            }
            return;
        }
        for (int i5 = 0; i5 < 32; i5++) {
            int i6 = i5 * 8;
            byte b3 = (byte) (i2 - iArr[i6]);
            bArr2[0] = b3;
            byte b4 = (byte) (i2 - iArr[i6 + 1]);
            bArr2[1] = b4;
            byte b5 = (byte) (i2 - iArr[i6 + 2]);
            bArr2[2] = b5;
            bArr2[3] = (byte) (i2 - iArr[i6 + 3]);
            bArr2[4] = (byte) (i2 - iArr[i6 + 4]);
            bArr2[5] = (byte) (i2 - iArr[i6 + 5]);
            bArr2[6] = (byte) (i2 - iArr[i6 + 6]);
            bArr2[7] = (byte) (i2 - iArr[i6 + 7]);
            int i7 = (i5 * 3) + i;
            bArr[i7] = (byte) (b3 | (b4 << 3) | (b5 << 6));
            bArr[i7 + 1] = (byte) ((bArr2[2] >> 2) | (bArr2[3] << 1) | (bArr2[4] << 4) | (bArr2[5] << 7));
            bArr[i7 + 2] = (byte) ((bArr2[5] >> 1) | (bArr2[6] << 2) | (bArr2[7] << 5));
        }
    }

    private final void I() {
    }

    public i46(gm7 gm7Var) {
        this.a = 21;
        this.d = new int[256];
        this.b = gm7Var;
        this.c = (zw9) gm7Var.g;
    }

    public i46(Context context) {
        this.a = 17;
        Object systemService = context.getSystemService((Class<Object>) AudioManager.class);
        systemService.getClass();
        this.d = (AudioManager) systemService;
        clb clbVarA = anf.a(Boolean.valueOf(i()));
        this.b = clbVarA;
        this.c = qj1.c(clbVarA);
        dx dxVar = new dx(this, 4);
        IntentFilter intentFilter = new IntentFilter("android.media.VOLUME_CHANGED_ACTION");
        if (Build.VERSION.SDK_INT >= 33) {
            context.getApplicationContext().registerReceiver(dxVar, intentFilter, 4);
        } else {
            context.getApplicationContext().registerReceiver(dxVar, intentFilter);
        }
    }

    public i46(tm9 tm9Var) {
        this.a = 16;
        this.d = new g90(0);
        this.b = new v7(2);
        this.c = new ge6(18, this, tm9Var);
    }

    public i46(String str) {
        this.a = 19;
        e75 e75Var = new e75();
        e75Var.n = vy7.l("video/mp2t");
        e75Var.o = vy7.l(str);
        this.d = new b(e75Var);
    }

    public i46(ar7 ar7Var, View view) {
        Object br7Var;
        this.a = 11;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            br7Var = new dr7();
        } else {
            br7Var = i >= 33 ? new br7() : null;
        }
        this.d = br7Var;
        this.b = ar7Var;
        this.c = view;
    }

    public i46(Intent intent) {
        this.a = 15;
        Uri data = intent.getData();
        String action = intent.getAction();
        String type = intent.getType();
        this.d = data;
        this.b = action;
        this.c = type;
    }

    public i46(byte[] bArr) throws GeneralSecurityException {
        this.a = 25;
        mnc.a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.d = secretKeySpec;
        if (ksb.b(1)) {
            Cipher cipher = (Cipher) gp4.b.a.z("AES/ECB/NoPadding");
            cipher.init(1, secretKeySpec);
            byte[] bArrC = mf5.c(cipher.doFinal(new byte[16]));
            this.b = bArrC;
            this.c = mf5.c(bArrC);
            return;
        }
        s16.m("Can not use AES-CMAC in FIPS-mode.");
        throw null;
    }

    public i46(View view) {
        this.a = 2;
        this.d = view;
        this.b = tob.c(d17.b, new qo(this, 15));
        this.c = new z86(view);
    }

    public i46(em1 em1Var) {
        this.a = 18;
        this.d = em1Var;
    }

    public i46(int i) throws NoSuchAlgorithmException, InvalidAlgorithmParameterException {
        this.a = i;
        switch (i) {
            case 9:
                this.d = new t58();
                this.b = new HashMap();
                break;
            case 14:
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                long[] jArr = qaa.a;
                this.d = new q68();
                break;
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                this.d = new LinkedHashSet();
                this.b = new LinkedHashMap();
                this.c = j.f(Boolean.FALSE);
                break;
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
                keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
                KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                keyPairGenerateKeyPair.getClass();
                this.d = keyPairGenerateKeyPair;
                PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
                publicKey.getClass();
                ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
                this.b = eCPublicKey;
                java.util.Base64.Encoder encoder = java.util.Base64.getEncoder();
                BigInteger affineX = eCPublicKey.getW().getAffineX();
                affineX.getClass();
                byte[] bArrE = x40.E(new byte[]{4}, h(affineX));
                BigInteger affineY = eCPublicKey.getW().getAffineY();
                affineY.getClass();
                String strEncodeToString = encoder.encodeToString(x40.E(bArrE, h(affineY)));
                strEncodeToString.getClass();
                this.c = strEncodeToString;
                break;
            default:
                fg6 fg6Var = new fg6(this, Float.MAX_VALUE, Float.MIN_VALUE, null, 1);
                this.d = fg6Var;
                this.b = fg6Var;
                this.c = new ArrayList();
                break;
        }
    }

    public i46(w89 w89Var, ArrayList arrayList, ve1 ve1Var) {
        this.a = 24;
        this.b = w89Var;
        this.c = arrayList;
        this.d = ve1Var;
    }

    public i46(lq7 lq7Var, ArrayList arrayList, wx6 wx6Var) {
        this.a = 0;
        arf.c(wx6Var, "Argument must not be null");
        this.b = wx6Var;
        this.c = arrayList;
        this.d = new r26(lq7Var, wx6Var);
    }

    public i46(ParcelFileDescriptor parcelFileDescriptor, ArrayList arrayList, wx6 wx6Var) {
        this.a = 1;
        arf.c(wx6Var, "Argument must not be null");
        this.b = wx6Var;
        this.c = arrayList;
        this.d = new com.bumptech.glide.load.data.a(parcelFileDescriptor);
    }

    public i46(ConcurrentMap concurrentMap, x99 x99Var, x08 x08Var, Class cls) {
        this.a = 26;
        this.d = concurrentMap;
        this.b = x99Var;
        this.c = x08Var;
    }

    public /* synthetic */ i46(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.d = obj;
        this.b = obj2;
        this.c = obj3;
    }

    public i46(rt6 rt6Var, List list) {
        this.a = 8;
        this.d = rt6Var;
        this.b = list;
        this.c = x08.b;
    }

    public i46(b49 b49Var, View view, ViewGroup viewGroup) {
        this.a = 20;
        this.c = b49Var;
        this.d = view;
        this.b = viewGroup;
    }
}
