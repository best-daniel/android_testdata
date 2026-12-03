package defpackage;

import java.util.Map;
import okhttp3.HttpUrl;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class co4 {
    public static HttpUrl a(jp6 jp6Var) {
        String strE;
        HttpUrl httpUrlB;
        if (jp6Var != null && (strE = jp6Var.e()) != null) {
            try {
                httpUrlB = HttpUrl.Companion.b(strE);
            } catch (IllegalArgumentException unused) {
                httpUrlB = null;
            }
            if (httpUrlB != null && rg6.d(httpUrlB.a, "https") && httpUrlB.d.length() != 0) {
                return httpUrlB;
            }
        }
        return null;
    }

    public static do4 b(byte[] bArr) {
        Map mapD;
        jp6 jp6Var;
        Map mapD2;
        String str;
        String strE;
        if (bArr != null) {
            jp6.Companion.getClass();
            jp6 jp6VarC = ep6.c(bArr);
            if (jp6VarC != null && (mapD = jp6VarC.d()) != null && (jp6Var = (jp6) mapD.get("environments")) != null && (mapD2 = jp6Var.d()) != null) {
                jp6 jp6Var2 = (jp6) mapD2.get("prod");
                HttpUrl httpUrlA = a(jp6Var2 != null ? jp6Var2.h("api_base_url") : null);
                if (httpUrlA != null) {
                    jp6 jp6Var3 = (jp6) mapD2.get("dev");
                    HttpUrl httpUrlA2 = a(jp6Var3 != null ? jp6Var3.h("api_base_url") : null);
                    if (httpUrlA2 != null) {
                        jp6 jp6Var4 = (jp6) mapD2.get("alpha");
                        HttpUrl httpUrlA3 = a(jp6Var4 != null ? jp6Var4.h("api_base_url") : null);
                        jp6 jp6Var5 = (jp6) mapD2.get("prod");
                        jp6 jp6VarH = jp6Var5 != null ? jp6Var5.h("released_android_build") : null;
                        if (jp6VarH != null && (strE = jp6VarH.e()) != null && strE.length() != 0) {
                            int i = 0;
                            while (true) {
                                if (i >= strE.length()) {
                                    str = strE;
                                    break;
                                }
                                if (!Character.isDigit(strE.charAt(i))) {
                                    str = null;
                                    break;
                                }
                                i++;
                            }
                        } else {
                            str = null;
                            break;
                        }
                        jp6 jp6Var6 = (jp6) mapD.get("ttl_s");
                        Double dC = jp6Var6 != null ? jp6Var6.c() : null;
                        return new do4(httpUrlA, httpUrlA2, httpUrlA3, str, dC != null ? dC.doubleValue() : 300.0d);
                    }
                }
            }
        }
        return null;
    }
}
