package defpackage;

import com.caverock.androidsvg.SVGParseException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i7a extends s6a {
    @Override // defpackage.s6a, defpackage.t6a
    public final void e(x6a x6aVar) throws SVGParseException {
        if (x6aVar instanceof h7a) {
            this.i.add(x6aVar);
            return;
        }
        throw new SVGParseException("Text content elements cannot contain " + x6aVar + " elements.");
    }
}
