package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class hmf {
    public static final ee a = new ee("NO_VALUE", 6);

    public static final c4b a(int i, int i2, d21 d21Var) {
        if (i < 0) {
            oq3.m(oe9.j(i, "replay cannot be negative, but was "));
            return null;
        }
        if (i2 < 0) {
            oq3.m(oe9.j(i2, "extraBufferCapacity cannot be negative, but was "));
            return null;
        }
        if (i <= 0 && i2 <= 0 && d21Var != d21.a) {
            lb8.s(d21Var, "replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy ");
            return null;
        }
        int i3 = i2 + i;
        if (i3 < 0) {
            i3 = Integer.MAX_VALUE;
        }
        return new c4b(i, i3, d21Var);
    }

    public static /* synthetic */ c4b b(int i, int i2, d21 d21Var, int i3) {
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        if ((i3 & 4) != 0) {
            d21Var = d21.a;
        }
        return a(i, i2, d21Var);
    }

    public static void c(int i, Object[] objArr) {
        for (int i2 = 0; i2 < i; i2++) {
            if (objArr[i2] == null) {
                s16.u(oe9.j(i2, "at index "));
                return;
            }
        }
    }

    public static h65 d(Context context) {
        ProviderInfo providerInfo;
        f65 f65Var;
        ApplicationInfo applicationInfo;
        PackageManager packageManager = context.getPackageManager();
        frf.d(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            f65Var = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArr = packageManager.getPackageInfo(str2, 64).signatures;
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArr) {
                    arrayList.add(signature.toByteArray());
                }
                f65Var = new f65(str, str2, "emojicompat-emoji-font", null, null, Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e);
                f65Var = null;
            }
        }
        if (f65Var == null) {
            return null;
        }
        return new h65(new g65(context, f65Var));
    }

    public static final u25 e(z3b z3bVar, lh3 lh3Var, int i, d21 d21Var) {
        return ((i == 0 || i == -3) && d21Var == d21.a) ? z3bVar : new dp1(i, d21Var, lh3Var, z3bVar);
    }

    public static byte[] f(int i, long j, int i2) {
        byte[] bArr = new byte[32];
        eof.b(bArr, i, 0);
        eof.h(j, 4, bArr);
        eof.b(bArr, 0, 12);
        eof.b(bArr, i2, 16);
        return bArr;
    }

    public static final void g(Object[] objArr, long j, Object obj) {
        objArr[((int) j) & (objArr.length - 1)] = obj;
    }

    public static byte[] h(byte[] bArr, int i) {
        byte[] bArr2 = new byte[32];
        System.arraycopy(bArr, 0, bArr2, 0, 12);
        eof.b(bArr2, i, 12);
        return bArr2;
    }
}
