package defpackage;

import android.os.ParcelFileDescriptor;
import com.bumptech.glide.load.data.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h41 implements dp3 {
    public final /* synthetic */ int a;

    public /* synthetic */ h41(int i) {
        this.a = i;
    }

    @Override // defpackage.dp3
    public final Class a() {
        switch (this.a) {
            case 0:
                return ByteBuffer.class;
            case 1:
                throw new UnsupportedOperationException("Not implemented");
            default:
                return ParcelFileDescriptor.class;
        }
    }

    @Override // defpackage.dp3
    public final ep3 b(Object obj) {
        switch (this.a) {
            case 0:
                return new i41((ByteBuffer) obj, 0);
            case 1:
                return new fp3(obj);
            default:
                return new a((ParcelFileDescriptor) obj);
        }
    }
}
