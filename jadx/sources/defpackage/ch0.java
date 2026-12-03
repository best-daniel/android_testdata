package defpackage;

import android.content.res.TypedArray;
import android.os.Parcel;
import androidx.camera.core.CameraControl$OperationCanceledException;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.SetGenericError;
import com.stytch.sdk.ui.b2b.data.SetLoading;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class ch0 {
    public static int a(int i, int i2, String str) {
        return str.length() + i + i2;
    }

    public static int b(int i, int i2, List list) {
        return (list.hashCode() + i) * i2;
    }

    public static ev9 c(BaseViewModel baseViewModel, SetGenericError setGenericError, StytchResult.Error error) {
        baseViewModel.dispatch$sdk_release(setGenericError);
        return mwc.e(error.getException());
    }

    public static ClassCastException d(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static String e() {
        String string = UUID.randomUUID().toString();
        string.getClass();
        return string;
    }

    public static String f(char c, String str, String str2) {
        return str + str2 + c;
    }

    public static String g(int i, String str) {
        StringBuilder sb = new StringBuilder(i);
        sb.append(str);
        return sb.toString();
    }

    public static String h(int i, String str, StringBuilder sb) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String i(String str, String str2) {
        return str + str2;
    }

    public static String j(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String k(StringBuilder sb, Locale locale, String str) {
        sb.append(locale);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder m(int i, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(i);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder n(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder o(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static HashMap p(Class cls, u80 u80Var) {
        HashMap map = new HashMap();
        map.put(cls, u80Var);
        return map;
    }

    public static Iterator q(List list, Parcel parcel) {
        parcel.writeInt(list.size());
        return list.iterator();
    }

    public static Map r(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    public static void s(m0 m0Var) {
        by0.e(m0Var, new qm7(qm7.c));
    }

    public static void t(m0 m0Var, String str, String str2, String str3, String str4) {
        m0Var.v(str);
        m0Var.v(str2);
        m0Var.v(str3);
        m0Var.v(str4);
    }

    public static void u(b20 b20Var, long j) {
        b20Var.B().o();
        b20Var.a0(j);
    }

    public static void v(i13 i13Var, String str) {
        i13Var.g0(new CameraControl$OperationCanceledException(str));
    }

    public static /* synthetic */ void w(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            } else {
                g8a.b();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void x(boolean z, BaseViewModel baseViewModel) {
        baseViewModel.dispatch$sdk_release(new SetLoading(z));
    }

    public static void y(m0 m0Var) {
        by0.e(m0Var, new ecb(ecb.c));
    }

    public static /* synthetic */ String z(int i) {
        if (i == 1) {
            return "PENDING_OPEN";
        }
        if (i == 2) {
            return "OPENING";
        }
        if (i == 3) {
            return "OPEN";
        }
        if (i != 4) {
            return i != 5 ? "null" : "CLOSED";
        }
        return "CLOSING";
    }
}
