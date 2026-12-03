package defpackage;

import android.util.Pair;
import androidx.media3.common.ParserException;
import java.nio.ByteOrder;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dwc implements iw4 {
    public kw4 a;
    public ibc b;
    public bwc e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    /* JADX WARN: Code duplicated, block: B:67:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:70:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:77:0x0201  */
    /* JADX WARN: Code duplicated, block: B:78:0x0204  */
    /* JADX WARN: Code duplicated, block: B:80:0x020d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0216  */
    /* JADX WARN: Code duplicated, block: B:85:0x0228  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x0228, please report this as an issue */
    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) throws ParserException {
        byte[] bArr;
        int iR;
        sv2 sv2Var;
        int iU;
        int i;
        this.b.getClass();
        String str = mmc.a;
        int i2 = this.c;
        if (i2 == 0) {
            crf.q(jw4Var.getPosition() == 0);
            int i3 = this.f;
            if (i3 != -1) {
                jw4Var.u(i3);
                this.c = 4;
                return 0;
            }
            if (!sof.a(jw4Var)) {
                throw ParserException.a(null, "Unsupported or unrecognized wav file type.");
            }
            jw4Var.u((int) (jw4Var.j() - jw4Var.getPosition()));
            this.c = 1;
            return 0;
        }
        long jP = -1;
        if (i2 == 1) {
            os8 os8Var = new os8(8);
            za6 za6VarC = za6.c(jw4Var, os8Var);
            if (za6VarC.a != 1685272116) {
                jw4Var.t();
            } else {
                jw4Var.k(8);
                os8Var.M(0);
                jw4Var.B(os8Var.a, 0, 8);
                jP = os8Var.p();
                jw4Var.u(((int) za6VarC.b) + 8);
            }
            this.d = jP;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    g8a.p();
                    return 0;
                }
                crf.q(this.g != -1);
                long position = this.g - jw4Var.getPosition();
                bwc bwcVar = this.e;
                bwcVar.getClass();
                return bwcVar.b(jw4Var, position) ? -1 : 0;
            }
            jw4Var.t();
            za6 za6VarC2 = sof.c(1684108385, jw4Var, new os8(8));
            jw4Var.u(8);
            Pair pairCreate = Pair.create(Long.valueOf(jw4Var.getPosition()), Long.valueOf(za6VarC2.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j = this.d;
            if (j != -1 && jLongValue == 4294967295L) {
                jLongValue = j;
            }
            this.g = ((long) this.f) + jLongValue;
            long length = jw4Var.getLength();
            if (length != -1 && this.g > length) {
                q8f.B("WavExtractor", "Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            bwc bwcVar2 = this.e;
            bwcVar2.getClass();
            bwcVar2.c(this.f, this.g);
            this.c = 4;
            return 0;
        }
        os8 os8Var2 = new os8(16);
        long j2 = sof.c(1718449184, jw4Var, os8Var2).b;
        crf.q(j2 >= 16);
        jw4Var.B(os8Var2.a, 0, 16);
        os8Var2.M(0);
        int iS = os8Var2.s();
        int iS2 = os8Var2.s();
        int iR2 = os8Var2.r();
        os8Var2.r();
        int iS3 = os8Var2.s();
        int iS4 = os8Var2.s();
        int i4 = ((int) j2) - 16;
        if (i4 > 0) {
            bArr = new byte[i4];
            jw4Var.B(bArr, 0, i4);
            if (iS == 65534 && i4 == 24) {
                os8 os8Var3 = new os8(bArr);
                os8Var3.s();
                int iS5 = os8Var3.s();
                if (iS5 != 0 && iS5 != iS4) {
                    throw ParserException.b("validBits ( " + iS5 + ")  != bitsPerSample( " + iS4 + ") are not supported");
                }
                iR = os8Var3.r();
                if ((iR >> 18) != 0 || (iR != 0 && Integer.bitCount(iR) != iS2)) {
                    throw ParserException.b("Channel mask " + iR + " is invalid or does not match channel count " + iS2);
                }
                int iS6 = os8Var3.s();
                byte[] bArr2 = new byte[14];
                os8Var3.k(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, sof.a) && !Arrays.equals(bArr2, sof.b)) {
                    throw ParserException.b("invalid wav format extension guid");
                }
                iS = iS6;
            }
            jw4Var.u((int) (jw4Var.j() - jw4Var.getPosition()));
            sv2Var = new sv2();
            sv2Var.a = iS2;
            sv2Var.b = iR2;
            sv2Var.c = iS3;
            sv2Var.d = iS4;
            sv2Var.e = bArr;
            sv2Var.f = iR;
            if (iS == 17) {
                this.e = new awc(this.a, this.b, sv2Var);
            } else if (iS == 6) {
                this.e = new cwc(this.a, this.b, sv2Var, "audio/g711-alaw", -1);
            } else if (iS == 7) {
                this.e = new cwc(this.a, this.b, sv2Var, "audio/g711-mlaw", -1);
            } else {
                if (iS == 1) {
                    iU = mmc.u(iS4, ByteOrder.LITTLE_ENDIAN);
                    i = iU;
                } else if (iS != 3) {
                    iU = mmc.s(iS4, ByteOrder.LITTLE_ENDIAN);
                    i = iU;
                } else if (iS != 65534) {
                    i = 0;
                } else {
                    iU = mmc.u(iS4, ByteOrder.LITTLE_ENDIAN);
                    i = iU;
                }
                if (i != 0) {
                    throw ParserException.b("Unsupported WAV format type: " + iS);
                }
                this.e = new cwc(this.a, this.b, sv2Var, "audio/raw", i);
            }
            this.c = 3;
            return 0;
        }
        bArr = mmc.b;
        iR = 0;
        jw4Var.u((int) (jw4Var.j() - jw4Var.getPosition()));
        sv2Var = new sv2();
        sv2Var.a = iS2;
        sv2Var.b = iR2;
        sv2Var.c = iS3;
        sv2Var.d = iS4;
        sv2Var.e = bArr;
        sv2Var.f = iR;
        if (iS == 17) {
            this.e = new awc(this.a, this.b, sv2Var);
        } else if (iS == 6) {
            this.e = new cwc(this.a, this.b, sv2Var, "audio/g711-alaw", -1);
        } else if (iS == 7) {
            this.e = new cwc(this.a, this.b, sv2Var, "audio/g711-mlaw", -1);
        } else {
            if (iS == 1) {
                iU = mmc.u(iS4, ByteOrder.LITTLE_ENDIAN);
                i = iU;
            } else if (iS != 3) {
                iU = mmc.s(iS4, ByteOrder.LITTLE_ENDIAN);
                i = iU;
            } else if (iS != 65534) {
                i = 0;
            } else {
                iU = mmc.u(iS4, ByteOrder.LITTLE_ENDIAN);
                i = iU;
            }
            if (i != 0) {
                throw ParserException.b("Unsupported WAV format type: " + iS);
            }
            this.e = new cwc(this.a, this.b, sv2Var, "audio/raw", i);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        return sof.a(jw4Var);
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        bwc bwcVar = this.e;
        if (bwcVar != null) {
            bwcVar.a(j2);
        }
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        this.a = kw4Var;
        this.b = kw4Var.v(0, 1);
        kw4Var.n();
    }

    @Override // defpackage.iw4
    public final void release() {
    }
}
