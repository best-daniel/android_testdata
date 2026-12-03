package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dg0 extends bue {
    public final boolean equals(Object obj) {
        Object obj2 = 48000;
        if (this == obj) {
            return true;
        }
        return (obj instanceof dg0) && obj2.equals(obj2);
    }

    public final int hashCode() {
        Integer num = 48000;
        return Boolean.hashCode(false) + ksb.i(ksb.i(num.hashCode() * 31, 31, true), 31, true);
    }

    public final String toString() {
        return "AudioTrackPublishDefaults(audioBitrate=" + ((Object) 48000) + ", dtx=true, red=true, preconnect=false)";
    }
}
