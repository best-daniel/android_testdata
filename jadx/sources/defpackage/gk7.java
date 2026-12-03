package defpackage;

import com.pickle.client.app.auth.j;
import javax.crypto.AEADBadTagException;
import javax.crypto.SecretKey;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte[] b;

    public /* synthetic */ gk7(byte[] bArr, int i) {
        this.a = i;
        this.b = bArr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        byte[] bArr = this.b;
        SecretKey secretKey = (SecretKey) obj;
        switch (i) {
            case 0:
                secretKey.getClass();
                try {
                    j jVar = j.a;
                    return j.a(secretKey, bArr);
                } catch (AEADBadTagException unused) {
                    return null;
                }
            default:
                secretKey.getClass();
                j jVar2 = j.a;
                return j.b(secretKey, bArr);
        }
    }
}
