package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class g20 {
    public static h20 a(String str) {
        Object next;
        qq4 qq4Var = h20.Z;
        x2 x2VarK = ksb.k(qq4Var, qq4Var);
        while (x2VarK.hasNext()) {
            next = x2VarK.next();
            if (((h20) next).a.equals(str)) {
                return (h20) next;
            }
        }
        next = null;
        return (h20) next;
    }

    public static h20 b(String str) {
        Object next;
        String lowerCase;
        Object next2;
        String upperCase;
        str.getClass();
        String strReplace = str.replace('_', '-');
        strReplace.getClass();
        List listX = sob.X(strReplace, new char[]{'-'}, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        String str2 = (String) jv2.P(arrayList);
        if (str2 != null) {
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            if (!lowerCase2.equals("zh")) {
                return a(lowerCase2);
            }
            List listJ = jv2.J(arrayList, 1);
            Iterator it = listJ.iterator();
            loop1: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String str3 = (String) next;
                if (str3.length() == 4) {
                    int i = 0;
                    while (true) {
                        if (i >= str3.length()) {
                            break loop1;
                        }
                        if (!Character.isLetter(str3.charAt(i))) {
                            break;
                        }
                        i++;
                    }
                }
            }
            String str4 = (String) next;
            if (str4 != null) {
                lowerCase = str4.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
            } else {
                lowerCase = null;
            }
            Iterator it2 = listJ.iterator();
            loop3: while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                String str5 = (String) next2;
                if (str5.length() == 2) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= str5.length()) {
                            break loop3;
                        }
                        if (!Character.isLetter(str5.charAt(i2))) {
                            break;
                        }
                        i2++;
                    }
                }
            }
            String str6 = (String) next2;
            if (str6 != null) {
                upperCase = str6.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } else {
                upperCase = null;
            }
            if (rg6.d(lowerCase, "hant") || (lowerCase == null && jv2.I(x40.O(new String[]{"HK", "TW", "MO"}), upperCase))) {
                return h20.ZH_HANT;
            }
        }
        return null;
    }

    public static h20 c(String str, ArrayList arrayList) {
        h20 h20VarB;
        if (str != null && (h20VarB = b(str)) != null) {
            return h20VarB;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            h20 h20VarB2 = b((String) obj);
            if (h20VarB2 != null) {
                return h20VarB2;
            }
        }
        return h20.EN;
    }

    public static void d(Request.Builder builder, Request request) {
        if ((request != null ? request.c.a("X-Pickle-Language") : null) == null) {
            builder.a("X-Pickle-Language", h20.c.a);
        }
        if ((request != null ? request.c.a("X-Pickle-Language-Source") : null) != null) {
            return;
        }
        builder.a("X-Pickle-Language-Source", (h20.d == null ? i20.DEVICE_LANGUAGE : i20.APP_SETTING).a);
    }
}
