package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.a;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fnd extends q08 {
    public final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fnd(a aVar, Looper looper) {
        super(looper, 3);
        this.b = aVar;
    }

    @Override // defpackage.q08, android.os.Handler
    public final void handleMessage(Message message) {
        Boolean bool;
        v9d v9dVar;
        a aVar = this.b;
        int i = aVar.w.get();
        int i2 = message.arg1;
        int i3 = message.what;
        if (i != i2) {
            if ((i3 == 2 || i3 == 1 || i3 == 7) && (v9dVar = (v9d) message.obj) != null) {
                synchronized (v9dVar) {
                    v9dVar.a = null;
                }
                a aVar2 = v9dVar.c;
                synchronized (aVar2.k) {
                    aVar2.k.remove(v9dVar);
                }
                return;
            }
            return;
        }
        if ((i3 == 1 || i3 == 7 || i3 == 4 || i3 == 5) && !aVar.m()) {
            v9d v9dVar2 = (v9d) message.obj;
            if (v9dVar2 != null) {
                synchronized (v9dVar2) {
                    v9dVar2.a = null;
                }
                a aVar3 = v9dVar2.c;
                synchronized (aVar3.k) {
                    aVar3.k.remove(v9dVar2);
                }
                return;
            }
            return;
        }
        int i4 = message.what;
        if (i4 == 4) {
            aVar.t = new ConnectionResult(message.arg2, null, null);
            if (!aVar.u && !TextUtils.isEmpty(aVar.i()) && !TextUtils.isEmpty(null)) {
                try {
                    Class.forName(aVar.i());
                    if (!aVar.u) {
                        aVar.r(3, null);
                        return;
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
            ConnectionResult connectionResult = aVar.t;
            if (connectionResult == null) {
                connectionResult = new ConnectionResult(8, null, null);
            }
            aVar.i.d(connectionResult);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 5) {
            ConnectionResult connectionResult2 = aVar.t;
            if (connectionResult2 == null) {
                connectionResult2 = new ConnectionResult(8, null, null);
            }
            aVar.i.d(connectionResult2);
            System.currentTimeMillis();
            return;
        }
        if (i4 == 3) {
            Object obj = message.obj;
            aVar.i.d(new ConnectionResult(message.arg2, obj instanceof PendingIntent ? (PendingIntent) obj : null, null));
            System.currentTimeMillis();
            return;
        }
        if (i4 == 6) {
            aVar.r(5, null);
            r0d r0dVar = aVar.n;
            if (r0dVar != null) {
                ((ah5) r0dVar.b).b(message.arg2);
            }
            aVar.n();
            aVar.q(5, 1, null);
            return;
        }
        if (i4 == 2 && !aVar.l()) {
            v9d v9dVar3 = (v9d) message.obj;
            if (v9dVar3 != null) {
                synchronized (v9dVar3) {
                    v9dVar3.a = null;
                }
                a aVar4 = v9dVar3.c;
                synchronized (aVar4.k) {
                    aVar4.k.remove(v9dVar3);
                }
                return;
            }
            return;
        }
        int i5 = message.what;
        if (i5 != 2 && i5 != 1 && i5 != 7) {
            Log.wtf("GmsClient", px3.g(i5, "Don't know how to handle message: ", new StringBuilder(String.valueOf(i5).length() + 34)), new Exception());
            return;
        }
        v9d v9dVar4 = (v9d) message.obj;
        synchronized (v9dVar4) {
            try {
                bool = v9dVar4.a;
                if (v9dVar4.b) {
                    String string = v9dVar4.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 47);
                    sb.append("Callback proxy ");
                    sb.append(string);
                    sb.append(" being reused. This is not safe.");
                    Log.w("GmsClient", sb.toString());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (bool != null) {
            a aVar5 = v9dVar4.f;
            int i6 = v9dVar4.d;
            if (i6 != 0) {
                aVar5.r(1, null);
                Bundle bundle = v9dVar4.e;
                v9dVar4.b(new ConnectionResult(i6, bundle != null ? (PendingIntent) bundle.getParcelable("pendingIntent") : null, null));
            } else if (!v9dVar4.a()) {
                aVar5.r(1, null);
                v9dVar4.b(new ConnectionResult(8, null, null));
            }
        }
        synchronized (v9dVar4) {
            v9dVar4.b = true;
        }
        synchronized (v9dVar4) {
            v9dVar4.a = null;
        }
        a aVar6 = v9dVar4.c;
        synchronized (aVar6.k) {
            aVar6.k.remove(v9dVar4);
        }
    }
}
