package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzlw;
import com.google.android.recaptcha.internal.zzlx;
import defpackage.lb8;
import defpackage.oe9;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzlx<MessageType extends zzlx<MessageType, BuilderType>, BuilderType extends zzlw<MessageType, BuilderType>> implements zzps {
    protected int zza = 0;

    public static void zzc(Iterable iterable, List list) {
        zzlw.zzd(iterable, list);
    }

    public int zza(zzqg zzqgVar) {
        throw null;
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final zzmn zzb() {
        try {
            int iZzo = zzo();
            zzmn zzmnVar = zzmn.zzb;
            byte[] bArr = new byte[iZzo];
            int i = zzmw.zzb;
            zzmt zzmtVar = new zzmt(bArr, 0, iZzo);
            zze(zzmtVar);
            zzmtVar.zzC();
            return new zzml(bArr);
        } catch (IOException e) {
            lb8.p(oe9.m("Serializing ", getClass().getName(), " to a ByteString threw an IOException (should never happen)."), e);
            return null;
        }
    }

    public final byte[] zzd() {
        try {
            int iZzo = zzo();
            byte[] bArr = new byte[iZzo];
            int i = zzmw.zzb;
            zzmt zzmtVar = new zzmt(bArr, 0, iZzo);
            zze(zzmtVar);
            zzmtVar.zzC();
            return bArr;
        } catch (IOException e) {
            lb8.p(oe9.m("Serializing ", getClass().getName(), " to a byte array threw an IOException (should never happen)."), e);
            return null;
        }
    }
}
