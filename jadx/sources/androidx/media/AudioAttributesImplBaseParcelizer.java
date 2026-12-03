package androidx.media;

import defpackage.dpc;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(dpc dpcVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = 0;
        audioAttributesImplBase.b = 0;
        audioAttributesImplBase.c = 0;
        audioAttributesImplBase.d = -1;
        audioAttributesImplBase.a = dpcVar.f(0, 1);
        audioAttributesImplBase.b = dpcVar.f(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = dpcVar.f(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = dpcVar.f(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, dpc dpcVar) {
        dpcVar.getClass();
        dpcVar.j(audioAttributesImplBase.a, 1);
        dpcVar.j(audioAttributesImplBase.b, 2);
        dpcVar.j(audioAttributesImplBase.c, 3);
        dpcVar.j(audioAttributesImplBase.d, 4);
    }
}
