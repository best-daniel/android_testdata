package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.internal.zzoh;
import com.google.android.recaptcha.internal.zzon;
import defpackage.g8a;
import defpackage.lb8;
import defpackage.ms4;
import defpackage.oe9;
import defpackage.omc;
import defpackage.oq3;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzon<MessageType extends zzon<MessageType, BuilderType>, BuilderType extends zzoh<MessageType, BuilderType>> extends zzlx<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzqw zzc = zzqw.zzc();

    public static zzot zzA() {
        return zzph.zzf();
    }

    public static zzou zzB() {
        return zzqd.zze();
    }

    public static zzou zzC(zzou zzouVar) {
        int size = zzouVar.size();
        return zzouVar.zzd(size + size);
    }

    public static Object zzE(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            lb8.p("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            lb8.p("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object zzF(zzps zzpsVar, String str, Object[] objArr) {
        return new zzqe(zzpsVar, str, objArr);
    }

    public static void zzI(Class cls, zzon zzonVar) {
        zzonVar.zzH();
        zzb.put(cls, zzonVar);
    }

    private final int zzf(zzqg zzqgVar) {
        return zzqc.zza().zzb(getClass()).zza(this);
    }

    private static zzon zzg(zzon zzonVar) throws zzox {
        if (zzonVar == null || zzj(zzonVar, true)) {
            return zzonVar;
        }
        throw new zzqu(zzonVar).zza();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzon zzi(zzon zzonVar, byte[] bArr, int i, int i2, zzny zznyVar) throws zzox {
        if (i2 == 0) {
            return zzonVar;
        }
        zzon zzonVarZzv = zzonVar.zzv();
        try {
            zzqg zzqgVarZzb = zzqc.zza().zzb(zzonVarZzv.getClass());
            zzqgVarZzb.zzi(zzonVarZzv, bArr, 0, i2, new zzmc(zznyVar));
            zzqgVarZzb.zzf(zzonVarZzv);
            return zzonVarZzv;
        } catch (zzox e) {
            if (e.zzb()) {
                throw new zzox(e);
            }
            throw e;
        } catch (zzqu e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzox) {
                throw ((zzox) e3.getCause());
            }
            throw new zzox(e3);
        } catch (IndexOutOfBoundsException unused) {
            omc.p("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzj(zzon zzonVar, boolean z) {
        byte bByteValue = ((Byte) zzonVar.zzh(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzqc.zza().zzb(zzonVar.getClass()).zzl(zzonVar);
        if (z) {
            zzonVar.zzh(2, true != zZzl ? null : zzonVar, null);
        }
        return zZzl;
    }

    public static zzom zzs(zzps zzpsVar, Object obj, zzps zzpsVar2, zzoq zzoqVar, int i, zzrg zzrgVar, Class cls) {
        return new zzom(zzpsVar, "", null, new zzol(null, i, zzrgVar, false, false), cls);
    }

    public static zzon zzu(Class cls) {
        Map map = zzb;
        zzon zzonVar = (zzon) map.get(cls);
        if (zzonVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzonVar = (zzon) map.get(cls);
            } catch (ClassNotFoundException e) {
                ms4.k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zzonVar != null) {
            return zzonVar;
        }
        zzon zzonVar2 = (zzon) ((zzon) zzrc.zze(cls)).zzh(6, null, null);
        if (zzonVar2 != null) {
            map.put(cls, zzonVar2);
            return zzonVar2;
        }
        g8a.p();
        return null;
    }

    public static zzon zzw(zzon zzonVar, InputStream inputStream) throws zzox {
        zzmr zzmpVar;
        if (inputStream == null) {
            byte[] bArr = zzov.zzb;
            int length = bArr.length;
            zzmpVar = zzmr.zzH(bArr, 0, 0, false);
        } else {
            zzmpVar = new zzmp(inputStream, 4096, null);
        }
        int i = zzny.zzb;
        int i2 = zzqc.zza;
        zzny zznyVar = zzny.zza;
        zzon zzonVarZzv = zzonVar.zzv();
        try {
            zzqg zzqgVarZzb = zzqc.zza().zzb(zzonVarZzv.getClass());
            zzqgVarZzb.zzh(zzonVarZzv, zzms.zzq(zzmpVar), zznyVar);
            zzqgVarZzb.zzf(zzonVarZzv);
            zzg(zzonVarZzv);
            return zzonVarZzv;
        } catch (zzox e) {
            if (e.zzb()) {
                throw new zzox(e);
            }
            throw e;
        } catch (zzqu e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzox) {
                throw ((zzox) e3.getCause());
            }
            throw new zzox(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzox) {
                throw ((zzox) e4.getCause());
            }
            throw e4;
        }
    }

    public static zzon zzx(zzon zzonVar, byte[] bArr) throws zzox {
        int i = zzny.zzb;
        int i2 = zzqc.zza;
        zzon zzonVarZzi = zzi(zzonVar, bArr, 0, bArr.length, zzny.zza);
        zzg(zzonVarZzi);
        return zzonVarZzi;
    }

    public static zzos zzy() {
        return zzoo.zzf();
    }

    public static zzos zzz(zzos zzosVar) {
        int size = zzosVar.size();
        return zzosVar.zzd(size + size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzqc.zza().zzb(getClass()).zzk(this, (zzon) obj);
    }

    public final int hashCode() {
        if (zzL()) {
            return zzn();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iZzn = zzn();
        this.zza = iZzn;
        return iZzn;
    }

    public final String toString() {
        return zzpu.zza(this, super.toString());
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final zzqa zzD() {
        return (zzqa) zzh(7, null, null);
    }

    public final void zzG() {
        zzqc.zza().zzb(getClass()).zzf(this);
        zzH();
    }

    public final void zzH() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public final void zzJ(int i) {
        this.zzd = (this.zzd & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    public final boolean zzL() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    @Override // com.google.android.recaptcha.internal.zzlx
    public final int zza(zzqg zzqgVar) {
        if (zzL()) {
            int iZza = zzqgVar.zza(this);
            if (iZza >= 0) {
                return iZza;
            }
            oq3.j(oe9.j(iZza, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = zzqgVar.zza(this);
        if (iZza2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZza2;
            return iZza2;
        }
        oq3.j(oe9.j(iZza2, "serialized size must be non-negative, was "));
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final /* synthetic */ zzpr zzad() {
        return (zzoh) zzh(5, null, null);
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final /* synthetic */ zzpr zzae() {
        zzoh zzohVar = (zzoh) zzh(5, null, null);
        zzohVar.zzh(this);
        return zzohVar;
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final void zze(zzmw zzmwVar) {
        zzqc.zza().zzb(getClass()).zzj(this, zzmx.zza(zzmwVar));
    }

    public abstract Object zzh(int i, Object obj, Object obj2);

    @Override // com.google.android.recaptcha.internal.zzpt
    public final /* synthetic */ zzps zzm() {
        return (zzon) zzh(6, null, null);
    }

    public final int zzn() {
        return zzqc.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.recaptcha.internal.zzps
    public final int zzo() {
        if (zzL()) {
            int iZzf = zzf(null);
            if (iZzf >= 0) {
                return iZzf;
            }
            oq3.j(oe9.j(iZzf, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZzf2 = zzf(null);
        if (iZzf2 >= 0) {
            this.zzd = (this.zzd & Integer.MIN_VALUE) | iZzf2;
            return iZzf2;
        }
        oq3.j(oe9.j(iZzf2, "serialized size must be non-negative, was "));
        return 0;
    }

    @Override // com.google.android.recaptcha.internal.zzpt
    public final boolean zzp() {
        return zzj(this, true);
    }

    public final zzoh zzq() {
        return (zzoh) zzh(5, null, null);
    }

    public final zzoh zzr() {
        zzoh zzohVar = (zzoh) zzh(5, null, null);
        zzohVar.zzh(this);
        return zzohVar;
    }

    public final zzon zzv() {
        return (zzon) zzh(4, null, null);
    }
}
