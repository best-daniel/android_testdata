package defpackage;

import java.nio.charset.Charset;
import java.security.PublicKey;
import java.security.cert.X509Certificate;
import java.security.interfaces.ECPublicKey;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class du2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zwa b;

    public /* synthetic */ du2(zwa zwaVar, int i) {
        this.a = i;
        this.b = zwaVar;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0157  */
    /* JADX WARN: Code duplicated, block: B:146:0x0209  */
    /* JADX WARN: Code duplicated, block: B:195:0x0346  */
    /* JADX WARN: Code duplicated, block: B:19:0x0067  */
    /* JADX WARN: Code duplicated, block: B:214:0x0384  */
    /* JADX WARN: Code duplicated, block: B:252:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:253:0x0400  */
    /* JADX WARN: Code duplicated, block: B:255:0x0408  */
    /* JADX WARN: Code duplicated, block: B:256:0x040b  */
    /* JADX WARN: Code duplicated, block: B:258:0x040e  */
    /* JADX WARN: Code duplicated, block: B:260:0x041c  */
    /* JADX WARN: Code duplicated, block: B:263:0x042c  */
    /* JADX WARN: Code duplicated, block: B:267:0x0432  */
    /* JADX WARN: Code duplicated, block: B:270:0x0481  */
    /* JADX WARN: Code duplicated, block: B:272:0x048b  */
    /* JADX WARN: Code duplicated, block: B:273:0x048e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0491  */
    /* JADX WARN: Code duplicated, block: B:276:0x049a  */
    /* JADX WARN: Code duplicated, block: B:279:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:284:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:295:0x04dd  */
    /* JADX WARN: Code duplicated, block: B:296:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:299:0x04ee  */
    /* JADX WARN: Code duplicated, block: B:300:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:303:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:305:0x0500  */
    /* JADX WARN: Code duplicated, block: B:306:0x0503  */
    /* JADX WARN: Code duplicated, block: B:308:0x0506  */
    /* JADX WARN: Code duplicated, block: B:309:0x050d  */
    /* JADX WARN: Code duplicated, block: B:312:0x0512  */
    /* JADX WARN: Code duplicated, block: B:313:0x0515  */
    /* JADX WARN: Code duplicated, block: B:315:0x0518  */
    /* JADX WARN: Code duplicated, block: B:316:0x051f  */
    /* JADX WARN: Code duplicated, block: B:319:0x0524  */
    /* JADX WARN: Code duplicated, block: B:320:0x0527  */
    /* JADX WARN: Code duplicated, block: B:322:0x052a  */
    /* JADX WARN: Code duplicated, block: B:323:0x0533  */
    /* JADX WARN: Code duplicated, block: B:326:0x053a  */
    /* JADX WARN: Code duplicated, block: B:327:0x053f  */
    /* JADX WARN: Code duplicated, block: B:329:0x0542  */
    /* JADX WARN: Code duplicated, block: B:330:0x054b  */
    /* JADX WARN: Code duplicated, block: B:333:0x0552  */
    /* JADX WARN: Code duplicated, block: B:334:0x0557  */
    /* JADX WARN: Code duplicated, block: B:336:0x055a  */
    /* JADX WARN: Code duplicated, block: B:337:0x0564  */
    /* JADX WARN: Code duplicated, block: B:340:0x0579  */
    /* JADX WARN: Code duplicated, block: B:343:0x058f  */
    /* JADX WARN: Code duplicated, block: B:344:0x0598  */
    /* JADX WARN: Code duplicated, block: B:347:0x059d  */
    /* JADX WARN: Code duplicated, block: B:348:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:350:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:351:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:354:0x05bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:365:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:366:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:369:0x05f5  */
    /* JADX WARN: Code duplicated, block: B:380:0x062f  */
    /* JADX WARN: Code duplicated, block: B:381:0x0632  */
    /* JADX WARN: Code duplicated, block: B:383:0x0635  */
    /* JADX WARN: Code duplicated, block: B:386:0x064c  */
    /* JADX WARN: Code duplicated, block: B:388:0x0658  */
    /* JADX WARN: Code duplicated, block: B:394:0x0670  */
    /* JADX WARN: Code duplicated, block: B:395:0x0673  */
    /* JADX WARN: Code duplicated, block: B:397:0x0676  */
    /* JADX WARN: Code duplicated, block: B:398:0x067f  */
    /* JADX WARN: Code duplicated, block: B:401:0x0697 A[LOOP:5: B:400:0x0695->B:401:0x0697, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:404:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:405:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:407:0x06b7  */
    /* JADX WARN: Code duplicated, block: B:408:0x06c0  */
    /* JADX WARN: Code duplicated, block: B:411:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:437:0x06d5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:83:0x012a  */
    /* JADX WARN: Instruction removed from duplicated block: B:267:0x0432, please report this as an issue */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b bVar;
        b bVar2;
        b bVarG;
        jpa jpaVar;
        X509Certificate x509CertificateB;
        byte[] bArrC;
        X509Certificate x509CertificateB2;
        byte[] bArrC2;
        X509Certificate x509CertificateB3;
        byte[] bArrM;
        jpa jpaVar2;
        PublicKey publicKey;
        ECPublicKey eCPublicKey;
        byte[] encoded;
        int i;
        Charset charset;
        byte[] bArrE;
        byte[] bytes;
        Object obj2;
        c cVar;
        b bVar3;
        String strE;
        byte[] bArrM2;
        String strC;
        String str;
        ECPublicKey eCPublicKeyF;
        String strE2;
        byte[] bArrM3;
        String strP;
        b bVarG2;
        c cVar2;
        Object obj3;
        c cVar3;
        b bVar4;
        a aVar;
        b bVar5;
        c cVar4;
        b bVar6;
        String strE3;
        byte[] bArrM4;
        b bVar7;
        String strE4;
        byte[] bArrM5;
        byte[] bArrC3;
        b bVar8;
        c cVar5;
        b bVar9;
        Long lQ;
        long jLongValue;
        Object obj4;
        c cVar6;
        Long lQ2;
        Long lQ3;
        String strE5;
        byte[] bArrM6;
        Object obj5;
        a aVar2;
        ArrayList arrayList;
        Iterator it;
        Object obj6;
        c cVar7;
        b bVar10;
        String strE6;
        String strC2;
        ArrayList arrayList2;
        int size;
        Object obj7;
        c cVar8;
        b bVar11;
        String strE7;
        byte[] bArrM7;
        byte[] bArr;
        byte[] bArrQ;
        int i2;
        int i3;
        String strP2;
        int i4;
        int i5;
        int i6 = this.a;
        int i7 = 1;
        cpa cpaVar = cpa.Bundle;
        zwa zwaVar = this.b;
        switch (i6) {
            case 0:
                dpa dpaVar = (dpa) obj;
                dpaVar.getClass();
                Map map = opa.a;
                zwaVar.getClass();
                return Boolean.valueOf((dpaVar.c != cpaVar ? opa.a(dpaVar, zwaVar, null) : null) == null);
            default:
                dpa dpaVar2 = (dpa) obj;
                dpaVar2.getClass();
                Map map2 = opa.a;
                zwaVar.getClass();
                if (dpaVar2.c == cpaVar) {
                    return epa.a;
                }
                Set set = cqa.j;
                String str2 = dpaVar2.a;
                Integer numB = ite.b(str2);
                int iIntValue = numB != null ? numB.intValue() : 0;
                String strA = opa.a(dpaVar2, zwaVar, Integer.valueOf(iIntValue));
                if (strA != null) {
                    return new fpa(strA);
                }
                b bVar12 = dpaVar2.e;
                Map map3 = npa.a;
                o0d.d.getClass();
                map3.getClass();
                Charset charset2 = zq1.a;
                byte[] bytes2 = str2.getBytes(charset2);
                bytes2.getClass();
                String strC3 = npa.c(npa.h(bytes2));
                c cVar9 = bVar12 instanceof c ? (c) bVar12 : null;
                jpa jpaVar3 = jpa.SHAPE;
                if (cVar9 != null && o0d.h(cVar9) <= 65536) {
                    Object obj8 = cVar9.get("verificationMaterial");
                    c cVar10 = obj8 instanceof c ? (c) obj8 : null;
                    b bVar13 = cVar10 != null ? (b) cVar10.get("certificate") : null;
                    c cVar11 = bVar13 instanceof c ? (c) bVar13 : null;
                    String strE8 = o0d.e(cVar11 != null ? (b) cVar11.get("rawBytes") : null);
                    b bVar14 = cVar10 != null ? (b) cVar10.get("tlogEntries") : null;
                    a aVar3 = bVar14 instanceof a ? (a) bVar14 : null;
                    if (aVar3 == null) {
                        bVar = null;
                    } else {
                        if (aVar3.a.size() != 1) {
                            aVar3 = null;
                        }
                        if (aVar3 != null) {
                            bVar = aVar3.get(0);
                        } else {
                            bVar = null;
                        }
                    }
                    c cVar12 = bVar instanceof c ? (c) bVar : null;
                    Object obj9 = cVar9.get("dsseEnvelope");
                    c cVar13 = obj9 instanceof c ? (c) obj9 : null;
                    String strE9 = o0d.e(cVar13 != null ? (b) cVar13.get("payload") : null);
                    String strE10 = o0d.e(cVar13 != null ? (b) cVar13.get("payloadType") : null);
                    b bVar15 = cVar13 != null ? (b) cVar13.get("signatures") : null;
                    a aVar4 = bVar15 instanceof a ? (a) bVar15 : null;
                    if (aVar4 == null) {
                        bVar2 = null;
                    } else {
                        if (aVar4.a.size() != 1) {
                            aVar4 = null;
                        }
                        if (aVar4 != null) {
                            bVar2 = aVar4.get(0);
                        } else {
                            bVar2 = null;
                        }
                    }
                    c cVar14 = bVar2 instanceof c ? (c) bVar2 : null;
                    String strE11 = o0d.e(cVar14 != null ? (b) cVar14.get("sig") : null);
                    if (strE8 == null || cVar12 == null || strE9 == null || strE10 == null || strE11 == null) {
                        jpaVar = jpaVar3;
                    } else {
                        byte[] bArrM8 = o0d.m(strE9);
                        jpa jpaVar4 = jpa.STATEMENT;
                        if (bArrM8 != null) {
                            String strP3 = o0d.p(bArrM8);
                            if (strP3 != null) {
                                byte[] bytes3 = strP3.getBytes(charset2);
                                bytes3.getClass();
                                bVarG = npa.g(bytes3);
                            } else {
                                bVarG = null;
                            }
                            c cVar15 = bVarG instanceof c ? (c) bVarG : null;
                            if (cVar15 == null) {
                                jpaVar = jpaVar4;
                            } else {
                                Object obj10 = cVar15.get("subject");
                                a aVar5 = obj10 instanceof a ? (a) obj10 : null;
                                if (strE10.equals("application/vnd.in-toto+json") && rg6.d(o0d.e((b) cVar15.get("predicateType")), "https://slsa.dev/provenance/v1") && aVar5 != null) {
                                    List<b> list = aVar5.a;
                                    if (list.isEmpty()) {
                                        jpaVar = jpaVar4;
                                    } else {
                                        for (b bVar16 : list) {
                                            c cVar16 = bVar16 instanceof c ? (c) bVar16 : null;
                                            b bVar17 = cVar16 != null ? (b) cVar16.get("digest") : null;
                                            c cVar17 = bVar17 instanceof c ? (c) bVar17 : null;
                                            if (rg6.d(o0d.e(cVar17 != null ? (b) cVar17.get("sha256") : null), strC3)) {
                                                Long lQ4 = o0d.q((b) cVar12.get("integratedTime"));
                                                jpa jpaVar5 = jpa.CERTIFICATE;
                                                if (lQ4 != null) {
                                                    long jLongValue2 = lQ4.longValue();
                                                    byte[] bArrM9 = o0d.m(strE8);
                                                    if (bArrM9 == null || (x509CertificateB = o0d.b(bArrM9)) == null || (bArrC = o0d.c("-----BEGIN CERTIFICATE-----\nMIICGjCCAaGgAwIBAgIUALnViVfnU0brJasmRkHrn/UnfaQwCgYIKoZIzj0EAwMw\nKjEVMBMGA1UEChMMc2lnc3RvcmUuZGV2MREwDwYDVQQDEwhzaWdzdG9yZTAeFw0y\nMjA0MTMyMDA2MTVaFw0zMTEwMDUxMzU2NThaMDcxFTATBgNVBAoTDHNpZ3N0b3Jl\nLmRldjEeMBwGA1UEAxMVc2lnc3RvcmUtaW50ZXJtZWRpYXRlMHYwEAYHKoZIzj0C\nAQYFK4EEACIDYgAE8RVS/ysH+NOvuDZyPIZtilgUF9NlarYpAd9HP1vBBH1U5CV7\n7LSS7s0ZiH4nE7Hv7ptS6LvvR/STk798LVgMzLlJ4HeIfF3tHSaexLcYpSASr1kS\n0N/RgBJz/9jWCiXno3sweTAOBgNVHQ8BAf8EBAMCAQYwEwYDVR0lBAwwCgYIKwYB\nBQUHAwMwEgYDVR0TAQH/BAgwBgEB/wIBADAdBgNVHQ4EFgQU39Ppz1YkEZb5qNjp\nKFWixi4YZD8wHwYDVR0jBBgwFoAUWMAeX5FFpWapesyQoZMi0CrFxfowCgYIKoZI\nzj0EAwMDZwAwZAIwPCsQK4DYiZYDPIaDi5HFKnfxXx6ASSVmERfsynYBiX2X6SJR\nnZU84/9DZdnFvvxmAjBOt6QpBlc4J/0DxvkTCqpclvziL6BCCPnjdlIB3Pu3BxsP\nmygUY7Ii2zbdCdliiow=\n-----END CERTIFICATE-----")) == null || (x509CertificateB2 = o0d.b(bArrC)) == null || (bArrC2 = o0d.c("-----BEGIN CERTIFICATE-----\nMIIB9zCCAXygAwIBAgIUALZNAPFdxHPwjeDloDwyYChAO/4wCgYIKoZIzj0EAwMw\nKjEVMBMGA1UEChMMc2lnc3RvcmUuZGV2MREwDwYDVQQDEwhzaWdzdG9yZTAeFw0y\nMTEwMDcxMzU2NTlaFw0zMTEwMDUxMzU2NThaMCoxFTATBgNVBAoTDHNpZ3N0b3Jl\nLmRldjERMA8GA1UEAxMIc2lnc3RvcmUwdjAQBgcqhkjOPQIBBgUrgQQAIgNiAAT7\nXeFT4rb3PQGwS4IajtLk3/OlnpgangaBclYpsYBr5i+4ynB07ceb3LP0OIOZdxex\nX69c5iVuyJRQ+Hz05yi+UF3uBWAlHpiS5sh0+H2GHE7SXrk1EC5m1Tr19L9gg92j\nYzBhMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8EBTADAQH/MB0GA1UdDgQWBBRY\nwB5fkUWlZql6zJChkyLQKsXF+jAfBgNVHSMEGDAWgBRYwB5fkUWlZql6zJChkyLQ\nKsXF+jAKBggqhkjOPQQDAwNpADBmAjEAj1nHeXZp+13NWBNa+EDsDP8G1WWg1tCM\nWP/WHPqpaVo0jhsweNFZgSs0eE7wYI4qAjEA2WB9ot98sIkoF3vZYdd3/VtWB5b9\nTNMea7Ix/stJ5TfcLLeABLE4BNJOsQ4vnBHJ\n-----END CERTIFICATE-----")) == null || (x509CertificateB3 = o0d.b(bArrC2)) == null || jLongValue2 > 9223372036854775L) {
                                                        jpaVar = jpaVar5;
                                                    } else {
                                                        Date date = new Date(jLongValue2 * 1000);
                                                        List listN = kv2.n(x509CertificateB, x509CertificateB2, x509CertificateB3);
                                                        if (listN.isEmpty()) {
                                                            int i8 = i7;
                                                            if (x509CertificateB2.getBasicConstraints() >= 0 || x509CertificateB3.getBasicConstraints() < 0 || x509CertificateB.getBasicConstraints() >= 0 || !rg6.d(x509CertificateB.getIssuerX500Principal(), x509CertificateB2.getSubjectX500Principal())) {
                                                                jpaVar = jpaVar5;
                                                            } else {
                                                                try {
                                                                    x509CertificateB.verify(x509CertificateB2.getPublicKey());
                                                                    if (rg6.d(x509CertificateB2.getIssuerX500Principal(), x509CertificateB3.getSubjectX500Principal())) {
                                                                        x509CertificateB2.verify(x509CertificateB3.getPublicKey());
                                                                        String strJ = oe9.j(iIntValue, "refs/tags/secure-program-v");
                                                                        List<lr8> listN2 = kv2.n(new lr8(8, "https://token.actions.githubusercontent.com"), new lr8(12, "https://github.com/pickle-com/credential-enclave"), new lr8(14, strJ), new lr8(9, "https://github.com/pickle-com/credential-enclave/.github/workflows/secure-program-release.yml@".concat(strJ)), new lr8(22, "public"));
                                                                        if (listN2.isEmpty()) {
                                                                            bArrM = o0d.m(strE11);
                                                                            jpaVar2 = jpa.SIGNATURE;
                                                                            if (bArrM == null) {
                                                                                jpaVar = jpaVar2;
                                                                            } else {
                                                                                publicKey = x509CertificateB.getPublicKey();
                                                                                if (publicKey instanceof ECPublicKey) {
                                                                                    eCPublicKey = (ECPublicKey) publicKey;
                                                                                } else {
                                                                                    eCPublicKey = null;
                                                                                }
                                                                                if (eCPublicKey != null) {
                                                                                    Map map4 = npa.a;
                                                                                    encoded = eCPublicKey.getEncoded();
                                                                                    encoded.getClass();
                                                                                    if (encoded.length == 91) {
                                                                                        bArr = npa.b;
                                                                                        i = 0;
                                                                                        if (!Arrays.equals(x40.q(encoded, 0, bArr.length), bArr)) {
                                                                                        }
                                                                                        if (eCPublicKey == null) {
                                                                                            jpaVar = jpaVar2;
                                                                                        } else {
                                                                                            charset = zq1.a;
                                                                                            byte[] bytes4 = strE10.getBytes(charset);
                                                                                            bytes4.getClass();
                                                                                            byte[] bytes5 = ("DSSEv1 " + bytes4.length + " ").getBytes(charset);
                                                                                            bytes5.getClass();
                                                                                            bArrE = x40.E(bytes5, bytes4);
                                                                                            bytes = (" " + bArrM8.length + " ").getBytes(charset);
                                                                                            bytes.getClass();
                                                                                            if (npa.k(eCPublicKey, bArrM, x40.E(x40.E(bArrE, bytes), bArrM8))) {
                                                                                                obj2 = cVar12.get("logId");
                                                                                                if (obj2 instanceof c) {
                                                                                                    cVar = (c) obj2;
                                                                                                } else {
                                                                                                    cVar = null;
                                                                                                }
                                                                                                if (cVar != null) {
                                                                                                    bVar3 = (b) cVar.get("keyId");
                                                                                                } else {
                                                                                                    bVar3 = null;
                                                                                                }
                                                                                                strE = o0d.e(bVar3);
                                                                                                jpaVar = jpa.LOG;
                                                                                                if (strE != null && (bArrM2 = o0d.m(strE)) != null) {
                                                                                                    strC = npa.c(bArrM2);
                                                                                                    str = (String) map3.get(strC);
                                                                                                    if (str != null && (eCPublicKeyF = npa.f(str)) != null && (strE2 = o0d.e((b) cVar12.get("canonicalizedBody"))) != null && (bArrM3 = o0d.m(strE2)) != null) {
                                                                                                        strP = o0d.p(bArrM3);
                                                                                                        if (strP != null) {
                                                                                                            byte[] bytes6 = strP.getBytes(charset);
                                                                                                            bytes6.getClass();
                                                                                                            bVarG2 = npa.g(bytes6);
                                                                                                        } else {
                                                                                                            bVarG2 = null;
                                                                                                        }
                                                                                                        if (bVarG2 instanceof c) {
                                                                                                            cVar2 = (c) bVarG2;
                                                                                                        } else {
                                                                                                            cVar2 = null;
                                                                                                        }
                                                                                                        if (cVar2 != null) {
                                                                                                            obj3 = cVar2.get("spec");
                                                                                                            if (obj3 instanceof c) {
                                                                                                                cVar3 = (c) obj3;
                                                                                                            } else {
                                                                                                                cVar3 = null;
                                                                                                            }
                                                                                                            if (cVar3 != null) {
                                                                                                                bVar4 = (b) cVar3.get("signatures");
                                                                                                            } else {
                                                                                                                bVar4 = null;
                                                                                                            }
                                                                                                            if (bVar4 instanceof a) {
                                                                                                                aVar = (a) bVar4;
                                                                                                            } else {
                                                                                                                aVar = null;
                                                                                                            }
                                                                                                            if (aVar != null) {
                                                                                                                bVar5 = (b) jv2.P(aVar);
                                                                                                            } else {
                                                                                                                bVar5 = null;
                                                                                                            }
                                                                                                            if (bVar5 instanceof c) {
                                                                                                                cVar4 = (c) bVar5;
                                                                                                            } else {
                                                                                                                cVar4 = null;
                                                                                                            }
                                                                                                            if (cVar4 != null) {
                                                                                                                bVar6 = (b) cVar4.get("signature");
                                                                                                            } else {
                                                                                                                bVar6 = null;
                                                                                                            }
                                                                                                            strE3 = o0d.e(bVar6);
                                                                                                            if (strE3 != null) {
                                                                                                                bArrM4 = o0d.m(strE3);
                                                                                                            } else {
                                                                                                                bArrM4 = null;
                                                                                                            }
                                                                                                            if (cVar4 != null) {
                                                                                                                bVar7 = (b) cVar4.get("verifier");
                                                                                                            } else {
                                                                                                                bVar7 = null;
                                                                                                            }
                                                                                                            strE4 = o0d.e(bVar7);
                                                                                                            if (strE4 != null) {
                                                                                                                bArrM5 = o0d.m(strE4);
                                                                                                            } else {
                                                                                                                bArrM5 = null;
                                                                                                            }
                                                                                                            if (bArrM5 != null) {
                                                                                                                bArrC3 = o0d.c(new String(bArrM5, charset));
                                                                                                            } else {
                                                                                                                bArrC3 = null;
                                                                                                            }
                                                                                                            if (rg6.d(o0d.e((b) cVar2.get("kind")), "dsse") && rg6.d(o0d.e((b) cVar2.get("apiVersion")), "0.0.1")) {
                                                                                                                if (cVar3 != null) {
                                                                                                                    bVar8 = (b) cVar3.get("payloadHash");
                                                                                                                } else {
                                                                                                                    bVar8 = null;
                                                                                                                }
                                                                                                                if (bVar8 instanceof c) {
                                                                                                                    cVar5 = (c) bVar8;
                                                                                                                } else {
                                                                                                                    cVar5 = null;
                                                                                                                }
                                                                                                                if (cVar5 != null) {
                                                                                                                    bVar9 = (b) cVar5.get("value");
                                                                                                                } else {
                                                                                                                    bVar9 = null;
                                                                                                                }
                                                                                                                if (rg6.d(o0d.e(bVar9), npa.c(npa.h(bArrM8))) && bArrM4 != null && Arrays.equals(bArrM4, bArrM) && bArrC3 != null && Arrays.equals(bArrC3, bArrM9) && (lQ = o0d.q((b) cVar12.get("logIndex"))) != null) {
                                                                                                                    jLongValue = lQ.longValue();
                                                                                                                    obj4 = cVar12.get("inclusionProof");
                                                                                                                    if (obj4 instanceof c) {
                                                                                                                        cVar6 = (c) obj4;
                                                                                                                    } else {
                                                                                                                        cVar6 = null;
                                                                                                                    }
                                                                                                                    if (cVar6 != null && (lQ2 = o0d.q((b) cVar6.get("logIndex"))) != null && (lQ3 = o0d.q((b) cVar6.get("treeSize"))) != null && (strE5 = o0d.e((b) cVar6.get("rootHash"))) != null && (bArrM6 = o0d.m(strE5)) != null) {
                                                                                                                        obj5 = cVar6.get("hashes");
                                                                                                                        if (obj5 instanceof a) {
                                                                                                                            aVar2 = (a) obj5;
                                                                                                                        } else {
                                                                                                                            aVar2 = null;
                                                                                                                        }
                                                                                                                        if (aVar2 != null) {
                                                                                                                            arrayList = new ArrayList(kv2.d(aVar2, 10));
                                                                                                                            it = aVar2.a.iterator();
                                                                                                                            while (it.hasNext()) {
                                                                                                                                strE7 = o0d.e((b) it.next());
                                                                                                                                if (strE7 == null && (bArrM7 = o0d.m(strE7)) != null) {
                                                                                                                                    arrayList.add(bArrM7);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Map map5 = npa.a;
                                                                                                                            obj6 = cVar12.get("inclusionPromise");
                                                                                                                            if (obj6 instanceof c) {
                                                                                                                                cVar7 = (c) obj6;
                                                                                                                            } else {
                                                                                                                                cVar7 = null;
                                                                                                                            }
                                                                                                                            if (cVar7 != null) {
                                                                                                                                bVar10 = (b) cVar7.get("signedEntryTimestamp");
                                                                                                                            } else {
                                                                                                                                bVar10 = null;
                                                                                                                            }
                                                                                                                            strE6 = o0d.e(bVar10);
                                                                                                                            strC2 = npa.c(bArrM6);
                                                                                                                            arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                                                                                                                            size = arrayList.size();
                                                                                                                            while (i < size) {
                                                                                                                                Object obj11 = arrayList.get(i);
                                                                                                                                i++;
                                                                                                                                arrayList2.add(npa.c((byte[]) obj11));
                                                                                                                            }
                                                                                                                            obj7 = cVar6.get("checkpoint");
                                                                                                                            if (obj7 instanceof c) {
                                                                                                                                cVar8 = (c) obj7;
                                                                                                                            } else {
                                                                                                                                cVar8 = null;
                                                                                                                            }
                                                                                                                            if (cVar8 != null) {
                                                                                                                                bVar11 = (b) cVar8.get("envelope");
                                                                                                                            } else {
                                                                                                                                bVar11 = null;
                                                                                                                            }
                                                                                                                            if (npa.l(new lpa(strE2, bArrM3, jLongValue2, jLongValue, strC, strE6, lQ2, lQ3, strC2, arrayList2, o0d.e(bVar11)), eCPublicKeyF) == null) {
                                                                                                                                jpaVar = null;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                jpaVar = jpaVar2;
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i = 0;
                                                                                    }
                                                                                    eCPublicKey = null;
                                                                                    if (eCPublicKey == null) {
                                                                                        jpaVar = jpaVar2;
                                                                                    } else {
                                                                                        charset = zq1.a;
                                                                                        byte[] bytes7 = strE10.getBytes(charset);
                                                                                        bytes7.getClass();
                                                                                        byte[] bytes8 = ("DSSEv1 " + bytes7.length + " ").getBytes(charset);
                                                                                        bytes8.getClass();
                                                                                        bArrE = x40.E(bytes8, bytes7);
                                                                                        bytes = (" " + bArrM8.length + " ").getBytes(charset);
                                                                                        bytes.getClass();
                                                                                        if (npa.k(eCPublicKey, bArrM, x40.E(x40.E(bArrE, bytes), bArrM8))) {
                                                                                            jpaVar = jpaVar2;
                                                                                        } else {
                                                                                            obj2 = cVar12.get("logId");
                                                                                            if (obj2 instanceof c) {
                                                                                                cVar = (c) obj2;
                                                                                            } else {
                                                                                                cVar = null;
                                                                                            }
                                                                                            if (cVar != null) {
                                                                                                bVar3 = (b) cVar.get("keyId");
                                                                                            } else {
                                                                                                bVar3 = null;
                                                                                            }
                                                                                            strE = o0d.e(bVar3);
                                                                                            jpaVar = jpa.LOG;
                                                                                            if (strE != null) {
                                                                                                strC = npa.c(bArrM2);
                                                                                                str = (String) map3.get(strC);
                                                                                                if (str != null) {
                                                                                                    strP = o0d.p(bArrM3);
                                                                                                    if (strP != null) {
                                                                                                        byte[] bytes9 = strP.getBytes(charset);
                                                                                                        bytes9.getClass();
                                                                                                        bVarG2 = npa.g(bytes9);
                                                                                                    } else {
                                                                                                        bVarG2 = null;
                                                                                                    }
                                                                                                    if (bVarG2 instanceof c) {
                                                                                                        cVar2 = (c) bVarG2;
                                                                                                    } else {
                                                                                                        cVar2 = null;
                                                                                                    }
                                                                                                    if (cVar2 != null) {
                                                                                                        obj3 = cVar2.get("spec");
                                                                                                        if (obj3 instanceof c) {
                                                                                                            cVar3 = (c) obj3;
                                                                                                        } else {
                                                                                                            cVar3 = null;
                                                                                                        }
                                                                                                        if (cVar3 != null) {
                                                                                                            bVar4 = (b) cVar3.get("signatures");
                                                                                                        } else {
                                                                                                            bVar4 = null;
                                                                                                        }
                                                                                                        if (bVar4 instanceof a) {
                                                                                                            aVar = (a) bVar4;
                                                                                                        } else {
                                                                                                            aVar = null;
                                                                                                        }
                                                                                                        if (aVar != null) {
                                                                                                            bVar5 = (b) jv2.P(aVar);
                                                                                                        } else {
                                                                                                            bVar5 = null;
                                                                                                        }
                                                                                                        if (bVar5 instanceof c) {
                                                                                                            cVar4 = (c) bVar5;
                                                                                                        } else {
                                                                                                            cVar4 = null;
                                                                                                        }
                                                                                                        if (cVar4 != null) {
                                                                                                            bVar6 = (b) cVar4.get("signature");
                                                                                                        } else {
                                                                                                            bVar6 = null;
                                                                                                        }
                                                                                                        strE3 = o0d.e(bVar6);
                                                                                                        if (strE3 != null) {
                                                                                                            bArrM4 = o0d.m(strE3);
                                                                                                        } else {
                                                                                                            bArrM4 = null;
                                                                                                        }
                                                                                                        if (cVar4 != null) {
                                                                                                            bVar7 = (b) cVar4.get("verifier");
                                                                                                        } else {
                                                                                                            bVar7 = null;
                                                                                                        }
                                                                                                        strE4 = o0d.e(bVar7);
                                                                                                        if (strE4 != null) {
                                                                                                            bArrM5 = o0d.m(strE4);
                                                                                                        } else {
                                                                                                            bArrM5 = null;
                                                                                                        }
                                                                                                        if (bArrM5 != null) {
                                                                                                            bArrC3 = o0d.c(new String(bArrM5, charset));
                                                                                                        } else {
                                                                                                            bArrC3 = null;
                                                                                                        }
                                                                                                        if (rg6.d(o0d.e((b) cVar2.get("kind")), "dsse")) {
                                                                                                            if (cVar3 != null) {
                                                                                                                bVar8 = (b) cVar3.get("payloadHash");
                                                                                                            } else {
                                                                                                                bVar8 = null;
                                                                                                            }
                                                                                                            if (bVar8 instanceof c) {
                                                                                                                cVar5 = (c) bVar8;
                                                                                                            } else {
                                                                                                                cVar5 = null;
                                                                                                            }
                                                                                                            if (cVar5 != null) {
                                                                                                                bVar9 = (b) cVar5.get("value");
                                                                                                            } else {
                                                                                                                bVar9 = null;
                                                                                                            }
                                                                                                            if (rg6.d(o0d.e(bVar9), npa.c(npa.h(bArrM8)))) {
                                                                                                                jLongValue = lQ.longValue();
                                                                                                                obj4 = cVar12.get("inclusionProof");
                                                                                                                if (obj4 instanceof c) {
                                                                                                                    cVar6 = (c) obj4;
                                                                                                                } else {
                                                                                                                    cVar6 = null;
                                                                                                                }
                                                                                                                if (cVar6 != null) {
                                                                                                                    obj5 = cVar6.get("hashes");
                                                                                                                    if (obj5 instanceof a) {
                                                                                                                        aVar2 = (a) obj5;
                                                                                                                    } else {
                                                                                                                        aVar2 = null;
                                                                                                                    }
                                                                                                                    if (aVar2 != null) {
                                                                                                                        arrayList = new ArrayList(kv2.d(aVar2, 10));
                                                                                                                        it = aVar2.a.iterator();
                                                                                                                        while (it.hasNext()) {
                                                                                                                            strE7 = o0d.e((b) it.next());
                                                                                                                            if (strE7 == null) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Map map6 = npa.a;
                                                                                                                        obj6 = cVar12.get("inclusionPromise");
                                                                                                                        if (obj6 instanceof c) {
                                                                                                                            cVar7 = (c) obj6;
                                                                                                                        } else {
                                                                                                                            cVar7 = null;
                                                                                                                        }
                                                                                                                        if (cVar7 != null) {
                                                                                                                            bVar10 = (b) cVar7.get("signedEntryTimestamp");
                                                                                                                        } else {
                                                                                                                            bVar10 = null;
                                                                                                                        }
                                                                                                                        strE6 = o0d.e(bVar10);
                                                                                                                        strC2 = npa.c(bArrM6);
                                                                                                                        arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                                                                                                                        size = arrayList.size();
                                                                                                                        while (i < size) {
                                                                                                                            Object obj12 = arrayList.get(i);
                                                                                                                            i++;
                                                                                                                            arrayList2.add(npa.c((byte[]) obj12));
                                                                                                                        }
                                                                                                                        obj7 = cVar6.get("checkpoint");
                                                                                                                        if (obj7 instanceof c) {
                                                                                                                            cVar8 = (c) obj7;
                                                                                                                        } else {
                                                                                                                            cVar8 = null;
                                                                                                                        }
                                                                                                                        if (cVar8 != null) {
                                                                                                                            bVar11 = (b) cVar8.get("envelope");
                                                                                                                        } else {
                                                                                                                            bVar11 = null;
                                                                                                                        }
                                                                                                                        if (npa.l(new lpa(strE2, bArrM3, jLongValue2, jLongValue, strC, strE6, lQ2, lQ3, strC2, arrayList2, o0d.e(bVar11)), eCPublicKeyF) == null) {
                                                                                                                            jpaVar = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    jpaVar = jpaVar2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            for (lr8 lr8Var : listN2) {
                                                                                int iIntValue2 = ((Number) lr8Var.a).intValue();
                                                                                String str3 = (String) lr8Var.b;
                                                                                byte[] extensionValue = x509CertificateB.getExtensionValue("1.3.6.1.4.1.57264.1." + iIntValue2);
                                                                                if (extensionValue != null) {
                                                                                    if (extensionValue.length < 2 || extensionValue[0] != 4) {
                                                                                        bArrQ = null;
                                                                                    } else {
                                                                                        byte b = extensionValue[i8];
                                                                                        int i9 = b & 255;
                                                                                        if ((b & 128) != 0) {
                                                                                            int i10 = b & 127;
                                                                                            if (i8 > i10 || i10 >= 5 || extensionValue.length < (i5 = i10 + 2)) {
                                                                                                bArrQ = null;
                                                                                            } else {
                                                                                                int i11 = 0;
                                                                                                for (byte b2 : x40.q(extensionValue, 2, i5)) {
                                                                                                    i11 = (i11 << 8) | (b2 & 255);
                                                                                                }
                                                                                                i9 = i11;
                                                                                            }
                                                                                        } else {
                                                                                            i5 = 2;
                                                                                        }
                                                                                        if (i9 < 0 || extensionValue.length != i9 + i5) {
                                                                                            bArrQ = null;
                                                                                        } else {
                                                                                            bArrQ = x40.q(extensionValue, i5, extensionValue.length);
                                                                                        }
                                                                                    }
                                                                                    if (bArrQ != null && bArrQ.length >= 2 && bArrQ[0] == 12) {
                                                                                        byte b3 = bArrQ[1];
                                                                                        int i12 = b3 & 255;
                                                                                        if ((b3 & 128) != 0) {
                                                                                            int i13 = b3 & 127;
                                                                                            if (1 > i13 || i13 >= 3 || bArrQ.length < (i4 = i13 + 2)) {
                                                                                                strP2 = null;
                                                                                            } else {
                                                                                                i2 = 0;
                                                                                                for (byte b4 : x40.q(bArrQ, 2, i4)) {
                                                                                                    i2 = (i2 << 8) | (b4 & 255);
                                                                                                }
                                                                                                i3 = i4;
                                                                                            }
                                                                                        } else {
                                                                                            i2 = i12;
                                                                                            i3 = 2;
                                                                                        }
                                                                                        if (bArrQ.length != i3 + i2) {
                                                                                            strP2 = null;
                                                                                        } else {
                                                                                            strP2 = o0d.p(x40.q(bArrQ, i3, bArrQ.length));
                                                                                        }
                                                                                    } else {
                                                                                        strP2 = null;
                                                                                    }
                                                                                } else {
                                                                                    strP2 = null;
                                                                                }
                                                                                if (rg6.d(strP2, str3)) {
                                                                                    i8 = 1;
                                                                                } else {
                                                                                    jpaVar = jpa.IDENTITY;
                                                                                }
                                                                            }
                                                                            bArrM = o0d.m(strE11);
                                                                            jpaVar2 = jpa.SIGNATURE;
                                                                            if (bArrM == null) {
                                                                                jpaVar = jpaVar2;
                                                                            } else {
                                                                                publicKey = x509CertificateB.getPublicKey();
                                                                                if (publicKey instanceof ECPublicKey) {
                                                                                    eCPublicKey = (ECPublicKey) publicKey;
                                                                                } else {
                                                                                    eCPublicKey = null;
                                                                                }
                                                                                if (eCPublicKey != null) {
                                                                                    Map map7 = npa.a;
                                                                                    encoded = eCPublicKey.getEncoded();
                                                                                    encoded.getClass();
                                                                                    if (encoded.length == 91) {
                                                                                        bArr = npa.b;
                                                                                        i = 0;
                                                                                        if (!Arrays.equals(x40.q(encoded, 0, bArr.length), bArr)) {
                                                                                        }
                                                                                        if (eCPublicKey == null) {
                                                                                            jpaVar = jpaVar2;
                                                                                        } else {
                                                                                            charset = zq1.a;
                                                                                            byte[] bytes10 = strE10.getBytes(charset);
                                                                                            bytes10.getClass();
                                                                                            byte[] bytes11 = ("DSSEv1 " + bytes10.length + " ").getBytes(charset);
                                                                                            bytes11.getClass();
                                                                                            bArrE = x40.E(bytes11, bytes10);
                                                                                            bytes = (" " + bArrM8.length + " ").getBytes(charset);
                                                                                            bytes.getClass();
                                                                                            if (npa.k(eCPublicKey, bArrM, x40.E(x40.E(bArrE, bytes), bArrM8))) {
                                                                                                jpaVar = jpaVar2;
                                                                                            } else {
                                                                                                obj2 = cVar12.get("logId");
                                                                                                if (obj2 instanceof c) {
                                                                                                    cVar = (c) obj2;
                                                                                                } else {
                                                                                                    cVar = null;
                                                                                                }
                                                                                                if (cVar != null) {
                                                                                                    bVar3 = (b) cVar.get("keyId");
                                                                                                } else {
                                                                                                    bVar3 = null;
                                                                                                }
                                                                                                strE = o0d.e(bVar3);
                                                                                                jpaVar = jpa.LOG;
                                                                                                if (strE != null) {
                                                                                                    strC = npa.c(bArrM2);
                                                                                                    str = (String) map3.get(strC);
                                                                                                    if (str != null) {
                                                                                                        strP = o0d.p(bArrM3);
                                                                                                        if (strP != null) {
                                                                                                            byte[] bytes12 = strP.getBytes(charset);
                                                                                                            bytes12.getClass();
                                                                                                            bVarG2 = npa.g(bytes12);
                                                                                                        } else {
                                                                                                            bVarG2 = null;
                                                                                                        }
                                                                                                        if (bVarG2 instanceof c) {
                                                                                                            cVar2 = (c) bVarG2;
                                                                                                        } else {
                                                                                                            cVar2 = null;
                                                                                                        }
                                                                                                        if (cVar2 != null) {
                                                                                                            obj3 = cVar2.get("spec");
                                                                                                            if (obj3 instanceof c) {
                                                                                                                cVar3 = (c) obj3;
                                                                                                            } else {
                                                                                                                cVar3 = null;
                                                                                                            }
                                                                                                            if (cVar3 != null) {
                                                                                                                bVar4 = (b) cVar3.get("signatures");
                                                                                                            } else {
                                                                                                                bVar4 = null;
                                                                                                            }
                                                                                                            if (bVar4 instanceof a) {
                                                                                                                aVar = (a) bVar4;
                                                                                                            } else {
                                                                                                                aVar = null;
                                                                                                            }
                                                                                                            if (aVar != null) {
                                                                                                                bVar5 = (b) jv2.P(aVar);
                                                                                                            } else {
                                                                                                                bVar5 = null;
                                                                                                            }
                                                                                                            if (bVar5 instanceof c) {
                                                                                                                cVar4 = (c) bVar5;
                                                                                                            } else {
                                                                                                                cVar4 = null;
                                                                                                            }
                                                                                                            if (cVar4 != null) {
                                                                                                                bVar6 = (b) cVar4.get("signature");
                                                                                                            } else {
                                                                                                                bVar6 = null;
                                                                                                            }
                                                                                                            strE3 = o0d.e(bVar6);
                                                                                                            if (strE3 != null) {
                                                                                                                bArrM4 = o0d.m(strE3);
                                                                                                            } else {
                                                                                                                bArrM4 = null;
                                                                                                            }
                                                                                                            if (cVar4 != null) {
                                                                                                                bVar7 = (b) cVar4.get("verifier");
                                                                                                            } else {
                                                                                                                bVar7 = null;
                                                                                                            }
                                                                                                            strE4 = o0d.e(bVar7);
                                                                                                            if (strE4 != null) {
                                                                                                                bArrM5 = o0d.m(strE4);
                                                                                                            } else {
                                                                                                                bArrM5 = null;
                                                                                                            }
                                                                                                            if (bArrM5 != null) {
                                                                                                                bArrC3 = o0d.c(new String(bArrM5, charset));
                                                                                                            } else {
                                                                                                                bArrC3 = null;
                                                                                                            }
                                                                                                            if (rg6.d(o0d.e((b) cVar2.get("kind")), "dsse")) {
                                                                                                                if (cVar3 != null) {
                                                                                                                    bVar8 = (b) cVar3.get("payloadHash");
                                                                                                                } else {
                                                                                                                    bVar8 = null;
                                                                                                                }
                                                                                                                if (bVar8 instanceof c) {
                                                                                                                    cVar5 = (c) bVar8;
                                                                                                                } else {
                                                                                                                    cVar5 = null;
                                                                                                                }
                                                                                                                if (cVar5 != null) {
                                                                                                                    bVar9 = (b) cVar5.get("value");
                                                                                                                } else {
                                                                                                                    bVar9 = null;
                                                                                                                }
                                                                                                                if (rg6.d(o0d.e(bVar9), npa.c(npa.h(bArrM8)))) {
                                                                                                                    jLongValue = lQ.longValue();
                                                                                                                    obj4 = cVar12.get("inclusionProof");
                                                                                                                    if (obj4 instanceof c) {
                                                                                                                        cVar6 = (c) obj4;
                                                                                                                    } else {
                                                                                                                        cVar6 = null;
                                                                                                                    }
                                                                                                                    if (cVar6 != null) {
                                                                                                                        obj5 = cVar6.get("hashes");
                                                                                                                        if (obj5 instanceof a) {
                                                                                                                            aVar2 = (a) obj5;
                                                                                                                        } else {
                                                                                                                            aVar2 = null;
                                                                                                                        }
                                                                                                                        if (aVar2 != null) {
                                                                                                                            arrayList = new ArrayList(kv2.d(aVar2, 10));
                                                                                                                            it = aVar2.a.iterator();
                                                                                                                            while (it.hasNext()) {
                                                                                                                                strE7 = o0d.e((b) it.next());
                                                                                                                                if (strE7 == null) {
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Map map8 = npa.a;
                                                                                                                            obj6 = cVar12.get("inclusionPromise");
                                                                                                                            if (obj6 instanceof c) {
                                                                                                                                cVar7 = (c) obj6;
                                                                                                                            } else {
                                                                                                                                cVar7 = null;
                                                                                                                            }
                                                                                                                            if (cVar7 != null) {
                                                                                                                                bVar10 = (b) cVar7.get("signedEntryTimestamp");
                                                                                                                            } else {
                                                                                                                                bVar10 = null;
                                                                                                                            }
                                                                                                                            strE6 = o0d.e(bVar10);
                                                                                                                            strC2 = npa.c(bArrM6);
                                                                                                                            arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                                                                                                                            size = arrayList.size();
                                                                                                                            while (i < size) {
                                                                                                                                Object obj13 = arrayList.get(i);
                                                                                                                                i++;
                                                                                                                                arrayList2.add(npa.c((byte[]) obj13));
                                                                                                                            }
                                                                                                                            obj7 = cVar6.get("checkpoint");
                                                                                                                            if (obj7 instanceof c) {
                                                                                                                                cVar8 = (c) obj7;
                                                                                                                            } else {
                                                                                                                                cVar8 = null;
                                                                                                                            }
                                                                                                                            if (cVar8 != null) {
                                                                                                                                bVar11 = (b) cVar8.get("envelope");
                                                                                                                            } else {
                                                                                                                                bVar11 = null;
                                                                                                                            }
                                                                                                                            if (npa.l(new lpa(strE2, bArrM3, jLongValue2, jLongValue, strC, strE6, lQ2, lQ3, strC2, arrayList2, o0d.e(bVar11)), eCPublicKeyF) == null) {
                                                                                                                                jpaVar = null;
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } else {
                                                                                        i = 0;
                                                                                    }
                                                                                    eCPublicKey = null;
                                                                                    if (eCPublicKey == null) {
                                                                                        jpaVar = jpaVar2;
                                                                                    } else {
                                                                                        charset = zq1.a;
                                                                                        byte[] bytes13 = strE10.getBytes(charset);
                                                                                        bytes13.getClass();
                                                                                        byte[] bytes14 = ("DSSEv1 " + bytes13.length + " ").getBytes(charset);
                                                                                        bytes14.getClass();
                                                                                        bArrE = x40.E(bytes14, bytes13);
                                                                                        bytes = (" " + bArrM8.length + " ").getBytes(charset);
                                                                                        bytes.getClass();
                                                                                        if (npa.k(eCPublicKey, bArrM, x40.E(x40.E(bArrE, bytes), bArrM8))) {
                                                                                            jpaVar = jpaVar2;
                                                                                        } else {
                                                                                            obj2 = cVar12.get("logId");
                                                                                            if (obj2 instanceof c) {
                                                                                                cVar = (c) obj2;
                                                                                            } else {
                                                                                                cVar = null;
                                                                                            }
                                                                                            if (cVar != null) {
                                                                                                bVar3 = (b) cVar.get("keyId");
                                                                                            } else {
                                                                                                bVar3 = null;
                                                                                            }
                                                                                            strE = o0d.e(bVar3);
                                                                                            jpaVar = jpa.LOG;
                                                                                            if (strE != null) {
                                                                                                strC = npa.c(bArrM2);
                                                                                                str = (String) map3.get(strC);
                                                                                                if (str != null) {
                                                                                                    strP = o0d.p(bArrM3);
                                                                                                    if (strP != null) {
                                                                                                        byte[] bytes15 = strP.getBytes(charset);
                                                                                                        bytes15.getClass();
                                                                                                        bVarG2 = npa.g(bytes15);
                                                                                                    } else {
                                                                                                        bVarG2 = null;
                                                                                                    }
                                                                                                    if (bVarG2 instanceof c) {
                                                                                                        cVar2 = (c) bVarG2;
                                                                                                    } else {
                                                                                                        cVar2 = null;
                                                                                                    }
                                                                                                    if (cVar2 != null) {
                                                                                                        obj3 = cVar2.get("spec");
                                                                                                        if (obj3 instanceof c) {
                                                                                                            cVar3 = (c) obj3;
                                                                                                        } else {
                                                                                                            cVar3 = null;
                                                                                                        }
                                                                                                        if (cVar3 != null) {
                                                                                                            bVar4 = (b) cVar3.get("signatures");
                                                                                                        } else {
                                                                                                            bVar4 = null;
                                                                                                        }
                                                                                                        if (bVar4 instanceof a) {
                                                                                                            aVar = (a) bVar4;
                                                                                                        } else {
                                                                                                            aVar = null;
                                                                                                        }
                                                                                                        if (aVar != null) {
                                                                                                            bVar5 = (b) jv2.P(aVar);
                                                                                                        } else {
                                                                                                            bVar5 = null;
                                                                                                        }
                                                                                                        if (bVar5 instanceof c) {
                                                                                                            cVar4 = (c) bVar5;
                                                                                                        } else {
                                                                                                            cVar4 = null;
                                                                                                        }
                                                                                                        if (cVar4 != null) {
                                                                                                            bVar6 = (b) cVar4.get("signature");
                                                                                                        } else {
                                                                                                            bVar6 = null;
                                                                                                        }
                                                                                                        strE3 = o0d.e(bVar6);
                                                                                                        if (strE3 != null) {
                                                                                                            bArrM4 = o0d.m(strE3);
                                                                                                        } else {
                                                                                                            bArrM4 = null;
                                                                                                        }
                                                                                                        if (cVar4 != null) {
                                                                                                            bVar7 = (b) cVar4.get("verifier");
                                                                                                        } else {
                                                                                                            bVar7 = null;
                                                                                                        }
                                                                                                        strE4 = o0d.e(bVar7);
                                                                                                        if (strE4 != null) {
                                                                                                            bArrM5 = o0d.m(strE4);
                                                                                                        } else {
                                                                                                            bArrM5 = null;
                                                                                                        }
                                                                                                        if (bArrM5 != null) {
                                                                                                            bArrC3 = o0d.c(new String(bArrM5, charset));
                                                                                                        } else {
                                                                                                            bArrC3 = null;
                                                                                                        }
                                                                                                        if (rg6.d(o0d.e((b) cVar2.get("kind")), "dsse")) {
                                                                                                            if (cVar3 != null) {
                                                                                                                bVar8 = (b) cVar3.get("payloadHash");
                                                                                                            } else {
                                                                                                                bVar8 = null;
                                                                                                            }
                                                                                                            if (bVar8 instanceof c) {
                                                                                                                cVar5 = (c) bVar8;
                                                                                                            } else {
                                                                                                                cVar5 = null;
                                                                                                            }
                                                                                                            if (cVar5 != null) {
                                                                                                                bVar9 = (b) cVar5.get("value");
                                                                                                            } else {
                                                                                                                bVar9 = null;
                                                                                                            }
                                                                                                            if (rg6.d(o0d.e(bVar9), npa.c(npa.h(bArrM8)))) {
                                                                                                                jLongValue = lQ.longValue();
                                                                                                                obj4 = cVar12.get("inclusionProof");
                                                                                                                if (obj4 instanceof c) {
                                                                                                                    cVar6 = (c) obj4;
                                                                                                                } else {
                                                                                                                    cVar6 = null;
                                                                                                                }
                                                                                                                if (cVar6 != null) {
                                                                                                                    obj5 = cVar6.get("hashes");
                                                                                                                    if (obj5 instanceof a) {
                                                                                                                        aVar2 = (a) obj5;
                                                                                                                    } else {
                                                                                                                        aVar2 = null;
                                                                                                                    }
                                                                                                                    if (aVar2 != null) {
                                                                                                                        arrayList = new ArrayList(kv2.d(aVar2, 10));
                                                                                                                        it = aVar2.a.iterator();
                                                                                                                        while (it.hasNext()) {
                                                                                                                            strE7 = o0d.e((b) it.next());
                                                                                                                            if (strE7 == null) {
                                                                                                                            }
                                                                                                                        }
                                                                                                                        Map map9 = npa.a;
                                                                                                                        obj6 = cVar12.get("inclusionPromise");
                                                                                                                        if (obj6 instanceof c) {
                                                                                                                            cVar7 = (c) obj6;
                                                                                                                        } else {
                                                                                                                            cVar7 = null;
                                                                                                                        }
                                                                                                                        if (cVar7 != null) {
                                                                                                                            bVar10 = (b) cVar7.get("signedEntryTimestamp");
                                                                                                                        } else {
                                                                                                                            bVar10 = null;
                                                                                                                        }
                                                                                                                        strE6 = o0d.e(bVar10);
                                                                                                                        strC2 = npa.c(bArrM6);
                                                                                                                        arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                                                                                                                        size = arrayList.size();
                                                                                                                        while (i < size) {
                                                                                                                            Object obj14 = arrayList.get(i);
                                                                                                                            i++;
                                                                                                                            arrayList2.add(npa.c((byte[]) obj14));
                                                                                                                        }
                                                                                                                        obj7 = cVar6.get("checkpoint");
                                                                                                                        if (obj7 instanceof c) {
                                                                                                                            cVar8 = (c) obj7;
                                                                                                                        } else {
                                                                                                                            cVar8 = null;
                                                                                                                        }
                                                                                                                        if (cVar8 != null) {
                                                                                                                            bVar11 = (b) cVar8.get("envelope");
                                                                                                                        } else {
                                                                                                                            bVar11 = null;
                                                                                                                        }
                                                                                                                        if (npa.l(new lpa(strE2, bArrM3, jLongValue2, jLongValue, strC, strE6, lQ2, lQ3, strC2, arrayList2, o0d.e(bVar11)), eCPublicKeyF) == null) {
                                                                                                                            jpaVar = null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    jpaVar = jpaVar2;
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        jpaVar = jpaVar5;
                                                                    }
                                                                } catch (Exception unused) {
                                                                }
                                                            }
                                                        } else {
                                                            Iterator it2 = listN.iterator();
                                                            while (true) {
                                                                if (it2.hasNext()) {
                                                                    X509Certificate x509Certificate = (X509Certificate) it2.next();
                                                                    int i14 = i7;
                                                                    if (!date.before(x509Certificate.getNotBefore()) && !date.after(x509Certificate.getNotAfter())) {
                                                                        i7 = i14;
                                                                    }
                                                                } else {
                                                                    int i15 = i7;
                                                                    if (x509CertificateB2.getBasicConstraints() >= 0) {
                                                                    }
                                                                }
                                                                jpaVar = jpaVar5;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    jpaVar = jpaVar5;
                                                }
                                            }
                                        }
                                        jpaVar = jpaVar4;
                                    }
                                } else {
                                    jpaVar = jpaVar4;
                                }
                            }
                        } else {
                            jpaVar = jpaVar4;
                        }
                    }
                } else {
                    jpaVar = jpaVar3;
                }
                return jpaVar != null ? new hpa("provenance ".concat(jpaVar.a)) : gpa.a;
        }
    }
}
