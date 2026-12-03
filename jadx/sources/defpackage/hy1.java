package defpackage;

import io.jsonwebtoken.JwtParser;
import java.io.IOException;
import kotlinx.serialization.descriptors.SerialDescriptor;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.Http2Connection;
import okhttp3.internal.http2.Settings;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hy1 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hy1(Http2Connection http2Connection, int i, ErrorCode errorCode) {
        this.a = 4;
        this.c = http2Connection;
        this.b = i;
        this.d = errorCode;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj = this.d;
        int i2 = this.b;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                bz1 bz1Var = (bz1) obj2;
                return Float.valueOf(i2 == 0 ? ((Number) bz1Var.b.e()).floatValue() : ((Number) bz1Var.b.e()).floatValue() * ((Number) ((bz1) obj).b.e()).floatValue());
            case 1:
                p07 p07Var = (p07) obj;
                int iA = p07Var.e.a() + (p07Var.e.b() > ((int) ((((double) ((p24) obj2).c()) * 228.0d) / 2.0d)) ? 1 : 0);
                int i3 = i2 - 1;
                if (i3 < 0) {
                    i3 = 0;
                }
                return Integer.valueOf(pj1.d(iA, 0, i3));
            case 2:
                ((wg) obj2).b.invoke((String) obj, new qf3(i2));
                return iicVar;
            case 3:
                String str = (String) obj2;
                oq4 oq4Var = (oq4) obj;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i2];
                for (int i4 = 0; i4 < i2; i4++) {
                    serialDescriptorArr[i4] = swe.e(str + JwtParser.SEPARATOR_CHAR + oq4Var.e[i4], cpb.g, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
            default:
                Http2Connection http2Connection = (Http2Connection) obj2;
                ErrorCode errorCode = (ErrorCode) obj;
                Settings settings = Http2Connection.N1;
                try {
                    http2Connection.K1.p(i2, errorCode);
                    break;
                } catch (IOException e) {
                    ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
                    http2Connection.a(errorCode2, errorCode2, e);
                }
                return iicVar;
        }
    }

    public /* synthetic */ hy1(Object obj, Object obj2, int i, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public /* synthetic */ hy1(int i, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }
}
