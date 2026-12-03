package defpackage;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.EnumSet;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dhe extends c3e {
    public static final bie h;
    public static final bie i;
    public static final jcc j;
    public final uce a;
    public final ybe b = nge.c;
    public final jcc c = j;
    public final jcc d = new jcc(abe.q, 12);
    public SSLSocketFactory e;
    public final bie f;
    public int g;

    static {
        Logger.getLogger(dhe.class.getName());
        bie bieVar = bie.d;
        s7b s7bVar = new s7b(bieVar);
        aie aieVar = aie.TLS_AES_256_GCM_SHA384;
        aie aieVar2 = aie.TLS_CHACHA20_POLY1305_SHA256;
        aie aieVar3 = aie.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256;
        aie aieVar4 = aie.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256;
        aie aieVar5 = aie.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384;
        aie aieVar6 = aie.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384;
        aie aieVar7 = aie.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256;
        aie aieVar8 = aie.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256;
        s7bVar.L(aieVar3, aieVar4, aieVar5, aieVar6, aieVar7, aieVar8, aie.TLS_AES_128_GCM_SHA256, aieVar, aieVar2);
        kie kieVar = kie.TLS_1_3;
        kie kieVar2 = kie.TLS_1_2;
        s7bVar.M(kieVar, kieVar2);
        s7bVar.b = true;
        h = new bie(s7bVar);
        s7b s7bVar2 = new s7b(bieVar);
        s7bVar2.L(aieVar3, aieVar4, aieVar5, aieVar6, aieVar7, aieVar8);
        s7bVar2.M(kieVar2);
        s7bVar2.b = true;
        i = new bie(s7bVar2);
        j = new jcc(new bhe(), 12);
        EnumSet.of(p7e.a, p7e.b);
    }

    public dhe(String str) {
        this.f = nhe.d instanceof mhe ? h : i;
        this.g = 1;
        long j2 = abe.l;
        this.a = new uce(str, new wtc(this, 10), new w4c(this, 13));
    }

    public static dhe d(String str) {
        String str2;
        Logger logger = abe.a;
        try {
            str2 = str;
            try {
                return new dhe(new URI(null, null, str2, 443, null, null, null).getAuthority());
            } catch (URISyntaxException e) {
                e = e;
                throw new IllegalArgumentException(hh3.k(new StringBuilder(str2.length() + 26), "Invalid host or port: ", str2, " 443"), e);
            }
        } catch (URISyntaxException e2) {
            e = e2;
            str2 = str;
        }
    }

    @Override // defpackage.c3e
    public final uce a() {
        return this.a;
    }
}
