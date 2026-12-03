package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class eq1 extends xp1 {
    public final int b;
    public boolean c;
    public int d;

    public eq1(char c, char c2) {
        super(0);
        this.b = c2;
        boolean z = c <= c2;
        this.c = z;
        this.d = z ? c : c2;
    }

    @Override // defpackage.xp1
    public final char a() {
        int i = this.d;
        if (i != this.b) {
            this.d = i + 1;
        } else {
            if (!this.c) {
                g8a.t();
                return (char) 0;
            }
            this.c = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }
}
