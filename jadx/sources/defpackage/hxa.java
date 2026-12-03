package defpackage;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.hardware.camera2.CameraCharacteristics;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.os.Handler;
import android.util.Base64;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.j;
import androidx.fragment.app.k;
import androidx.media3.common.b;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.pickle.client.app.PickleApplication;
import io.jsonwebtoken.JwtParser;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hxa implements gk0, igb, li1, a84, yr2 {
    public static int X;
    public static hxa f;
    public static final byte[] g = new byte[0];
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public hxa(o36 o36Var, Size size, CameraCharacteristics cameraCharacteristics, boolean z) {
        int iIntValue;
        nd3 nd3Var;
        jc1 jc1Var;
        ey7 ey7Var;
        jc1 jc1VarA;
        m46 m46Var;
        int i;
        ey7 ey7Var2;
        this.a = 26;
        abf.b();
        this.b = o36Var;
        th1 th1Var = (th1) o36Var.a(elc.d0, null);
        if (th1Var == null) {
            lb8.v((String) o36Var.a(mzb.U, o36Var.toString()), "Implementation is missing option unpacker for ");
            throw null;
        }
        rbc rbcVar = new rbc();
        th1Var.a(o36Var, rbcVar);
        this.c = rbcVar.i();
        final x7a x7aVar = new x7a();
        x7aVar.a = null;
        x7aVar.f = null;
        this.d = x7aVar;
        Executor executor = (Executor) o36Var.a(gh6.O, f80.a());
        Objects.requireNonNull(executor);
        final id0 id0Var = new id0(executor, cameraCharacteristics);
        ArrayList arrayList = new ArrayList();
        if (((Integer) o36Var.a(w36.C, 0)).intValue() != 0) {
            arrayList.add(32);
            arrayList.add(256);
        } else {
            Integer num = (Integer) o36Var.a(o36.e, null);
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer num2 = (Integer) o36Var.a(w36.B, null);
                iIntValue = (num2 == null || num2.intValue() != 4101) ? (num2 == null || num2.intValue() != 32) ? 256 : 32 : 4101;
            }
            arrayList.add(Integer.valueOf(iIntValue));
        }
        int iO = o36Var.o();
        if (o36Var.a(o36.g, null) != null) {
            lb8.a();
            throw null;
        }
        wi4 wi4Var = new wi4();
        wi4 wi4Var2 = new wi4();
        xh0 xh0Var = new xh0(size, iO, arrayList, z, wi4Var, wi4Var2);
        this.e = xh0Var;
        final int i2 = 1;
        frf.e("CaptureNode does not support recreation yet.", ((xh0) x7aVar.e) == null && ((q34) x7aVar.b) == null);
        x7aVar.e = xh0Var;
        kc1 kc1Var = new kc1(x7aVar, i2);
        boolean z2 = arrayList.size() > 1;
        jc1 jc1VarA2 = null;
        final int i3 = 2;
        if (z) {
            n08 n08Var = new n08(fte.b(size.getWidth(), size.getHeight(), iO, 4), 6);
            x7aVar.f = n08Var;
            nd3Var = new nd3() { // from class: cj1
                @Override // defpackage.nd3
                public final void accept(Object obj) {
                    int i4 = i2;
                    x7a x7aVar2 = x7aVar;
                    switch (i4) {
                        case 0:
                            x7aVar2.P((ta9) obj);
                            break;
                        case 1:
                            ta9 ta9Var = (ta9) obj;
                            x7aVar2.P(ta9Var);
                            n08 n08Var2 = (n08) x7aVar2.f;
                            frf.e("Pending request should be null", ((ta9) n08Var2.c) == null);
                            n08Var2.c = ta9Var;
                            break;
                        default:
                            x7aVar2.a0((ck0) obj);
                            break;
                    }
                }
            };
            jc1Var = null;
            ey7Var = null;
            jc1VarA = kc1Var;
            m46Var = n08Var;
        } else {
            if (z2) {
                i = 0;
                ey7 ey7Var3 = new ey7(size.getWidth(), size.getHeight(), 256, 4);
                jc1 jc1VarA3 = r0f.a(kc1Var, ey7Var3.b);
                ey7Var = new ey7(size.getWidth(), size.getHeight(), 32, 4);
                jc1VarA2 = r0f.a(kc1Var, ey7Var.b);
                jc1VarA = jc1VarA3;
                ey7Var2 = ey7Var3;
            } else {
                i = 0;
                ey7 ey7Var4 = new ey7(size.getWidth(), size.getHeight(), iO, 4);
                jc1VarA = r0f.a(kc1Var, ey7Var4.b);
                ey7Var = null;
                ey7Var2 = ey7Var4;
            }
            final int i4 = i;
            nd3Var = new nd3() { // from class: cj1
                @Override // defpackage.nd3
                public final void accept(Object obj) {
                    int i5 = i4;
                    x7a x7aVar2 = x7aVar;
                    switch (i5) {
                        case 0:
                            x7aVar2.P((ta9) obj);
                            break;
                        case 1:
                            ta9 ta9Var = (ta9) obj;
                            x7aVar2.P(ta9Var);
                            n08 n08Var2 = (n08) x7aVar2.f;
                            frf.e("Pending request should be null", ((ta9) n08Var2.c) == null);
                            n08Var2.c = ta9Var;
                            break;
                        default:
                            x7aVar2.a0((ck0) obj);
                            break;
                    }
                }
            };
            jc1Var = jc1VarA2;
            m46Var = ey7Var2;
        }
        xh0Var.a = jc1VarA;
        if (z2 && jc1Var != null) {
            xh0Var.b = jc1Var;
        }
        Surface surface = m46Var.getSurface();
        Objects.requireNonNull(surface);
        frf.e("The surface is already set.", xh0Var.c == null);
        xh0Var.c = new q56(surface, size, iO);
        x7aVar.b = new q34(m46Var);
        int i5 = 8;
        m46Var.r(new gh3(x7aVar, i5), pn7.e());
        if (z2 && ey7Var != null) {
            Surface surface2 = ey7Var.getSurface();
            frf.e("The secondary surface is already set.", xh0Var.d == null);
            xh0Var.d = new q56(surface2, size, iO);
            x7aVar.c = new q34(ey7Var);
            ey7Var.r(new gh3(x7aVar, i5), pn7.e());
        }
        wi4Var.b = nd3Var;
        wi4Var2.b = new nd3() { // from class: cj1
            @Override // defpackage.nd3
            public final void accept(Object obj) {
                int i6 = i3;
                x7a x7aVar2 = x7aVar;
                switch (i6) {
                    case 0:
                        x7aVar2.P((ta9) obj);
                        break;
                    case 1:
                        ta9 ta9Var = (ta9) obj;
                        x7aVar2.P(ta9Var);
                        n08 n08Var2 = (n08) x7aVar2.f;
                        frf.e("Pending request should be null", ((ta9) n08Var2.c) == null);
                        n08Var2.c = ta9Var;
                        break;
                    default:
                        x7aVar2.a0((ck0) obj);
                        break;
                }
            }
        };
        wi4 wi4Var3 = new wi4();
        wi4 wi4Var4 = new wi4();
        lj0 lj0Var = new lj0(wi4Var3, wi4Var4, iO, arrayList);
        x7aVar.d = lj0Var;
        id0Var.c = lj0Var;
        final int i6 = 0;
        wi4Var3.b = new nd3() { // from class: qa9
            @Override // defpackage.nd3
            public final void accept(Object obj) throws Exception {
                int i7 = i6;
                id0 id0Var2 = id0Var;
                mj0 mj0Var = (mj0) obj;
                switch (i7) {
                    case 0:
                        if (!mj0Var.a.g.g) {
                            ((Executor) id0Var2.b).execute(new ra9(id0Var2, mj0Var, 1));
                        } else {
                            mj0Var.b.close();
                        }
                        break;
                    default:
                        if (!mj0Var.a.g.g) {
                            ((Executor) id0Var2.b).execute(new ra9(id0Var2, mj0Var, 0));
                        } else {
                            s9f.r("ProcessingNode", "The postview image is closed due to request aborted");
                            mj0Var.b.close();
                        }
                        break;
                }
            }
        };
        final int i7 = 1;
        wi4Var4.b = new nd3() { // from class: qa9
            @Override // defpackage.nd3
            public final void accept(Object obj) throws Exception {
                int i8 = i7;
                id0 id0Var2 = id0Var;
                mj0 mj0Var = (mj0) obj;
                switch (i8) {
                    case 0:
                        if (!mj0Var.a.g.g) {
                            ((Executor) id0Var2.b).execute(new ra9(id0Var2, mj0Var, 1));
                        } else {
                            mj0Var.b.close();
                        }
                        break;
                    default:
                        if (!mj0Var.a.g.g) {
                            ((Executor) id0Var2.b).execute(new ra9(id0Var2, mj0Var, 0));
                        } else {
                            s9f.r("ProcessingNode", "The postview image is closed due to request aborted");
                            mj0Var.b.close();
                        }
                        break;
                }
            }
        };
        id0Var.d = new ir6(6);
        id0Var.e = new d26((ui9) id0Var.k);
        int i8 = 0;
        id0Var.g = new sm6(i8);
        id0Var.f = new pt2(15);
        id0Var.h = new vm6(i8);
        id0Var.j = new ike(28);
        if (iO == 35 || id0Var.a) {
            id0Var.i = new um6(0);
        }
    }

    public static boolean B(Character ch) {
        if (ch == null) {
            return false;
        }
        char cCharValue = ch.charValue();
        if (4352 <= cCharValue && cCharValue < 4608) {
            return true;
        }
        if (11904 <= cCharValue && cCharValue < 12288) {
            return true;
        }
        if (12288 <= cCharValue && cCharValue < 40960) {
            return true;
        }
        if (43360 <= cCharValue && cCharValue < 43392) {
            return true;
        }
        if (44032 <= cCharValue && cCharValue < 55296) {
            return true;
        }
        if (63744 <= cCharValue && cCharValue < 64256) {
            return true;
        }
        if (65040 <= cCharValue && cCharValue < 65056) {
            return true;
        }
        if (65072 > cCharValue || cCharValue >= 65104) {
            return 65280 <= cCharValue && cCharValue < 65520;
        }
        return true;
    }

    public static boolean C(Character ch) {
        if (ch == null || B(ch)) {
            return false;
        }
        byte type = (byte) Character.getType(ch.charValue());
        return type == 23 || type == 20 || type == 21 || type == 22 || type == 29 || type == 30 || type == 24 || type == 25 || type == 26 || type == 27 || type == 28;
    }

    public static boolean D(Character ch) {
        return ch == null || g5f.d(ch.charValue());
    }

    public static String i(String str) {
        byte[] bArrDecode = Base64.decode(str, 0);
        bArrDecode.getClass();
        String str2 = new String(bArrDecode, zq1.a);
        try {
            char[] cArr = {'c', 'o', 'm', JwtParser.SEPARATOR_CHAR, 'k', 'a', 'k', 'a', 'o', JwtParser.SEPARATOR_CHAR, 'a', 'p', 'i'};
            char[] charArray = str2.toCharArray();
            charArray.getClass();
            int length = charArray.length;
            char[] cArr2 = new char[length];
            for (int i = 0; i < length; i++) {
                cArr2[i] = (char) (charArray[i] ^ cArr[i % 13]);
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static synchronized hxa y() {
        hxa hxaVar;
        hxaVar = f;
        if (hxaVar == null) {
            hxaVar = new hxa(0);
            f = hxaVar;
        }
        return hxaVar;
    }

    public boolean A(Context context) {
        Boolean boolValueOf = (Boolean) this.c;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0);
            this.c = boolValueOf;
        }
        if (!boolValueOf.booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.WAKE_LOCK this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.c).booleanValue();
    }

    public void E(k kVar) {
        Fragment fragment = kVar.c;
        String str = fragment.e;
        HashMap map = (HashMap) this.c;
        if (map.get(str) != null) {
            return;
        }
        map.put(fragment.e, kVar);
        if (j.I(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + fragment);
        }
    }

    public void F(k kVar) {
        Fragment fragment = kVar.c;
        if (fragment.O1) {
            ((q85) this.e).c(fragment);
        }
        if (((k) ((HashMap) this.c).put(fragment.e, null)) != null && j.I(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + fragment);
        }
    }

    public void G() {
        if (!((ix3) this.e).w) {
            ((dqc) this.d).f(new bx3((ix3) this.e, 3), true);
        } else {
            ((Executor) this.b).execute(new hw3((gqc) this.c, 2));
            mq3.a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public Object H(kf3 kf3Var) {
        l60 l60Var;
        w10 w10Var;
        oz8 oz8Var;
        eu1 eu1Var;
        mz9 mz9Var;
        r20 r20Var;
        Object objG;
        mz9 mz9Var2;
        w10 w10Var2;
        r20 r20Var2;
        w10 w10Var3;
        mz9 mz9Var3;
        v1b v1bVar;
        PickleApplication pickleApplication = (PickleApplication) this.b;
        if (kf3Var instanceof l60) {
            l60Var = (l60) kf3Var;
            int i = l60Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                l60Var.g = i - Integer.MIN_VALUE;
            } else {
                l60Var = new l60(this, kf3Var);
            }
        } else {
            l60Var = new l60(this, kf3Var);
        }
        l60 l60Var2 = l60Var;
        Object objAwait = l60Var2.e;
        int i2 = l60Var2.g;
        iic iicVar = iic.a;
        zh3 zh3Var = zh3.a;
        if (i2 == 0) {
            mwc.g(objAwait);
            l60Var2.g = 1;
            objAwait = ((wx3) pickleApplication.c.getValue()).await(l60Var2);
            if (objAwait != zh3Var) {
            }
            return zh3Var;
        }
        if (i2 == 1) {
            mwc.g(objAwait);
        } else {
            if (i2 == 2) {
                w10Var = l60Var2.b;
                oz8Var = l60Var2.a;
                mwc.g(objAwait);
                m30 m30Var = ((k20) objAwait).b;
                Configuration configuration = pickleApplication.getResources().getConfiguration();
                configuration.getClass();
                m30Var.b = (configuration.uiMode & 48) == 32;
                m30Var.i();
                oz8Var.b.r();
                mz9Var = oz8Var.b;
                r20Var = w10Var.v;
                if (((Boolean) r20Var.i.a.getValue()).booleanValue()) {
                    w10Var3 = w10Var;
                    mz9Var3 = mz9Var;
                    v1bVar = null;
                    if (v1bVar != null || ((Boolean) r20Var.i.a.getValue()).booleanValue()) {
                        pickleApplication.startActivity(n().addFlags(268435456));
                        ((b1) this.c).invoke();
                        return iicVar;
                    }
                    ((tbb) ((y68) this.d)).setValue(new e70(w10Var3, v1bVar));
                    pn pnVar = new pn(v1bVar.d, mz9Var3, this, w10Var3, null, 3);
                    l60Var2.a = null;
                    l60Var2.b = null;
                    l60Var2.c = null;
                    l60Var2.d = null;
                    l60Var2.g = 4;
                    if (qkf.d(pnVar, l60Var2) != zh3Var) {
                        return iicVar;
                    }
                } else {
                    l60Var2.a = null;
                    l60Var2.b = w10Var;
                    l60Var2.c = mz9Var;
                    l60Var2.d = r20Var;
                    l60Var2.g = 3;
                    objG = sbf.g(15000L, new k60(mz9Var, null), l60Var2);
                    if (objG != zh3Var) {
                        mz9Var2 = mz9Var;
                        objAwait = objG;
                        w10Var2 = w10Var;
                        r20Var2 = r20Var;
                    }
                }
                return zh3Var;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    mwc.g(objAwait);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r20Var2 = l60Var2.d;
            mz9Var2 = l60Var2.c;
            w10Var2 = l60Var2.b;
            mwc.g(objAwait);
        }
        v1bVar = (v1b) objAwait;
        w10 w10Var4 = w10Var2;
        r20Var = r20Var2;
        mz9Var3 = mz9Var2;
        w10Var3 = w10Var4;
        if (v1bVar != null) {
        }
        pickleApplication.startActivity(n().addFlags(268435456));
        ((b1) this.c).invoke();
        return iicVar;
        oz8 oz8Var2 = (oz8) objAwait;
        w10Var = oz8Var2.a;
        this.e = w10Var;
        if (!w10Var.s1) {
            w10Var.s1 = true;
            if (w10Var.r1 && (eu1Var = w10Var.t1) != null) {
                eu1Var.invoke(Boolean.TRUE);
            }
        }
        l60Var2.a = oz8Var2;
        l60Var2.b = w10Var;
        l60Var2.g = 2;
        Object objC = pickleApplication.c(l60Var2);
        if (objC != zh3Var) {
            oz8Var = oz8Var2;
            objAwait = objC;
            m30 m30Var2 = ((k20) objAwait).b;
            Configuration configuration2 = pickleApplication.getResources().getConfiguration();
            configuration2.getClass();
            m30Var2.b = (configuration2.uiMode & 48) == 32;
            m30Var2.i();
            oz8Var.b.r();
            mz9Var = oz8Var.b;
            r20Var = w10Var.v;
            if (((Boolean) r20Var.i.a.getValue()).booleanValue()) {
                w10Var3 = w10Var;
                mz9Var3 = mz9Var;
                v1bVar = null;
                if (v1bVar != null) {
                }
                pickleApplication.startActivity(n().addFlags(268435456));
                ((b1) this.c).invoke();
                return iicVar;
            }
            l60Var2.a = null;
            l60Var2.b = w10Var;
            l60Var2.c = mz9Var;
            l60Var2.d = r20Var;
            l60Var2.g = 3;
            objG = sbf.g(15000L, new k60(mz9Var, null), l60Var2);
            if (objG != zh3Var) {
                mz9Var2 = mz9Var;
                objAwait = objG;
                w10Var2 = w10Var;
                r20Var2 = r20Var;
                v1bVar = (v1b) objAwait;
                w10 w10Var5 = w10Var2;
                r20Var = r20Var2;
                mz9Var3 = mz9Var2;
                w10Var3 = w10Var5;
                if (v1bVar != null) {
                }
                pickleApplication.startActivity(n().addFlags(268435456));
                ((b1) this.c).invoke();
                return iicVar;
            }
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e6 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object I(int i, kf3 kf3Var, String str) {
        xt5 xt5Var;
        Object objG;
        Object objG2;
        if (kf3Var instanceof xt5) {
            xt5Var = (xt5) kf3Var;
            int i2 = xt5Var.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xt5Var.e = i2 - Integer.MIN_VALUE;
            } else {
                xt5Var = new xt5(this, kf3Var);
            }
        } else {
            xt5Var = new xt5(this, kf3Var);
        }
        Object obj = xt5Var.c;
        zh3 zh3Var = zh3.a;
        int i3 = xt5Var.e;
        if (i3 == 0) {
            mwc.g(obj);
            h9d h9dVar = (h9d) this.b;
            xt5Var.a = str;
            xt5Var.b = i;
            xt5Var.e = 1;
            if (((x23) h9dVar.b).G(str, i, xt5Var) != zh3Var) {
            }
            return zh3Var;
        }
        if (i3 == 1) {
            i = xt5Var.b;
            str = xt5Var.a;
            mwc.g(obj);
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i = xt5Var.b;
            str = xt5Var.a;
            mwc.g(obj);
        }
        yn7 yn7Var = (yn7) this.d;
        xt5Var.a = null;
        xt5Var.b = i;
        xt5Var.e = 3;
        objG2 = ((x23) yn7Var.b).G(str, i, xt5Var);
        if (objG2 != zh3Var) {
            return zh3Var;
        }
        return objG2;
        ux5 ux5Var = (ux5) this.c;
        xt5Var.a = str;
        xt5Var.b = i;
        xt5Var.e = 2;
        synchronized (ux5Var.b) {
            Integer num = ux5Var.f;
            if (num != null && i == num.intValue()) {
                Set setKeySet = ux5Var.c.keySet();
                setKeySet.getClass();
                Iterator it = setKeySet.iterator();
                while (it.hasNext()) {
                    rx5 rx5Var = (rx5) it.next();
                    rx5Var.getClass();
                    if (rg6.d(rx5Var.a, str)) {
                        it.remove();
                    }
                }
                Iterator it2 = ux5Var.d.iterator();
                while (it2.hasNext()) {
                    rx5 rx5Var2 = (rx5) it2.next();
                    rx5Var2.getClass();
                    if (rg6.d(rx5Var2.a, str)) {
                        it2.remove();
                    }
                }
                objG = ux5Var.a.G(str, i, xt5Var);
            } else {
                objG = iic.a;
            }
        }
        if (objG != zh3Var) {
            yn7 yn7Var2 = (yn7) this.d;
            xt5Var.a = null;
            xt5Var.b = i;
            xt5Var.e = 3;
            objG2 = ((x23) yn7Var2.b).G(str, i, xt5Var);
            if (objG2 != zh3Var) {
                return objG2;
            }
        }
        return zh3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public Object J(kf3 kf3Var) throws Throwable {
        n3a n3aVar;
        n78 n78Var;
        l78 l78Var;
        Throwable th;
        l78 l78Var2;
        i13 i13Var = (i13) this.c;
        if (kf3Var instanceof n3a) {
            n3aVar = (n3a) kf3Var;
            int i = n3aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                n3aVar.d = i - Integer.MIN_VALUE;
            } else {
                n3aVar = new n3a(this, kf3Var);
            }
        } else {
            n3aVar = new n3a(this, kf3Var);
        }
        Object obj = n3aVar.b;
        int i2 = n3aVar.d;
        iic iicVar = iic.a;
        Object obj2 = zh3.a;
        try {
            if (i2 == 0) {
                mwc.g(obj);
                if (i13Var.Q()) {
                    return iicVar;
                }
                n78Var = (n78) this.b;
                n3aVar.a = n78Var;
                n3aVar.d = 1;
                if (n78Var.f(n3aVar) != obj2) {
                }
                l78Var = n78Var;
                return obj2;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l78Var2 = n3aVar.a;
                try {
                    mwc.g(obj);
                    l78Var2 = l78Var2;
                    i13Var.S(iicVar);
                    ((n78) l78Var2).h(null);
                    return iicVar;
                } catch (Throwable th2) {
                    th = th2;
                    ((n78) l78Var2).h(null);
                    throw th;
                }
            }
            l78 l78Var3 = n3aVar.a;
            mwc.g(obj);
            l78Var = l78Var3;
            l78Var = n78Var;
            if (i13Var.Q()) {
                ((n78) l78Var).h(null);
                return iicVar;
            }
            n3aVar.a = l78Var;
            n3aVar.d = 2;
            if (q(n3aVar) != obj2) {
                l78Var2 = l78Var;
                i13Var.S(iicVar);
                ((n78) l78Var2).h(null);
                return iicVar;
            }
            l78Var = n78Var;
            return obj2;
        } catch (Throwable th3) {
            l78 l78Var4 = l78Var;
            th = th3;
            l78Var2 = l78Var4;
            ((n78) l78Var2).h(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x020e  */
    public void K(int i, int i2, String str) {
        wq7 wq7VarC;
        Integer numValueOf;
        String str2;
        c62 c62Var;
        int i3;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        char c;
        char[] cArr = (char[]) this.e;
        int iIntValue = i;
        while (iIntValue < i2) {
            char c2 = cArr[iIntValue];
            if (c2 != '<' || (wq7VarC = g62.f.c(iIntValue, (String) this.b)) == null || wq7VarC.b().b >= i2) {
                wq7VarC = null;
            }
            fn4 fn4Var = fn4.a;
            char c3 = '\\';
            if (c2 != '\\' || (i5 = iIntValue + 1) >= i2 || (c = cArr[i5]) >= 128 || Character.isLetterOrDigit(c) || g5f.d(c)) {
                int i6 = 2;
                if (c2 == '`') {
                    int i7 = iIntValue;
                    while (i7 < i2 && cArr[i7] == '`') {
                        i7++;
                    }
                    int i8 = i7 - iIntValue;
                    int i9 = i7;
                    while (true) {
                        if (i9 >= i2) {
                            numValueOf = null;
                            break;
                        }
                        if (cArr[i9] != '`') {
                            i9++;
                        } else {
                            int i10 = i9;
                            while (i10 < i2 && cArr[i10] == '`') {
                                i10++;
                            }
                            if (i10 - i9 == i8) {
                                numValueOf = Integer.valueOf(i9);
                                break;
                            }
                            i9 = i10;
                        }
                    }
                    if (numValueOf == null) {
                        r(new String(cArr, iIntValue, i8), str, fn4Var);
                        iIntValue = i7;
                    } else {
                        String str3 = new String(cArr, i7, numValueOf.intValue() - i7);
                        if (str3.length() >= 2 && zob.t(str3, " ", false) && zob.k(str3, " ", false) && !sob.K(str3)) {
                            str3 = str3.substring(1, str3.length() - 1);
                        }
                        r(str3, str, q2b.h(fn4Var, d62.c));
                        iIntValue = numValueOf.intValue() + i8;
                    }
                } else if (c2 == '&') {
                    lr8 lr8VarA = cz1.a(cArr, iIntValue, i2);
                    if (lr8VarA == null || (str2 = (String) lr8VarA.a) == null) {
                        str2 = "&";
                    }
                    r(str2, str, fn4Var);
                    iIntValue = lr8VarA != null ? ((Number) lr8VarA.b).intValue() : iIntValue + 1;
                } else if (c2 == '[' || (c2 == '!' && (i4 = iIntValue + 1) < i2 && cArr[i4] == '[')) {
                    int i11 = (cArr[iIntValue] == '!' ? 2 : 1) + iIntValue;
                    int iMin = i11;
                    int i12 = 1;
                    while (iMin < i2 && i12 > 0) {
                        char c4 = cArr[iMin];
                        if (c4 == '\\') {
                            iMin += Math.min(i6, i2 - iMin);
                        } else {
                            if (c4 == '[') {
                                i12++;
                            }
                            if (c4 == ']') {
                                i12--;
                            }
                            iMin++;
                            i6 = 2;
                        }
                    }
                    if (i12 != 0) {
                        c62Var = null;
                    } else {
                        int i13 = iMin - 1;
                        if (iMin >= i2 || cArr[iMin] != '(') {
                            c62Var = null;
                        } else {
                            int i14 = iMin + 1;
                            StringBuilder sb = new StringBuilder();
                            int i15 = 1;
                            while (i14 < i2 && i15 > 0) {
                                char c5 = cArr[i14];
                                if (c5 != c3 || (i3 = i14 + 1) >= i2) {
                                    if (c5 == '(') {
                                        i15++;
                                    }
                                    if (c5 == ')' && (i15 = i15 - 1) == 0) {
                                        i14++;
                                        break;
                                    } else {
                                        sb.append(c5);
                                        i14++;
                                    }
                                } else {
                                    sb.append(cArr[i3]);
                                    i14 += 2;
                                }
                                c3 = '\\';
                            }
                            if (i15 != 0) {
                                c62Var = null;
                            } else {
                                String strL0 = sob.l0(sb.toString(), ' ');
                                int I = sob.I(strL0, " \"", 0, false, 6);
                                if (I > 0 && zob.k(strL0, "\"", false)) {
                                    strL0 = sob.l0(strL0.substring(0, I), ' ');
                                }
                                if (zob.t(strL0, "<", false) && zob.k(strL0, ">", false)) {
                                    strL0 = strL0.substring(1, strL0.length() - 1);
                                }
                                xub xubVar = cz1.a;
                                if (sob.A(strL0, '&')) {
                                    char[] charArray = strL0.toCharArray();
                                    charArray.getClass();
                                    StringBuilder sb2 = new StringBuilder();
                                    int iIntValue2 = 0;
                                    while (iIntValue2 < charArray.length) {
                                        lr8 lr8VarA2 = cz1.a(charArray, iIntValue2, charArray.length);
                                        if (lr8VarA2 == null) {
                                            sb2.append(charArray[iIntValue2]);
                                            iIntValue2++;
                                        } else {
                                            sb2.append((String) lr8VarA2.a);
                                            iIntValue2 = ((Number) lr8VarA2.b).intValue();
                                        }
                                    }
                                    strL0 = sb2.toString();
                                }
                                c62Var = new c62(i11, i13, i14, strL0);
                            }
                        }
                    }
                    if (c62Var == null) {
                        r(String.valueOf(c2), str, fn4Var);
                    } else {
                        K(c62Var.b, c62Var.c, c2 == '!' ? str : (String) c62Var.e);
                        iIntValue = c62Var.d;
                    }
                } else if (c2 == '*' || c2 == '_' || c2 == '~') {
                    int i16 = iIntValue;
                    while (i16 < i2 && cArr[i16] == c2) {
                        i16++;
                    }
                    int i17 = i16 - iIntValue;
                    if (c2 != '~' || i17 == 2) {
                        Character chValueOf = iIntValue > 0 ? Character.valueOf(cArr[iIntValue - 1]) : null;
                        Character chValueOf2 = i16 < i2 ? Character.valueOf(cArr[i16]) : null;
                        boolean z3 = !D(chValueOf2) && (!C(chValueOf2) || D(chValueOf) || C(chValueOf) || B(chValueOf));
                        boolean z4 = !D(chValueOf) && (!C(chValueOf) || D(chValueOf2) || C(chValueOf2) || B(chValueOf2));
                        if (c2 == '_') {
                            z = z3 && (!z4 || C(chValueOf));
                        } else {
                            z = z3;
                        }
                        if (c2 == '_') {
                            z2 = z4 && (!z3 || C(chValueOf2));
                        } else {
                            z2 = z4;
                        }
                        ((ArrayList) this.d).add(new b62(c2, i17, z, z2, ((ArrayList) this.c).size()));
                        r(new String(cArr, iIntValue, i17), str, fn4Var);
                    } else {
                        r(new String(cArr, iIntValue, i17), str, fn4Var);
                    }
                    iIntValue = i16;
                } else if (wq7VarC != null) {
                    r("\n", str, fn4Var);
                    iIntValue = wq7VarC.b().b + 1;
                } else {
                    r(String.valueOf(c2), str, fn4Var);
                }
            } else {
                r(String.valueOf(cArr[i5]), str, fn4Var);
                iIntValue += 2;
            }
        }
    }

    @Override // defpackage.igb
    public ygb a() {
        return (nv3) this.d;
    }

    @Override // defpackage.igb
    public y7b b() {
        return (mv3) this.e;
    }

    @Override // defpackage.yr2
    public String c(String str) {
        str.getClass();
        Cipher cipher = (Cipher) this.c;
        byte[] bytes = str.getBytes((Charset) this.b);
        bytes.getClass();
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes), 2);
        strEncodeToString.getClass();
        return strEncodeToString;
    }

    @Override // defpackage.igb
    public void cancel() throws IOException {
        ((Socket) this.b).close();
    }

    public void d(Fragment fragment) {
        if (((ArrayList) this.b).contains(fragment)) {
            lb8.y(fragment, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(fragment);
        }
        fragment.y1 = true;
    }

    @Override // defpackage.a84
    public File e(rq6 rq6Var) {
        String strF = ((zw9) this.b).F(rq6Var);
        if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
            Log.v("DiskLruCacheWrapper", "Get: Obtained: " + strF + " for for Key: " + rq6Var);
        }
        try {
            vz9 vz9VarL = w().l(strF);
            if (vz9VarL != null) {
                return ((File[]) vz9VarL.b)[0];
            }
            return null;
        } catch (IOException e) {
            if (!Log.isLoggable("DiskLruCacheWrapper", 5)) {
                return null;
            }
            Log.w("DiskLruCacheWrapper", "Unable to get from disk cache", e);
            return null;
        }
    }

    @Override // defpackage.yr2
    public String f(String str) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrDoFinal = ((Cipher) this.d).doFinal(Base64.decode(str, 2));
        bArrDoFinal.getClass();
        return new String(bArrDoFinal, (Charset) this.b);
    }

    public void g(xx7 xx7Var) {
        if (xx7Var instanceof w38) {
            this.b = (w38) xx7Var;
            return;
        }
        if (xx7Var instanceof u38) {
            this.c = (u38) xx7Var;
            return;
        }
        if (xx7Var instanceof x38) {
            this.e = (x38) xx7Var;
        } else if (xx7Var instanceof es7) {
            ((HashSet) this.d).add((es7) xx7Var);
        } else {
            oq3.n("Unsupported metadata");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object h(w10 w10Var, kf3 kf3Var) {
        f60 f60Var;
        if (kf3Var instanceof f60) {
            f60Var = (f60) kf3Var;
            int i = f60Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                f60Var.c = i - Integer.MIN_VALUE;
            } else {
                f60Var = new f60(this, kf3Var);
            }
        } else {
            f60Var = new f60(this, kf3Var);
        }
        Object obj = f60Var.a;
        int i2 = f60Var.c;
        jf3 jf3Var = null;
        if (i2 == 0) {
            mwc.g(obj);
            am9 am9Var = w10Var.d0.i;
            p8 p8Var = new p8(2, jf3Var, 3);
            f60Var.c = 1;
            Object objG = pj1.g(am9Var, p8Var, f60Var);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        return iic.a;
    }

    @Override // defpackage.a84
    public void j(rq6 rq6Var, zr2 zr2Var) {
        c84 c84Var;
        String strF = ((zw9) this.b).F(rq6Var);
        hs3 hs3Var = (hs3) this.d;
        synchronized (hs3Var) {
            c84Var = (c84) ((HashMap) hs3Var.b).get(strF);
            if (c84Var == null) {
                h9d h9dVar = (h9d) hs3Var.c;
                synchronized (((ArrayDeque) h9dVar.b)) {
                    c84Var = (c84) ((ArrayDeque) h9dVar.b).poll();
                }
                if (c84Var == null) {
                    c84Var = new c84();
                }
                ((HashMap) hs3Var.b).put(strF, c84Var);
            }
            c84Var.b++;
        }
        c84Var.a.lock();
        try {
            if (Log.isLoggable("DiskLruCacheWrapper", 2)) {
                Log.v("DiskLruCacheWrapper", "Put: Obtained: " + strF + " for for Key: " + rq6Var);
            }
            try {
                j84 j84VarW = w();
                if (j84VarW.l(strF) == null) {
                    m30 m30VarH = j84VarW.h(strF);
                    if (m30VarH == null) {
                        throw new IllegalStateException("Had two simultaneous puts for: ".concat(strF));
                    }
                    try {
                        if (((nn4) zr2Var.b).t(zr2Var.c, m30VarH.r(), (tm8) zr2Var.d)) {
                            ((j84) m30VarH.e).c(m30VarH, true);
                            m30VarH.b = true;
                        }
                        if (!m30VarH.b) {
                            try {
                                m30VarH.a();
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (!m30VarH.b) {
                            try {
                                m30VarH.a();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (IOException e) {
                if (Log.isLoggable("DiskLruCacheWrapper", 5)) {
                    Log.w("DiskLruCacheWrapper", "Unable to put to disk cache", e);
                }
            }
            ((hs3) this.d).y(strF);
        } catch (Throwable th2) {
            ((hs3) this.d).y(strF);
            throw th2;
        }
    }

    public sh4 k() {
        nf nfVar = nf.X;
        wf wfVar = (wf) this.b;
        if (wfVar == null) {
            s16.m("signature encoding is not set");
            return null;
        }
        rh4 rh4Var = (rh4) this.c;
        if (rh4Var == null) {
            s16.m("EC curve type is not set");
            return null;
        }
        nf nfVar2 = (nf) this.d;
        if (nfVar2 == null) {
            s16.m("hash type is not set");
            return null;
        }
        fo1 fo1Var = (fo1) this.e;
        if (fo1Var == null) {
            s16.m("variant is not set");
            return null;
        }
        if (rh4Var == rh4.c && nfVar2 != nf.f) {
            s16.m("NIST_P256 requires SHA256");
            return null;
        }
        if (rh4Var == rh4.d && nfVar2 != nf.g && nfVar2 != nfVar) {
            s16.m("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (rh4Var != rh4.e || nfVar2 == nfVar) {
            return new sh4(wfVar, rh4Var, nfVar2, fo1Var);
        }
        s16.m("NIST_P521 requires SHA512");
        return null;
    }

    public eo5 l() {
        Integer num = (Integer) this.b;
        if (num == null) {
            s16.m("key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            s16.m("tag size is not set");
            return null;
        }
        if (((wf) this.d) == null) {
            s16.m("hash type is not set");
            return null;
        }
        if (((fo1) this.e) == null) {
            s16.m("variant is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.b));
        }
        Integer num2 = (Integer) this.c;
        int iIntValue = num2.intValue();
        wf wfVar = (wf) this.d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (wfVar == wf.X) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (wfVar == wf.Y) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (wfVar == wf.Z) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (wfVar == wf.y1) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (wfVar != wf.z1) {
                s16.m("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new eo5(((Integer) this.b).intValue(), ((Integer) this.c).intValue(), (fo1) this.e, (wf) this.d);
    }

    public im9 m() {
        u23 u23Var;
        Context context = (Context) this.b;
        r46 r46Var = (r46) this.c;
        r46 r46Var2 = new r46(r46Var.a, r46Var.b, r46Var.c, r46Var.d, r46Var.e, r46Var.f, r46Var.g, r46Var.h, r46Var.i, r46Var.j, r46Var.k, r46Var.l, r46Var.m, new nw4(qcf.h(((mw4) this.e).a)));
        xub xubVar = new xub(new wr4(6));
        xub xubVar2 = new xub(new wi2(this, 25));
        xub xubVar3 = new xub(new wr4(7));
        u23 u23Var2 = (u23) this.d;
        if (u23Var2 == null) {
            bn4 bn4Var = bn4.a;
            u23Var = new u23(bn4Var, bn4Var, bn4Var, bn4Var, bn4Var);
        } else {
            u23Var = u23Var2;
        }
        return new im9(new gm9(context, r46Var2, xubVar, xubVar2, xubVar3, u23Var));
    }

    public Intent n() {
        Intent intent = new Intent("android.intent.action.VIEW", w20.c.a).setPackage(((PickleApplication) this.b).getPackageName());
        intent.getClass();
        return intent;
    }

    public void o() {
        q56 q56Var;
        abf.b();
        x7a x7aVar = (x7a) this.d;
        abf.b();
        xh0 xh0Var = (xh0) x7aVar.e;
        Objects.requireNonNull(xh0Var);
        q34 q34Var = (q34) x7aVar.b;
        Objects.requireNonNull(q34Var);
        q34 q34Var2 = (q34) x7aVar.c;
        q56 q56Var2 = xh0Var.c;
        Objects.requireNonNull(q56Var2);
        q56Var2.a();
        q56 q56Var3 = xh0Var.c;
        Objects.requireNonNull(q56Var3);
        p2f.f(q56Var3.e).a(new dj1(q34Var, 0), pn7.e());
        q56 q56Var4 = xh0Var.e;
        int i = 1;
        if (q56Var4 != null) {
            q56Var4.a();
            p2f.f(xh0Var.e.e).a(new dj1(null, i), pn7.e());
        }
        if (xh0Var.h.size() <= 1 || (q56Var = xh0Var.d) == null) {
            return;
        }
        q56Var.a();
        p2f.f(xh0Var.d.e).a(new dj1(q34Var2, 2), pn7.e());
    }

    @Override // defpackage.li1
    public void onCancel() {
        View view = (View) this.b;
        view.clearAnimation();
        ((ViewGroup) this.c).endViewTransition(view);
        ((qv3) this.d).e();
        if (j.I(2)) {
            Log.v("FragmentManager", "Animation from operation " + ((uhb) this.e) + " has been cancelled.");
        }
    }

    public void p(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            ms4.h("This graph contains cyclic dependencies");
            return;
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((t6b) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                p(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0058, code lost:
    
        if (r7 == r2) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0065, code lost:
    
        if (r7 == r2) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object q(defpackage.kf3 r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.e
            gq3 r0 = (defpackage.gq3) r0
            boolean r1 = r7 instanceof defpackage.qp3
            if (r1 == 0) goto L17
            r1 = r7
            qp3 r1 = (defpackage.qp3) r1
            int r2 = r1.c
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.c = r2
            goto L1c
        L17:
            qp3 r1 = new qp3
            r1.<init>(r6, r7)
        L1c:
            java.lang.Object r7 = r1.a
            int r2 = r1.c
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            defpackage.mwc.g(r7)
            goto L5b
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.oq3.j(r6)
            return r3
        L33:
            defpackage.mwc.g(r7)
            goto L68
        L37:
            defpackage.mwc.g(r7)
            java.lang.Object r7 = r6.d
            java.util.List r7 = (java.util.List) r7
            zh3 r2 = defpackage.zh3.a
            if (r7 == 0) goto L5e
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L49
            goto L5e
        L49:
            k7b r7 = r0.b()
            tp3 r5 = new tp3
            r5.<init>(r0, r6, r3)
            r1.c = r4
            java.lang.Object r7 = r7.b(r5, r1)
            if (r7 != r2) goto L5b
            goto L67
        L5b:
            ko3 r7 = (defpackage.ko3) r7
            goto L6a
        L5e:
            r1.c = r5
            r6 = 0
            java.lang.Object r7 = r0.h(r6, r1)
            if (r7 != r2) goto L68
        L67:
            return r2
        L68:
            ko3 r7 = (defpackage.ko3) r7
        L6a:
            pm7 r6 = r0.X
            r6.Y(r7)
            iic r6 = defpackage.iic.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hxa.q(kf3):java.lang.Object");
    }

    public void r(String str, String str2, Set set) {
        ((ArrayList) this.c).add(new e62(str, str2, set));
    }

    public Fragment s(String str) {
        k kVar = (k) ((HashMap) this.c).get(str);
        if (kVar != null) {
            return kVar.c;
        }
        return null;
    }

    public Fragment t(String str) {
        for (k kVar : ((HashMap) this.c).values()) {
            if (kVar != null) {
                Fragment fragmentT = kVar.c;
                if (!str.equals(fragmentT.e)) {
                    fragmentT = fragmentT.H1.c.t(str);
                }
                if (fragmentT != null) {
                    return fragmentT;
                }
            }
        }
        return null;
    }

    public String toString() {
        switch (this.a) {
            case 15:
                String string = ((Socket) this.b).toString();
                string.getClass();
                return string;
            default:
                return super.toString();
        }
    }

    public ArrayList u() {
        ArrayList arrayList = new ArrayList();
        for (k kVar : ((HashMap) this.c).values()) {
            if (kVar != null) {
                arrayList.add(kVar);
            }
        }
        return arrayList;
    }

    public ArrayList v() {
        ArrayList arrayList = new ArrayList();
        for (k kVar : ((HashMap) this.c).values()) {
            if (kVar != null) {
                arrayList.add(kVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public synchronized j84 w() {
        j84 j84VarS;
        j84VarS = (j84) this.e;
        if (j84VarS == null) {
            j84VarS = j84.s((File) this.c);
            this.e = j84VarS;
        }
        return j84VarS;
    }

    public List x() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public boolean z(Context context) {
        if (((Boolean) this.d) == null) {
            this.d = Boolean.valueOf(context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0);
        }
        if (!((Boolean) this.c).booleanValue() && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Missing Permission: android.permission.ACCESS_NETWORK_STATE this should normally be included by the manifest merger, but may needed to be manually added to your manifest");
        }
        return ((Boolean) this.d).booleanValue();
    }

    public /* synthetic */ hxa(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ hxa(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public hxa(h9d h9dVar, ux5 ux5Var, yn7 yn7Var) {
        this.a = 24;
        this.b = h9dVar;
        this.c = ux5Var;
        this.d = yn7Var;
        this.e = new AtomicInteger();
    }

    public hxa(Socket socket) {
        this.a = 15;
        this.b = socket;
        this.c = new AtomicInteger();
        this.d = new nv3(this);
        this.e = new mv3(this);
    }

    public hxa(zk zkVar, lk0 lk0Var) {
        this.a = 3;
        this.b = zkVar;
        this.c = lk0Var;
        AutofillManager autofillManager = (AutofillManager) zkVar.getContext().getSystemService(AutofillManager.class);
        if (autofillManager != null) {
            this.d = autofillManager;
            zkVar.setImportantForAutofill(1);
            AutofillId autofillId = zkVar.getAutofillId();
            if (autofillId != null) {
                this.e = autofillId;
                return;
            }
            throw hh3.s("Required value was null.");
        }
        oq3.j("Autofill service could not be located.");
        throw null;
    }

    public hxa(ArrayList arrayList, p7c p7cVar, wx6 wx6Var, ContentResolver contentResolver) {
        this.a = 2;
        this.b = p7cVar;
        this.c = wx6Var;
        this.d = contentResolver;
        this.e = arrayList;
    }

    public hxa(ps8 ps8Var) {
        this.a = 1;
        this.a = 1;
        this.b = ps8Var;
        this.c = g;
        this.d = new int[32];
    }

    public hxa(PickleApplication pickleApplication, b1 b1Var) {
        this.a = 4;
        this.b = pickleApplication;
        this.c = b1Var;
        this.d = androidx.compose.runtime.j.f(null);
    }

    public hxa(ng1 ng1Var, pd1 pd1Var, xh1 xh1Var, zw9 zw9Var) {
        this.a = 10;
        ng1Var.getClass();
        pd1Var.getClass();
        xh1Var.getClass();
        zw9Var.getClass();
        this.b = ng1Var;
        this.c = pd1Var;
        this.d = xh1Var;
        this.e = zw9Var;
    }

    public hxa(File file) {
        this.a = 20;
        this.d = new hs3(14);
        this.c = file;
        this.b = new zw9(2);
    }

    public hxa(Context context, int i) {
        this.a = i;
        switch (i) {
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                this.b = context.getApplicationContext();
                this.c = r46.o;
                this.d = null;
                this.e = new mw4();
                break;
            default:
                this.b = context != null ? context.getApplicationContext() : null;
                this.d = ike.f;
                if (context == null) {
                    this.e = fd0.f;
                }
                break;
        }
    }

    public /* synthetic */ hxa(int i, Object obj, Object obj2, Object obj3, String str) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = str;
    }

    public hxa(int i) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        this.a = i;
        switch (i) {
            case 19:
                this.b = new s59(10);
                this.c = new t6b(0);
                this.d = new ArrayList();
                this.e = new HashSet();
                break;
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                ApplicationContextInfo applicationContextInfoA = nq6.a();
                String strI = i("My0oeSI1IzInbyA+LVFaW2wiNSokPAMiMipOLS4=");
                String strI2 = i("Iio+ASgjKE4/ZSIjXDMOCUoCDww=");
                this.b = zq1.a;
                IvParameterSpec ivParameterSpec = new IvParameterSpec(new byte[]{112, 78, 75, 55, -54, -30, -10, 44, 102, -126, -126, 92, -116, -48, -123, -55});
                this.e = ivParameterSpec;
                String strD = applicationContextInfoA.d();
                SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance(strI);
                char[] charArray = strD.substring(0, Math.min(strD.length(), 16)).toCharArray();
                charArray.getClass();
                SecretKey secretKeyGenerateSecret = secretKeyFactory.generateSecret(new PBEKeySpec(charArray, applicationContextInfoA.f(), 2, 256));
                SecretKeySpec secretKeySpec = new SecretKeySpec(secretKeyGenerateSecret.getEncoded(), "AES");
                Cipher cipher = Cipher.getInstance(strI2);
                cipher.getClass();
                this.c = cipher;
                Cipher cipher2 = Cipher.getInstance(strI2);
                cipher2.getClass();
                this.d = cipher2;
                try {
                    cipher.init(1, secretKeySpec, ivParameterSpec);
                    cipher2.init(2, secretKeySpec, ivParameterSpec);
                } catch (InvalidKeyException unused) {
                    SecretKeySpec secretKeySpec2 = new SecretKeySpec(Arrays.copyOfRange(secretKeyGenerateSecret.getEncoded(), 0, secretKeyGenerateSecret.getEncoded().length / 2), "AES");
                    ((Cipher) this.c).init(1, secretKeySpec2, (IvParameterSpec) this.e);
                    ((Cipher) this.d).init(2, secretKeySpec2, (IvParameterSpec) this.e);
                    return;
                }
                break;
            case hc7.DATA_TRACK_SUBSCRIBER_HANDLES_FIELD_NUMBER /* 29 */:
                this.b = new w38(0);
                this.d = new HashSet();
                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) + 2082844800;
                this.e = new x38(jCurrentTimeMillis, jCurrentTimeMillis);
                break;
            default:
                this.b = null;
                this.c = null;
                this.d = null;
                this.e = new ArrayDeque();
                break;
        }
    }

    public hxa(ze9 ze9Var, f7c f7cVar, dm6 dm6Var) {
        this.a = 9;
        ze9Var.getClass();
        f7cVar.getClass();
        dm6Var.getClass();
        this.b = ze9Var;
        this.c = f7cVar;
        this.d = dm6Var;
        this.e = he0.a(new p1(this, null, 26));
    }

    public hxa(b bVar) {
        this.a = 5;
        this.b = bVar;
        this.c = null;
        this.d = b8c.a;
        this.e = null;
    }

    public hxa(String str) {
        this.a = 12;
        this.b = str;
        this.c = new ArrayList();
        this.d = new ArrayList();
        char[] charArray = str.toCharArray();
        charArray.getClass();
        this.e = charArray;
    }

    public hxa(gq3 gq3Var, List list) {
        this.a = 14;
        this.e = gq3Var;
        this.b = new n78();
        this.c = zif.b();
        this.d = jv2.v0(list);
    }

    public hxa(ix3 ix3Var, Executor executor, gqc gqcVar, dqc dqcVar, os9 os9Var) {
        this.a = 17;
        this.e = ix3Var;
        this.b = executor;
        this.c = gqcVar;
        this.d = dqcVar;
    }

    public hxa(AudioTrack audioTrack, uf5 uf5Var) {
        this.a = 6;
        this.b = audioTrack;
        this.c = uf5Var;
        Handler handlerK = mmc.k(null);
        this.d = handlerK;
        AudioRouting.OnRoutingChangedListener onRoutingChangedListener = new AudioRouting.OnRoutingChangedListener() { // from class: wf0
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                hxa hxaVar = this.a;
                if (((wf0) hxaVar.e) == null) {
                    return;
                }
                ro0.c().execute(new ql(6, hxaVar, audioRouting));
            }
        };
        this.e = onRoutingChangedListener;
        audioTrack.addOnRoutingChangedListener(onRoutingChangedListener, handlerK);
    }
}
