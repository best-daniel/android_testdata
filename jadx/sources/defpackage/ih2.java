package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ih2 {
    public static String a(String str) {
        List listM;
        str.getClass();
        Pattern patternCompile = Pattern.compile("\\s+");
        patternCompile.getClass();
        sob.V(0);
        Matcher matcher = patternCompile.matcher(str);
        if (matcher.find()) {
            ArrayList arrayList = new ArrayList(10);
            int iEnd = 0;
            do {
                arrayList.add(str.subSequence(iEnd, matcher.start()).toString());
                iEnd = matcher.end();
            } while (matcher.find());
            arrayList.add(str.subSequence(iEnd, str.length()).toString());
            listM = arrayList;
        } else {
            listM = kv2.m(str.toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        String strV = jv2.V(arrayList2, " ", null, null, null, 62);
        return strV.length() <= 500 ? strV : ksb.p(sob.k0(strV.substring(0, 499)).toString(), "…");
    }

    public static jh2 b(String str, int i, xf2 xf2Var, String str2, String str3) {
        str.getClass();
        return new jh2(str, i, a(xf2Var.a), str2, str3, (Integer) null, (Integer) null, xf2Var.b, xf2Var.c, 96);
    }

    public static /* synthetic */ jh2 c(ih2 ih2Var, String str, int i, xf2 xf2Var) {
        ih2Var.getClass();
        return b(str, i, xf2Var, "assistant", null);
    }

    public final KSerializer serializer() {
        return hh2.a;
    }
}
