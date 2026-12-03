package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e7e implements x5e {
    public static final byte[] a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    private e7e() {
        throw null;
    }

    @Override // defpackage.x5e
    public final byte[] zza(Object obj) {
        byte[] bytes = ((String) obj).getBytes(StandardCharsets.UTF_8);
        int i = 0;
        while (true) {
            int length = bytes.length;
            if (i >= length) {
                return bytes;
            }
            byte b = bytes[i];
            if (b < 32 || b >= 126 || b == 37) {
                byte[] bArr = new byte[((length - i) * 3) + i];
                if (i != 0) {
                    System.arraycopy(bytes, 0, bArr, 0, i);
                }
                int i2 = i;
                while (i < bytes.length) {
                    int i3 = i2 + 1;
                    byte b2 = bytes[i];
                    if (b2 < 32 || b2 >= 126 || b2 == 37) {
                        bArr[i2] = 37;
                        byte[] bArr2 = a;
                        bArr[i3] = bArr2[(b2 >> 4) & 15];
                        bArr[i2 + 2] = bArr2[b2 & 15];
                        i2 += 3;
                    } else {
                        bArr[i2] = b2;
                        i2 = i3;
                    }
                    i++;
                }
                return Arrays.copyOf(bArr, i2);
            }
            i++;
        }
    }

    @Override // defpackage.x5e
    public final /* bridge */ /* synthetic */ Object zzb(byte[] bArr) {
        int i = 0;
        while (true) {
            int length = bArr.length;
            if (i >= length) {
                return new String(bArr, 0);
            }
            byte b = bArr[i];
            if (b < 32 || b >= 126 || (b == 37 && i + 2 < length)) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
                int i2 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i2 >= length2) {
                        return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), StandardCharsets.UTF_8);
                    }
                    int i3 = i2 + 1;
                    if (bArr[i2] == 37 && i2 + 2 < length2) {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i3, 2, StandardCharsets.US_ASCII), 16));
                            i2 += 3;
                        } catch (NumberFormatException unused) {
                            byteBufferAllocate.put(bArr[i2]);
                            i2 = i3;
                        }
                    }
                    byteBufferAllocate.put(bArr[i2]);
                    i2 = i3;
                }
            } else {
                i++;
            }
        }
    }
}
