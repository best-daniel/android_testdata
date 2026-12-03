package defpackage;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.libraries.places.internal.zzccy;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class erf {
    public static void a(boolean z) {
        if (z) {
            return;
        }
        g8a.b();
    }

    public static void b(Object obj) {
        if (obj != null) {
            return;
        }
        s16.u("Cannot return null from a non-@Nullable @Provides method");
    }

    public static void c(ru4 ru4Var, b66 b66Var, String str, String str2) {
        ru4Var.a.d(b66Var);
        if (str != null) {
            ru4Var.g = str;
        }
        if (str2 != null) {
            ru4Var.n = str2;
        }
    }

    public static ApiException d(zzccy zzccyVar) {
        f7e f7eVarB = f7e.b(zzccyVar);
        c7e c7eVar = c7e.OK;
        c7e c7eVar2 = f7eVarB.a;
        String str = f7eVarB.b;
        int iOrdinal = c7eVar2.ordinal();
        if (iOrdinal == 3) {
            return new ApiException(new Status(9012, str, null, null));
        }
        if (iOrdinal == 4) {
            return new ApiException(new Status(15, str, null, null));
        }
        if (iOrdinal == 5) {
            return new ApiException(new Status(9013, str, null, null));
        }
        if (iOrdinal == 7) {
            return new ApiException(new Status(9011, str, null, null));
        }
        if (iOrdinal != 13) {
            return iOrdinal != 14 ? new ApiException(new Status(13, str, null, null)) : new ApiException(new Status(7, str, null, null));
        }
        return new ApiException(new Status(8, str, null, null));
    }
}
