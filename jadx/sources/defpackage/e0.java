package defpackage;

import com.stytch.sdk.common.ConstantsKt;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ConcurrentHashMap;
import org.bouncycastle.asn1.ASN1Exception;

/* JADX INFO: loaded from: classes2.dex */
public final class e0 extends FilterInputStream {
    public final int a;
    public final int b;
    public final boolean c;
    public final byte[] d;

    public e0(byte[] bArr, int i) {
        this(new ByteArrayInputStream(bArr), i, bArr.length, true, new byte[16]);
    }

    public static q0 c(int i, ey3 ey3Var, byte[] bArr) throws IOException {
        boolean z = true;
        try {
            switch (i) {
                case 1:
                    if (ey3Var.c() != 1) {
                        throw new IllegalArgumentException("BOOLEAN value should have 1 byte in it");
                    }
                    byte b = (byte) ey3Var.read();
                    if (b == 0) {
                        return z.b;
                    }
                    return b == -1 ? z.c : new z(b);
                case 2:
                    return new g0(ey3Var.h());
                case 3:
                    return x.v(ey3Var.h());
                case 4:
                    return new vm3(ey3Var.h());
                case 5:
                    if (ey3Var.c() == 0) {
                        return sm3.a;
                    }
                    throw new IllegalStateException("malformed NULL encoding encountered");
                case 6:
                    ConcurrentHashMap concurrentHashMap = m0.c;
                    int iC = ey3Var.c();
                    m0.w(iC);
                    if (iC > bArr.length) {
                        z = false;
                    }
                    if (z) {
                        ey3Var.f(bArr);
                    } else {
                        bArr = ey3Var.h();
                    }
                    return m0.x(iC, z, bArr);
                case 7:
                    return new j0(new qm3(ey3Var.h()));
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                default:
                    throw new IOException("unknown tag " + i + " encountered");
                case 10:
                    return c0.v(ey3Var);
                case 12:
                    return new dn3(ey3Var.h());
                case 13:
                    ConcurrentHashMap concurrentHashMap2 = r0.c;
                    int iC2 = ey3Var.c();
                    if (iC2 > 4096) {
                        throw new IllegalArgumentException("exceeded relative OID contents length limit");
                    }
                    if (iC2 > bArr.length) {
                        z = false;
                    }
                    if (z) {
                        ey3Var.f(bArr);
                    } else {
                        bArr = ey3Var.h();
                    }
                    return r0.v(iC2, z, bArr);
                case 14:
                case 31:
                case ConstantsKt.CODE_CHALLENGE_BYTE_COUNT /* 32 */:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i + " encountered");
                case 18:
                    return new tm3(ey3Var.h());
                case 19:
                    return new ym3(ey3Var.h());
                case 20:
                    return new cn3(ey3Var.h());
                case 21:
                    return new fn3(ey3Var.h());
                case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                    return new rm3(ey3Var.h());
                case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                    return x0.v(ey3Var.h());
                case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                    return d0.v(ey3Var.h());
                case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                    return new qm3(ey3Var.h());
                case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                    return new gn3(ey3Var.h());
                case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                    return new om3(ey3Var.h());
                case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                    return new en3(ey3Var.h());
                case 30:
                    if ((ey3Var.c() & 1) == 0) {
                        return new km3(ey3Var.h());
                    }
                    ms4.o("malformed BMPString encoding encountered");
                    return null;
            }
        } catch (IllegalArgumentException e) {
            throw new ASN1Exception(e, e.getMessage());
        } catch (IllegalStateException e2) {
            throw new ASN1Exception(e2, e2.getMessage());
        }
    }

    public static int h(InputStream inputStream, int i) {
        String str;
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int i3 = inputStream.read();
        if (i3 >= 31) {
            int i4 = i3 & 127;
            if (i4 != 0) {
                while ((i3 & 128) != 0) {
                    if ((i4 >>> 24) == 0) {
                        int i5 = i4 << 7;
                        int i6 = inputStream.read();
                        if (i6 < 0) {
                            throw new EOFException("EOF found inside tag value.");
                        }
                        i4 = i5 | (i6 & 127);
                        i3 = i6;
                    } else {
                        str = "Tag number more than 31 bits";
                    }
                }
                return i4;
            }
            str = "corrupted stream - invalid high tag number found";
        } else {
            if (i3 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            str = "corrupted stream - high tag number < 31 found";
        }
        ms4.o(str);
        return 0;
    }

    public final q0 a(int i, int i2, int i3) throws IOException {
        int i4 = this.b;
        if (i3 > i4) {
            throw new ASN1Exception(qq6.h("corrupted stream - out of bounds length found: ", i3, i4, " > "));
        }
        ey3 ey3Var = new ey3(this, i3, i3);
        if ((i & 224) == 0) {
            return c(i2, ey3Var, this.d);
        }
        int i5 = i & 192;
        int i6 = 3;
        int i7 = 4;
        int i8 = 0;
        if (i5 != 0) {
            if ((i & 32) == 0) {
                return new vn0(i7, i5, i2, new vm3(ey3Var.h()), 2);
            }
            b0 b0VarI = i(ey3Var);
            return b0VarI.b == 1 ? new vn0(i6, i5, i2, b0VarI.e(0), 2) : new vn0(i7, i5, i2, qn3.a(b0VarI), 2);
        }
        if (i2 == 3) {
            b0 b0VarI2 = i(ey3Var);
            int i9 = b0VarI2.b;
            x[] xVarArr = new x[i9];
            while (i8 != i9) {
                a0 a0VarE = b0VarI2.e(i8);
                if (!(a0VarE instanceof x)) {
                    oq3.i(a0VarE.getClass(), "unknown object encountered in constructed BIT STRING: ");
                    return null;
                }
                xVarArr[i8] = (x) a0VarE;
                i8++;
            }
            return new nn0(xVarArr);
        }
        if (i2 == 4) {
            b0 b0VarI3 = i(ey3Var);
            int i10 = b0VarI3.b;
            n0[] n0VarArr = new n0[i10];
            while (i8 != i10) {
                a0 a0VarE2 = b0VarI3.e(i8);
                if (!(a0VarE2 instanceof n0)) {
                    oq3.i(a0VarE2.getClass(), "unknown object encountered in constructed OCTET STRING: ");
                    return null;
                }
                n0VarArr[i8] = (n0) a0VarE2;
                i8++;
            }
            return new qn0(qn0.w(n0VarArr), n0VarArr);
        }
        if (i2 == 8) {
            return new nm3(qn3.a(i(ey3Var)));
        }
        if (i2 != 16) {
            if (i2 == 17) {
                return qn3.b(i(ey3Var));
            }
            ms4.o(qq6.f(i2, "unknown tag ", " encountered"));
            return null;
        }
        if (ey3Var.c() < 1) {
            return qn3.a;
        }
        if (!this.c) {
            return qn3.a(i(ey3Var));
        }
        byte[] bArrH = ey3Var.h();
        int i11 = this.a;
        if (i11 > 0) {
            return new mx6(bArrH, i11 - 1);
        }
        throw new ASN1Exception("maximum nested construction level reached");
    }

    public final q0 f() {
        int i = read();
        if (i <= 0) {
            if (i != 0) {
                return null;
            }
            ms4.o("unexpected end-of-contents marker");
            return null;
        }
        int iH = h(this, i);
        int i2 = read();
        int i3 = 1;
        if ((i2 >>> 7) != 0) {
            if (128 == i2) {
                i2 = -1;
            } else {
                if (i2 < 0) {
                    throw new EOFException("EOF found when length expected");
                }
                if (255 == i2) {
                    ms4.o("invalid long form definite-length 0xFF");
                    return null;
                }
                int i4 = i2 & 127;
                int i5 = 0;
                int i6 = 0;
                do {
                    int i7 = read();
                    if (i7 < 0) {
                        throw new EOFException("EOF found reading length");
                    }
                    if ((i5 >>> 23) != 0) {
                        ms4.o("long form definite-length more than 31 bits");
                        return null;
                    }
                    i5 = (i5 << 8) + i7;
                    i6++;
                } while (i6 < i4);
                i2 = i5;
            }
        }
        if (i2 >= 0) {
            try {
                return a(i, iH, i2);
            } catch (IllegalArgumentException e) {
                throw new ASN1Exception(e, "corrupted stream detected");
            }
        }
        if ((i & 32) == 0) {
            ms4.o("indefinite-length primitive encoding encountered");
            return null;
        }
        int i8 = this.b;
        e76 e76Var = new e76(this, i8);
        int i9 = this.a;
        if (i9 <= 0) {
            throw new ASN1Exception("maximum nested construction level reached");
        }
        w0 w0Var = new w0(e76Var, i9 - 1, i8, this.d);
        int i10 = i & 192;
        if (i10 != 0) {
            return w0Var.D(i10, iH);
        }
        if (iH == 3) {
            return on0.b(w0Var);
        }
        if (iH == 4) {
            return new qn0(v3f.g(new hd3(w0Var)), null);
        }
        if (iH == 8) {
            an3 an3Var = new an3(w0Var.U(), i3);
            an3Var.d = -1;
            try {
                return new nm3(an3Var);
            } catch (IllegalArgumentException e2) {
                throw new ASN1Exception(e2, "corrupted stream detected");
            }
        }
        if (iH == 16) {
            return new sn0(w0Var.U());
        }
        if (iH == 17) {
            return new un0(w0Var.U());
        }
        ms4.o("unknown BER object encountered");
        return null;
    }

    public final b0 i(ey3 ey3Var) throws ASN1Exception {
        int iC = ey3Var.c();
        if (iC < 1) {
            return new b0(0);
        }
        int i = this.a;
        if (i <= 0) {
            throw new ASN1Exception("maximum nested construction level reached");
        }
        e0 e0Var = new e0(ey3Var, i - 1, iC, this.c, this.d);
        q0 q0VarF = e0Var.f();
        if (q0VarF == null) {
            return new b0(0);
        }
        b0 b0Var = new b0(0, false);
        do {
            b0Var.d(q0VarF);
            q0VarF = e0Var.f();
        } while (q0VarF != null);
        return b0Var;
    }

    public e0(InputStream inputStream, int i, int i2, boolean z, byte[] bArr) {
        super(inputStream);
        this.a = i;
        this.b = i2;
        this.c = z;
        this.d = bArr;
    }
}
