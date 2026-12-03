package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class zzoj extends zzoh implements zzpt {
    public zzoj(zzok zzokVar) {
        super(zzokVar);
    }

    @Override // com.google.android.recaptcha.internal.zzoh, com.google.android.recaptcha.internal.zzpr
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final zzok zzl() {
        boolean zZzL = ((zzok) this.zza).zzL();
        zzon zzonVar = this.zza;
        if (!zZzL) {
            return (zzok) zzonVar;
        }
        ((zzok) zzonVar).zzb.zzg();
        return (zzok) super.zzl();
    }

    @Override // com.google.android.recaptcha.internal.zzoh
    public final void zzo() {
        super.zzo();
        if (((zzok) this.zza).zzb != zzod.zzd()) {
            zzok zzokVar = (zzok) this.zza;
            zzokVar.zzb = zzokVar.zzb.clone();
        }
    }
}
