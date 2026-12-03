package androidx.core.telecom.internal;

import android.os.Bundle;
import android.os.ParcelUuid;
import android.telecom.Connection;
import android.telecom.ConnectionRequest;
import android.telecom.ConnectionService;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccountHandle;
import android.util.Log;
import defpackage.a71;
import defpackage.ad;
import defpackage.cm6;
import defpackage.gfc;
import defpackage.pmc;
import defpackage.tmc;
import defpackage.v81;
import defpackage.yc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class JetpackConnectionService extends ConnectionService {
    public static final ArrayList b = new ArrayList();
    public final String a = "JetpackConnectionService";

    public static cm6 b(ConnectionRequest connectionRequest) {
        Iterator it = b.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            cm6 cm6Var = (cm6) next;
            if (connectionRequest.getAccountHandle().equals(cm6Var.c.c)) {
                return cm6Var;
            }
        }
        return null;
    }

    public final v81 a(ConnectionRequest connectionRequest, int i) {
        cm6 cm6VarC = c(connectionRequest);
        if (cm6VarC == null) {
            return null;
        }
        a71 a71Var = cm6VarC.c;
        ParcelUuid parcelUuidFromString = ParcelUuid.fromString(UUID.randomUUID().toString());
        parcelUuidFromString.getClass();
        v81 v81Var = new v81(parcelUuidFromString, cm6VarC.b, cm6VarC.c, cm6VarC.d, cm6VarC.e, cm6VarC.g, cm6VarC.h, cm6VarC.i, cm6VarC.j, cm6VarC.k, cm6VarC.l, cm6VarC.m);
        v81Var.setCallerDisplayName(a71Var.a.toString(), 1);
        v81Var.setAddress(a71Var.b, 1);
        Bundle bundle = new Bundle();
        bundle.putBoolean("android.telecom.extra.VOIP_BACKWARDS_COMPATIBILITY_SUPPORTED", true);
        v81Var.putExtras(bundle);
        if (i == 2) {
            v81Var.setDialing();
        } else {
            v81Var.setRinging();
        }
        v81Var.setVideoState(0);
        v81Var.setConnectionCapabilities(1052416);
        String str = tmc.a;
        if (pmc.c(2, 2)) {
            v81Var.setConnectionCapabilities(v81Var.getConnectionCapabilities() | 3);
        }
        v81Var.setAudioModeIsVoip(true);
        cm6VarC.f.S(new ad(v81Var));
        b.remove(cm6VarC);
        return v81Var;
    }

    public final cm6 c(ConnectionRequest connectionRequest) {
        String string;
        Bundle extras = connectionRequest.getExtras();
        String str = this.a;
        if (extras == null) {
            Log.w(str, "no extras bundle found in the request");
            return null;
        }
        Bundle extras2 = connectionRequest.getExtras();
        extras2.getClass();
        if (extras2.containsKey("android.telecom.extra.INCOMING_CALL_EXTRAS")) {
            Bundle bundle = extras2.getBundle("android.telecom.extra.INCOMING_CALL_EXTRAS");
            if (bundle == null) {
                Log.w(str, "request did not match any pending request elements");
                string = "requestIdMatcher KEY NOT FOUND";
            } else {
                string = bundle.getString("JetpackConnectionService_requestIdMatcher_key", "requestIdMatcher KEY NOT FOUND");
                string.getClass();
            }
        } else {
            string = extras2.getString("JetpackConnectionService_requestIdMatcher_key", "requestIdMatcher KEY NOT FOUND");
            string.getClass();
        }
        if (string.equals("requestIdMatcher KEY NOT FOUND")) {
            return b(connectionRequest);
        }
        Iterator it = b.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            cm6 cm6Var = (cm6) next;
            String str2 = cm6Var.a;
            Log.i(str, "targId=" + string + ", currId=" + str2);
            if (str2.equals(string)) {
                return cm6Var;
            }
        }
        Log.w(str, "request did not match any pending request elements");
        return b(connectionRequest);
    }

    @Override // android.telecom.ConnectionService
    public final Connection onCreateIncomingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Log.i(this.a, "onCreateIncomingConnection: connectionManagerPhoneAccount=[" + phoneAccountHandle + "], request=[" + connectionRequest + ']');
        return connectionRequest == null ? Connection.createFailedConnection(new DisconnectCause(1, "ConnectionRequest is null, cannot complete the addCall request")) : a(connectionRequest, 1);
    }

    @Override // android.telecom.ConnectionService
    public final void onCreateIncomingConnectionFailed(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Log.i(this.a, "onCreateIncomingConnectionFailed: connectionMgrAcct=[" + phoneAccountHandle + "], request=[" + connectionRequest + ']');
        if (connectionRequest == null) {
            return;
        }
        cm6 cm6VarC = c(connectionRequest);
        gfc.b(b).remove(cm6VarC);
        if (cm6VarC != null) {
            cm6VarC.f.S(new yc(1));
        }
    }

    @Override // android.telecom.ConnectionService
    public final Connection onCreateOutgoingConnection(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Log.i(this.a, "onCreateOutgoingConnection: connectionMgrAcct=[" + phoneAccountHandle + "], request=[" + connectionRequest + ']');
        return connectionRequest == null ? Connection.createFailedConnection(new DisconnectCause(1, "ConnectionRequest is null, cannot complete the addCall request")) : a(connectionRequest, 2);
    }

    @Override // android.telecom.ConnectionService
    public final void onCreateOutgoingConnectionFailed(PhoneAccountHandle phoneAccountHandle, ConnectionRequest connectionRequest) {
        Log.i(this.a, "onCreateOutgoingConnectionFailed: connectionMgrAcct=[" + phoneAccountHandle + "], request=[" + connectionRequest + ']');
        if (connectionRequest == null) {
            return;
        }
        cm6 cm6VarC = c(connectionRequest);
        gfc.b(b).remove(cm6VarC);
        if (cm6VarC != null) {
            cm6VarC.f.S(new yc(1));
        }
    }
}
