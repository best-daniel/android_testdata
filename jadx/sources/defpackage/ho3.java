package defpackage;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ho3 implements ye9 {
    public final io3 a;
    public final int b;

    public ho3(io3 io3Var, int i) {
        this.a = io3Var;
        this.b = i;
    }

    @Override // defpackage.ze9
    public final Object get() {
        Map map;
        String string;
        ta1 ta1Var = null;
        io3 io3Var = this.a;
        int i = this.b;
        switch (i) {
            case 0:
                return new wf1((dm6) ((ye9) io3Var.d).get());
            case 1:
                return xze.e();
            case 2:
                return new sd1((bc1) ((ye9) io3Var.v).get());
            case 3:
                nf1 nf1Var = (nf1) ((uf5) io3Var.a).a;
                ho3 ho3Var = (ho3) io3Var.A;
                Context contextA = io3Var.a();
                f7c f7cVar = (f7c) ((ye9) io3Var.f).get();
                wf1 wf1Var = (wf1) ((ye9) io3Var.e).get();
                ho3Var.getClass();
                f7cVar.getClass();
                wf1Var.getClass();
                Map map2 = nf1Var.d.a;
                try {
                    Trace.beginSection("Initialize defaultCameraBackend");
                    ha1 ha1Var = (ha1) ho3Var.get();
                    Trace.endSection();
                    String str = "CXCP-Camera2";
                    if (map2.containsKey(new ac1(str))) {
                        x21.m("CameraBackendConfig#cameraBackends should not contain a backend with ", ac1.a("CXCP-Camera2"), ". Use CameraBackendConfig#internalBackend field instead.");
                        return null;
                    }
                    ac1 ac1Var = new ac1(str);
                    xf1 xf1Var = new xf1(ha1Var);
                    if (map2.isEmpty()) {
                        Map mapSingletonMap = Collections.singletonMap(ac1Var, xf1Var);
                        mapSingletonMap.getClass();
                        map = mapSingletonMap;
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(map2);
                        linkedHashMap.put(ac1Var, xf1Var);
                        map = linkedHashMap;
                    }
                    if (map.containsKey(new ac1(str))) {
                        return new bc1("CXCP-Camera2", map, contextA, f7cVar, wf1Var);
                    }
                    StringBuilder sb = new StringBuilder("Failed to find ");
                    sb.append((Object) ac1.a("CXCP-Camera2"));
                    x21.o(sb, " in the list of available CameraPipe backends! Available values are ", map.keySet());
                    return null;
                } catch (Throwable th) {
                    Trace.endSection();
                    throw th;
                }
            case 4:
                return new ha1((f7c) ((ye9) io3Var.f).get(), (nb1) ((ye9) io3Var.k).get(), (ub1) ((ye9) io3Var.n).get(), (uf9) ((ye9) io3Var.u).get(), new h9d(io3Var, 17), io3Var.a());
            case 5:
                the theVar = (the) io3Var.b;
                wf1 wf1Var2 = (wf1) ((ye9) io3Var.e).get();
                dm6 dm6Var = (dm6) ((ye9) io3Var.d).get();
                wf1Var2.getClass();
                dm6Var.getClass();
                ArrayList arrayList = new ArrayList();
                ThreadFactory threadFactory = pq.b;
                int i2 = -1;
                ScheduledExecutorService scheduledExecutorServiceA = pq.a(new mq(i2, pq.b(threadFactory, "CXCP-IO-")), 8);
                arrayList.add(scheduledExecutorServiceA);
                oh3 oh3VarK = brf.k(scheduledExecutorServiceA);
                ScheduledExecutorService scheduledExecutorServiceA2 = pq.a(new mq(i2, pq.b(threadFactory, "CXCP-BG-")), 4);
                arrayList.add(scheduledExecutorServiceA2);
                oh3 oh3VarK2 = brf.k(scheduledExecutorServiceA2);
                ScheduledExecutorService scheduledExecutorServiceA3 = pq.a(new mq(-3, pq.b(threadFactory, "CXCP-")), theVar.b);
                arrayList.add(scheduledExecutorServiceA3);
                oh3 oh3VarK3 = brf.k(scheduledExecutorServiceA3);
                wf1Var2.a(uf1.c, new q39(arrayList, 20));
                eda edaVar = new eda(theVar, wf1Var2);
                wr9 wr9Var = new wr9(24, theVar, wf1Var2);
                oo9 oo9Var = new oo9();
                oo9 oo9Var2 = new oo9();
                oo9Var.a = qkf.a(jkf.u(new xrb(dm6Var), oh3VarK3).plus(new th3("CXCP")));
                oo9Var2.a = qkf.a(jkf.u(new xrb(dm6Var), new th3("CXCP-Dispatch")));
                wf1Var2.a(uf1.b, new p6c(1, oo9Var, oo9Var2));
                return new f7c((xh3) oo9Var.a, (xh3) oo9Var2.a, scheduledExecutorServiceA, oh3VarK, scheduledExecutorServiceA2, oh3VarK2, scheduledExecutorServiceA3, oh3VarK3, edaVar, wr9Var);
            case 6:
                return new nb1((ye9) io3Var.g, (f7c) ((ye9) io3Var.f).get(), io3Var.a(), (PackageManager) ((ye9) io3Var.h).get(), (rb1) ((ye9) io3Var.i).get(), (ye9) io3Var.j, (wf1) ((ye9) io3Var.e).get(), (dm6) ((ye9) io3Var.d).get());
            case 7:
                Object systemService = io3Var.a().getSystemService("camera");
                systemService.getClass();
                return (CameraManager) systemService;
            case 8:
                PackageManager packageManager = io3Var.a().getPackageManager();
                packageManager.getClass();
                return packageManager;
            case 9:
                return new rb1();
            case 10:
                Context contextA2 = io3Var.a();
                qd1 qd1Var = new qd1();
                if (Build.VERSION.SDK_INT >= 35) {
                    qd1Var.b = new ta1(contextA2);
                }
                try {
                    ServiceInfo[] serviceInfoArr = contextA2.getPackageManager().getPackageInfo(contextA2.getPackageName(), 132).services;
                    if (serviceInfoArr != null) {
                        String str2 = null;
                        for (ServiceInfo serviceInfo : serviceInfoArr) {
                            Bundle bundle = serviceInfo.metaData;
                            if (bundle != null && (string = bundle.getString("androidx.camera.featurecombinationquery.PLAY_SERVICES_IMPL_PROVIDER_KEY")) != null) {
                                if (str2 != null) {
                                    oq3.j("Multiple Play Services CameraDeviceSetupCompat implementations found in the manifest.");
                                    return null;
                                }
                                str2 = string;
                            }
                        }
                        if (str2 != null) {
                            try {
                                ta1Var = (ta1) Class.forName(str2).getConstructor(Context.class).newInstance(contextA2);
                            } catch (Exception e) {
                                ms4.k("Failed to instantiate Play Services CameraDeviceSetupCompat implementation", e);
                                return null;
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                qd1Var.a = ta1Var;
                return qd1Var;
            case 11:
                return new ub1(io3Var.a(), (f7c) ((ye9) io3Var.f).get(), (bx8) ((ye9) io3Var.l).get(), ((nf1) ((uf5) io3Var.a).a).c, (oxb) ((ye9) io3Var.m).get());
            case 12:
                return new bx8(io3Var.a());
            case 13:
                return new oxb();
            case 14:
                return new uf9((bx8) ((ye9) io3Var.l).get(), (aw9) ((ye9) io3Var.s).get(), (ob1) ((ye9) io3Var.t).get(), (rb1) ((ye9) io3Var.i).get(), (f7c) ((ye9) io3Var.f).get());
            case 15:
                ye9 ye9Var = (ye9) io3Var.g;
                uf5 uf5Var = (uf5) io3Var.a;
                return new aw9(new bh1(new pz0(ye9Var, (f7c) ((ye9) io3Var.f).get()), (ub1) ((ye9) io3Var.n).get(), (rb1) ((ye9) io3Var.i).get(), (vb1) ((ye9) io3Var.p).get(), (oxb) ((ye9) io3Var.m).get(), ((nf1) uf5Var.a).e, (f7c) ((ye9) io3Var.f).get()), (rb1) ((ye9) io3Var.i).get(), new hxa((ye9) io3Var.g, (f7c) ((ye9) io3Var.f).get(), (dm6) ((ye9) io3Var.d).get()), (oxb) ((ye9) io3Var.m).get(), (dm) ((ye9) io3Var.q).get(), (af0) ((ye9) io3Var.r).get(), ((nf1) uf5Var.a).e, (f7c) ((ye9) io3Var.f).get());
            case 16:
                return new vb1((ub1) ((ye9) io3Var.n).get(), (hob) ((ye9) io3Var.o).get());
            case 17:
                Object obj = io3Var.a;
                return new hob();
            case 18:
                Object systemService2 = io3Var.a().getSystemService("device_policy");
                systemService2.getClass();
                return new dm((DevicePolicyManager) systemService2);
            case 19:
                return new af0((f7c) ((ye9) io3Var.f).get(), (wf1) ((ye9) io3Var.e).get(), (dm6) ((ye9) io3Var.d).get());
            case 20:
                return new ob1((f7c) ((ye9) io3Var.f).get(), (vb1) ((ye9) io3Var.p).get(), (aw9) ((ye9) io3Var.s).get());
            case 21:
                io3Var.getClass();
                f7c f7cVar2 = (f7c) ((ye9) io3Var.f).get();
                bc1 bc1Var = (bc1) ((ye9) io3Var.v).get();
                f7cVar2.getClass();
                bc1Var.getClass();
                return new yf1();
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                return new oh1();
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                return new p63();
            default:
                throw new AssertionError(i);
        }
    }
}
