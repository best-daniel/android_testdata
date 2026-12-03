package androidx.camera.camera2.compat.quirk;

import defpackage.nsb;
import defpackage.osb;
import defpackage.px3;
import defpackage.qi9;
import defpackage.qsb;
import defpackage.qu6;
import defpackage.rsb;
import defpackage.x40;
import defpackage.ynb;
import java.util.ArrayList;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ExtraSupportedSurfaceCombinationsQuirk implements qi9 {
    public static final nsb a;
    public static final nsb b;
    public static final Set c;
    public static final Set d;

    static {
        nsb nsbVar = new nsb();
        ynb ynbVar = rsb.e;
        osb osbVar = osb.VGA;
        ynb ynbVar2 = rsb.e;
        qsb qsbVar = qsb.b;
        nsbVar.a(qu6.j(qsbVar, osbVar, ynbVar2));
        osb osbVar2 = osb.PREVIEW;
        qsb qsbVar2 = qsb.a;
        nsbVar.a(qu6.j(qsbVar2, osbVar2, ynbVar2));
        osb osbVar3 = osb.MAXIMUM;
        nsbVar.a(qu6.j(qsbVar, osbVar3, ynbVar2));
        a = nsbVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(qu6.j(qsbVar, osbVar, ynbVar2));
        arrayList.add(qu6.j(qsbVar, osbVar2, ynbVar2));
        arrayList.add(qu6.j(qsbVar, osbVar3, ynbVar2));
        nsb nsbVar2 = new nsb();
        px3.q(nsbVar2, qu6.j(qsbVar2, osbVar2, ynbVar2), qsbVar2, osbVar, ynbVar2);
        nsbVar2.a(qu6.j(qsbVar, osbVar3, ynbVar2));
        b = nsbVar2;
        c = x40.O(new String[]{"PIXEL 6", "PIXEL 6 PRO", "PIXEL 7", "PIXEL 7 PRO", "PIXEL 8", "PIXEL 8 PRO", "PIXEL 9", "PIXEL 9 PRO", "PIXEL 9 PRO XL", "PIXEL 9 PRO FOLD"});
        d = x40.O(new String[]{"SM-S921", "SC-51E", "SCG25", "SM-S926", "SM-S928", "SC-52E", "SCG26", "SM-S931", "SM-S936", "SM-S937", "SM-S938", "SCG31", "SCG32", "SC-51F", "SC-52F"});
    }
}
