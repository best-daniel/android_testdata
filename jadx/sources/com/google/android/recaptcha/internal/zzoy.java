package com.google.android.recaptcha.internal;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'zzb' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzoy {
    public static final zzoy zza;
    public static final zzoy zzb;
    public static final zzoy zzc;
    public static final zzoy zzd;
    public static final zzoy zze;
    public static final zzoy zzf;
    public static final zzoy zzg;
    public static final zzoy zzh;
    public static final zzoy zzi;
    public static final zzoy zzj;
    private static final /* synthetic */ zzoy[] zzk;
    private final Class zzl;

    static {
        zzoy zzoyVar = new zzoy("VOID", 0, Void.class, Void.class, null);
        zza = zzoyVar;
        Class cls = Integer.TYPE;
        zzoy zzoyVar2 = new zzoy("INT", 1, cls, Integer.class, 0);
        zzb = zzoyVar2;
        zzoy zzoyVar3 = new zzoy("LONG", 2, Long.TYPE, Long.class, 0L);
        zzc = zzoyVar3;
        zzoy zzoyVar4 = new zzoy("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        zzd = zzoyVar4;
        zzoy zzoyVar5 = new zzoy("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        zze = zzoyVar5;
        zzoy zzoyVar6 = new zzoy("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        zzf = zzoyVar6;
        zzoy zzoyVar7 = new zzoy("STRING", 6, String.class, String.class, "");
        zzg = zzoyVar7;
        zzoy zzoyVar8 = new zzoy("BYTE_STRING", 7, zzmn.class, zzmn.class, zzmn.zzb);
        zzh = zzoyVar8;
        zzoy zzoyVar9 = new zzoy("ENUM", 8, cls, Integer.class, null);
        zzi = zzoyVar9;
        zzoy zzoyVar10 = new zzoy("MESSAGE", 9, Object.class, Object.class, null);
        zzj = zzoyVar10;
        zzk = new zzoy[]{zzoyVar, zzoyVar2, zzoyVar3, zzoyVar4, zzoyVar5, zzoyVar6, zzoyVar7, zzoyVar8, zzoyVar9, zzoyVar10};
    }

    private zzoy(String str, int i, Class cls, Class cls2, Object obj) {
        super(str, i);
        this.zzl = cls2;
    }

    public static zzoy[] values() {
        return (zzoy[]) zzk.clone();
    }

    public final Class zza() {
        return this.zzl;
    }
}
