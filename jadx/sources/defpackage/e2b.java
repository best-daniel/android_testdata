package defpackage;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e2b {
    public static final Map a = jq7.g(new lr8("usage", q2b.k(a2b.a)), new lr8("status", x40.O(new a2b[]{a2b.Y, a2b.f})));
    public static final xub b = new xub(new osa(9));
    public static final xub c = new xub(new osa(10));

    public static final d a(Boolean bool) {
        return tn6.a(Boolean.valueOf(bool != null ? bool.booleanValue() : false));
    }

    public static final Locale b(h20 h20Var) {
        int iOrdinal = h20Var.ordinal();
        if (iOrdinal == 0) {
            Locale locale = Locale.KOREA;
            locale.getClass();
            return locale;
        }
        if (iOrdinal == 1) {
            Locale locale2 = Locale.US;
            locale2.getClass();
            return locale2;
        }
        if (iOrdinal == 2) {
            Locale locale3 = Locale.JAPAN;
            locale3.getClass();
            return locale3;
        }
        if (iOrdinal == 3) {
            Locale localeForLanguageTag = Locale.forLanguageTag("tr-TR");
            localeForLanguageTag.getClass();
            return localeForLanguageTag;
        }
        if (iOrdinal != 4) {
            x21.d();
            return null;
        }
        Locale localeForLanguageTag2 = Locale.forLanguageTag("zh-Hant-HK");
        localeForLanguageTag2.getClass();
        return localeForLanguageTag2;
    }

    public static final String c(String str, h20 h20Var) {
        String str2;
        str.getClass();
        h20Var.getClass();
        yj3.Companion.getClass();
        Instant instantB = xj3.b(str);
        if (instantB == null) {
            return "";
        }
        LocalDate localDate = instantB.atZone(ZoneId.systemDefault()).toLocalDate();
        int iOrdinal = h20Var.ordinal();
        if (iOrdinal == 0) {
            str2 = "M월 d일";
        } else if (iOrdinal == 1) {
            str2 = "MMM d";
        } else if (iOrdinal == 2) {
            str2 = "M月d日";
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                x21.d();
                return null;
            }
            str2 = "M月d日";
        } else {
            str2 = "d MMMM";
        }
        String str3 = localDate.format(DateTimeFormatter.ofPattern(str2, b(h20Var)));
        str3.getClass();
        return str3;
    }

    public static final b d(Number number) {
        return number == null ? JsonNull.INSTANCE : new gp6(number.doubleValue()).g();
    }

    public static final LinkedHashMap e(Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        function1.invoke(linkedHashMap);
        return linkedHashMap;
    }

    public static final d2b f(g73 g73Var, String str) {
        g73Var.getClass();
        str.getClass();
        b19 b19Var = new b19(g73Var.d, g73Var.e);
        e19 e19Var = new e19(g73Var.f);
        ld3 ld3Var = new ld3(g73Var.g);
        yj3 yj3Var = g73Var.j;
        return new d2b(b19Var, e19Var, ld3Var, new bk3(yj3Var != null ? yj3.b(yj3Var, null, null, null, null, null, null) : null), new tj3(yj3Var != null ? yj3Var.q : null, yj3Var != null ? yj3Var.r : null, yj3Var != null ? yj3Var.s : null, yj3Var != null ? yj3Var.t : null, yj3Var != null ? yj3Var.u : null, yj3Var != null ? yj3Var.v : null), new cp4(g73Var.C, g73Var.D), new ml6(g73Var.E), new bm6(g73Var.F), new vq1(g73Var.l), new mc9(str, g73Var.b0, g73Var.c0, g73Var.e0, g73Var.f0, g73Var.d0, g73Var.g0), new yq1(g73Var.o, g73Var.p, g73Var.q, g73Var.r, g73Var.s, g73Var.t, g73Var.k0, g73Var.l0, g73Var.u, g73Var.v, g73Var.w, g73Var.y, g73Var.z, g73Var.A, g73Var.B, g73Var.m), new zqa(g73Var.V), new nv7(g73Var.a0));
    }

    public static final d g(String str) {
        if (str == null) {
            str = "";
        }
        return tn6.c(str);
    }
}
