package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class zzpd {
    protected volatile zzps zza;
    private volatile zzmn zzb;
    private volatile boolean zzc;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzpd)) {
            return false;
        }
        zzpd zzpdVar = (zzpd) obj;
        zzps zzpsVar = this.zza;
        zzps zzpsVar2 = zzpdVar.zza;
        if (zzpsVar == null && zzpsVar2 == null) {
            return zzb().equals(zzpdVar.zzb());
        }
        if (zzpsVar != null && zzpsVar2 != null) {
            return zzpsVar.equals(zzpsVar2);
        }
        if (zzpsVar != null) {
            zzpdVar.zzd(zzpsVar.zzm());
            return zzpsVar.equals(zzpdVar.zza);
        }
        zzd(zzpsVar2.zzm());
        return this.zza.equals(zzpsVar2);
    }

    public int hashCode() {
        return 1;
    }

    public final int zza() {
        if (this.zzb != null) {
            return ((zzml) this.zzb).zza.length;
        }
        if (this.zza != null) {
            return this.zza.zzo();
        }
        return 0;
    }

    public final zzmn zzb() {
        if (this.zzb != null) {
            return this.zzb;
        }
        synchronized (this) {
            try {
                if (this.zzb != null) {
                    return this.zzb;
                }
                if (this.zza == null) {
                    this.zzb = zzmn.zzb;
                } else {
                    this.zzb = this.zza.zzb();
                }
                return this.zzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzps zzc(zzps zzpsVar) {
        zzps zzpsVar2 = this.zza;
        this.zzb = null;
        this.zza = zzpsVar;
        return zzpsVar2;
    }

    public final void zzd(zzps zzpsVar) {
        if (this.zza != null) {
            return;
        }
        synchronized (this) {
            if (this.zza != null) {
                return;
            }
            try {
                this.zza = zzpsVar;
                this.zzb = zzmn.zzb;
            } catch (zzox unused) {
                this.zzc = true;
                this.zza = zzpsVar;
                this.zzb = zzmn.zzb;
            }
        }
    }
}
