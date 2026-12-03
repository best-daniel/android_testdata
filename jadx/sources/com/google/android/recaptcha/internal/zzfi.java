package com.google.android.recaptcha.internal;

import android.content.Context;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfi {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final zzsl zzd;
    private final Context zze;
    private final zzfn zzf;
    private String zzg;
    private Integer zzh;

    private zzfi(zzfi zzfiVar) {
        this(zzfiVar.zza, zzfiVar.zzb, zzfiVar.zzc, zzfiVar.zzd, zzfiVar.zze, zzfiVar.zzf);
        this.zzg = zzfiVar.zzg;
        this.zzh = zzfiVar.zzh;
    }

    public final zzfi zza() {
        return new zzfi(this);
    }

    public final zzfi zzb(int i) {
        this.zzh = Integer.valueOf(i);
        return this;
    }

    public final zzfi zzc(String str) {
        this.zzg = str;
        return this;
    }

    public final String zzd() {
        return this.zzc;
    }

    public final void zze(zzvm zzvmVar) {
        this.zzf.zza(zzvmVar);
    }

    public final zzfm zzf(int i) {
        String str = this.zzg;
        zzct zzctVar = new zzct();
        Context context = this.zze;
        Integer num = this.zzh;
        return new zzfm(i, this.zza, this.zzd, this.zzb, this.zzc, str, null, this.zzf, zzctVar, context, num);
    }

    public /* synthetic */ zzfi(String str, String str2, String str3, zzsl zzslVar, Context context, zzfn zzfnVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, zzslVar, context, zzfnVar);
    }

    private zzfi(String str, String str2, String str3, zzsl zzslVar, Context context, zzfn zzfnVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = zzslVar;
        this.zze = context;
        this.zzf = zzfnVar;
    }
}
