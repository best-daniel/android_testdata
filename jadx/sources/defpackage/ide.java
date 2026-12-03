package defpackage;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ide extends OutputStream {
    public final ArrayList a;
    public vhe b;
    public final /* synthetic */ jde c;

    public /* synthetic */ ide(jde jdeVar) {
        Objects.requireNonNull(jdeVar);
        this.c = jdeVar;
        this.a = new ArrayList();
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        vhe vheVar = this.b;
        ArrayList arrayList = this.a;
        jde jdeVar = this.c;
        if (vheVar == null) {
            int iMax = Math.max(4096, i2);
            jdeVar.h.getClass();
            vhe vheVarA = whe.a(iMax);
            this.b = vheVarA;
            arrayList.add(vheVarA);
        }
        while (i2 > 0) {
            int iMin = Math.min(i2, this.b.b);
            vhe vheVar2 = this.b;
            if (iMin == 0) {
                int i3 = vheVar2.c;
                int iMax2 = Math.max(i2, i3 + i3);
                jdeVar.h.getClass();
                vhe vheVarA2 = whe.a(iMax2);
                this.b = vheVarA2;
                arrayList.add(vheVarA2);
            } else {
                vheVar2.a(bArr, i, iMin);
                i += iMin;
                i2 -= iMin;
            }
        }
    }

    @Override // java.io.OutputStream
    public final void write(int i) {
        vhe vheVar = this.b;
        byte b = (byte) i;
        if (vheVar != null && vheVar.b > 0) {
            vheVar.a.z0(b);
            vheVar.b--;
            vheVar.c++;
            return;
        }
        write(new byte[]{b}, 0, 1);
    }
}
