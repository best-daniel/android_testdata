package defpackage;

import android.content.Context;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f98 {
    public static final List c = kv2.n("location", "android-calendar", "contacts", "photos");
    public final clb a;
    public final am9 b;

    public f98(Context context) {
        Map mapSingletonMap = Collections.singletonMap("contacts", pj1.a(context, "android.permission.READ_CONTACTS") == 0 ? ahb.AVAILABLE : ahb.NEEDS_PERMISSION);
        mapSingletonMap.getClass();
        clb clbVarA = anf.a(mapSingletonMap);
        this.a = clbVarA;
        this.b = qj1.c(clbVarA);
    }

    public final void a(String str, ahb ahbVar) {
        Map mapSingletonMap;
        str.getClass();
        clb clbVar = this.a;
        if (((Map) clbVar.getValue()).get(str) == ahbVar) {
            return;
        }
        Map map = (Map) clbVar.getValue();
        map.getClass();
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, ahbVar);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, ahbVar);
            mapSingletonMap = linkedHashMap;
        }
        clbVar.k(null, mapSingletonMap);
    }

    public final boolean b(String str) {
        return ((Map) this.b.a.getValue()).get(str) == ahb.AVAILABLE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(j34 j34Var, kf3 kf3Var) {
        e98 e98Var;
        Map mapO;
        if (kf3Var instanceof e98) {
            e98Var = (e98) kf3Var;
            int i = e98Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e98Var.c = i - Integer.MIN_VALUE;
            } else {
                e98Var = new e98(this, kf3Var);
            }
        } else {
            e98Var = new e98(this, kf3Var);
        }
        Object objD = e98Var.a;
        int i2 = e98Var.c;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(objD);
            cy5 cy5Var = new cy5(j34Var, jf3Var, 16);
            e98Var.c = 1;
            objD = qkf.d(cy5Var, e98Var);
            zh3 zh3Var = zh3.a;
            if (objD == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objD);
        }
        List list = (List) objD;
        clb clbVar = this.a;
        Map map = (Map) clbVar.getValue();
        map.getClass();
        list.getClass();
        if (map.isEmpty()) {
            mapO = jq7.o(list);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            jq7.m(linkedHashMap, list);
            mapO = linkedHashMap;
        }
        if (!mapO.equals(clbVar.getValue())) {
            clbVar.k(null, mapO);
        }
        return iic.a;
    }
}
