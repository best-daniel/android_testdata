package defpackage;

import android.hardware.camera2.params.InputConfiguration;
import android.view.inputmethod.HandwritingGesture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ekd {
    public static final Object a = new Object();
    public static ExecutorService b;

    public static int a(HandwritingGesture handwritingGesture, c08 c08Var) {
        String fallbackText = handwritingGesture.getFallbackText();
        if (fallbackText == null) {
            return 3;
        }
        c08Var.invoke(new bx2(fallbackText, 1));
        return 5;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public static final float b(o09 o09Var, boolean z, cp5[] cp5VarArr, float f) {
        float f2 = Float.NaN;
        for (cp5 cp5Var : cp5VarArr) {
            float fA = o09Var.a(cp5Var);
            if (Float.isNaN(f2)) {
                f2 = fA;
            } else if (z == (fA > f2)) {
                f2 = fA;
            }
        }
        return Float.isNaN(f2) ? f : f2;
    }

    public static final InputConfiguration c(String str, List list) {
        list.getClass();
        str.getClass();
        if (list.isEmpty()) {
            oq3.j("Call to create InputConfiguration but list of InputConfigData is empty.");
            return null;
        }
        if (list.size() == 1) {
            x86 x86Var = (x86) jv2.N(list);
            return new InputConfiguration(x86Var.a, x86Var.b, x86Var.c);
        }
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            x86 x86Var2 = (x86) it.next();
            xj.y();
            arrayList.add(xj.h(x86Var2.a, x86Var2.b, str));
        }
        return xj.g(((x86) jv2.N(list)).c, arrayList);
    }

    public static void d(long j, su suVar, boolean z, c08 c08Var) {
        if (z) {
            int i = p5c.c;
            int iCharCount = (int) (j >> 32);
            int iCharCount2 = (int) (j & 4294967295L);
            int iCodePointBefore = iCharCount > 0 ? Character.codePointBefore(suVar, iCharCount) : 10;
            int iCodePointAt = iCharCount2 < suVar.b.length() ? Character.codePointAt(suVar, iCharCount2) : 10;
            if (qkd.i(iCodePointBefore) && (qkd.h(iCodePointAt) || qkd.g(iCodePointAt))) {
                do {
                    iCharCount -= Character.charCount(iCodePointBefore);
                    if (iCharCount == 0) {
                        break;
                    } else {
                        iCodePointBefore = Character.codePointBefore(suVar, iCharCount);
                    }
                } while (qkd.i(iCodePointBefore));
                j = faf.d(iCharCount, iCharCount2);
            } else if (qkd.i(iCodePointAt) && (qkd.h(iCodePointBefore) || qkd.g(iCodePointBefore))) {
                do {
                    iCharCount2 += Character.charCount(iCodePointAt);
                    if (iCharCount2 == suVar.b.length()) {
                        break;
                    } else {
                        iCodePointAt = Character.codePointAt(suVar, iCharCount2);
                    }
                } while (qkd.i(iCodePointAt));
                j = faf.d(iCharCount, iCharCount2);
            }
        }
        int i2 = (int) (4294967295L & j);
        c08Var.invoke(new gl5(new hj4[]{new l2b(i2, i2), new j24(p5c.d(j), 0)}));
    }
}
