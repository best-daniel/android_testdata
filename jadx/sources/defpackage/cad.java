package defpackage;

import com.google.android.libraries.places.internal.c;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cad extends c {
    public static final cad e = new cad(UUID.randomUUID());
    public final ead d;

    /* JADX WARN: Illegal instructions before constructor call */
    public cad(UUID uuid) {
        String strConcat = "tk-trace-id: ".concat(String.valueOf(Long.toString(uuid.getLeastSignificantBits() >>> 1, 36)));
        ead eadVar = dad.e;
        super("<skip trace>", uuid, strConcat, y9d.c());
        crf.f(eadVar.c);
        this.d = eadVar;
    }

    @Override // com.google.android.libraries.places.internal.c
    public final ead a() {
        ead eadVar = dad.e;
        ead eadVar2 = this.d;
        if (eadVar2 == eadVar) {
            return eadVar;
        }
        eadVar.getClass();
        return eadVar2;
    }
}
