package com.google.android.recaptcha.internal;

import defpackage.oe9;
import defpackage.oq3;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
class zzlp extends zzlq {
    public static final /* synthetic */ int zzc = 0;
    final zzll zza;
    final Character zzb;

    public zzlp(zzll zzllVar, Character ch) {
        this.zza = zzllVar;
        if (ch == null || !zzllVar.zzd('=')) {
            this.zzb = ch;
        } else {
            oq3.n(zzko.zza("Padding character %s was already in alphabet", ch));
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzlp) {
            zzlp zzlpVar = (zzlp) obj;
            if (this.zza.equals(zzlpVar.zza) && Objects.equals(this.zzb, zzlpVar.zzb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ Objects.hashCode(this.zzb);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        sb.append(this.zza);
        if (8 % this.zza.zzb != 0) {
            if (this.zzb == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(this.zzb);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    @Override // com.google.android.recaptcha.internal.zzlq
    public int zza(byte[] bArr, CharSequence charSequence) throws zzlo {
        zzll zzllVar;
        CharSequence charSequenceZze = zze(charSequence);
        if (!this.zza.zzc(charSequenceZze.length())) {
            throw new zzlo(oe9.j(charSequenceZze.length(), "Invalid input length "));
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequenceZze.length()) {
            long jZzb = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                zzllVar = this.zza;
                if (i3 >= zzllVar.zzc) {
                    break;
                }
                jZzb <<= zzllVar.zzb;
                if (i + i3 < charSequenceZze.length()) {
                    jZzb |= (long) this.zza.zzb(charSequenceZze.charAt(i4 + i));
                    i4++;
                }
                i3++;
            }
            int i5 = zzllVar.zzd;
            int i6 = i4 * zzllVar.zzb;
            int i7 = (i5 - 1) * 8;
            while (i7 >= (i5 * 8) - i6) {
                bArr[i2] = (byte) ((jZzb >>> i7) & 255);
                i7 -= 8;
                i2++;
            }
            i += this.zza.zzc;
        }
        return i2;
    }

    @Override // com.google.android.recaptcha.internal.zzlq
    public void zzb(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        zzkl.zzd(0, i2, bArr.length);
        while (i3 < i2) {
            zzf(appendable, bArr, i3, Math.min(this.zza.zzd, i2 - i3));
            i3 += this.zza.zzd;
        }
    }

    @Override // com.google.android.recaptcha.internal.zzlq
    public final int zzc(int i) {
        return (int) (((((long) this.zza.zzb) * ((long) i)) + 7) / 8);
    }

    @Override // com.google.android.recaptcha.internal.zzlq
    public final int zzd(int i) {
        zzll zzllVar = this.zza;
        return zzllVar.zzc * zzls.zza(i, zzllVar.zzd, RoundingMode.CEILING);
    }

    @Override // com.google.android.recaptcha.internal.zzlq
    public final CharSequence zze(CharSequence charSequence) {
        charSequence.getClass();
        if (this.zzb == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final void zzf(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzkl.zzd(i, i + i2, bArr.length);
        int i3 = 0;
        zzkl.zza(i2 <= this.zza.zzd);
        long j = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            j = (j | ((long) (bArr[i + i4] & 255))) << 8;
        }
        int i5 = (i2 + 1) * 8;
        zzll zzllVar = this.zza;
        while (i3 < i2 * 8) {
            long j2 = j >>> ((i5 - zzllVar.zzb) - i3);
            zzll zzllVar2 = this.zza;
            appendable.append(zzllVar2.zza(((int) j2) & zzllVar2.zza));
            i3 += this.zza.zzb;
        }
        if (this.zzb != null) {
            while (i3 < this.zza.zzd * 8) {
                this.zzb.getClass();
                appendable.append('=');
                i3 += this.zza.zzb;
            }
        }
    }

    public zzlp(String str, String str2, Character ch) {
        this(new zzll(str, str2.toCharArray()), ch);
    }
}
