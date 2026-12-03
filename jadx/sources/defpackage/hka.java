package defpackage;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hka extends x3 {
    public final ms2 a;
    public final List b;
    public final ex6 c;
    public final Map d;
    public final LinkedHashMap e;

    public hka(String str, ms2 ms2Var, vp6[] vp6VarArr, KSerializer[] kSerializerArr, Annotation[] annotationArr) {
        this.a = ms2Var;
        this.b = bn4.a;
        this.c = tob.c(d17.a, new wr9(11, str, this));
        if (vp6VarArr.length != kSerializerArr.length) {
            s16.v("All subclasses of sealed class ", ms2Var.g(), " should be marked @Serializable");
            throw null;
        }
        int iMin = Math.min(vp6VarArr.length, kSerializerArr.length);
        ArrayList arrayList = new ArrayList(iMin);
        for (int i = 0; i < iMin; i++) {
            arrayList.add(new lr8(vp6VarArr[i], kSerializerArr[i]));
        }
        Map mapO = jq7.o(arrayList);
        this.d = mapO;
        Set<Map.Entry> setEntrySet = mapO.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : setEntrySet) {
            String strB = ((KSerializer) entry.getValue()).getDescriptor().b();
            Object obj = linkedHashMap.get(strB);
            if (obj == null) {
                linkedHashMap.containsKey(strB);
            }
            Map.Entry entry2 = (Map.Entry) obj;
            if (entry2 != null) {
                StringBuilder sb = new StringBuilder("Multiple sealed subclasses of '");
                sb.append(this.a);
                sb.append("' have the same serial name '");
                sb.append(strB);
                sb.append("': '");
                sb.append(entry2.getKey());
                Object key = entry.getKey();
                sb.append("', '");
                sb.append(key);
                sb.append('\'');
                throw new IllegalStateException(sb.toString().toString());
            }
            linkedHashMap.put(strB, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(kq7.d(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (KSerializer) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.e = linkedHashMap2;
        List listAsList = Arrays.asList(annotationArr);
        listAsList.getClass();
        this.b = listAsList;
    }

    @Override // defpackage.x3
    public final KSerializer a(k53 k53Var, String str) {
        KSerializer kSerializer = (KSerializer) this.e.get(str);
        return kSerializer != null ? kSerializer : super.a(k53Var, str);
    }

    @Override // defpackage.x3
    public final KSerializer b(Encoder encoder, Object obj) {
        obj.getClass();
        KSerializer kSerializer = (KSerializer) this.d.get(yo9.a(obj.getClass()));
        KSerializer kSerializerB = kSerializer != null ? kSerializer : super.b(encoder, obj);
        if (kSerializerB != null) {
            return kSerializerB;
        }
        return null;
    }

    @Override // defpackage.x3
    public final vp6 c() {
        return this.a;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.c.getValue();
    }
}
