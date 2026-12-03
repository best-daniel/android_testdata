package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c40 extends xp1 {
    public final char[] b;
    public int c;

    public c40(char[] cArr) {
        super(0);
        this.b = cArr;
    }

    @Override // defpackage.xp1
    public final char a() {
        try {
            char[] cArr = this.b;
            int i = this.c;
            this.c = i + 1;
            return cArr[i];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.c--;
            g8a.j(e.getMessage());
            return (char) 0;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c < this.b.length;
    }
}
