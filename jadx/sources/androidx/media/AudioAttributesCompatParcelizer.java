package androidx.media;

import defpackage.dpc;
import defpackage.fpc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(dpc dpcVar) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        fpc fpcVarH = audioAttributesCompat.a;
        if (dpcVar.e(1)) {
            fpcVarH = dpcVar.h();
        }
        audioAttributesCompat.a = (AudioAttributesImpl) fpcVarH;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, dpc dpcVar) {
        dpcVar.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.a;
        dpcVar.i(1);
        dpcVar.k(audioAttributesImpl);
    }
}
