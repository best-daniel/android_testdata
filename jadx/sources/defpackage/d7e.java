package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d7e implements x5e {
    private d7e() {
        throw null;
    }

    @Override // defpackage.x5e
    public final byte[] zza(Object obj) {
        return ((f7e) obj).a.b;
    }

    @Override // defpackage.x5e
    public final /* synthetic */ Object zzb(byte[] bArr) {
        int i;
        byte b;
        List list = f7e.d;
        int length = bArr.length;
        char c = 0;
        if (length == 1) {
            if (bArr[0] == 48) {
                return f7e.e;
            }
            length = 1;
        }
        if (length != 1) {
            if (length == 2 && (b = bArr[0]) >= 48 && b <= 57) {
                i = (b - 48) * 10;
                c = 1;
            }
            return f7e.g.e("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
        }
        i = 0;
        byte b2 = bArr[c];
        if (b2 >= 48 && b2 <= 57) {
            int i2 = (b2 - 48) + i;
            List list2 = f7e.d;
            if (i2 < list2.size()) {
                return (f7e) list2.get(i2);
            }
        }
        return f7e.g.e("Unknown code ".concat(new String(bArr, StandardCharsets.US_ASCII)));
    }
}
