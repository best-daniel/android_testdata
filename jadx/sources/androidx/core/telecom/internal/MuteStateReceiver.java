package androidx.core.telecom.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class MuteStateReceiver extends BroadcastReceiver {
    public final Function1 a;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MuteStateReceiver(Function1 function1) {
        this();
        function1.getClass();
        this.a = function1;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.media.action.MICROPHONE_MUTE_CHANGED".equals(intent != null ? intent.getAction() : null)) {
            Object systemService = context != null ? context.getSystemService("audio") : null;
            systemService.getClass();
            AudioManager audioManager = (AudioManager) systemService;
            Function1 function1 = this.a;
            if (function1 != null) {
                function1.getClass();
                function1.invoke(Boolean.valueOf(audioManager.isMicrophoneMute()));
            }
        }
    }

    public MuteStateReceiver() {
    }
}
