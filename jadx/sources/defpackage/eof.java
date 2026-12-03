package defpackage;

import android.os.Parcel;
import android.os.Process;
import android.util.Log;
import androidx.datastore.core.DirectBootUsageException;
import com.google.android.libraries.places.internal.zzccw;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eof {
    public static final to a = new to(1022);

    public static int a(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public static void b(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) (i >>> 24);
        bArr[i2 + 1] = (byte) (i >>> 16);
        bArr[i2 + 2] = (byte) (i >>> 8);
        bArr[i2 + 3] = (byte) i;
    }

    public static byte[] c(int i) {
        byte[] bArr = new byte[4];
        b(bArr, i, 0);
        return bArr;
    }

    public static void d(byte[] bArr, int i, int i2) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    public static int e(byte[] bArr, int i) {
        return (bArr[i + 3] << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public static void f(int i, int i2, byte[] bArr, int[] iArr) {
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            iArr[i + i4] = e(bArr, i3);
            i3 += 4;
        }
    }

    public static long g(byte[] bArr, int i) {
        return ((((long) e(bArr, i + 4)) & 4294967295L) << 32) | (((long) e(bArr, i)) & 4294967295L);
    }

    public static void h(long j, int i, byte[] bArr) {
        b(bArr, (int) (j >>> 32), i);
        b(bArr, (int) (j & 4294967295L), i + 4);
    }

    public static void i(long j, byte[] bArr, int i, int i2) {
        long j2 = j << ((8 - i2) << 3);
        int i3 = 56;
        bArr[i] = (byte) (j2 >>> 56);
        for (int i4 = 1; i4 < i2; i4++) {
            i3 -= 8;
            bArr[i + i4] = (byte) (j2 >>> i3);
        }
    }

    public static void j(long j, int i, byte[] bArr) {
        d(bArr, (int) (4294967295L & j), i);
        d(bArr, (int) (j >>> 32), i + 4);
    }

    public static void k(short s, byte[] bArr, int i) {
        bArr[i] = (byte) (s >>> 8);
        bArr[i + 1] = (byte) s;
    }

    public static final Exception l(String str, FileNotFoundException fileNotFoundException) {
        int i;
        boolean zEquals = false;
        try {
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            method.getClass();
            try {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.getClass();
                Process.myUserHandle().writeToParcel(parcelObtain, 0);
                parcelObtain.setDataPosition(0);
                i = parcelObtain.readInt();
            } catch (Throwable unused) {
                Log.d("DirectBootExceptionUtil", "Error when reading current user id. Selected default user id `0`.");
                i = 0;
            }
            Object objInvoke = method.invoke(null, "sys.user." + i + ".ce_available", "false");
            objInvoke.getClass();
            zEquals = ((String) objInvoke).equals("true");
        } catch (Throwable th) {
            yqf.a(fileNotFoundException, th);
        }
        if (zEquals || str == null) {
            return fileNotFoundException;
        }
        File file = new File(str, "siblingTestFile.txt");
        if (file.exists()) {
            file.delete();
        }
        try {
            file.createNewFile();
            return fileNotFoundException;
        } catch (IOException unused2) {
            return new DirectBootUsageException(fileNotFoundException);
        } finally {
            file.delete();
        }
    }

    public static void m(z71 z71Var, boolean z) throws zzccw {
        Class<?> cls;
        boolean z2;
        try {
            cls = (z ? (ije) z71Var.f : (ije) z71Var.g).b.getClass();
            z2 = false;
        } catch (ClassCastException unused) {
            cls = Object.class;
            z2 = true;
        }
        if (oxd.class.isAssignableFrom(cls)) {
            return;
        }
        String str = true != z ? "response" : "request";
        f7e f7eVar = f7e.l;
        String str2 = (String) z71Var.c;
        String name = cls.getName();
        String str3 = true != z2 ? "" : ", assumed because method doesn't use ReflectableMarshaller";
        String string = oxd.class.toString();
        StringBuilder sb = new StringBuilder(ch0.a(name.length() + ch0.a(str.length() + 52, 2, String.valueOf(str2)), 24, str3) + string.length());
        qq6.o(sb, "AsyncClientInterceptor: The ", str, " message type of method ", str2);
        qq6.o(sb, " (", name, str3, ") must be a subclass of ");
        sb.append(string);
        throw new zzccw(f7eVar.e(sb.toString()));
    }
}
