package defpackage;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class akf {
    public static final Object g = new Object();
    public static akf h;
    public static HandlerThread i;
    public final HashMap a = new HashMap();
    public final Context b;
    public volatile q08 c;
    public final uf5 d;
    public final long e;
    public final long f;

    public akf(Context context, Looper looper) {
        ne5 ne5Var = new ne5(this, 3);
        this.b = context.getApplicationContext();
        q08 q08Var = new q08(looper, ne5Var, 3);
        Looper.getMainLooper();
        this.c = q08Var;
        this.d = uf5.j();
        this.e = 5000L;
        this.f = 300000L;
    }

    public final ConnectionResult a(agf agfVar, moe moeVar, String str) {
        ConnectionResult connectionResultA;
        HashMap map = this.a;
        synchronized (map) {
            try {
                nhf nhfVar = (nhf) map.get(agfVar);
                if (nhfVar == null) {
                    nhfVar = new nhf(this, agfVar);
                    nhfVar.a.put(moeVar, moeVar);
                    connectionResultA = nhfVar.a(str, null);
                    map.put(agfVar, nhfVar);
                } else {
                    this.c.removeMessages(0, agfVar);
                    if (nhfVar.a.containsKey(moeVar)) {
                        String string = agfVar.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    nhfVar.a.put(moeVar, moeVar);
                    int i2 = nhfVar.b;
                    if (i2 == 1) {
                        moeVar.onServiceConnected(nhfVar.f, nhfVar.d);
                    } else if (i2 == 2) {
                        connectionResultA = nhfVar.a(str, null);
                    }
                    connectionResultA = null;
                }
                if (nhfVar.c) {
                    return ConnectionResult.f;
                }
                if (connectionResultA == null) {
                    connectionResultA = new ConnectionResult(-1, null, null);
                }
                return connectionResultA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(String str, ServiceConnection serviceConnection, boolean z) {
        agf agfVar = new agf(str, z);
        brf.i(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.a;
        synchronized (map) {
            try {
                nhf nhfVar = (nhf) map.get(agfVar);
                if (nhfVar == null) {
                    String string = agfVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!nhfVar.a.containsKey(serviceConnection)) {
                    String string2 = agfVar.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                nhfVar.a.remove(serviceConnection);
                if (nhfVar.a.isEmpty()) {
                    this.c.sendMessageDelayed(this.c.obtainMessage(0, agfVar), this.e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
