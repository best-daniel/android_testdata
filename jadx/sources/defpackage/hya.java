package defpackage;

import android.javax.sdp.SdpException;
import java.io.Serializable;
import java.net.URL;
import java.util.Vector;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hya implements Serializable, Cloneable {
    public Vector A1;
    public Vector B1;
    public Vector C1;
    public Vector D1;
    public pb3 X;
    public zq6 Y;
    public Vector Z;
    public r7c a;
    public mt7 b;
    public ie9 c;
    public en8 d;
    public y0b e;
    public g86 f;
    public xgc g;
    public Vector y1;
    public Vector z1;

    public hya(hya hyaVar) throws SdpException {
        ie9 ie9Var = hyaVar.c;
        if (ie9Var != null) {
            ie9 ie9Var2 = (ie9) ie9Var.clone();
            if (ie9Var2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.c = ie9Var2;
        }
        en8 en8Var = hyaVar.d;
        if (en8Var != null) {
            en8 en8Var2 = (en8) en8Var.clone();
            if (en8Var2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.d = en8Var2;
        }
        y0b y0bVar = hyaVar.e;
        if (y0bVar != null) {
            y0b y0bVar2 = (y0b) y0bVar.clone();
            if (y0bVar2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.e = y0bVar2;
        }
        g86 g86Var = hyaVar.f;
        if (g86Var != null) {
            g86 g86Var2 = (g86) g86Var.clone();
            if (g86Var2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.f = g86Var2;
        }
        xgc xgcVar = hyaVar.g;
        if (xgcVar != null) {
            xgc xgcVar2 = new xgc();
            URL url = xgcVar.c;
            if (url == null) {
                try {
                    url = new URL(xgcVar.d);
                    xgcVar.c = url;
                } catch (Exception unused) {
                    url = null;
                }
            }
            xgcVar2.c = url;
            xgcVar2.d = null;
            this.g = xgcVar2;
        }
        pb3 pb3Var = hyaVar.X;
        if (pb3Var != null) {
            pb3 pb3Var2 = (pb3) pb3Var.clone();
            if (pb3Var2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.X = pb3Var2;
        }
        zq6 zq6Var = hyaVar.Y;
        if (zq6Var != null) {
            zq6 zq6Var2 = (zq6) zq6Var.clone();
            if (zq6Var2 == null) {
                throw new SdpException("The parameter is null");
            }
            this.Y = zq6Var2;
        }
        Vector<r7c> vectorJ = hyaVar.j(false);
        if (vectorJ != null) {
            Vector vector = new Vector();
            for (r7c r7cVar : vectorJ) {
                if (r7cVar != null) {
                    r7c r7cVar2 = new r7c((s7c) r7cVar.a.clone());
                    for (is9 is9Var : r7cVar.b) {
                        if (is9Var != null) {
                            is9 is9Var2 = (is9) is9Var.clone();
                            if (is9Var2 == null) {
                                s16.u("null repeatField");
                                throw null;
                            }
                            r7cVar2.b.add(is9Var2);
                        }
                    }
                    vector.add(r7cVar2);
                }
            }
            this.Z = vector;
        }
        Vector<wk4> vectorG = hyaVar.g(false);
        if (vectorG != null) {
            Vector vector2 = new Vector();
            for (wk4 wk4Var : vectorG) {
                if (wk4Var != null) {
                    vector2.add((wk4) wk4Var.clone());
                }
            }
            this.A1 = vector2;
        }
        Vector<dy8> vectorI = hyaVar.i(false);
        if (vectorI != null) {
            Vector vector3 = new Vector();
            for (dy8 dy8Var : vectorI) {
                if (dy8Var != null) {
                    vector3.add((dy8) dy8Var.clone());
                }
            }
            this.B1 = vector3;
        }
        Vector<g5d> vectorK = hyaVar.k(false);
        if (vectorK != null) {
            Vector vector4 = new Vector();
            for (g5d g5dVar : vectorK) {
                if (g5dVar != null) {
                    vector4.add((g5d) g5dVar.clone());
                }
            }
            this.z1 = vector4;
        }
        Vector<xo0> vectorE = hyaVar.e(false);
        if (vectorE != null) {
            Vector vector5 = new Vector();
            for (xo0 xo0Var : vectorE) {
                if (xo0Var != null) {
                    vector5.add((xo0) xo0Var.clone());
                }
            }
            this.C1 = vector5;
        }
        Vector<zc0> vectorD = hyaVar.d(false);
        if (vectorD != null) {
            Vector vector6 = new Vector();
            for (zc0 zc0Var : vectorD) {
                if (zc0Var != null) {
                    vector6.add((zc0) zc0Var.clone());
                }
            }
            this.D1 = vector6;
        }
        Vector<mt7> vectorH = hyaVar.h(false);
        if (vectorH != null) {
            Vector vector7 = new Vector();
            for (mt7 mt7Var : vectorH) {
                if (mt7Var != null) {
                    mt7 mt7Var2 = new mt7();
                    nt7 nt7Var = mt7Var.a;
                    if (nt7Var != null) {
                        nt7 nt7Var2 = new nt7();
                        nt7Var2.c = nt7Var.c;
                        nt7Var2.d = nt7Var.d;
                        nt7Var2.e = nt7Var.e;
                        nt7Var2.f = nt7Var.f;
                        Vector vector8 = nt7Var.g;
                        if (vector8 != null) {
                            Vector vector9 = new Vector();
                            for (Object obj : vector8) {
                                if (obj != null) {
                                    vector9.add(String.valueOf(obj));
                                }
                            }
                            nt7Var2.g = vector9;
                        }
                        mt7Var2.a = nt7Var2;
                    }
                    g86 g86Var3 = mt7Var.b;
                    if (g86Var3 != null) {
                        mt7Var2.b = (g86) g86Var3.clone();
                    }
                    pb3 pb3Var3 = mt7Var.c;
                    if (pb3Var3 != null) {
                        mt7Var2.c = (pb3) pb3Var3.clone();
                    }
                    Vector<xo0> vector10 = mt7Var.d;
                    Vector vector11 = new Vector();
                    for (xo0 xo0Var2 : vector10) {
                        if (xo0Var2 != null) {
                            vector11.add((xo0) xo0Var2.clone());
                        }
                    }
                    mt7Var2.d = vector11;
                    zq6 zq6Var3 = mt7Var.e;
                    if (zq6Var3 != null) {
                        mt7Var2.e = (zq6) zq6Var3.clone();
                    }
                    Vector<zc0> vector12 = mt7Var.f;
                    Vector vector13 = new Vector();
                    for (zc0 zc0Var2 : vector12) {
                        if (zc0Var2 != null) {
                            vector13.add((zc0) zc0Var2.clone());
                        }
                    }
                    mt7Var2.f = vector13;
                    vector7.add(mt7Var2);
                }
            }
            this.y1 = vector7;
        }
    }

    public static String b(Vector vector) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < vector.size(); i++) {
            sb.append(vector.elementAt(i));
        }
        return sb.toString();
    }

    public final Object clone() throws CloneNotSupportedException {
        try {
            return new hya(this);
        } catch (SdpException unused) {
            throw new CloneNotSupportedException();
        }
    }

    public final Vector d(boolean z) {
        Vector vector = this.D1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.D1 = vector2;
        return vector2;
    }

    public final Vector e(boolean z) {
        Vector vector = this.C1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.C1 = vector2;
        return vector2;
    }

    public final Vector g(boolean z) {
        Vector vector = this.A1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.A1 = vector2;
        return vector2;
    }

    public final Vector h(boolean z) {
        Vector vector = this.y1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.y1 = vector2;
        return vector2;
    }

    public final Vector i(boolean z) {
        Vector vector = this.B1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.B1 = vector2;
        return vector2;
    }

    public final Vector j(boolean z) {
        Vector vector = this.Z;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.Z = vector2;
        return vector2;
    }

    public final Vector k(boolean z) {
        Vector vector = this.z1;
        if (vector != null || !z) {
            return vector;
        }
        Vector vector2 = new Vector();
        this.z1 = vector2;
        return vector2;
    }

    public final String toString() {
        ie9 ie9Var = this.c;
        String strB = "";
        StringBuilder sb = new StringBuilder(ie9Var == null ? "" : ie9Var.b());
        en8 en8Var = this.d;
        sb.append(en8Var == null ? "" : en8Var.b());
        y0b y0bVar = this.e;
        sb.append(y0bVar == null ? "" : y0bVar.b());
        g86 g86Var = this.f;
        sb.append(g86Var == null ? "" : g86Var.b());
        try {
            xgc xgcVar = this.g;
            sb.append(xgcVar == null ? "" : xgcVar.b());
            sb.append(g(false) == null ? "" : b(g(false)));
            sb.append(i(false) == null ? "" : b(i(false)));
            pb3 pb3Var = this.X;
            sb.append(pb3Var == null ? "" : pb3Var.b());
            sb.append(e(false) == null ? "" : b(e(false)));
            sb.append(j(false) == null ? "" : b(j(false)));
            sb.append(k(false) == null ? "" : b(k(false)));
            zq6 zq6Var = this.Y;
            sb.append(zq6Var == null ? "" : zq6Var.b());
            sb.append(d(false) == null ? "" : b(d(false)));
            if (h(false) != null) {
                strB = b(h(false));
            }
            sb.append(strB);
        } catch (SdpException unused) {
        }
        return sb.toString();
    }
}
