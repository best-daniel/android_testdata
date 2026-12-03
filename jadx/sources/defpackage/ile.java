package defpackage;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.a;
import com.google.android.gms.common.internal.zzj;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ile extends e7d {
    public a b;
    public final int c;

    public ile(a aVar, int i) {
        super("com.google.android.gms.common.internal.IGmsCallbacks", 4);
        this.b = aVar;
        this.c = i;
    }

    @Override // defpackage.e7d
    public final boolean k(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            int i2 = parcel.readInt();
            IBinder strongBinder = parcel.readStrongBinder();
            Bundle bundle = (Bundle) t3e.a(parcel, Bundle.CREATOR);
            t3e.c(parcel);
            brf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar = this.b;
            int i3 = this.c;
            aVar.getClass();
            lre lreVar = new lre(aVar, i2, strongBinder, bundle);
            fnd fndVar = aVar.e;
            fndVar.sendMessage(fndVar.obtainMessage(1, i3, -1, lreVar));
            this.b = null;
        } else if (i == 2) {
            parcel.readInt();
            t3e.c(parcel);
            Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
        } else {
            if (i != 3) {
                return false;
            }
            int i4 = parcel.readInt();
            IBinder strongBinder2 = parcel.readStrongBinder();
            zzj zzjVar = (zzj) t3e.a(parcel, zzj.CREATOR);
            t3e.c(parcel);
            a aVar2 = this.b;
            brf.i(aVar2, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
            brf.h(zzjVar);
            aVar2.v = zzjVar;
            if (aVar2.p()) {
                ConnectionTelemetryConfiguration connectionTelemetryConfiguration = zzjVar.d;
                vz9 vz9VarW = vz9.w();
                RootTelemetryConfiguration rootTelemetryConfiguration = connectionTelemetryConfiguration == null ? null : connectionTelemetryConfiguration.a;
                synchronized (vz9VarW) {
                    try {
                        if (rootTelemetryConfiguration == null) {
                            rootTelemetryConfiguration = vz9.d;
                        } else {
                            RootTelemetryConfiguration rootTelemetryConfiguration2 = (RootTelemetryConfiguration) vz9VarW.b;
                            if (rootTelemetryConfiguration2 == null || rootTelemetryConfiguration2.a < rootTelemetryConfiguration.a) {
                            }
                        }
                        vz9VarW.b = rootTelemetryConfiguration;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Bundle bundle2 = zzjVar.a;
            brf.i(this.b, "onPostInitComplete can be called only once per call to getRemoteService");
            a aVar3 = this.b;
            int i5 = this.c;
            aVar3.getClass();
            lre lreVar2 = new lre(aVar3, i4, strongBinder2, bundle2);
            fnd fndVar2 = aVar3.e;
            fndVar2.sendMessage(fndVar2.obtainMessage(1, i5, -1, lreVar2));
            this.b = null;
        }
        parcel2.writeNoException();
        return true;
    }
}
