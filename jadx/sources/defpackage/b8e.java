package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b8e extends g5e {
    public final j5e b;
    public final g5e c;

    public b8e(j5e j5eVar) {
        crf.l(j5eVar, "registry");
        this.b = j5eVar;
        g5e g5eVarA = j5eVar.a("pick_first");
        if (g5eVarA == null) {
            f7e f7eVar = f7e.l;
            StringBuilder sb = new StringBuilder(192);
            sb.append("Could not find policy 'pick_first'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
            f7e f7eVarE = f7eVar.e(sb.toString());
            g5eVarA = new kae(new u4e(x4e.a(f7eVarE)), f7eVarE);
        }
        this.c = g5eVarA;
    }

    @Override // defpackage.t4e
    public final /* synthetic */ e5e a(v4e v4eVar) {
        return new a8e(this, v4eVar);
    }

    @Override // defpackage.g5e
    public final String b() {
        return "auto_configured_internal";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    @Override // defpackage.g5e
    public final f6e c(Map map) {
        List<ufe> listUnmodifiableList;
        String strY;
        if (map != null) {
            try {
                ArrayList arrayList = new ArrayList();
                if (map.containsKey("loadBalancingConfig")) {
                    List listT = zof.T("loadBalancingConfig", map);
                    if (listT == null) {
                        listT = null;
                    } else {
                        zof.b0(listT);
                    }
                    arrayList.addAll(listT);
                }
                if (arrayList.isEmpty() && (strY = zof.Y("loadBalancingPolicy", map)) != null) {
                    arrayList.add(Collections.singletonMap(strY.toLowerCase(Locale.ROOT), Collections.EMPTY_MAP));
                }
                List<Map> listUnmodifiableList2 = Collections.unmodifiableList(arrayList);
                if (listUnmodifiableList2 == null) {
                    listUnmodifiableList = null;
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    for (Map map2 : listUnmodifiableList2) {
                        if (map2.size() != 1) {
                            int size = map2.size();
                            String strValueOf = String.valueOf(map2);
                            StringBuilder sb = new StringBuilder(String.valueOf(size).length() + 83 + strValueOf.length());
                            sb.append("There are ");
                            sb.append(size);
                            sb.append(" fields in a LoadBalancingConfig object. Exactly one is expected. Config=");
                            sb.append(strValueOf);
                            throw new RuntimeException(sb.toString());
                        }
                        String str = (String) ((Map.Entry) map2.entrySet().iterator().next()).getKey();
                        arrayList2.add(new ufe(str, zof.V(str, map2)));
                    }
                    listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                }
            } catch (RuntimeException e) {
                return new f6e(f7e.g.e("can't parse load balancer configuration").d(e));
            }
        } else {
            listUnmodifiableList = null;
        }
        if (listUnmodifiableList == null || listUnmodifiableList.isEmpty()) {
            return null;
        }
        j5e j5eVar = this.b;
        ArrayList arrayList3 = new ArrayList();
        for (ufe ufeVar : listUnmodifiableList) {
            String str2 = ufeVar.a;
            g5e g5eVarA = j5eVar.a(str2);
            if (g5eVarA != null) {
                if (!arrayList3.isEmpty()) {
                    Logger.getLogger(wfe.class.getName()).logp(Level.FINEST, "io.grpc.internal.ServiceConfigUtil", "selectLbPolicyFromList", "{0} specified by Service Config are not available", arrayList3);
                }
                f6e f6eVarC = g5eVarA.c(ufeVar.b);
                return f6eVarC.a == null ? new f6e(new vfe(g5eVarA, f6eVarC.b)) : f6eVarC;
            }
            arrayList3.add(str2);
        }
        f7e f7eVar = f7e.g;
        String string = arrayList3.toString();
        StringBuilder sb2 = new StringBuilder(string.length() + 51);
        sb2.append("None of ");
        sb2.append(string);
        sb2.append(" specified by Service Config are available.");
        return new f6e(f7eVar.e(sb2.toString()));
    }
}
