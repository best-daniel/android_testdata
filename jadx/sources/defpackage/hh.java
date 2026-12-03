package defpackage;

import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hh implements Runnable {
    public final /* synthetic */ int a;

    public /* synthetic */ hh(dk0 dk0Var, int i) {
        this.a = 6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                return;
            case 1:
                g68 g68Var = zk.f3;
                synchronized (g68Var) {
                    try {
                        int i2 = Build.VERSION.SDK_INT;
                        Object[] objArr = g68Var.a;
                        int i3 = g68Var.b;
                        int i4 = 0;
                        if (i2 < 30) {
                            while (i4 < i3) {
                                zk zkVar = (zk) objArr[i4];
                                boolean showLayoutBounds = zkVar.getShowLayoutBounds();
                                Class cls = zk.c3;
                                zkVar.setShowLayoutBounds(pn7.f());
                                if (showLayoutBounds != zkVar.getShowLayoutBounds()) {
                                    zkVar.post(new jk(zkVar, 2));
                                }
                                i4++;
                            }
                        } else {
                            while (i4 < i3) {
                                zk zkVar2 = (zk) objArr[i4];
                                zkVar2.post(new jk(zkVar2, 3));
                                i4++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            case 2:
            case 3:
            case 4:
            case 5:
            default:
                return;
        }
    }

    public /* synthetic */ hh(int i, Object obj, Object obj2) {
        this.a = i;
    }

    public /* synthetic */ hh(int i) {
        this.a = i;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }

    private final void e() {
    }
}
