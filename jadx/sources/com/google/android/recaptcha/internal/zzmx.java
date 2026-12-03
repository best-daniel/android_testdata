package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
final class zzmx implements zzri {
    private final zzmw zza;

    private zzmx(zzmw zzmwVar) {
        byte[] bArr = zzov.zzb;
        this.zza = zzmwVar;
        zzmwVar.zza = this;
    }

    public static zzmx zza(zzmw zzmwVar) {
        zzmx zzmxVar = zzmwVar.zza;
        return zzmxVar != null ? zzmxVar : new zzmx(zzmwVar);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzA(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzph)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzph zzphVar = (zzph) list;
        if (!z) {
            while (i2 < zzphVar.size()) {
                this.zza.zzh(i, zzphVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzphVar.size(); i6++) {
            zzphVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzphVar.size()) {
            this.zza.zzi(zzphVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzB(int i, int i2) {
        zzmw zzmwVar = this.zza;
        zzmwVar.zzs(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzC(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzmw zzmwVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzmwVar.zzs(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iZzA += zzmw.zzA((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.zza.zzt(iZzA);
            while (i2 < list.size()) {
                zzmw zzmwVar2 = this.zza;
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzmwVar2.zzt((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                zzmw zzmwVar3 = this.zza;
                int iZze = zzooVar.zze(i2);
                zzmwVar3.zzs(i, (iZze >> 31) ^ (iZze + iZze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzooVar.size(); i4++) {
            int iZze2 = zzooVar.zze(i4);
            iZzA2 += zzmw.zzA((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        this.zza.zzt(iZzA2);
        while (i2 < zzooVar.size()) {
            zzmw zzmwVar4 = this.zza;
            int iZze3 = zzooVar.zze(i2);
            zzmwVar4.zzt((iZze3 >> 31) ^ (iZze3 + iZze3));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzD(int i, long j) {
        zzmw zzmwVar = this.zza;
        zzmwVar.zzu(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzE(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzph)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzmw zzmwVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzmwVar.zzu(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iZzB += zzmw.zzB((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.zza.zzt(iZzB);
            while (i2 < list.size()) {
                zzmw zzmwVar2 = this.zza;
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzmwVar2.zzv((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzph zzphVar = (zzph) list;
        if (!z) {
            while (i2 < zzphVar.size()) {
                zzmw zzmwVar3 = this.zza;
                long jZze = zzphVar.zze(i2);
                zzmwVar3.zzu(i, (jZze >> 63) ^ (jZze + jZze));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzphVar.size(); i4++) {
            long jZze2 = zzphVar.zze(i4);
            iZzB2 += zzmw.zzB((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        this.zza.zzt(iZzB2);
        while (i2 < zzphVar.size()) {
            zzmw zzmwVar4 = this.zza;
            long jZze3 = zzphVar.zze(i2);
            zzmwVar4.zzv((jZze3 >> 63) ^ (jZze3 + jZze3));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    @Deprecated
    public final void zzF(int i) {
        this.zza.zzr(i, 3);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzG(int i, String str) {
        this.zza.zzp(i, str);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzH(int i, List list) {
        int i2 = 0;
        if (!(list instanceof zzpe)) {
            while (i2 < list.size()) {
                this.zza.zzp(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzpe zzpeVar = (zzpe) list;
        while (i2 < list.size()) {
            Object objZzc = zzpeVar.zzc();
            boolean z = objZzc instanceof String;
            zzmw zzmwVar = this.zza;
            if (z) {
                zzmwVar.zzp(i, (String) objZzc);
            } else {
                zzmwVar.zze(i, (zzmn) objZzc);
            }
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzI(int i, int i2) {
        this.zza.zzs(i, i2);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzJ(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzs(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzA += zzmw.zzA(((Integer) list.get(i3)).intValue());
            }
            this.zza.zzt(iZzA);
            while (i2 < list.size()) {
                this.zza.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                this.zza.zzs(i, zzooVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzA2 = 0;
        for (int i4 = 0; i4 < zzooVar.size(); i4++) {
            iZzA2 += zzmw.zzA(zzooVar.zze(i4));
        }
        this.zza.zzt(iZzA2);
        while (i2 < zzooVar.size()) {
            this.zza.zzt(zzooVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzK(int i, long j) {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzL(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzph)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzmw.zzB(((Long) list.get(i3)).longValue());
            }
            this.zza.zzt(iZzB);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzph zzphVar = (zzph) list;
        if (!z) {
            while (i2 < zzphVar.size()) {
                this.zza.zzu(i, zzphVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzphVar.size(); i4++) {
            iZzB2 += zzmw.zzB(zzphVar.zze(i4));
        }
        this.zza.zzt(iZzB2);
        while (i2 < zzphVar.size()) {
            this.zza.zzv(zzphVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzb(int i, boolean z) {
        this.zza.zzd(i, z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzc(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzme)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzd(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).getClass();
                i3++;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzme zzmeVar = (zzme) list;
        if (!z) {
            while (i2 < zzmeVar.size()) {
                this.zza.zzd(i, zzmeVar.zzf(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzmeVar.size(); i6++) {
            zzmeVar.zzf(i6);
            i5++;
        }
        this.zza.zzt(i5);
        while (i2 < zzmeVar.size()) {
            this.zza.zzb(zzmeVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzd(int i, zzmn zzmnVar) {
        this.zza.zze(i, zzmnVar);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zze(int i, List list) {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zze(i, (zzmn) list.get(i2));
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzf(int i, double d) {
        this.zza.zzh(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzg(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzns)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).getClass();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzns zznsVar = (zzns) list;
        if (!z) {
            while (i2 < zznsVar.size()) {
                this.zza.zzh(i, Double.doubleToRawLongBits(zznsVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zznsVar.size(); i6++) {
            zznsVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zznsVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zznsVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    @Deprecated
    public final void zzh(int i) {
        this.zza.zzr(i, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzi(int i, int i2) {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzj(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzmw.zzB(((Integer) list.get(i3)).intValue());
            }
            this.zza.zzt(iZzB);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                this.zza.zzj(i, zzooVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzooVar.size(); i4++) {
            iZzB2 += zzmw.zzB(zzooVar.zze(i4));
        }
        this.zza.zzt(iZzB2);
        while (i2 < zzooVar.size()) {
            this.zza.zzk(zzooVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzk(int i, int i2) {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzl(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                this.zza.zzf(i, zzooVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzooVar.size(); i6++) {
            zzooVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzooVar.size()) {
            this.zza.zzg(zzooVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzm(int i, long j) {
        this.zza.zzh(i, j);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzn(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzph)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).getClass();
                i3 += 8;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzi(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzph zzphVar = (zzph) list;
        if (!z) {
            while (i2 < zzphVar.size()) {
                this.zza.zzh(i, zzphVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzphVar.size(); i6++) {
            zzphVar.zze(i6);
            i5 += 8;
        }
        this.zza.zzt(i5);
        while (i2 < zzphVar.size()) {
            this.zza.zzi(zzphVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzo(int i, float f) {
        this.zza.zzf(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzp(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzof)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).getClass();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzof zzofVar = (zzof) list;
        if (!z) {
            while (i2 < zzofVar.size()) {
                this.zza.zzf(i, Float.floatToRawIntBits(zzofVar.zze(i2)));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzofVar.size(); i6++) {
            zzofVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzofVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zzofVar.zze(i2)));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzq(int i, Object obj, zzqg zzqgVar) {
        zzmw zzmwVar = this.zza;
        zzmwVar.zzr(i, 3);
        zzqgVar.zzj((zzps) obj, zzmwVar.zza);
        zzmwVar.zzr(i, 4);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzr(int i, int i2) {
        this.zza.zzj(i, i2);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzs(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzmw.zzB(((Integer) list.get(i3)).intValue());
            }
            this.zza.zzt(iZzB);
            while (i2 < list.size()) {
                this.zza.zzk(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                this.zza.zzj(i, zzooVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzooVar.size(); i4++) {
            iZzB2 += zzmw.zzB(zzooVar.zze(i4));
        }
        this.zza.zzt(iZzB2);
        while (i2 < zzooVar.size()) {
            this.zza.zzk(zzooVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzt(int i, long j) {
        this.zza.zzu(i, j);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzu(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzph)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int iZzB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iZzB += zzmw.zzB(((Long) list.get(i3)).longValue());
            }
            this.zza.zzt(iZzB);
            while (i2 < list.size()) {
                this.zza.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzph zzphVar = (zzph) list;
        if (!z) {
            while (i2 < zzphVar.size()) {
                this.zza.zzu(i, zzphVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int iZzB2 = 0;
        for (int i4 = 0; i4 < zzphVar.size(); i4++) {
            iZzB2 += zzmw.zzB(zzphVar.zze(i4));
        }
        this.zza.zzt(iZzB2);
        while (i2 < zzphVar.size()) {
            this.zza.zzv(zzphVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzv(int i, Object obj, zzqg zzqgVar) {
        this.zza.zzm(i, (zzps) obj, zzqgVar);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzw(int i, Object obj) {
        boolean z = obj instanceof zzmn;
        zzmw zzmwVar = this.zza;
        if (z) {
            zzmwVar.zzo(i, (zzmn) obj);
        } else {
            zzmwVar.zzn(i, (zzps) obj);
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzx(int i, int i2) {
        this.zza.zzf(i, i2);
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzy(int i, List list, boolean z) {
        int i2 = 0;
        if (!(list instanceof zzoo)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.zza.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).getClass();
                i3 += 4;
            }
            this.zza.zzt(i3);
            while (i2 < list.size()) {
                this.zza.zzg(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzoo zzooVar = (zzoo) list;
        if (!z) {
            while (i2 < zzooVar.size()) {
                this.zza.zzf(i, zzooVar.zze(i2));
                i2++;
            }
            return;
        }
        this.zza.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzooVar.size(); i6++) {
            zzooVar.zze(i6);
            i5 += 4;
        }
        this.zza.zzt(i5);
        while (i2 < zzooVar.size()) {
            this.zza.zzg(zzooVar.zze(i2));
            i2++;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzri
    public final void zzz(int i, long j) {
        this.zza.zzh(i, j);
    }
}
