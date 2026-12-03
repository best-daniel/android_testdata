package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.google.android.gms.common.Feature;
import java.math.RoundingMode;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class brf {
    public static final Feature a;
    public static final Feature b;
    public static final Feature c;
    public static final Feature[] d;

    static {
        Feature feature = new Feature("name_ulr_private", -1, 1L, true);
        Feature feature2 = new Feature("name_sleep_segment_request", -1, 1L, true);
        Feature feature3 = new Feature("get_last_activity_feature_id", -1, 1L, true);
        Feature feature4 = new Feature("support_context_feature_id", -1, 1L, true);
        Feature feature5 = new Feature("get_current_location", -1, 2L, true);
        a = feature5;
        Feature feature6 = new Feature("get_last_location_with_request", -1, 1L, true);
        b = feature6;
        Feature feature7 = new Feature("set_mock_mode_with_callback", -1, 1L, true);
        Feature feature8 = new Feature("set_mock_location_with_callback", -1, 1L, true);
        Feature feature9 = new Feature("inject_location_with_callback", -1, 1L, true);
        Feature feature10 = new Feature("location_updates_with_callback", -1, 1L, true);
        c = feature10;
        d = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, new Feature("use_safe_parcelable_in_intents", -1, 1L, false), new Feature("flp_debug_updates", -1, 1L, true), new Feature("google_location_accuracy_enabled", -1, 1L, true), new Feature("geofences_with_callback", -1, 1L, true), new Feature("location_enabled", -1, 1L, true)};
    }

    public static void a(String str, boolean z) {
        if (z) {
            return;
        }
        oq3.n(str);
    }

    public static void b(boolean z) {
        if (z) {
            return;
        }
        g8a.b();
    }

    public static void c(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static void d(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            qq6.o(sb, "Must be called on ", name2, " thread, but got ", name);
            lb8.k(".", sb);
        }
    }

    public static void e(String str) {
        if (TextUtils.isEmpty(str)) {
            oq3.n("Given String is empty or null");
        }
    }

    public static void f(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            oq3.n(str2);
        }
    }

    public static void g(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        oq3.j(str);
    }

    public static void h(Object obj) {
        if (obj != null) {
            return;
        }
        s16.u("null reference");
    }

    public static void i(Object obj, String str) {
        if (obj != null) {
            return;
        }
        s16.u(str);
    }

    public static void j(String str, boolean z) {
        if (z) {
            return;
        }
        oq3.j(str);
    }

    public static final oh3 k(Executor executor) {
        oh3 oh3Var;
        o84 o84Var = executor instanceof o84 ? (o84) executor : null;
        return (o84Var == null || (oh3Var = o84Var.a) == null) ? new ks4(executor) : oh3Var;
    }

    public static int l(int i, int i2) {
        RoundingMode roundingMode = RoundingMode.CEILING;
        roundingMode.getClass();
        if (i2 == 0) {
            throw new ArithmeticException("/ by zero");
        }
        int i3 = i / i2;
        int i4 = i - (i2 * i3);
        if (i4 == 0) {
            return i3;
        }
        int i5 = ((i ^ i2) >> 31) | 1;
        switch (yve.a[roundingMode.ordinal()]) {
            case 1:
                throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
            case 2:
                return i3;
            case 3:
                if (i5 >= 0) {
                    return i3;
                }
                break;
            case 4:
                break;
            case 5:
                if (i5 <= 0) {
                    return i3;
                }
                break;
            case 6:
            case 7:
            case 8:
                int iAbs = Math.abs(i4);
                int iAbs2 = iAbs - (Math.abs(i2) - iAbs);
                if (iAbs2 == 0) {
                    RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                    RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                    return i3;
                }
                if (iAbs2 <= 0) {
                    return i3;
                }
                break;
            default:
                lb8.q();
                return 0;
        }
        return i3 + i5;
    }
}
