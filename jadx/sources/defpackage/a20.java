package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a20 extends wye {
    public final /* synthetic */ int b;

    public /* synthetic */ a20(int i) {
        this.b = i;
    }

    @Override // defpackage.wye
    public final zx7 c(fy7 fy7Var, ByteBuffer byteBuffer) {
        switch (this.b) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                rn1 rn1Var = new rn1(byteBuffer.array(), byteBuffer.limit());
                rn1Var.o(12);
                int iD = (rn1Var.d() + rn1Var.g(12)) - 4;
                rn1Var.o(44);
                rn1Var.p(rn1Var.g(12));
                rn1Var.o(16);
                ArrayList arrayList = new ArrayList();
                while (rn1Var.d() < iD) {
                    rn1Var.o(48);
                    int iG = rn1Var.g(8);
                    rn1Var.o(4);
                    int iD2 = rn1Var.d() + rn1Var.g(12);
                    String str = null;
                    String str2 = null;
                    while (rn1Var.d() < iD2) {
                        int iG2 = rn1Var.g(8);
                        int iG3 = rn1Var.g(8);
                        int iD3 = rn1Var.d() + iG3;
                        if (iG2 == 2) {
                            int iG4 = rn1Var.g(16);
                            rn1Var.o(8);
                            if (iG4 == 3) {
                                while (rn1Var.d() < iD3) {
                                    int iG5 = rn1Var.g(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[iG5];
                                    rn1Var.j(bArr, iG5);
                                    String str3 = new String(bArr, charset);
                                    int iG6 = rn1Var.g(8);
                                    for (int i = 0; i < iG6; i++) {
                                        rn1Var.p(rn1Var.g(8));
                                    }
                                    str = str3;
                                }
                            }
                        } else if (iG2 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[iG3];
                            rn1Var.j(bArr2, iG3);
                            str2 = new String(bArr2, charset2);
                        }
                        rn1Var.m(iD3 * 8);
                    }
                    rn1Var.m(iD2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new z10(iG, str.concat(str2)));
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new zx7(arrayList);
            default:
                os8 os8Var = new os8(byteBuffer.array(), byteBuffer.limit());
                String strU = os8Var.u();
                strU.getClass();
                String strU2 = os8Var.u();
                strU2.getClass();
                return new zx7(new vr4(strU, strU2, os8Var.t(), os8Var.t(), Arrays.copyOfRange(os8Var.a, os8Var.b, os8Var.c)));
        }
    }
}
