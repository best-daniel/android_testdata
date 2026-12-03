package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fm4 extends a5 {
    public final /* synthetic */ gm4 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fm4(gm4 gm4Var) {
        super(7);
        this.c = gm4Var;
    }

    @Override // defpackage.a5
    public final int r(int i) {
        gm4 gm4Var = this.c;
        z40 z40Var = gm4Var.z1;
        if (z40Var == null) {
            rg6.l("emojiPickerItems");
            throw null;
        }
        int iB = hh3.B(z40Var.a(i).a);
        if (iB == 0 || iB == 1) {
            return gm4Var.getEmojiGridColumns();
        }
        return 1;
    }
}
