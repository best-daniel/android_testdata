package defpackage;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gd0 extends AudioDeviceCallback {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gd0(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((id0) obj).t();
                break;
            default:
                audioDeviceInfoArr.getClass();
                ((hf0) obj).b();
                break;
        }
    }

    @Override // android.media.AudioDeviceCallback
    public final void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                id0 id0Var = (id0) obj;
                AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) id0Var.j;
                String str = mmc.a;
                for (AudioDeviceInfo audioDeviceInfo2 : audioDeviceInfoArr) {
                    if (Objects.equals(audioDeviceInfo2, audioDeviceInfo)) {
                        id0Var.j = null;
                        id0Var.t();
                    }
                    break;
                }
                id0Var.t();
                break;
            default:
                audioDeviceInfoArr.getClass();
                ((hf0) obj).b();
                break;
        }
    }
}
