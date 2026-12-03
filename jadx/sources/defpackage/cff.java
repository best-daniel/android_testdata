package defpackage;

import android.content.Context;
import com.google.firebase.encoders.EncodingException;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cff implements gef {
    public final fx6 a;
    public final def b;

    public cff(Context context, def defVar) {
        this.b = defVar;
        h51 h51Var = h51.e;
        wdc.b(context);
        udc udcVarC = wdc.a().c(h51Var);
        if (h51.d.contains(new un4("json"))) {
            new fx6(new xef(udcVarC, 0));
        }
        this.a = new fx6(new xef(udcVarC, 1));
    }

    @Override // defpackage.gef
    public final void a(m7e m7eVar) {
        vdc vdcVar = (vdc) this.a.get();
        mm5 mm5Var = mm5.N1;
        s4e s4eVar = (s4e) m7eVar.b;
        ((bn1) m7eVar.c).f = false;
        bn1 bn1Var = (bn1) m7eVar.c;
        bn1Var.a = Boolean.FALSE;
        s4eVar.b = new pbf(bn1Var);
        try {
            qff.x();
            p4f p4fVar = new p4f(s4eVar);
            ose oseVar = new ose(4);
            mm5Var.v(oseVar);
            HashMap map = new HashMap(oseVar.b);
            HashMap map2 = new HashMap(oseVar.c);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                ked kedVar = new ked(byteArrayOutputStream, map, map2);
                wg8 wg8Var = (wg8) map.get(p4f.class);
                if (wg8Var == null) {
                    throw new EncodingException("No encoder for ".concat(String.valueOf(p4f.class)));
                }
                wg8Var.a(p4fVar, kedVar);
                vdcVar.a(new ii0(byteArrayOutputStream.toByteArray(), ba9.b, null));
            } catch (IOException unused) {
            }
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
