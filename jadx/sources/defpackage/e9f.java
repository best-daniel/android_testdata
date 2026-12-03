package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e9f {
    public static final tx3 a = new tx3(2);

    public static String a(String str) {
        Object next;
        Iterator it = ug2.d.iterator();
        while (it.hasNext()) {
            next = it.next();
            String str2 = (String) next;
            if (str.length() > str2.length() * 2 && zob.t(str, str2, false) && zob.k(str, str2, false)) {
                return (String) next;
            }
        }
        next = null;
        return (String) next;
    }

    public static oe7 b(Context context, pe7 pe7Var) {
        Integer num;
        List list;
        Integer num2;
        Bitmap bitmapDecodeFile;
        String str = pe7Var != null ? pe7Var.a : null;
        iq1 iq1Var = jq1.Companion;
        if (rg6.d(str, "critter")) {
            return me7.b;
        }
        if (pe7Var != null && pe7Var.a.equals("jaum") && (num = pe7Var.c) != null && num.intValue() == 5 && (list = pe7Var.d) != null) {
            if (list.size() != 4 || ((Number) list.get(2)).intValue() <= 0 || ((Number) list.get(3)).intValue() <= 0) {
                list = null;
            }
            if (list != null && (num2 = pe7Var.e) != null) {
                Integer num3 = num2.intValue() > 0 ? num2 : null;
                if (num3 != null) {
                    int iIntValue = num3.intValue();
                    File file = new File(context.getFilesDir(), "loading-splash");
                    Bitmap bitmapDecodeFile2 = BitmapFactory.decodeFile(new File(file, "character.png").getPath());
                    if (bitmapDecodeFile2 != null && (bitmapDecodeFile = BitmapFactory.decodeFile(new File(file, "blink.png").getPath())) != null) {
                        return new ne7(bitmapDecodeFile2, bitmapDecodeFile, new ma4((((long) Float.floatToRawIntBits(((Number) list.get(1)).intValue())) & 4294967295L) | (((long) Float.floatToRawIntBits(((Number) list.get(0)).intValue())) << 32), mof.a(((Number) list.get(2)).intValue(), ((Number) list.get(3)).intValue())), iIntValue);
                    }
                }
            }
        }
        return le7.b;
    }

    public static final su c(t3c t3cVar) {
        su suVar = t3cVar.a;
        long j = t3cVar.b;
        suVar.getClass();
        return suVar.subSequence(p5c.f(j), p5c.e(j));
    }

    public static final su d(t3c t3cVar, int i) {
        su suVar = t3cVar.a;
        su suVar2 = t3cVar.a;
        long j = t3cVar.b;
        int iE = p5c.e(j);
        int iE2 = p5c.e(j);
        int length = iE2 + i;
        if (((i ^ length) & (iE2 ^ length)) < 0) {
            length = suVar2.b.length();
        }
        return suVar.subSequence(iE, Math.min(length, suVar2.b.length()));
    }

    public static final su e(t3c t3cVar, int i) {
        su suVar = t3cVar.a;
        long j = t3cVar.b;
        int iF = p5c.f(j);
        int i2 = iF - i;
        if (((iF ^ i2) & (i ^ iF)) < 0) {
            i2 = 0;
        }
        return suVar.subSequence(Math.max(0, i2), p5c.f(j));
    }

    public static boolean f(List list) {
        list.getClass();
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            List list2 = ug2.d;
            str.getClass();
            if (a(sob.k0(str).toString()) != null) {
                return true;
            }
        }
        return false;
    }

    public static ug2 g(r72 r72Var) {
        Object objPrevious;
        if (r72Var.c.size() == 2) {
            ArrayList arrayList = r72Var.b;
            ListIterator listIterator = arrayList.listIterator(arrayList.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
                List list = ug2.d;
            } while (!f((List) objPrevious));
            List list2 = (List) objPrevious;
            if (list2 != null) {
                String string = sob.k0((String) list2.get(0)).toString();
                String strA = a(string);
                if (strA != null) {
                    string = string.substring(strA.length(), string.length() - strA.length());
                }
                String string2 = sob.k0((String) list2.get(1)).toString();
                String strA2 = a(string2);
                if (strA2 != null) {
                    string2 = string2.substring(strA2.length(), string2.length() - strA2.length());
                }
                kp9 kp9Var = g62.d;
                String string3 = sob.k0(x7f.g(string2)).toString();
                String str = (String) jv2.Q(1, r72Var.a);
                String string4 = str != null ? sob.k0(x7f.f(str).a).toString() : null;
                if (string4 == null) {
                    string4 = "";
                }
                for (int i = 0; i < string3.length(); i++) {
                    char cCharAt = string3.charAt(i);
                    if ('0' <= cCharAt && cCharAt < ':') {
                        for (int i2 = 0; i2 < string3.length(); i2++) {
                            char cCharAt2 = string3.charAt(i2);
                            if (('0' > cCharAt2 || cCharAt2 >= ':') && !sob.A("., +-−()  ", cCharAt2)) {
                                break;
                            }
                        }
                        if (string4.length() <= 0) {
                            break;
                        }
                        string = string + " (" + string4 + ")";
                        break;
                    }
                }
                return new ug2(r72Var, string, string2);
            }
        }
        return null;
    }

    public static void h(Context context, pe7 pe7Var, byte[] bArr, byte[] bArr2) {
        File file = new File(context.getFilesDir(), "loading-splash");
        File file2 = new File(context.getFilesDir(), "loading-splash.tmp");
        File file3 = new File(context.getFilesDir(), "loading-splash.old");
        sz4.h(file2);
        sz4.h(file3);
        if (pe7Var == null) {
            sz4.h(file);
            return;
        }
        if (!file2.mkdirs()) {
            ms4.o(ch0.i("cannot create ", file2.getPath()));
            return;
        }
        if (bArr != null && bArr2 != null) {
            sz4.n(new File(file2, "character.png"), bArr);
            sz4.n(new File(file2, "blink.png"), bArr2);
        }
        JSONObject jSONObjectPut = new JSONObject().put("bodyKind", pe7Var.a).put("identity", pe7Var.b);
        Integer num = pe7Var.c;
        if (num != null) {
            jSONObjectPut.put("catalogVersion", num.intValue());
        }
        List list = pe7Var.d;
        if (list != null) {
            jSONObjectPut.put("blinkBand", new JSONArray((Collection) list));
        }
        Integer num2 = pe7Var.e;
        if (num2 != null) {
            jSONObjectPut.put("blinkSteps", num2.intValue());
        }
        String str = pe7Var.f;
        if (str != null) {
            jSONObjectPut.put("jaumGlyph", str);
        }
        String str2 = pe7Var.g;
        if (str2 != null) {
            jSONObjectPut.put("jaumMaterial", str2);
        }
        String str3 = pe7Var.h;
        if (str3 != null) {
            jSONObjectPut.put("jaumColorGlyph", str3);
        }
        File file4 = new File(file2, "snapshot.json");
        String string = jSONObjectPut.toString();
        string.getClass();
        sz4.o(file4, string);
        if (file.exists() && !file.renameTo(file3)) {
            ms4.o(ch0.i("cannot retire ", file.getPath()));
        } else if (file2.renameTo(file)) {
            sz4.h(file3);
        } else {
            file3.renameTo(file);
            ms4.o(ch0.i("cannot install ", file2.getPath()));
        }
    }
}
