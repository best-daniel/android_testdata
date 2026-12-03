package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i77 {
    public final c96 a;

    public i77(c96 c96Var) {
        this.a = c96Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i77) && this.a == ((i77) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode() * 961;
    }

    public final String toString() {
        return "LiveKitOverrides(okHttpClient=null, videoEncoderFactory=null, videoDecoderFactory=null, audioOptions=" + this.a + ", eglBase=null, peerConnectionFactoryOptions=null)";
    }
}
