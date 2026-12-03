package defpackage;

import com.pickle.client.protocol.account.AttachmentHttpClient$ClientError;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fa0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ oo9 b;

    public /* synthetic */ fa0(oo9 oo9Var, int i) {
        this.a = i;
        this.b = oo9Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws AttachmentHttpClient$ClientError.Http, IOException {
        int i = this.a;
        iic iicVar = iic.a;
        oo9 oo9Var = this.b;
        switch (i) {
            case 0:
                Response response = (Response) obj;
                response.getClass();
                int i2 = response.d;
                if (200 > i2 || i2 >= 300) {
                    throw new AttachmentHttpClient$ClientError.Http(i2);
                }
                File file = Files.createTempFile("attachment-download-" + UUID.randomUUID(), null, new FileAttribute[0]).toFile();
                oo9Var.a = file;
                file.getClass();
                bm9 bm9Var = new bm9(new j80(1, new FileOutputStream(file, false), new e8c()));
                try {
                    q21 q21VarM0 = response.g.m0();
                    q21VarM0.getClass();
                    while (q21VarM0.H(bm9Var.b, 8192L) != -1) {
                        bm9Var.a();
                    }
                    bm9Var.close();
                    return file;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fcf.e(bm9Var, th);
                        throw th2;
                    }
                }
            case 1:
                String str = (String) obj;
                str.getClass();
                Object obj2 = oo9Var.a;
                if (obj2 == null) {
                    rg6.l("controller");
                    throw null;
                }
                v44 v44Var = (v44) obj2;
                if (v44Var.c() != s44.a) {
                    v44Var.l = str;
                }
                return iicVar;
            case 2:
                ydc ydcVar = (ydc) obj;
                ydcVar.getClass();
                uz6 uz6Var = ((aec) ydcVar).C1;
                List listP = (List) oo9Var.a;
                if (listP != null) {
                    listP.add(uz6Var);
                } else {
                    listP = kv2.p(uz6Var);
                }
                oo9Var.a = listP;
                return xdc.b;
            case 3:
                ydc ydcVar2 = (ydc) obj;
                ydcVar2.getClass();
                oo9Var.a = (flb) ydcVar2;
                return Boolean.FALSE;
            default:
                b bVar = (b) obj;
                bVar.getClass();
                oo9Var.a = bVar;
                return iicVar;
        }
    }
}
