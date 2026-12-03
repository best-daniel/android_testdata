package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ep6 {
    public static final /* synthetic */ ep6 a = new ep6();
    public static final ao6 b = i0f.a(new md6(15));

    /* JADX WARN: Multi-variable type inference failed */
    public static jp6 a(b bVar) {
        bVar.getClass();
        if (bVar instanceof JsonNull) {
            return fp6.a;
        }
        if (bVar instanceof d) {
            d dVar = (d) bVar;
            if (dVar.c()) {
                return new ip6(dVar.a());
            }
            InlineClassDescriptor inlineClassDescriptor = tn6.a;
            Boolean boolB = kob.b(dVar.a());
            if (boolB != null) {
                return new dp6(boolB.booleanValue());
            }
            Double dH = yob.h(dVar.a());
            return dH != null ? new gp6(dH.doubleValue()) : new ip6(dVar.a());
        }
        if (bVar instanceof a) {
            Iterable iterable = (Iterable) bVar;
            ArrayList arrayList = new ArrayList(kv2.d(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(a((b) it.next()));
            }
            return new cp6(arrayList);
        }
        if (!(bVar instanceof c)) {
            x21.d();
            return null;
        }
        Map map = (Map) bVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), a((b) entry.getValue()));
        }
        return new hp6(linkedHashMap);
    }

    public static jp6 b(String str) {
        Object ev9Var;
        str.getClass();
        try {
            ev9Var = a(b.e(str));
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        return (jp6) ev9Var;
    }

    public static jp6 c(byte[] bArr) {
        Object ev9Var;
        bArr.getClass();
        try {
            ev9Var = a(b.e(zob.i(bArr)));
        } catch (Throwable th) {
            ev9Var = new ev9(th);
        }
        if (ev9Var instanceof ev9) {
            ev9Var = null;
        }
        return (jp6) ev9Var;
    }

    public final KSerializer serializer() {
        return np6.a;
    }
}
