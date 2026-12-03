package com.stytch.sdk.common.smsRetriever;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.google.android.gms.common.api.Status;
import com.stytch.sdk.common.StytchLog;
import defpackage.ou6;
import defpackage.rg6;
import defpackage.wq7;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class StytchSMSBroadcastReceiver extends BroadcastReceiver {
    public static final int $stable = 0;
    private final Function1 onMessageReceived;

    public StytchSMSBroadcastReceiver(Function1 function1) {
        function1.getClass();
        this.onMessageReceived = function1;
    }

    private final String parseCodeFromMessage(String str) {
        Pattern patternCompile = Pattern.compile("\\d{6}");
        patternCompile.getClass();
        str.getClass();
        Matcher matcher = patternCompile.matcher(str);
        matcher.getClass();
        wq7 wq7VarB = ou6.b(matcher, 0, str);
        if (wq7VarB == null) {
            return null;
        }
        String strGroup = wq7VarB.a.group();
        strGroup.getClass();
        return strGroup;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (rg6.d(intent != null ? intent.getAction() : null, "com.google.android.gms.auth.api.phone.SMS_RETRIEVED") && (extras = intent.getExtras()) != null) {
            Status status = (Status) extras.getParcelable("com.google.android.gms.auth.api.phone.EXTRA_STATUS");
            if (rg6.d(status, new Status(0, null, null, null))) {
                String string = extras.getString("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                if (string == null) {
                    return;
                }
                this.onMessageReceived.invoke(parseCodeFromMessage(string));
                return;
            }
            if (rg6.d(status, new Status(15, null, null, null))) {
                StytchLog.INSTANCE.d("StytchSMSBroadcastReceiver timed out");
                return;
            }
            StytchLog.INSTANCE.e("StytchSMSBroadcastReceiver unexpected status: " + status);
        }
    }
}
