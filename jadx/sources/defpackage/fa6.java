package defpackage;

import kotlin.time.a;
import kotlin.time.b;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa6 implements KSerializer {
    public static final fa6 a = new fa6();
    public static final w99 b = new w99("kotlin.time.Instant", q99.l);

    /* JADX WARN: Code duplicated, block: B:194:0x0466 A[EDGE_INSN: B:194:0x0466->B:196:0x048e BREAK  A[LOOP:1: B:54:0x012b->B:58:0x0142]] */
    /* JADX WARN: Code duplicated, block: B:195:0x047c A[EDGE_INSN: B:195:0x047c->B:196:0x048e BREAK  A[LOOP:1: B:54:0x012b->B:58:0x0142]] */
    /* JADX WARN: Instruction removed from duplicated block: B:195:0x047c, please report this as an issue */
    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int i;
        ea6 ea6VarH;
        int i2;
        int i3;
        int i4;
        char cCharAt;
        char cCharAt2;
        ca6 ca6Var = ca6.c;
        String strQ = decoder.q();
        strQ.getClass();
        if (strQ.length() == 0) {
            ea6VarH = new a("An empty string is not a valid Instant", strQ);
        } else {
            char cCharAt3 = strQ.charAt(0);
            if (cCharAt3 == '+' || cCharAt3 == '-') {
                i = 1;
            } else {
                i = 0;
                cCharAt3 = ' ';
            }
            int iCharAt = 0;
            int i5 = i;
            while (i5 < strQ.length() && '0' <= (cCharAt2 = strQ.charAt(i5)) && cCharAt2 < ':') {
                iCharAt = (iCharAt * 10) + (strQ.charAt(i5) - '0');
                i5++;
            }
            int i6 = i5 - i;
            if (i6 > 10) {
                ea6VarH = l5f.i(strQ, "Expected at most 10 digits for the year number, got " + i6 + " digits");
            } else if (i6 == 10 && strQ.charAt(i) >= '2') {
                ea6VarH = l5f.i(strQ, "Expected at most 9 digits for the year number or year 1000000000, got " + i6 + " digits");
            } else if (i6 < 4) {
                ea6VarH = l5f.i(strQ, "The year number must be padded to 4 digits, got " + i6 + " digits");
            } else if (cCharAt3 == '+' && i6 == 4) {
                ea6VarH = l5f.i(strQ, "The '+' sign at the start is only valid for year numbers longer than 4 digits");
            } else if (cCharAt3 != ' ' || i6 == 4) {
                if (cCharAt3 == '-') {
                    iCharAt = -iCharAt;
                }
                int i7 = i5 + 16;
                if (strQ.length() >= i7) {
                    a aVarH = l5f.h(strQ, "'-'", i5, new gh5(19));
                    if (aVarH != null) {
                        ea6VarH = aVarH;
                        break;
                    }
                    ea6VarH = l5f.h(strQ, "'-'", i5 + 3, new gh5(20));
                    if (ea6VarH == null && (ea6VarH = l5f.h(strQ, "'T' or 't'", i5 + 6, new gh5(21))) == null && (ea6VarH = l5f.h(strQ, "':'", i5 + 9, new gh5(22))) == null && (ea6VarH = l5f.h(strQ, "':'", i5 + 12, new gh5(23))) == null) {
                        int i8 = 0;
                        while (true) {
                            if (i8 >= 10) {
                                int iJ = l5f.j(i5 + 1, strQ);
                                int iJ2 = l5f.j(i5 + 4, strQ);
                                int iJ3 = l5f.j(i5 + 7, strQ);
                                int iJ4 = l5f.j(i5 + 10, strQ);
                                int iJ5 = l5f.j(i5 + 13, strQ);
                                int i9 = i5 + 15;
                                if (strQ.charAt(i9) == '.') {
                                    i9 = i7;
                                    int iCharAt2 = 0;
                                    while (i9 < strQ.length() && '0' <= (cCharAt = strQ.charAt(i9)) && cCharAt < ':') {
                                        iCharAt2 = (iCharAt2 * 10) + (strQ.charAt(i9) - '0');
                                        i9++;
                                    }
                                    int i10 = i9 - i7;
                                    if (1 > i10 || i10 >= 10) {
                                        ea6VarH = l5f.i(strQ, "1..9 digits are supported for the fraction of the second, got " + i10 + " digits");
                                        break;
                                    }
                                    i2 = iCharAt2 * l5f.a[9 - i10];
                                } else {
                                    i2 = 0;
                                }
                                if (i9 < strQ.length()) {
                                    char cCharAt4 = strQ.charAt(i9);
                                    if (cCharAt4 != '+' && cCharAt4 != '-') {
                                        if (cCharAt4 != 'Z' && cCharAt4 != 'z') {
                                            ea6VarH = l5f.i(strQ, "Expected the UTC offset at position " + i9 + ", got '" + cCharAt4 + '\'');
                                            break;
                                        }
                                        int i11 = i9 + 1;
                                        if (strQ.length() != i11) {
                                            ea6VarH = l5f.i(strQ, "Extra text after the instant at position " + i11);
                                            break;
                                        }
                                        i3 = 0;
                                        if (1 <= iJ) {
                                            ea6VarH = l5f.i(strQ, "Expected a month number in 1..12, got " + iJ);
                                            break;
                                        }
                                        ea6VarH = l5f.i(strQ, "Expected a month number in 1..12, got " + iJ);
                                        break;
                                    }
                                    int length = strQ.length() - i9;
                                    if (length <= 9) {
                                        if (length % 3 == 0) {
                                            int i12 = 0;
                                            for (int i13 = 2; i12 < i13; i13 = 2) {
                                                int i14 = i9 + l5f.c[i12];
                                                if (i14 >= strQ.length()) {
                                                    break;
                                                }
                                                if (strQ.charAt(i14) != ':') {
                                                    StringBuilder sbM = px3.m(i14, "Expected ':' at index ", ", got '");
                                                    sbM.append(strQ.charAt(i14));
                                                    sbM.append('\'');
                                                    ea6VarH = l5f.i(strQ, sbM.toString());
                                                    break;
                                                }
                                                i12++;
                                            }
                                            int i15 = 0;
                                            while (i15 < 6 && (i4 = l5f.d[i15] + i9) < strQ.length()) {
                                                char cCharAt5 = strQ.charAt(i4);
                                                int i16 = i15;
                                                if ('0' > cCharAt5 || cCharAt5 >= ':') {
                                                    StringBuilder sbM2 = px3.m(i4, "Expected an ASCII digit at index ", ", got '");
                                                    sbM2.append(strQ.charAt(i4));
                                                    sbM2.append('\'');
                                                    ea6VarH = l5f.i(strQ, sbM2.toString());
                                                    break;
                                                }
                                                i15 = i16 + 1;
                                            }
                                            int iJ6 = l5f.j(i9 + 1, strQ);
                                            int iJ7 = length > 3 ? l5f.j(i9 + 4, strQ) : 0;
                                            int iJ8 = length > 6 ? l5f.j(i9 + 7, strQ) : 0;
                                            if (iJ7 <= 59) {
                                                if (iJ8 <= 59) {
                                                    if (iJ6 > 17 && (iJ6 != 18 || iJ7 != 0 || iJ8 != 0)) {
                                                        ea6VarH = l5f.i(strQ, "Expected an offset in -18:00..+18:00, got " + strQ.subSequence(i9, strQ.length()).toString());
                                                        break;
                                                    }
                                                    i3 = ((iJ7 * 60) + (iJ6 * 3600) + iJ8) * (cCharAt4 == '-' ? -1 : 1);
                                                    if (1 <= iJ && iJ < 13) {
                                                        if (1 <= iJ2) {
                                                            int i17 = iCharAt & 3;
                                                            if (iJ2 > (iJ != 2 ? (iJ == 4 || iJ == 6 || iJ == 9 || iJ == 11) ? 30 : 31 : i17 == 0 && (iCharAt % 100 != 0 || iCharAt % 400 == 0) ? 29 : 28)) {
                                                                StringBuilder sbN = ch0.n("Expected a valid day-of-month for month ", iJ, " of year ", iCharAt, ", got ");
                                                                sbN.append(iJ2);
                                                                ea6VarH = l5f.i(strQ, sbN.toString());
                                                                break;
                                                            }
                                                            if (iJ3 <= 23) {
                                                                if (iJ4 <= 59) {
                                                                    if (iJ5 <= 59) {
                                                                        long j = iCharAt;
                                                                        long j2 = 365 * j;
                                                                        long j3 = (j >= 0 ? ((j + 399) / 400) + (((j + 3) / 4) - ((j + 99) / 100)) + j2 : j2 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + ((long) (((iJ * 367) - 362) / 12)) + ((long) (iJ2 - 1));
                                                                        if (iJ > 2) {
                                                                            j3 = (i17 != 0 || (iCharAt % 100 == 0 && iCharAt % 400 != 0)) ? j3 - 2 : (-1) + j3;
                                                                        }
                                                                        ea6VarH = new b((((j3 - 719528) * 86400) + ((long) (((iJ4 * 60) + (iJ3 * 3600)) + iJ5))) - ((long) i3), i2);
                                                                        break;
                                                                    }
                                                                    ea6VarH = l5f.i(strQ, "Expected second-of-minute in 0..59, got " + iJ5);
                                                                    break;
                                                                }
                                                                ea6VarH = l5f.i(strQ, "Expected minute-of-hour in 0..59, got " + iJ4);
                                                                break;
                                                            }
                                                            ea6VarH = l5f.i(strQ, "Expected hour in 0..23, got " + iJ3);
                                                            break;
                                                        }
                                                        StringBuilder sbN2 = ch0.n("Expected a valid day-of-month for month ", iJ, " of year ", iCharAt, ", got ");
                                                        sbN2.append(iJ2);
                                                        ea6VarH = l5f.i(strQ, sbN2.toString());
                                                        break;
                                                    }
                                                    ea6VarH = l5f.i(strQ, "Expected a month number in 1..12, got " + iJ);
                                                    break;
                                                }
                                                ea6VarH = l5f.i(strQ, "Expected offset-second-of-minute in 0..59, got " + iJ8);
                                                break;
                                            }
                                            ea6VarH = l5f.i(strQ, "Expected offset-minute-of-hour in 0..59, got " + iJ7);
                                            break;
                                        }
                                        ea6VarH = l5f.i(strQ, "Invalid UTC offset string \"" + strQ.subSequence(i9, strQ.length()).toString() + '\"');
                                        break;
                                    }
                                    ea6VarH = l5f.i(strQ, "The UTC offset string \"" + l5f.k(16, strQ.subSequence(i9, strQ.length()).toString()) + "\" is too long");
                                    break;
                                }
                                ea6VarH = l5f.i(strQ, "The UTC offset at the end of the string is missing");
                                break;
                            }
                            aVarH = l5f.h(strQ, "an ASCII digit", l5f.b[i8] + i5, new gh5(24));
                            if (aVarH != null) {
                                ea6VarH = aVarH;
                                break;
                            }
                            i8++;
                        }
                    }
                } else {
                    ea6VarH = l5f.i(strQ, "The input string is too short");
                }
            } else {
                ea6VarH = l5f.i(strQ, "A '+' or '-' sign is required for year numbers longer than 4 digits");
            }
        }
        return ea6VarH.toInstant();
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return b;
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        ca6 ca6Var = (ca6) obj;
        ca6Var.getClass();
        encoder.F(ca6Var.toString());
    }
}
