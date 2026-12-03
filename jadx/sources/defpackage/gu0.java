package defpackage;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import com.pickle.client.secure.SecureBridgeError;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gu0 implements l08 {
    public Context a;

    public /* synthetic */ gu0(Context context, boolean z) {
        this.a = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0071, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 34) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int f(androidx.media3.common.b r5) {
        /*
            java.lang.String r0 = r5.p
            r1 = 0
            if (r0 == 0) goto L7d
            boolean r0 = defpackage.vy7.i(r0)
            if (r0 != 0) goto Ld
            goto L7d
        Ld:
            java.lang.String r5 = r5.p
            r5.getClass()
            int r0 = r5.hashCode()
            r2 = 4
            r3 = 1
            r4 = -1
            switch(r0) {
                case -1487656890: goto L5f;
                case -1487464693: goto L54;
                case -1487464690: goto L49;
                case -1487394660: goto L3e;
                case -1487018032: goto L33;
                case -879272239: goto L28;
                case -879258763: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L69
        L1d:
            java.lang.String r0 = "image/png"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L26
            goto L69
        L26:
            r4 = 6
            goto L69
        L28:
            java.lang.String r0 = "image/bmp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L31
            goto L69
        L31:
            r4 = 5
            goto L69
        L33:
            java.lang.String r0 = "image/webp"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L3c
            goto L69
        L3c:
            r4 = r2
            goto L69
        L3e:
            java.lang.String r0 = "image/jpeg"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L47
            goto L69
        L47:
            r4 = 3
            goto L69
        L49:
            java.lang.String r0 = "image/heif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L52
            goto L69
        L52:
            r4 = 2
            goto L69
        L54:
            java.lang.String r0 = "image/heic"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L5d
            goto L69
        L5d:
            r4 = r3
            goto L69
        L5f:
            java.lang.String r0 = "image/avif"
            boolean r5 = r5.equals(r0)
            if (r5 != 0) goto L68
            goto L69
        L68:
            r4 = r1
        L69:
            switch(r4) {
                case 0: goto L6d;
                case 1: goto L73;
                case 2: goto L73;
                case 3: goto L73;
                case 4: goto L73;
                case 5: goto L73;
                case 6: goto L73;
                default: goto L6c;
            }
        L6c:
            goto L78
        L6d:
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            if (r5 < r0) goto L78
        L73:
            int r5 = defpackage.dq0.a(r2, r1, r1, r1)
            return r5
        L78:
            int r5 = defpackage.dq0.a(r3, r1, r1, r1)
            return r5
        L7d:
            int r5 = defpackage.dq0.a(r1, r1, r1, r1)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gu0.f(androidx.media3.common.b):int");
    }

    public static boolean g(c cVar) {
        Object obj = cVar.get("sync_pending");
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar == null) {
            return false;
        }
        InlineClassDescriptor inlineClassDescriptor = tn6.a;
        return rg6.d(kob.b(dVar.a()), Boolean.TRUE);
    }

    public static String i(c cVar, String str) {
        Object obj = cVar.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                if (dVar instanceof JsonNull) {
                    return null;
                }
                return dVar.a();
            }
        }
        return null;
    }

    public static SecretKey j() throws NoSuchAlgorithmException, UnrecoverableKeyException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
        keyStore.load(null);
        Key key = keyStore.getKey("pickle.secure.wrap", null);
        SecretKey secretKey = key instanceof SecretKey ? (SecretKey) key : null;
        if (secretKey != null) {
            return secretKey;
        }
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder("pickle.secure.wrap", 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").setKeySize(256).build());
        SecretKey secretKeyGenerateKey = keyGenerator.generateKey();
        secretKeyGenerateKey.getClass();
        return secretKeyGenerateKey;
    }

    public jo3 a() {
        Context context = this.a;
        if (context == null) {
            throw new IllegalStateException(Context.class.getCanonicalName() + " must be set");
        }
        jo3 jo3Var = new jo3();
        jo3Var.a = z94.a(i0f.a);
        vz9 vz9Var = new vz9(context, 29);
        jo3Var.b = vz9Var;
        jo3Var.c = z94.a(new b85(27, vz9Var, new pm7(vz9Var)));
        vz9 vz9Var2 = jo3Var.b;
        jo3Var.d = new r26(vz9Var2, 21);
        af9 af9VarA = z94.a(new zw9(1, jo3Var.d, z94.a(new uf5(vz9Var2))));
        jo3Var.e = af9VarA;
        um6 um6Var = new um6(9);
        vz9 vz9Var3 = jo3Var.b;
        yaa yaaVar = new yaa(0, vz9Var3, af9VarA, um6Var);
        af9 af9Var = jo3Var.a;
        af9 af9Var2 = jo3Var.c;
        jo3Var.f = z94.a(new yaa(16, new v7(af9Var, af9Var2, yaaVar, af9VarA, af9VarA, 9), new x23(vz9Var3, af9Var2, af9VarA, yaaVar, af9Var, af9VarA, af9VarA), new pvc(af9Var, af9VarA, yaaVar, af9VarA, 4)));
        return jo3Var;
    }

    public boolean b(ooa ooaVar) throws SecureBridgeError {
        ooaVar.getClass();
        File fileC = c(ooaVar);
        if (!fileC.isFile()) {
            return false;
        }
        if (fileC.delete()) {
            return true;
        }
        g8a.m("keychain_io", "sealed item undeletable");
        return false;
    }

    public File c(ooa ooaVar) {
        byte[] bytes = (ooaVar.a + "\n" + ooaVar.b + "\n" + ooaVar.c).getBytes(zq1.a);
        bytes.getClass();
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bytes);
        File fileD = d();
        bArrDigest.getClass();
        return new File(fileD, x40.C(bArrDigest, "", new foa(2), 30));
    }

    public File d() {
        return new File(this.a.getFilesDir(), "secure-items");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [byte[], java.lang.Cloneable, java.lang.Object] */
    public m30 e(ooa ooaVar) throws SecureBridgeError {
        ooaVar.getClass();
        File fileC = c(ooaVar);
        if (!fileC.isFile()) {
            return null;
        }
        try {
            c cVarG = tn6.g(ym6.d.e(sz4.l(fileC, zq1.a)));
            String strI = i(cVarG, "iv");
            String str = "";
            if (strI == null) {
                strI = "";
            }
            byte[] bArrH = xse.h(strI);
            if (bArrH == null) {
                throw new IllegalStateException("iv");
            }
            String strI2 = i(cVarG, "ct");
            if (strI2 != null) {
                str = strI2;
            }
            byte[] bArrH2 = xse.h(str);
            if (bArrH2 == null) {
                throw new IllegalStateException("ct");
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, j(), new GCMParameterSpec(128, bArrH));
            ?? DoFinal = cipher.doFinal(bArrH2);
            DoFinal.getClass();
            String strI3 = i(cVarG, "accessible");
            if (strI3 == null) {
                strI3 = "after_first_unlock";
            }
            return new m30((Cloneable) DoFinal, strI3, i(cVarG, "access_control"), g(cVarG), 13);
        } catch (Exception unused) {
            g8a.m("keychain_keystore", "sealed item unreadable");
            return null;
        }
    }

    public ArrayList h() {
        File[] fileArrListFiles = d().listFiles();
        int i = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (file.isFile()) {
                String name = file.getName();
                name.getClass();
                if (!zob.k(name, ".tmp", false)) {
                    arrayList.add(file);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            File file2 = (File) obj;
            ooa ooaVar = null;
            try {
                xm6 xm6Var = ym6.d;
                file2.getClass();
                c cVarG = tn6.g(xm6Var.e(sz4.l(file2, zq1.a)));
                String strI = i(cVarG, "service");
                String strI2 = i(cVarG, "account");
                if (g(cVarG) && strI != null && strI2 != null) {
                    ooaVar = new ooa(strI, strI2, true);
                }
            } catch (Exception unused) {
            }
            if (ooaVar != null) {
                arrayList2.add(ooaVar);
            }
        }
        return arrayList2;
    }

    public void k(ooa ooaVar, m30 m30Var) throws SecureBridgeError {
        Object objC;
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, j());
            byte[] bArrDoFinal = cipher.doFinal((byte[]) m30Var.c);
            lr8 lr8Var = new lr8("v", tn6.b(1));
            lr8 lr8Var2 = new lr8("service", tn6.c(ooaVar.a));
            lr8 lr8Var3 = new lr8("account", tn6.c(ooaVar.b));
            byte[] iv = cipher.getIV();
            iv.getClass();
            String strEncodeToString = Base64.getUrlEncoder().withoutPadding().encodeToString(iv);
            strEncodeToString.getClass();
            lr8 lr8Var4 = new lr8("iv", tn6.c(strEncodeToString));
            bArrDoFinal.getClass();
            String strEncodeToString2 = Base64.getUrlEncoder().withoutPadding().encodeToString(bArrDoFinal);
            strEncodeToString2.getClass();
            lr8 lr8Var5 = new lr8("ct", tn6.c(strEncodeToString2));
            lr8 lr8Var6 = new lr8("accessible", tn6.c((String) m30Var.d));
            String str = (String) m30Var.e;
            if (str == null || (objC = tn6.c(str)) == null) {
                objC = JsonNull.INSTANCE;
            }
            c cVar = new c(jq7.g(lr8Var, lr8Var2, lr8Var3, lr8Var4, lr8Var5, lr8Var6, new lr8("access_control", objC), new lr8("sync_pending", tn6.a(Boolean.valueOf(m30Var.b)))));
            d().mkdirs();
            File fileC = c(ooaVar);
            File file = new File(d(), fileC.getName() + ".tmp");
            String strD = ym6.d.d(b.Companion.serializer(), cVar);
            Charset charset = zq1.a;
            charset.getClass();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                sz4.p(fileOutputStream, strD, charset);
                fileOutputStream.close();
                if (file.renameTo(fileC)) {
                    return;
                }
                fileC.delete();
                if (!file.renameTo(fileC)) {
                    throw new IllegalStateException("rename");
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fcf.e(fileOutputStream, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            g8a.m("keychain_io", "sealed item unwritable");
        }
    }

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        return new dv7(this.a, 1);
    }
}
