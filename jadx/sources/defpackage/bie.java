package defpackage;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bie {
    public static final bie d;
    public final String[] a;
    public final String[] b;
    public final boolean c;

    static {
        aie[] aieVarArr = {aie.TLS_AES_128_GCM_SHA256, aie.TLS_AES_256_GCM_SHA384, aie.TLS_CHACHA20_POLY1305_SHA256, aie.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, aie.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, aie.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, aie.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, aie.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, aie.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, aie.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, aie.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, aie.TLS_RSA_WITH_AES_128_GCM_SHA256, aie.TLS_RSA_WITH_AES_256_GCM_SHA384, aie.TLS_RSA_WITH_AES_128_CBC_SHA, aie.TLS_RSA_WITH_AES_256_CBC_SHA, aie.TLS_RSA_WITH_3DES_EDE_CBC_SHA};
        s7b s7bVar = new s7b(17);
        s7bVar.L(aieVarArr);
        kie kieVar = kie.TLS_1_3;
        kie kieVar2 = kie.TLS_1_2;
        s7bVar.M(kieVar, kieVar2);
        s7bVar.b = true;
        d = new bie(s7bVar);
        kie[] kieVarArr = {kieVar, kieVar2, kie.TLS_1_1, kie.TLS_1_0};
        String[] strArr = new String[4];
        for (int i = 0; i < 4; i++) {
            strArr[i] = kieVarArr[i].a;
        }
    }

    public bie(s7b s7bVar) {
        this.a = (String[]) s7bVar.c;
        this.b = (String[]) s7bVar.d;
        this.c = s7bVar.b;
    }

    public final void a(SSLSocket sSLSocket) {
        String[] strArr = this.a;
        String[] strArr2 = strArr != null ? (String[]) lie.a(strArr, sSLSocket.getEnabledCipherSuites()) : null;
        String[] strArr3 = (String[]) lie.a(this.b, sSLSocket.getEnabledProtocols());
        s7b s7bVar = new s7b(this);
        if (strArr2 == null) {
            s7bVar.c = null;
        } else {
            s7bVar.c = (String[]) strArr2.clone();
        }
        if (strArr3 == null) {
            s7bVar.d = null;
        } else {
            s7bVar.d = (String[]) strArr3.clone();
        }
        bie bieVar = new bie(s7bVar);
        sSLSocket.setEnabledProtocols(bieVar.b);
        String[] strArr4 = bieVar.a;
        if (strArr4 != null) {
            sSLSocket.setEnabledCipherSuites(strArr4);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof bie)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        bie bieVar = (bie) obj;
        return Arrays.equals(this.a, bieVar.a) && Arrays.equals(this.b, bieVar.b) && this.c == bieVar.c;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.a) + 527) * 31) + Arrays.hashCode(this.b)) * 31) + (!this.c ? 1 : 0);
    }

    public final String toString() {
        List listUnmodifiableList;
        kie kieVar;
        String[] strArr = this.a;
        if (strArr == null) {
            listUnmodifiableList = null;
        } else {
            aie[] aieVarArr = new aie[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                String str = strArr[i];
                aieVarArr[i] = (aie) (str.startsWith("SSL_") ? Enum.valueOf(aie.class, "TLS_".concat(str.substring(4))) : Enum.valueOf(aie.class, str));
            }
            String[] strArr2 = lie.a;
            listUnmodifiableList = Collections.unmodifiableList(Arrays.asList((Object[]) aieVarArr.clone()));
        }
        String string = listUnmodifiableList == null ? "[use default]" : listUnmodifiableList.toString();
        String[] strArr3 = this.b;
        kie[] kieVarArr = new kie[strArr3.length];
        for (int i2 = 0; i2 < strArr3.length; i2++) {
            String str2 = strArr3[i2];
            if ("TLSv1.3".equals(str2)) {
                kieVar = kie.TLS_1_3;
            } else if ("TLSv1.2".equals(str2)) {
                kieVar = kie.TLS_1_2;
            } else if ("TLSv1.1".equals(str2)) {
                kieVar = kie.TLS_1_1;
            } else if ("TLSv1".equals(str2)) {
                kieVar = kie.TLS_1_0;
            } else {
                if (!"SSLv3".equals(str2)) {
                    oq3.n("Unexpected TLS version: ".concat(String.valueOf(str2)));
                    return null;
                }
                kieVar = kie.SSL_3_0;
            }
            kieVarArr[i2] = kieVar;
        }
        String[] strArr4 = lie.a;
        String strValueOf = String.valueOf(Collections.unmodifiableList(Arrays.asList((Object[]) kieVarArr.clone())));
        int length = strValueOf.length() + String.valueOf(string).length() + 42;
        boolean z = this.c;
        StringBuilder sb = new StringBuilder(ch0.a(length + 24, 1, String.valueOf(z)));
        sb.append("ConnectionSpec(cipherSuites=");
        sb.append(string);
        sb.append(", tlsVersions=");
        sb.append(strValueOf);
        sb.append(", supportsTlsExtensions=");
        sb.append(z);
        sb.append(')');
        return sb.toString();
    }
}
