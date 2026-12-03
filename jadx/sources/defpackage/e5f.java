package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.cloudmessaging.zzd;
import java.util.ArrayDeque;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e5f implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ rif b;

    public /* synthetic */ e5f(rif rifVar, int i) {
        this.a = i;
        this.b = rifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                rif rifVar = this.b;
                synchronized (rifVar) {
                    if (rifVar.a == 1) {
                        rifVar.b("Timed out while binding");
                    }
                    break;
                }
                return;
            case 1:
                break;
            default:
                this.b.b("Service disconnected");
                return;
        }
        while (true) {
            rif rifVar2 = this.b;
            synchronized (rifVar2) {
                try {
                    if (rifVar2.a != 2) {
                        return;
                    }
                    ArrayDeque arrayDeque = rifVar2.d;
                    if (arrayDeque.isEmpty()) {
                        rifVar2.d();
                        return;
                    }
                    glf glfVar = (glf) arrayDeque.poll();
                    SparseArray sparseArray = rifVar2.e;
                    int i = glfVar.a;
                    sparseArray.put(i, glfVar);
                    ((ScheduledExecutorService) rifVar2.f.d).schedule(new cfe(rifVar2, glfVar, 5), 30L, TimeUnit.SECONDS);
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        Log.d("MessengerIpcClient", "Sending ".concat(String.valueOf(glfVar)));
                    }
                    tqf tqfVar = rifVar2.f;
                    Messenger messenger = rifVar2.b;
                    int i2 = glfVar.c;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i2;
                    messageObtain.arg1 = i;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", glfVar.a());
                    bundle.putString("pkg", ((Context) tqfVar.c).getPackageName());
                    bundle.putBundle("data", glfVar.d);
                    messageObtain.setData(bundle);
                    try {
                        m7e m7eVar = rifVar2.c;
                        Messenger messenger2 = (Messenger) m7eVar.b;
                        if (messenger2 != null) {
                            messenger2.send(messageObtain);
                        } else {
                            zzd zzdVar = (zzd) m7eVar.c;
                            if (zzdVar == null) {
                                throw new IllegalStateException("Both messengers are null");
                            }
                            zzdVar.a.send(messageObtain);
                        }
                    } catch (RemoteException e) {
                        rifVar2.b(e.getMessage());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
