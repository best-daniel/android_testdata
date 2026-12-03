package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dk5 {
    public static final dk5 g = new dk5("HAETAE-2", 2, 4, 1474, 480, 96, new in0[]{new in0(0, 382), new in0(382, 246), new in0(628, 65), new in0(693, 7), new in0(700, 1), new in0(701, 1), new in0(702, 1), new in0(703, 1), new in0(704, 1), new in0(705, 1), new in0(706, 7), new in0(713, 65), new in0(778, 246)}, new in0[]{new in0(0, 1), new in0(1, 1), new in0(2, 1), new in0(3, 5), new in0(8, 58), new in0(66, 246), new in0(312, 398), new in0(710, 247), new in0(957, 59), new in0(1016, 5), new in0(1021, 1), new in0(1022, 1), new in0(1023, 1)});
    public static final dk5 h = new dk5("HAETAE-3", 3, 6, 2349, 480, 96, new in0[]{new in0(0, 266), new in0(266, 213), new in0(479, 113), new in0(592, 40), new in0(632, 9), new in0(641, 1), new in0(642, 1), new in0(643, 1), new in0(644, 1), new in0(645, 1), new in0(646, 1), new in0(647, 1), new in0(648, 1), new in0(649, 9), new in0(658, 40), new in0(698, 113), new in0(811, 213)}, new in0[]{new in0(0, 1), new in0(1, 1), new in0(2, 1), new in0(3, 1), new in0(4, 8), new in0(12, 37), new in0(49, 112), new in0(161, 216), new in0(377, 269), new in0(646, 216), new in0(862, 112), new in0(974, 38), new in0(1012, 8), new in0(1020, 1), new in0(1021, 1), new in0(1022, 1), new in0(1023, 1)});
    public static final dk5 i = new dk5("HAETAE-5", 4, 7, 2948, 512, 64, new in0[]{new in0(0, 122), new in0(122, 117), new in0(239, 102), new in0(341, 81), new in0(422, 59), new in0(481, 39), new in0(520, 23), new in0(543, 13), new in0(556, 6), new in0(562, 3), new in0(565, 1), new in0(566, 1), new in0(567, 1), new in0(568, 1), new in0(569, 1), new in0(570, 1), new in0(571, 1), new in0(572, 1), new in0(573, 1), new in0(574, 1), new in0(575, 1), new in0(576, 1), new in0(577, 1), new in0(578, 1), new in0(579, 3), new in0(582, 6), new in0(588, 13), new in0(601, 24), new in0(625, 39), new in0(664, 59), new in0(723, 81), new in0(804, 102), new in0(906, 118)}, new in0[]{new in0(0, 1), new in0(1, 1), new in0(2, 1), new in0(3, 1), new in0(4, 2), new in0(6, 13), new in0(19, 48), new in0(67, 118), new in0(185, 204), new in0(389, 245), new in0(634, 204), new in0(838, 118), new in0(956, 48), new in0(1004, 14), new in0(1018, 2), new in0(1020, 1), new in0(1021, 1), new in0(1022, 1), new in0(1023, 1)});
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public dk5(String str, int i2, int i3, int i4, int i5, int i6, in0[] in0VarArr, in0[] in0VarArr2) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        a(in0VarArr);
        a(in0VarArr2);
        int i7 = (i5 * i2) + 32;
        this.e = i7;
        this.f = (i2 * i6) + ((i3 - 1) * 64) + i7 + 32;
    }

    public static void a(in0[] in0VarArr) {
        short[] sArr = new short[1024];
        for (int i2 = 0; i2 < in0VarArr.length; i2++) {
            in0 in0Var = in0VarArr[i2];
            int i3 = in0Var.a & 65535;
            int i4 = in0Var.b & 65535;
            for (int i5 = 0; i5 < i4; i5++) {
                sArr[i3 + i5] = (short) i2;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(this.a);
        sb.append(" (K=");
        sb.append(this.b);
        sb.append(", L=");
        sb.append(this.c);
        sb.append(", signature=");
        return ch0.h(this.d, " bytes)", sb);
    }
}
