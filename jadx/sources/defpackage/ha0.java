package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ha0 extends RequestBody {
    public final File b;
    public final MediaType c;
    public final Function1 d;

    public ha0(File file, MediaType mediaType, Function1 function1) {
        file.getClass();
        mediaType.getClass();
        this.b = file;
        this.c = mediaType;
        this.d = function1;
    }

    @Override // okhttp3.RequestBody
    public final long a() {
        return this.b.length();
    }

    @Override // okhttp3.RequestBody
    public final MediaType b() {
        return this.c;
    }

    @Override // okhttp3.RequestBody
    public final void d(p21 p21Var) throws IOException {
        Function1 function1;
        File file = this.b;
        long length = file.length();
        k80 k80Var = new k80(new FileInputStream(file), e8c.d);
        try {
            z11 z11Var = new z11();
            long j = 0;
            while (true) {
                long jH = k80Var.H(z11Var, 65536L);
                if (jH == -1) {
                    k80Var.close();
                    return;
                }
                p21Var.i0(z11Var, jH);
                j += jH;
                if (length > 0 && (function1 = this.d) != null) {
                    function1.invoke(Double.valueOf(j / length));
                }
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fcf.e(k80Var, th);
                throw th2;
            }
        }
    }
}
