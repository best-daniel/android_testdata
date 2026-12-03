package defpackage;

import android.content.Context;
import android.util.SparseArray;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bnd {
    public static final SparseArray a;
    public static final SparseArray b;
    public static final AtomicReference c;
    public static final HashMap d;

    static {
        SparseArray sparseArray = new SparseArray();
        a = sparseArray;
        SparseArray sparseArray2 = new SparseArray();
        b = sparseArray2;
        c = new AtomicReference();
        sparseArray.put(-1, rlf.FORMAT_UNKNOWN);
        sparseArray.put(1, rlf.FORMAT_CODE_128);
        sparseArray.put(2, rlf.FORMAT_CODE_39);
        sparseArray.put(4, rlf.FORMAT_CODE_93);
        sparseArray.put(8, rlf.FORMAT_CODABAR);
        sparseArray.put(16, rlf.FORMAT_DATA_MATRIX);
        sparseArray.put(32, rlf.FORMAT_EAN_13);
        sparseArray.put(64, rlf.FORMAT_EAN_8);
        sparseArray.put(128, rlf.FORMAT_ITF);
        sparseArray.put(256, rlf.FORMAT_QR_CODE);
        sparseArray.put(512, rlf.FORMAT_UPC_A);
        sparseArray.put(1024, rlf.FORMAT_UPC_E);
        sparseArray.put(2048, rlf.FORMAT_PDF417);
        sparseArray.put(4096, rlf.FORMAT_AZTEC);
        sparseArray2.put(0, slf.TYPE_UNKNOWN);
        sparseArray2.put(1, slf.TYPE_CONTACT_INFO);
        sparseArray2.put(2, slf.TYPE_EMAIL);
        sparseArray2.put(3, slf.TYPE_ISBN);
        sparseArray2.put(4, slf.TYPE_PHONE);
        sparseArray2.put(5, slf.TYPE_PRODUCT);
        sparseArray2.put(6, slf.TYPE_SMS);
        sparseArray2.put(7, slf.TYPE_TEXT);
        sparseArray2.put(8, slf.TYPE_URL);
        sparseArray2.put(9, slf.TYPE_WIFI);
        sparseArray2.put(10, slf.TYPE_GEO);
        sparseArray2.put(11, slf.TYPE_CALENDAR_EVENT);
        sparseArray2.put(12, slf.TYPE_DRIVER_LICENSE);
        HashMap map = new HashMap();
        d = map;
        map.put(1, srf.CODE_128);
        map.put(2, srf.CODE_39);
        map.put(4, srf.CODE_93);
        map.put(8, srf.CODABAR);
        map.put(16, srf.DATA_MATRIX);
        map.put(32, srf.EAN_13);
        map.put(64, srf.EAN_8);
        map.put(128, srf.ITF);
        map.put(256, srf.QR_CODE);
        map.put(512, srf.UPC_A);
        map.put(1024, srf.UPC_E);
        map.put(2048, srf.PDF417);
        map.put(4096, srf.AZTEC);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042 A[LOOP:0: B:11:0x003c->B:13:0x0042, LOOP_END] */
    public static trf a(ep0 ep0Var) {
        Iterator it;
        int i = ep0Var.a;
        b0 b0Var = new b0(4, false);
        HashMap map = d;
        if (i == 0) {
            Collection collectionValues = map.values();
            if (collectionValues instanceof Collection) {
                Collection collection = collectionValues;
                b0Var.o(collection.size() + b0Var.b);
                if (collection instanceof pee) {
                    b0Var.b = ((pee) collection).a(b0Var.b, (Object[]) b0Var.c);
                } else {
                    it = collectionValues.iterator();
                    while (it.hasNext()) {
                        b0Var.l(it.next());
                    }
                }
            } else {
                it = collectionValues.iterator();
                while (it.hasNext()) {
                    b0Var.l(it.next());
                }
            }
        } else {
            for (Map.Entry entry : map.entrySet()) {
                if ((((Integer) entry.getKey()).intValue() & i) != 0) {
                    b0Var.l((srf) entry.getValue());
                }
            }
        }
        w4c w4cVar = new w4c(18);
        w4cVar.b = b0Var.p();
        return new trf(w4cVar);
    }

    public static void b(gsf gsfVar, ilf ilfVar) {
        gsfVar.b(new w4c(ilfVar, 10), jlf.ON_DEVICE_BARCODE_LOAD);
    }

    public static boolean c() {
        AtomicReference atomicReference = c;
        if (atomicReference.get() != null) {
            return ((Boolean) atomicReference.get()).booleanValue();
        }
        Context contextB = gz7.c().b();
        ume umeVar = mhf.h;
        boolean z = xf4.a(contextB, ModuleDescriptor.MODULE_ID) > 0;
        atomicReference.set(Boolean.valueOf(z));
        return z;
    }
}
