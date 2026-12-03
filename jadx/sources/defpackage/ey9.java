package defpackage;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ey9 {
    public static final byte[] d;
    public static final int e;
    public final SecretKeySpec a;
    public String b;
    public final zq c;

    static {
        byte[] bArrJ = zob.j("PKD1");
        d = bArrJ;
        e = bArrJ.length + 40;
    }

    public ey9(String str) throws NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        byte[] bArrJ = zob.j(str);
        byte[] bArrJ2 = zob.j("pickle-room-data-v1");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(new SecretKeySpec(new byte[32], "HmacSHA256"));
        byte[] bArrDoFinal = mac.doFinal(bArrJ);
        bArrDoFinal.getClass();
        byte[] bArrE = x40.E(bArrJ2, new byte[]{1});
        Mac mac2 = Mac.getInstance("HmacSHA256");
        mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
        byte[] bArrDoFinal2 = mac2.doFinal(bArrE);
        bArrDoFinal2.getClass();
        this.a = new SecretKeySpec(bArrDoFinal2, "HmacSHA256");
        this.c = new zq(4);
    }
}
