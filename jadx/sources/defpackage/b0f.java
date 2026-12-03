package defpackage;

import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b0f {
    public static final s56 a = new s56(false);

    public static final qn6 a(Decoder decoder) {
        decoder.getClass();
        qn6 qn6Var = decoder instanceof qn6 ? (qn6) decoder : null;
        if (qn6Var != null) {
            return qn6Var;
        }
        lb8.v(yo9.a(decoder.getClass()), "This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        return null;
    }

    public static final void b(Encoder encoder) {
        encoder.getClass();
        if ((encoder instanceof yn6 ? (yn6) encoder : null) != null) {
            return;
        }
        lb8.v(yo9.a(encoder.getClass()), "This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
    }

    public static ud8 d(cm9 cm9Var) throws EOFException {
        int i = Integer.parseInt(cm9Var.x(Long.MAX_VALUE));
        long j = Long.parseLong(cm9Var.x(Long.MAX_VALUE));
        long j2 = Long.parseLong(cm9Var.x(Long.MAX_VALUE));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i2 = Integer.parseInt(cm9Var.x(Long.MAX_VALUE));
        for (int i3 = 0; i3 < i2; i3++) {
            String strX = cm9Var.x(Long.MAX_VALUE);
            int iH = sob.H(strX, ':', 0, 6);
            if (iH == -1) {
                oq3.m("Unexpected header: ".concat(strX));
                return null;
            }
            String string = sob.k0(strX.substring(0, iH)).toString();
            String strSubstring = strX.substring(iH + 1);
            String lowerCase = string.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Object arrayList = linkedHashMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(lowerCase, arrayList);
            }
            ((List) arrayList).add(strSubstring);
        }
        return new ud8(i, j, j2, new od8(jq7.p(linkedHashMap)), null, null);
    }

    public static void e(ud8 ud8Var, bm9 bm9Var) {
        bm9Var.c(ud8Var.a);
        bm9Var.writeByte(10);
        bm9Var.c(ud8Var.b);
        bm9Var.writeByte(10);
        bm9Var.c(ud8Var.c);
        bm9Var.writeByte(10);
        Set<Map.Entry> setEntrySet = ud8Var.d.a.entrySet();
        Iterator it = setEntrySet.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((List) ((Map.Entry) it.next()).getValue()).size();
        }
        bm9Var.c(size);
        bm9Var.writeByte(10);
        for (Map.Entry entry : setEntrySet) {
            for (String str : (List) entry.getValue()) {
                bm9Var.L((String) entry.getKey());
                bm9Var.L(":");
                bm9Var.L(str);
                bm9Var.writeByte(10);
            }
        }
    }

    public abstract void c();
}
