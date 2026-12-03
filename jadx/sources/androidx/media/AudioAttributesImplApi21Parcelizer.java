package androidx.media;

import android.media.AudioAttributes;
import defpackage.dpc;
import defpackage.epc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(dpc dpcVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.b = -1;
        audioAttributesImplApi21.a = (AudioAttributes) dpcVar.g(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = dpcVar.f(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, dpc dpcVar) {
        dpcVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.a;
        dpcVar.i(1);
        ((epc) dpcVar).e.writeParcelable(audioAttributes, 0);
        dpcVar.j(audioAttributesImplApi21.b, 2);
    }
}
