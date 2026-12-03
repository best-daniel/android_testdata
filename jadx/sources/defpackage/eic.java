package defpackage;

import android.text.TextPaint;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eic {
    public static final TextPaint a = new TextPaint();
    public static final List b = kv2.n("⚕️", "♀️", "♂️", "♟️", "♾️");

    /* JADX WARN: Code duplicated, block: B:47:0x00ba A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb A[ADDED_TO_REGION, RETURN] */
    public static boolean a(String str) {
        str.getClass();
        if (!gm4.C1) {
            TextPaint textPaint = a;
            String str2 = null;
            String str3 = textPaint.hasGlyph(str) ? str : null;
            if (str3 != null) {
                str2 = str3;
            } else if (b.contains(str)) {
                String strQ = zob.q(str, "️", "");
                if (textPaint.hasGlyph(strQ)) {
                    str2 = strQ;
                }
            }
            if (str2 != null) {
                return true;
            }
            return false;
        }
        fl4 fl4VarA = fl4.a();
        frf.e("Not initialized yet", fl4VarA.e());
        jm4 jm4Var = new jm4((my7) ((ny7) fl4VarA.d.a.c).c);
        int length = str.length();
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int iCodePointAt = Character.codePointAt(str, i);
            int iA = jm4Var.a(iCodePointAt);
            ofc ofcVar = ((my7) jm4Var.f).b;
            if (iA == 1 || iA == 2) {
                int iCharCount = Character.charCount(iCodePointAt);
                i += iCharCount;
            } else if (iA == 3) {
                ofcVar = ((my7) jm4Var.g).b;
                if (ofcVar.b() <= 2147483647) {
                    i2++;
                }
            }
            if (ofcVar != null) {
                ofcVar.b();
            }
        }
        if (i2 == 0 && jm4Var.b == 2 && ((my7) jm4Var.f).b != null && ((jm4Var.d > 1 || jm4Var.c()) && ((my7) jm4Var.f).b.b() <= 2147483647)) {
            return true;
        }
        return false;
    }
}
