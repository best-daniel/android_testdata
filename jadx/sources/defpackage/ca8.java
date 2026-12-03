package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ca8 {
    public final qb8 a;
    public final int b;
    public final String c;
    public final Map d;
    public final LinkedHashMap e;
    public final ArrayList f;
    public final LinkedHashMap g;

    public ca8(qb8 qb8Var, ms2 ms2Var, Map map) {
        String str;
        int iD = ms2Var != null ? zid.d(bxe.j(ms2Var)) : -1;
        int i = 0;
        if (ms2Var != null) {
            KSerializer kSerializerJ = bxe.j(ms2Var);
            t1a t1aVar = new t1a(kSerializerJ, 1);
            if (kSerializerJ instanceof o59) {
                t1aVar.invoke();
                throw null;
            }
            ny7 ny7Var = new ny7(kSerializerJ);
            os osVar = new os(ny7Var, 2);
            int iF = kSerializerJ.getDescriptor().f();
            for (int i2 = 0; i2 < iF; i2++) {
                String strG = kSerializerJ.getDescriptor().g(i2);
                wa8 wa8VarA = zid.a(kSerializerJ.getDescriptor().i(i2), map);
                if (wa8VarA == null) {
                    oq3.n(zid.f(strG, kSerializerJ.getDescriptor().i(i2).b(), kSerializerJ.getDescriptor().b(), map.toString()));
                    throw null;
                }
                osVar.invoke(Integer.valueOf(i2), strG, wa8VarA);
            }
            str = ((String) ny7Var.b) + ((String) ny7Var.c) + ((String) ny7Var.d);
        } else {
            str = null;
        }
        this.a = qb8Var;
        this.b = iD;
        this.c = str;
        this.e = new LinkedHashMap();
        this.f = new ArrayList();
        this.g = new LinkedHashMap();
        if (ms2Var != null) {
            KSerializer kSerializerJ2 = bxe.j(ms2Var);
            t1a t1aVar2 = new t1a(kSerializerJ2, 0);
            if (kSerializerJ2 instanceof o59) {
                t1aVar2.invoke();
                throw null;
            }
            int iF2 = kSerializerJ2.getDescriptor().f();
            ArrayList arrayList = new ArrayList(iF2);
            for (int i3 = 0; i3 < iF2; i3++) {
                String strG2 = kSerializerJ2.getDescriptor().g(i3);
                u1a u1aVar = new u1a(kSerializerJ2, i3, map, strG2);
                strG2.getClass();
                j98 j98Var = new j98();
                u1aVar.invoke(j98Var);
                dh4 dh4Var = j98Var.a;
                wa8 wa8Var = (wa8) dh4Var.c;
                if (wa8Var == null) {
                    wa8Var = wa8.n;
                }
                arrayList.add(new b98(strG2, new i98(wa8Var, dh4Var.a, dh4Var.b)));
            }
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                b98 b98Var = (b98) obj;
                this.e.put(b98Var.a, b98Var.b);
            }
        }
        this.d = map;
    }

    public ba8 a() {
        ba8 ba8VarB = b();
        ba8VarB.getClass();
        LinkedHashMap linkedHashMap = ba8VarB.e;
        for (Map.Entry entry : this.e.entrySet()) {
            String str = (String) entry.getKey();
            i98 i98Var = (i98) entry.getValue();
            str.getClass();
            i98Var.getClass();
            linkedHashMap.put(str, i98Var);
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            y98 y98Var = (y98) obj;
            y98Var.getClass();
            ArrayList arrayListE = vkf.e(linkedHashMap, new aa8(y98Var, 0));
            if (!arrayListE.isEmpty()) {
                s16.p("Deep link ", y98Var.a, " can't be used to open destination ", ba8VarB, ".\nFollowing required arguments are missing: ", arrayListE);
                return null;
            }
            ba8VarB.c.add(y98Var);
        }
        Iterator it = this.g.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            ((Number) entry2.getKey()).intValue();
            entry2.getValue().getClass();
            lb8.a();
            return null;
        }
        String str2 = this.c;
        if (str2 != null) {
            if (sob.K(str2)) {
                oq3.n("Cannot have an empty route");
                return null;
            }
            String strConcat = "android-app://androidx.navigation/".concat(str2);
            ArrayList arrayListE2 = vkf.e(linkedHashMap, new aa8(new y98(strConcat), 1));
            if (!arrayListE2.isEmpty()) {
                s16.p("Cannot set route \"", str2, "\" for destination ", ba8VarB, ". Following required arguments are missing: ", arrayListE2);
                return null;
            }
            ba8VarB.X = new xub(new qo(strConcat, 22));
            ba8VarB.f = strConcat.hashCode();
            ba8VarB.g = str2;
        }
        int i2 = this.b;
        if (i2 != -1) {
            ba8VarB.f = i2;
        }
        return ba8VarB;
    }

    public ba8 b() {
        return this.a.a();
    }
}
