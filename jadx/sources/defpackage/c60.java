package defpackage;

import android.content.res.AssetManager;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c60 implements l08, b60, oy3 {
    public final AssetManager a;

    public /* synthetic */ c60(AssetManager assetManager) {
        this.a = assetManager;
    }

    public static final void c(c60 c60Var, String str, ArrayList arrayList, String str2) throws IOException {
        AssetManager assetManager = c60Var.a;
        String[] list = assetManager.list(str2.length() == 0 ? str : oe9.m(str, "/", str2));
        if (list == null) {
            list = new String[0];
        }
        for (String strM : list) {
            if (str2.length() != 0) {
                strM = oe9.m(str2, "/", strM);
            }
            String[] list2 = assetManager.list(str + "/" + strM);
            if (list2 == null) {
                list2 = new String[0];
            }
            if (list2.length == 0) {
                strM.getClass();
                arrayList.add(strM);
            } else {
                strM.getClass();
                c(c60Var, str, arrayList, strM);
            }
        }
    }

    @Override // defpackage.b60
    public vo3 a(AssetManager assetManager, String str) {
        return new sy4(assetManager, str, 0);
    }

    @Override // defpackage.oy3
    public List b(String str) throws IOException {
        AssetManager assetManager = this.a;
        String[] list = assetManager.list(str);
        if (list == null) {
            list = new String[0];
        }
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            String[] list2 = assetManager.list(str + "/" + str2);
            if (list2 == null) {
                list2 = new String[0];
            }
            if (list2.length == 0) {
                arrayList.add(str2);
            }
        }
        return jv2.l0(arrayList);
    }

    @Override // defpackage.oy3
    public List d(String str) throws IOException {
        ArrayList arrayList = new ArrayList();
        c(this, str, arrayList, "");
        return jv2.l0(arrayList);
    }

    @Override // defpackage.oy3
    public byte[] f(String str) {
        str.getClass();
        try {
            InputStream inputStreamOpen = this.a.open(str);
            try {
                inputStreamOpen.getClass();
                byte[] bArrO = tze.o(inputStreamOpen);
                inputStreamOpen.close();
                return bArrO;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    fcf.e(inputStreamOpen, th);
                    throw th2;
                }
            }
        } catch (FileNotFoundException | IOException unused) {
            return null;
        }
    }

    @Override // defpackage.oy3
    public boolean g(String str) throws IOException {
        AssetManager assetManager = this.a;
        try {
            assetManager.open(str).close();
            return true;
        } catch (IOException unused) {
            String[] list = assetManager.list(str);
            if (list == null) {
                list = new String[0];
            }
            return !(list.length == 0);
        }
    }

    @Override // defpackage.l08
    public k08 p(b20 b20Var) {
        return new d60(0, this.a, this);
    }
}
