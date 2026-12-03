package defpackage;

import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hnc implements KSerializer {
    public static final hnc a = new hnc();
    public static final w99 b = new w99("kotlin.uuid.Uuid", q99.l);

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        String strQ = decoder.q();
        strQ.getClass();
        int length = strQ.length();
        int i = 0;
        if (length == 32) {
            long j = 0;
            while (i < 16) {
                long j2 = j << 4;
                char cCharAt = strQ.charAt(i);
                if ((cCharAt >>> '\b') == 0) {
                    long j3 = an5.b[cCharAt];
                    if (j3 >= 0) {
                        j = j2 | j3;
                        i++;
                    }
                }
                rjf.m(i, strQ, "a hexadecimal digit");
                throw null;
            }
            long j4 = 0;
            for (int i2 = 16; i2 < 32; i2++) {
                long j5 = j4 << 4;
                char cCharAt2 = strQ.charAt(i2);
                if ((cCharAt2 >>> '\b') == 0) {
                    long j6 = an5.b[cCharAt2];
                    if (j6 >= 0) {
                        j4 = j5 | j6;
                    }
                }
                rjf.m(i2, strQ, "a hexadecimal digit");
                throw null;
            }
            if (j != 0 || j4 != 0) {
                return new gnc(j, j4);
            }
        } else {
            if (length != 36) {
                StringBuilder sb = new StringBuilder("Expected either a 36-char string in the standard hex-and-dash UUID format or a 32-char hexadecimal string, but was \"");
                sb.append(strQ.length() <= 64 ? strQ : strQ.substring(0, 64).concat("..."));
                sb.append("\" of length ");
                sb.append(strQ.length());
                throw new IllegalArgumentException(sb.toString());
            }
            long j7 = 0;
            while (i < 8) {
                long j8 = j7 << 4;
                char cCharAt3 = strQ.charAt(i);
                if ((cCharAt3 >>> '\b') == 0) {
                    long j9 = an5.b[cCharAt3];
                    if (j9 >= 0) {
                        j7 = j8 | j9;
                        i++;
                    }
                }
                rjf.m(i, strQ, "a hexadecimal digit");
                throw null;
            }
            if (strQ.charAt(8) != '-') {
                rjf.m(8, strQ, "'-' (hyphen)");
                throw null;
            }
            long j10 = 0;
            for (int i3 = 9; i3 < 13; i3++) {
                long j11 = j10 << 4;
                char cCharAt4 = strQ.charAt(i3);
                if ((cCharAt4 >>> '\b') == 0) {
                    long j12 = an5.b[cCharAt4];
                    if (j12 >= 0) {
                        j10 = j11 | j12;
                    }
                }
                rjf.m(i3, strQ, "a hexadecimal digit");
                throw null;
            }
            if (strQ.charAt(13) != '-') {
                rjf.m(13, strQ, "'-' (hyphen)");
                throw null;
            }
            long j13 = 0;
            for (int i4 = 14; i4 < 18; i4++) {
                long j14 = j13 << 4;
                char cCharAt5 = strQ.charAt(i4);
                if ((cCharAt5 >>> '\b') == 0) {
                    long j15 = an5.b[cCharAt5];
                    if (j15 >= 0) {
                        j13 = j14 | j15;
                    }
                }
                rjf.m(i4, strQ, "a hexadecimal digit");
                throw null;
            }
            if (strQ.charAt(18) != '-') {
                rjf.m(18, strQ, "'-' (hyphen)");
                throw null;
            }
            long j16 = 0;
            for (int i5 = 19; i5 < 23; i5++) {
                long j17 = j16 << 4;
                char cCharAt6 = strQ.charAt(i5);
                if ((cCharAt6 >>> '\b') == 0) {
                    long j18 = an5.b[cCharAt6];
                    if (j18 >= 0) {
                        j16 = j17 | j18;
                    }
                }
                rjf.m(i5, strQ, "a hexadecimal digit");
                throw null;
            }
            if (strQ.charAt(23) != '-') {
                rjf.m(23, strQ, "'-' (hyphen)");
                throw null;
            }
            long j19 = 0;
            for (int i6 = 24; i6 < 36; i6++) {
                long j20 = j19 << 4;
                char cCharAt7 = strQ.charAt(i6);
                if ((cCharAt7 >>> '\b') == 0) {
                    long j21 = an5.b[cCharAt7];
                    if (j21 >= 0) {
                        j19 = j20 | j21;
                    }
                }
                rjf.m(i6, strQ, "a hexadecimal digit");
                throw null;
            }
            long j22 = (j7 << 32) | (j10 << 16) | j13;
            long j23 = (j16 << 48) | j19;
            if (j22 != 0 || j23 != 0) {
                return new gnc(j22, j23);
            }
        }
        return gnc.c;
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        gnc gncVar = (gnc) obj;
        gncVar.getClass();
        encoder.F(gncVar.toString());
    }
}
