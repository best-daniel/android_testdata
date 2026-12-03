package defpackage;

import android.util.Log;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.NoSuchAlgorithmException;
import java.security.ProviderException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gf implements qd {
    public final /* synthetic */ int a;
    public final Object b;

    public gf(byte[] bArr, int i) throws GeneralSecurityException {
        this.a = i;
        switch (i) {
            case 2:
                this.b = new o96(bArr, 0);
                return;
            case 3:
                this.b = new o96(bArr, 1);
                return;
            default:
                if (ksb.c(2)) {
                    this.b = new m96(bArr);
                    return;
                } else {
                    s16.m("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
                    throw null;
                }
        }
    }

    @Override // defpackage.qd
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                byte[] bArrA = kl9.a(12);
                m96 m96Var = (m96) obj;
                if (bArrA.length != 12) {
                    s16.m("iv is wrong size");
                    return null;
                }
                if (bArr.length > 2147483619) {
                    s16.m("plaintext too long");
                    return null;
                }
                byte[] bArr3 = new byte[bArr.length + 28];
                System.arraycopy(bArrA, 0, bArr3, 0, 12);
                AlgorithmParameterSpec algorithmParameterSpecA = m96.a(bArrA);
                ne neVar = m96.b;
                ((Cipher) neVar.get()).init(1, m96Var.a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) neVar.get()).updateAAD(bArr2);
                }
                int iDoFinal = ((Cipher) neVar.get()).doFinal(bArr, 0, bArr.length, bArr3, 12);
                if (iDoFinal == bArr.length + 16) {
                    return bArr3;
                }
                throw new GeneralSecurityException(qq6.f(iDoFinal - bArr.length, "encryption failed; GCM tag must be 16 bytes, but got only ", " bytes"));
            case 1:
                try {
                    return d(bArr, bArr2);
                } catch (GeneralSecurityException | ProviderException e) {
                    Log.w("gf", "encountered a potentially transient KeyStore error, will wait and retry", e);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return d(bArr, bArr2);
                }
            case 2:
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 28);
                byte[] bArrA2 = kl9.a(12);
                byteBufferAllocate.put(bArrA2);
                ((o96) obj).i(byteBufferAllocate, bArrA2, bArr, bArr2);
                return byteBufferAllocate.array();
            default:
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArr.length + 40);
                byte[] bArrA3 = kl9.a(24);
                byteBufferAllocate2.put(bArrA3);
                ((o96) obj).i(byteBufferAllocate2, bArrA3, bArr, bArr2);
                return byteBufferAllocate2.array();
        }
    }

    @Override // defpackage.qd
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                byte[] bArrCopyOf = Arrays.copyOf(bArr, 12);
                m96 m96Var = (m96) obj;
                if (bArrCopyOf.length != 12) {
                    s16.m("iv is wrong size");
                    return null;
                }
                if (bArr.length < 28) {
                    s16.m("ciphertext too short");
                    return null;
                }
                if (!ByteBuffer.wrap(bArrCopyOf).equals(ByteBuffer.wrap(bArr, 0, 12))) {
                    s16.m("iv does not match prepended iv");
                    return null;
                }
                AlgorithmParameterSpec algorithmParameterSpecA = m96.a(bArrCopyOf);
                ne neVar = m96.b;
                ((Cipher) neVar.get()).init(2, m96Var.a, algorithmParameterSpecA);
                if (bArr2 != null && bArr2.length != 0) {
                    ((Cipher) neVar.get()).updateAAD(bArr2);
                }
                return ((Cipher) neVar.get()).doFinal(bArr, 12, bArr.length - 12);
            case 1:
                if (bArr.length < 28) {
                    s16.m("ciphertext too short");
                    return null;
                }
                try {
                    return c(bArr, bArr2);
                } catch (AEADBadTagException e) {
                    throw e;
                } catch (GeneralSecurityException | ProviderException e2) {
                    Log.w("gf", "encountered a potentially transient KeyStore error, will wait and retry", e2);
                    try {
                        Thread.sleep((int) (Math.random() * 100.0d));
                        break;
                    } catch (InterruptedException unused) {
                    }
                    return c(bArr, bArr2);
                }
            case 2:
                if (bArr.length < 28) {
                    s16.m("ciphertext too short");
                    return null;
                }
                return ((o96) obj).h(ByteBuffer.wrap(bArr, 12, bArr.length - 12), Arrays.copyOf(bArr, 12), bArr2);
            default:
                if (bArr.length < 40) {
                    s16.m("ciphertext too short");
                    return null;
                }
                return ((o96) obj).h(ByteBuffer.wrap(bArr, 24, bArr.length - 24), Arrays.copyOf(bArr, 24), bArr2);
        }
    }

    public byte[] c(byte[] bArr, byte[] bArr2) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, (SecretKey) this.b, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    public byte[] d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            s16.m("plaintext too long");
            return null;
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, (SecretKey) this.b);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }

    public gf(String str, KeyStore keyStore) throws InvalidKeyException {
        this.a = 1;
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.b = secretKey;
        if (secretKey == null) {
            throw new InvalidKeyException("Keystore cannot load the key with ID: ".concat(str));
        }
    }
}
