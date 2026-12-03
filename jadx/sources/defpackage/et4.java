package defpackage;

import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class et4 extends FilterOutputStream {
    public static final byte[] g = "Exif\u0000\u0000".getBytes(os4.d);
    public final ts4 a;
    public final byte[] b;
    public final ByteBuffer c;
    public int d;
    public int e;
    public int f;

    public et4(ByteArrayOutputStream byteArrayOutputStream, ts4 ts4Var) {
        super(new BufferedOutputStream(byteArrayOutputStream, 65536));
        this.b = new byte[1];
        this.c = ByteBuffer.allocate(4);
        this.d = 0;
        this.a = ts4Var;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        ts4 ts4Var;
        int i3 = i;
        int i4 = i2;
        while (true) {
            int i5 = this.e;
            if ((i5 <= 0 && this.f <= 0 && this.d == 2) || i4 <= 0) {
                break;
            }
            if (i5 > 0) {
                int iMin = Math.min(i4, i5);
                i4 -= iMin;
                this.e -= iMin;
                i3 += iMin;
            }
            int i6 = this.f;
            if (i6 > 0) {
                int iMin2 = Math.min(i4, i6);
                ((FilterOutputStream) this).out.write(bArr, i3, iMin2);
                i4 -= iMin2;
                this.f -= iMin2;
                i3 += iMin2;
            }
            if (i4 == 0) {
                return;
            }
            int i7 = this.d;
            int i8 = 4;
            ByteBuffer byteBuffer = this.c;
            if (i7 == 0) {
                int iMin3 = Math.min(i4, 2 - byteBuffer.position());
                byteBuffer.put(bArr, i3, iMin3);
                i3 += iMin3;
                i4 -= iMin3;
                if (byteBuffer.position() < 2) {
                    return;
                }
                byteBuffer.rewind();
                if (byteBuffer.getShort() != -40) {
                    ms4.o("Not a valid jpeg image, cannot write exif");
                    return;
                }
                ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                this.d = 1;
                byteBuffer.rewind();
                OutputStream outputStream = ((FilterOutputStream) this).out;
                ByteOrder byteOrder = ByteOrder.BIG_ENDIAN;
                l41 l41Var = new l41(outputStream);
                l41Var.c((short) -31);
                int[] iArr = new int[4];
                int[] iArr2 = new int[4];
                ft4[] ft4VarArr = ts4.b;
                int i9 = 0;
                while (true) {
                    ts4Var = this.a;
                    if (i9 >= i8) {
                        break;
                    }
                    ft4 ft4Var = ft4VarArr[i9];
                    int i10 = 0;
                    while (true) {
                        ft4[] ft4VarArr2 = ts4.b;
                        if (i10 < i8) {
                            ts4Var.a(i10).remove(ft4Var.b);
                            i10++;
                            i8 = 4;
                        }
                    }
                    i9++;
                    i8 = 4;
                }
                Map mapA = ts4Var.a(1);
                ByteOrder byteOrder2 = ByteOrder.BIG_ENDIAN;
                if (!mapA.isEmpty()) {
                    ts4Var.a(0).put(ts4.b[1].b, os4.a(0L, byteOrder2));
                }
                if (!ts4Var.a(2).isEmpty()) {
                    ts4Var.a(0).put(ts4.b[2].b, os4.a(0L, byteOrder2));
                }
                if (!ts4Var.a(3).isEmpty()) {
                    ts4Var.a(1).put(ts4.b[3].b, os4.a(0L, byteOrder2));
                }
                int i11 = 0;
                while (true) {
                    ft4[] ft4VarArr3 = ts4.b;
                    if (i11 >= 4) {
                        break;
                    }
                    Iterator it = ts4Var.a(i11).entrySet().iterator();
                    int i12 = 0;
                    while (it.hasNext()) {
                        os4 os4Var = (os4) ((Map.Entry) it.next()).getValue();
                        int i13 = os4.f[os4Var.a] * os4Var.b;
                        if (i13 > 4) {
                            i12 += i13;
                        }
                    }
                    iArr2[i11] = iArr2[i11] + i12;
                    i11++;
                }
                int i14 = 0;
                int size = 8;
                while (true) {
                    ft4[] ft4VarArr4 = ts4.b;
                    if (i14 >= 4) {
                        break;
                    }
                    if (!ts4Var.a(i14).isEmpty()) {
                        iArr[i14] = size;
                        size += (ts4Var.a(i14).size() * 12) + 6 + iArr2[i14];
                    }
                    i14++;
                }
                int i15 = size + 8;
                if (!ts4Var.a(1).isEmpty()) {
                    ts4Var.a(0).put(ts4.b[1].b, os4.a(iArr[1], byteOrder2));
                }
                if (!ts4Var.a(2).isEmpty()) {
                    ts4Var.a(0).put(ts4.b[2].b, os4.a(iArr[2], byteOrder2));
                }
                if (!ts4Var.a(3).isEmpty()) {
                    ts4Var.a(1).put(ts4.b[3].b, os4.a(iArr[3], byteOrder2));
                }
                l41Var.c((short) i15);
                l41Var.write(g);
                ByteOrder byteOrder3 = ByteOrder.BIG_ENDIAN;
                l41Var.c((short) 19789);
                l41Var.c((short) 42);
                l41Var.a(8);
                int i16 = 0;
                while (true) {
                    ft4[] ft4VarArr5 = ts4.b;
                    if (i16 >= 4) {
                        break;
                    }
                    if (!ts4Var.a(i16).isEmpty()) {
                        l41Var.c((short) ts4Var.a(i16).size());
                        int size2 = (ts4Var.a(i16).size() * 12) + iArr[i16] + 2 + 4;
                        for (Map.Entry entry : ts4Var.a(i16).entrySet()) {
                            ft4 ft4Var2 = (ft4) ((HashMap) rs4.e.get(i16)).get(entry.getKey());
                            frf.d(ft4Var2, "Tag not supported: " + ((String) entry.getKey()) + ". Tag needs to be ported from ExifInterface to ExifData.");
                            int i17 = ft4Var2.a;
                            os4 os4Var2 = (os4) entry.getValue();
                            int[] iArr3 = os4.f;
                            int i18 = os4Var2.a;
                            int i19 = os4Var2.b;
                            int i20 = iArr3[i18] * i19;
                            l41Var.c((short) i17);
                            l41Var.c((short) os4Var2.a);
                            l41Var.a(i19);
                            if (i20 > 4) {
                                l41Var.a(size2);
                                size2 += i20;
                            } else {
                                l41Var.write(os4Var2.c);
                                if (i20 < 4) {
                                    for (int i21 = 4; i20 < i21; i21 = 4) {
                                        l41Var.a.write(0);
                                        i20++;
                                    }
                                }
                            }
                        }
                        l41Var.a(0);
                        Iterator it2 = ts4Var.a(i16).entrySet().iterator();
                        while (it2.hasNext()) {
                            byte[] bArr2 = ((os4) ((Map.Entry) it2.next()).getValue()).c;
                            if (bArr2.length > 4) {
                                l41Var.write(bArr2, 0, bArr2.length);
                            }
                        }
                    }
                    i16++;
                }
                ByteOrder byteOrder4 = ByteOrder.BIG_ENDIAN;
            } else if (i7 != 1) {
                continue;
            } else {
                int iMin4 = Math.min(i4, 4 - byteBuffer.position());
                byteBuffer.put(bArr, i3, iMin4);
                i3 += iMin4;
                i4 -= iMin4;
                if (byteBuffer.position() == 2 && byteBuffer.getShort() == -39) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 2);
                    byteBuffer.rewind();
                }
                if (byteBuffer.position() < 4) {
                    return;
                }
                byteBuffer.rewind();
                short s = byteBuffer.getShort();
                if (s == -31) {
                    this.e = (byteBuffer.getShort() & 65535) - 2;
                    this.d = 2;
                } else if (s < -64 || s > -49 || s == -60 || s == -56 || s == -52) {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.f = (byteBuffer.getShort() & 65535) - 2;
                } else {
                    ((FilterOutputStream) this).out.write(byteBuffer.array(), 0, 4);
                    this.d = 2;
                }
                byteBuffer.rewind();
            }
        }
        if (i4 > 0) {
            ((FilterOutputStream) this).out.write(bArr, i3, i4);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.b;
        bArr[0] = (byte) (i & 255);
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }
}
