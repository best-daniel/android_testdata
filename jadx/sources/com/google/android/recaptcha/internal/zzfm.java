package com.google.android.recaptcha.internal;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfm {
    private static zzru zza;
    private final String zzb;
    private final zzsl zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final zzfn zzg;
    private final Context zzh;
    private final Integer zzi;
    private final String zzj = zzrl.zzc(zzrl.zzb(System.currentTimeMillis()));
    private final long zzk = System.currentTimeMillis();
    private final int zzl;

    public zzfm(int i, String str, zzsl zzslVar, String str2, String str3, String str4, String str5, zzfn zzfnVar, zzct zzctVar, Context context, Integer num) {
        this.zzl = i;
        this.zzb = str;
        this.zzc = zzslVar;
        this.zzd = str2;
        this.zze = str3;
        this.zzf = str4;
        this.zzg = zzfnVar;
        this.zzh = context;
        this.zzi = num;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:62:0x00ed
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    private final void zzc(int r12, com.google.android.recaptcha.internal.zzsa r13) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.zzfm.zzc(int, com.google.android.recaptcha.internal.zzsa):void");
    }

    public final void zza() {
        zzc(3, null);
    }

    public final void zzb(zzbr zzbrVar) {
        zzry zzryVarZzg = zzsa.zzg();
        zzryVarZzg.zzr(String.valueOf(zzbrVar.zzb().zza()));
        zzryVarZzg.zze(zzbrVar.zza().zza());
        zzryVarZzg.zzq(zzbrVar.zzc().getErrorCode().getErrorCode());
        String strZzd = zzbrVar.zzd();
        if (strZzd != null) {
            zzryVarZzg.zzf(strZzd);
        }
        zzc(4, (zzsa) zzryVarZzg.zzk());
    }
}
