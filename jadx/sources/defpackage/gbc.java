package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gbc {
    public static final gbc d = new gbc(new fbc[0]);
    public final int a;
    public final up9 b;
    public int c;

    static {
        mmc.C(0);
    }

    public gbc(fbc... fbcVarArr) {
        up9 up9VarR = b66.r(fbcVarArr);
        this.b = up9VarR;
        this.a = fbcVarArr.length;
        int i = 0;
        while (i < up9VarR.d) {
            int i2 = i + 1;
            for (int i3 = i2; i3 < up9VarR.d; i3++) {
                if (((fbc) up9VarR.get(i)).equals(up9VarR.get(i3))) {
                    q8f.q("TrackGroupArray", "", new IllegalArgumentException("Multiple identical TrackGroups added to one TrackGroupArray."));
                }
            }
            i = i2;
        }
    }

    public final fbc a(int i) {
        return (fbc) this.b.get(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || gbc.class != obj.getClass()) {
            return false;
        }
        gbc gbcVar = (gbc) obj;
        return this.a == gbcVar.a && this.b.equals(gbcVar.b);
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.b.hashCode();
        this.c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        return this.b.toString();
    }
}
