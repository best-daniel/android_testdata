package defpackage;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gnb implements iu9 {
    public final ArrayList a;
    public final f41 b;
    public final wx6 c;

    public gnb(ArrayList arrayList, f41 f41Var, wx6 wx6Var) {
        this.a = arrayList;
        this.b = f41Var;
        this.c = wx6Var;
    }

    @Override // defpackage.iu9
    public final fu9 a(Object obj, int i, int i2, tm8 tm8Var) {
        byte[] byteArray;
        InputStream inputStream = (InputStream) obj;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
            byteArrayOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            if (Log.isLoggable("StreamGifDecoder", 5)) {
                Log.w("StreamGifDecoder", "Error reading data from stream", e);
            }
            byteArray = null;
        }
        if (byteArray == null) {
            return null;
        }
        return this.b.a(ByteBuffer.wrap(byteArray), i, i2, tm8Var);
    }

    @Override // defpackage.iu9
    public final boolean b(Object obj, tm8 tm8Var) {
        return !((Boolean) tm8Var.c(re5.b)).booleanValue() && use.b(this.a, (InputStream) obj, this.c) == ImageHeaderParser$ImageType.GIF;
    }
}
