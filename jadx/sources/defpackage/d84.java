package defpackage;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import androidx.core.os.OperationCanceledException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import livekit.org.webrtc.PeerConnectionFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d84 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d84(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cb A[Catch: Exception -> 0x0156, TryCatch #7 {Exception -> 0x0156, blocks: (B:72:0x0142, B:74:0x014f, B:79:0x0162, B:82:0x0172, B:86:0x0179, B:88:0x017d, B:90:0x0188, B:92:0x0195, B:96:0x01a6, B:97:0x01bf, B:94:0x019d, B:98:0x01c2, B:100:0x01cb, B:101:0x01d4, B:80:0x016e, B:77:0x015a), top: B:163:0x0142 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01da  */
    /* JADX WARN: Code duplicated, block: B:104:0x01e3  */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        Bundle bundle;
        lid lidVar;
        int i;
        int i2 = 3;
        int i3 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                synchronized (((j84) this.b)) {
                    try {
                        j84 j84Var = (j84) this.b;
                        if (j84Var.Y != null) {
                            j84Var.D();
                            if (((j84) this.b).p()) {
                                ((j84) this.b).B();
                                ((j84) this.b).y1 = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                h80 h80Var = (h80) this.b;
                AtomicBoolean atomicBoolean = h80Var.d;
                h80Var.e.set(true);
                try {
                    Process.setThreadPriority(10);
                    try {
                        h80Var.g.b();
                        break;
                    } catch (OperationCanceledException e) {
                        if (!atomicBoolean.get()) {
                            throw e;
                        }
                    }
                    Binder.flushPendingCommands();
                    h80Var.a(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        atomicBoolean.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        h80Var.a(null);
                        throw th3;
                    }
                }
            case 2:
                if (!vk9.a) {
                    vk9.a = true;
                    PeerConnectionFactory.k(new jn((Context) this.b, new qu6(i2)));
                }
                return iic.a;
            case 3:
                z2e z2eVar = (z2e) this.b;
                ks0 ks0Var = z2eVar.e;
                synchronized (ks0Var.a) {
                    try {
                        if (ks0Var.b != 3) {
                            boolean z = ks0Var.b == 1;
                            if (TextUtils.isEmpty(null)) {
                                bundle = null;
                            } else {
                                bundle = new Bundle();
                                bundle.putString("accountName", null);
                                z3e.b(bundle, ks0Var.d, ks0Var.E.longValue());
                            }
                            synchronized (ks0Var.a) {
                                lidVar = ks0Var.i;
                                break;
                            }
                            ks0 ks0Var2 = z2eVar.e;
                            if (lidVar == null) {
                                ks0Var2.D(0);
                                int i5 = z2eVar.d;
                                ns0 ns0Var = kme.j;
                                ks0Var2.C(107, i5, ns0Var);
                                z2eVar.d(ns0Var);
                            } else {
                                String packageName = ks0Var2.g.getPackageName();
                                try {
                                    ghd ghdVar = (ghd) lidVar;
                                    if (ghdVar.o(25, packageName, "inapp") == 0) {
                                        ks0 ks0Var3 = z2eVar.e;
                                        synchronized (qqe.class) {
                                        }
                                        synchronized (qqe.class) {
                                        }
                                        synchronized (qqe.class) {
                                        }
                                        synchronized (qqe.class) {
                                        }
                                        long jMin = 100;
                                        Exception e2 = null;
                                        while (true) {
                                            long j = i4;
                                            if (j <= 3) {
                                                try {
                                                    Boolean boolValueOf = Boolean.valueOf(z);
                                                    Bundle bundle2 = new Bundle();
                                                    bundle2.putString("callingPackage", ks0Var3.g.getPackageName());
                                                    z3e.b(bundle2, ks0Var3.d, ks0Var3.E.longValue());
                                                    if (ks0Var3.z != null) {
                                                        bundle2.putBoolean("enablePendingPurchases", true);
                                                    }
                                                    ghdVar.y(ks0Var3.g.getPackageName(), bundle2, new r9e(ks0Var3, z2eVar, boolValueOf, i4));
                                                } catch (SecurityException e3) {
                                                    z2eVar.e(e3, z, i4);
                                                } catch (Exception e4) {
                                                    e2 = e4;
                                                    if (j != 3) {
                                                        z3e.i("BillingClient", qq6.g(jMin, "Transient error during initialize(), retrying in ", "ms"), e2);
                                                        try {
                                                            Thread.sleep(jMin);
                                                            jMin = (long) Math.min(jMin * 2.0d, 60000.0d);
                                                            i4++;
                                                        } catch (InterruptedException e5) {
                                                            Thread.currentThread().interrupt();
                                                            z2eVar.e(e5, z, i4);
                                                        }
                                                    } else {
                                                        z2eVar.e(e2, z, i4);
                                                    }
                                                }
                                            }
                                        }
                                        z2eVar.e(e2, z, i4);
                                    } else {
                                        int iO = 3;
                                        int i6 = 29;
                                        while (true) {
                                            if (i6 >= 3) {
                                                try {
                                                    z3e.g("BillingClient", oe9.j(i6, "trying subs apiVersion: "));
                                                    iO = bundle == null ? ghdVar.o(i6, packageName, "subs") : ghdVar.p(i6, packageName, "subs", bundle);
                                                    if (iO == 0) {
                                                        z3e.g("BillingClient", oe9.j(i6, "highestLevelSupportedForSubs: "));
                                                    } else {
                                                        i6--;
                                                    }
                                                } catch (Exception e6) {
                                                    z2eVar.f(e6, z);
                                                }
                                            } else {
                                                i6 = 0;
                                            }
                                        }
                                        ks0 ks0Var4 = z2eVar.e;
                                        ks0Var4.k = i6 >= 3;
                                        if (i6 < 3) {
                                            z3e.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                            i3 = 9;
                                        }
                                        for (int i7 = 29; i7 >= 3; i7--) {
                                            z3e.g("BillingClient", oe9.j(i7, "trying inapp apiVersion: "));
                                            iO = bundle == null ? ghdVar.o(i7, packageName, "inapp") : ghdVar.p(i7, packageName, "inapp", bundle);
                                            if (iO == 0) {
                                                ks0Var4.l = i7;
                                                z3e.g("BillingClient", "mHighestLevelSupportedForInApp: " + i7);
                                                ks0.p(ks0Var4, ks0Var4.l);
                                                if (ks0Var4.l < 3) {
                                                    z3e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                                    i3 = 36;
                                                }
                                                i = i3;
                                                ks0.q(ks0Var4, iO);
                                                if (iO == 0) {
                                                    z2eVar.c(0, z);
                                                    z2eVar.d(kme.i);
                                                } else {
                                                    ns0 ns0Var2 = kme.b;
                                                    z2eVar.b(ns0Var2, i, null, z, 0);
                                                    z2eVar.d(ns0Var2);
                                                }
                                            }
                                        }
                                        ks0.p(ks0Var4, ks0Var4.l);
                                        if (ks0Var4.l < 3) {
                                            z3e.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                            i3 = 36;
                                        }
                                        i = i3;
                                        ks0.q(ks0Var4, iO);
                                        if (iO == 0) {
                                            z2eVar.c(0, z);
                                            z2eVar.d(kme.i);
                                        } else {
                                            ns0 ns0Var3 = kme.b;
                                            z2eVar.b(ns0Var3, i, null, z, 0);
                                            z2eVar.d(ns0Var3);
                                        }
                                    }
                                } catch (Exception e7) {
                                    z2eVar.f(e7, z);
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return null;
            case 4:
                return ((iue) this.b).a.getSharedPreferences("com.google.geo_sdk.PREFERENCES_FILE", 0);
            case 5:
                return ((gaf) this.b).b();
            case 6:
                return d27.c.a(((tef) this.b).g);
            case 7:
                return d27.c.a(((pmf) this.b).a);
            default:
                return d27.c.a(((gsf) this.b).g);
        }
    }
}
