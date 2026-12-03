package defpackage;

import io.jsonwebtoken.JwtParser;
import java.util.HashSet;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ete {
    public static final HashSet a;

    static {
        ((jbd) gbd.a).getClass();
        AtomicReference atomicReference = rbd.e;
        String strReplace = "com.google.android.libraries.mapsplatform.common.api.configs.AuxLibConfigs";
        if (atomicReference.get() != null) {
            sbd sbdVar = (sbd) atomicReference.get();
            new tbd("com.google.android.libraries.mapsplatform.common.api.configs.AuxLibConfigs", sbdVar.a, sbdVar.b, sbdVar.c);
        } else {
            for (int i = 73; i >= 0; i--) {
                char cCharAt = "com.google.android.libraries.mapsplatform.common.api.configs.AuxLibConfigs".charAt(i);
                if (cCharAt == '$') {
                    strReplace = "com.google.android.libraries.mapsplatform.common.api.configs.AuxLibConfigs".replace('$', JwtParser.SEPARATOR_CHAR);
                    break;
                } else {
                    if (cCharAt == '.') {
                        break;
                    }
                }
            }
            rbd rbdVar = new rbd(strReplace);
            if (rbd.b || rbd.c) {
                Level level = Level.ALL;
                sbd sbdVar2 = tbd.b;
            } else if (rbd.d) {
                sbd sbdVar3 = tbd.b;
                new tbd(strReplace, Level.OFF, sbdVar3.b, sbdVar3.c);
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = pbd.a;
            concurrentLinkedQueue.offer(rbdVar);
            if (atomicReference.get() != null) {
                while (true) {
                    rbd rbdVar2 = (rbd) concurrentLinkedQueue.poll();
                    if (rbdVar2 == null) {
                        break;
                    }
                    sbd sbdVar4 = (sbd) atomicReference.get();
                    new tbd((String) rbdVar2.a, sbdVar4.a, sbdVar4.b, sbdVar4.c);
                }
            }
        }
        a = new HashSet();
    }
}
