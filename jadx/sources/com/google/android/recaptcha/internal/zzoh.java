package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzoh;
import com.google.android.recaptcha.internal.zzon;
import defpackage.oq3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class zzoh<MessageType extends zzon<MessageType, BuilderType>, BuilderType extends zzoh<MessageType, BuilderType>> extends zzlw<MessageType, BuilderType> {
    protected zzon zza;
    private final zzon zzb;

    public zzoh(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzL()) {
            oq3.n("Default instance must be immutable.");
            throw null;
        }
        this.zza = messagetype.zzv();
    }

    private static void zze(Object obj, Object obj2) {
        zzqc.zza().zzb(obj.getClass()).zzg(obj, obj2);
    }

    @Override // com.google.android.recaptcha.internal.zzlw
    public final /* synthetic */ zzlw zzb(zzlx zzlxVar) {
        zzh((zzon) zzlxVar);
        return this;
    }

    @Override // com.google.android.recaptcha.internal.zzlw
    /* JADX INFO: renamed from: zzg, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzoh zza() {
        zzoh zzohVar = (zzoh) this.zzb.zzh(5, null, null);
        zzohVar.zza = zzl();
        return zzohVar;
    }

    public final zzoh zzh(zzon zzonVar) {
        if (!this.zzb.equals(zzonVar)) {
            if (!this.zza.zzL()) {
                zzo();
            }
            zze(this.zza, zzonVar);
        }
        return this;
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public final MessageType zzk() {
        MessageType messagetype = (MessageType) zzl();
        if (messagetype.zzp()) {
            return messagetype;
        }
        throw new zzqu(messagetype);
    }

    @Override // com.google.android.recaptcha.internal.zzpr
    /* JADX INFO: renamed from: zzj, reason: merged with bridge method [inline-methods] */
    public MessageType zzl() {
        boolean zZzL = this.zza.zzL();
        MessageType messagetype = (MessageType) this.zza;
        if (!zZzL) {
            return messagetype;
        }
        messagetype.zzG();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzpt
    public final /* synthetic */ zzps zzm() {
        return this.zzb;
    }

    public final void zzn() {
        if (this.zza.zzL()) {
            return;
        }
        zzo();
    }

    public void zzo() {
        zzon zzonVarZzv = this.zzb.zzv();
        zze(zzonVarZzv, this.zza);
        this.zza = zzonVarZzv;
    }

    @Override // com.google.android.recaptcha.internal.zzpt
    public final boolean zzp() {
        return zzon.zzj(this.zza, false);
    }
}
