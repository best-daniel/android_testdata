package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ch implements KSerializer {
    public static final ch a = new ch();
    public static final zg b;
    public static final Set c;
    public static final SerialDescriptor d;

    static {
        bh.Companion.getClass();
        zg zgVar = zg.a;
        b = zgVar;
        SerialDescriptor descriptor = zgVar.getDescriptor();
        descriptor.getClass();
        c = jv2.A0(new z40(descriptor, 4));
        d = zgVar.getDescriptor();
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        qn6 qn6Var = decoder instanceof qn6 ? (qn6) decoder : null;
        zg zgVar = b;
        if (qn6Var == null) {
            return (bh) zgVar.deserialize(decoder);
        }
        b bVarL = qn6Var.l();
        c cVar = bVarL instanceof c ? (c) bVarL : null;
        if (cVar == null) {
            throw new SerializationException("AgentRequestContent는 JSON 객체다");
        }
        bh bhVar = (bh) qn6Var.d().a(zgVar, cVar);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : cVar.a.entrySet()) {
            if (!c.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        c cVar2 = new c(linkedHashMap);
        String str = bhVar.a;
        String str2 = bhVar.b;
        List list = bhVar.c;
        String str3 = bhVar.d;
        String str4 = bhVar.e;
        String str5 = bhVar.f;
        String str6 = bhVar.g;
        String str7 = bhVar.h;
        String str8 = bhVar.i;
        List list2 = bhVar.j;
        String str9 = bhVar.k;
        String str10 = bhVar.l;
        List list3 = bhVar.m;
        Integer num = bhVar.n;
        Boolean bool = bhVar.o;
        Boolean bool2 = bhVar.p;
        String str11 = bhVar.q;
        List list4 = bhVar.r;
        String str12 = bhVar.s;
        str.getClass();
        return new bh(str, str2, list, str3, str4, str5, str6, str7, str8, list2, str9, str10, list3, num, bool, bool2, str11, list4, str12, cVar2);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return d;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        bh bhVar = (bh) obj;
        bhVar.getClass();
        yn6 yn6Var = encoder instanceof yn6 ? (yn6) encoder : null;
        zg zgVar = b;
        if (yn6Var == null) {
            zgVar.serialize(encoder, bhVar);
            return;
        }
        c cVarG = tn6.g(yn6Var.d().c(zgVar, bhVar));
        c cVar = bhVar.t;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : cVar.a.entrySet()) {
            if (!c.contains((String) entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        yn6Var.u(new c(jq7.j(cVarG, linkedHashMap)));
    }
}
