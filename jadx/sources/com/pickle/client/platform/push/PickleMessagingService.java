package com.pickle.client.platform.push;

import android.app.Application;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.pickle.client.app.PickleApplication;
import defpackage.cy5;
import defpackage.iic;
import defpackage.o26;
import defpackage.q40;
import defpackage.qz8;
import defpackage.sz8;
import defpackage.wye;
import defpackage.xye;
import defpackage.ym4;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PickleMessagingService extends FirebaseMessagingService {
    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void c() {
        o26 o26VarF = f();
        if (o26VarF != null) {
            PickleApplication pickleApplication = (PickleApplication) o26VarF.b;
            wye.e(pickleApplication.a, null, null, new qz8(pickleApplication, null, 1), 3);
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void d(RemoteMessage remoteMessage) {
        o26 o26VarF = f();
        if (o26VarF == null) {
            return;
        }
        if (remoteMessage.b == null) {
            Bundle bundle = remoteMessage.a;
            q40 q40Var = new q40(0);
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        q40Var.put(str, str2);
                    }
                }
            }
            remoteMessage.b = q40Var;
        }
        HashMap map = new HashMap(remoteMessage.b);
        if (map.isEmpty()) {
            return;
        }
        if (((iic) xye.g(ym4.a, new sz8(o26VarF, map, null, 1))) == null) {
            Log.w("PickleMessagingService", "push message handling exceeded 18000ms: catch-up cancelled, message dropped");
        }
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public final void e(String str) {
        str.getClass();
        o26 o26VarF = f();
        if (o26VarF != null) {
            PickleApplication pickleApplication = (PickleApplication) o26VarF.b;
            wye.e(pickleApplication.a, null, null, new cy5(pickleApplication, str, null, 26), 3);
        }
    }

    public final o26 f() {
        Application application = getApplication();
        PickleApplication pickleApplication = application instanceof PickleApplication ? (PickleApplication) application : null;
        if (pickleApplication != null) {
            return pickleApplication.f;
        }
        return null;
    }
}
