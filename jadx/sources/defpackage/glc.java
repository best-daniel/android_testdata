package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class glc {
    public static final glc a;
    public static final glc b;
    public static final glc c;
    public static final glc d;
    public static final glc e;
    public static final glc f;
    public static final /* synthetic */ glc[] g;

    static {
        glc glcVar = new glc("IMAGE_CAPTURE", 0);
        a = glcVar;
        glc glcVar2 = new glc("PREVIEW", 1);
        b = glcVar2;
        glc glcVar3 = new glc("IMAGE_ANALYSIS", 2);
        c = glcVar3;
        glc glcVar4 = new glc("VIDEO_CAPTURE", 3);
        d = glcVar4;
        glc glcVar5 = new glc("STREAM_SHARING", 4);
        e = glcVar5;
        glc glcVar6 = new glc("METERING_REPEATING", 5);
        f = glcVar6;
        g = new glc[]{glcVar, glcVar2, glcVar3, glcVar4, glcVar5, glcVar6};
    }

    public static glc valueOf(String str) {
        return (glc) Enum.valueOf(glc.class, str);
    }

    public static glc[] values() {
        return (glc[]) g.clone();
    }
}
