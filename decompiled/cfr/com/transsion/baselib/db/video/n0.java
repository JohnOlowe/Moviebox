/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import androidx.room.RoomDatabase;
import androidx.room.e;
import androidx.room.g;
import androidx.room.util.k;
import com.transsion.baselib.db.video.UGCVideoDetailPlayBean;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao;
import com.transsion.baselib.db.video.UGCVideoDetailPlayDao$DefaultImpls;
import com.transsion.baselib.db.video.a0;
import com.transsion.baselib.db.video.b0;
import com.transsion.baselib.db.video.c0;
import com.transsion.baselib.db.video.d0;
import com.transsion.baselib.db.video.e0;
import com.transsion.baselib.db.video.f0;
import com.transsion.baselib.db.video.g0;
import com.transsion.baselib.db.video.h0;
import com.transsion.baselib.db.video.i0;
import com.transsion.baselib.db.video.j0;
import com.transsion.baselib.db.video.k0;
import com.transsion.baselib.db.video.l0;
import com.transsion.baselib.db.video.m0;
import com.transsion.baselib.db.video.n0$a;
import com.transsion.baselib.db.video.n0$b;
import com.transsion.baselib.db.video.n0$c;
import com.transsion.baselib.db.video.v;
import com.transsion.baselib.db.video.w;
import com.transsion.baselib.db.video.x;
import com.transsion.baselib.db.video.y;
import com.transsion.baselib.db.video.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import z3.b;

public final class n0
implements UGCVideoDetailPlayDao {
    private final RoomDatabase a;
    private final g b;
    private final e c;
    private final e d;

    public n0(RoomDatabase object) {
        this.a = object;
        this.b = object = new n0$a(this);
        this.c = object = new n0$b(this);
        this.d = object = new n0$c(this);
    }

    public static /* synthetic */ Unit A(long l8, String string2, long l9, int n8, String string3, b b9) {
        return n0.f0(l8, string2, l9, n8, string3, b9);
    }

    public static /* synthetic */ List B(int n8, int n9, b b9) {
        return n0.c0(n8, n9, b9);
    }

    public static /* synthetic */ List C(String string2, int n8, int n9, b b9) {
        return n0.S(string2, n8, n9, b9);
    }

    public static /* synthetic */ List D(int n8, int n9, b b9) {
        return n0.T(n8, n9, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean E(String string2, String string3, b b9) {
        return n0.X(string2, string3, b9);
    }

    public static /* synthetic */ Unit F(n0 n02, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, b b9) {
        return n02.e0(uGCVideoDetailPlayBean, b9);
    }

    public static /* synthetic */ List G(String string2, int n8, int n9, b b9) {
        return n0.b0(string2, n8, n9, b9);
    }

    public static /* synthetic */ Unit H(String string2, String string3, b b9) {
        return n0.g0(string2, string3, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean I(String string2, String string3, String string4, b b9) {
        return n0.Z(string2, string3, string4, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean J(String string2, String string3, b b9) {
        return n0.a0(string2, string3, b9);
    }

    public static /* synthetic */ Unit K(b b9) {
        return n0.Q(b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean L(String string2, b b9) {
        return n0.U(string2, b9);
    }

    public static /* synthetic */ Unit M(String string2, b b9) {
        return n0.R(string2, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean N(String string2, String string3, b b9) {
        return n0.W(string2, string3, b9);
    }

    public static /* synthetic */ Unit O(n0 n02, UGCVideoDetailPlayBean uGCVideoDetailPlayBean, b b9) {
        return n02.d0(uGCVideoDetailPlayBean, b9);
    }

    public static List P() {
        return Collections.emptyList();
    }

    private static /* synthetic */ Unit Q(b autoCloseable) {
        Object object = "DELETE FROM UGC_VIDEO_DETAIL_PLAY";
        autoCloseable = autoCloseable.D0((String)object);
        try {
            autoCloseable.A0();
            object = Unit.a;
            return object;
        }
        finally {
            autoCloseable.close();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit R(String object, b autoCloseable) {
        Throwable throwable2;
        block4: {
            block3: {
                String string2 = "DELETE FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId=?";
                autoCloseable = autoCloseable.D0(string2);
                int n8 = 1;
                if (object == null) {
                    try {
                        autoCloseable.g(n8);
                        break block3;
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                autoCloseable.j(n8, (String)object);
            }
            autoCloseable.A0();
            object = Unit.a;
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List S(String string2, int n8, int n9, b b9) {
        int n10;
        int n11;
        z3.e e9;
        ArrayList<Object> arrayList;
        Object object;
        block64: {
            Throwable throwable2;
            block63: {
                block62: {
                    object = string2;
                    arrayList = b9;
                    e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' AND rowid IN (SELECT rowid FROM (SELECT rowid, collectionId, MAX(timeStamp) as maxTimeStamp FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' GROUP BY collectionId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
                    n11 = 1;
                    if (string2 == null) {
                        try {
                            e9.g(n11);
                            break block62;
                        }
                        catch (Throwable throwable2) {
                            break block63;
                        }
                    }
                    e9.j(n11, string2);
                }
                n10 = 2;
                if (object == null) {
                    e9.g(n10);
                    break block64;
                } else {
                    e9.j(n10, (String)object);
                }
                break block64;
            }
            e9.close();
            throw throwable2;
        }
        int n12 = 3;
        n10 = n8;
        long l8 = n8;
        e9.c(n12, l8);
        n12 = 4;
        n10 = n9;
        l8 = n9;
        e9.c(n12, l8);
        object = "collectionId";
        n12 = k.d(e9, (String)object);
        String string3 = "ugcVideoId";
        n10 = k.d(e9, string3);
        Object object2 = "progress";
        int n13 = k.d(e9, (String)object2);
        Object object3 = "title";
        int n14 = k.d(e9, (String)object3);
        String string4 = "coverUrl";
        int n15 = k.d(e9, string4);
        String string5 = "thumbnail";
        int n16 = k.d(e9, string5);
        String string6 = "position";
        int n17 = k.d(e9, string6);
        String string7 = "type";
        int n18 = k.d(e9, string7);
        String string8 = "cateLev1Id";
        int n19 = k.d(e9, string8);
        String string9 = "cateLev2Id";
        int n20 = k.d(e9, string9);
        String string10 = "cateLev3Id";
        int n21 = k.d(e9, string10);
        String string11 = "cateLev4Id";
        int n22 = k.d(e9, string11);
        String string12 = "timeStamp";
        int n23 = k.d(e9, string12);
        String string13 = "subtitleSelectId";
        int n24 = k.d(e9, string13);
        arrayList = "totalDuration";
        int n25 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "subjectDurationSeconds";
        n8 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "averageHueLight";
        n9 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "subjectType";
        int n26 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "hasDelete";
        int n27 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "playMode";
        int n28 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadUrl";
        int n29 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadResid";
        int n30 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadFilePath";
        int n31 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadSize";
        int n32 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdStartTimeStamp";
        int n33 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdEndTimeStamp";
        int n34 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardPlayed";
        int n35 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardUnlock";
        int n36 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardFree";
        int n37 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "ops";
        int n38 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "uid";
        int n39 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "userName";
        int n40 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "userAvatar";
        int n41 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "description";
        int n42 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "videoStyle";
        int n43 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = "kidId";
        int n44 = n11 = k.d(e9, (String)((Object)arrayList));
        arrayList = new ArrayList<Object>();
        while (true) {
            String string14;
            String string15;
            String string16;
            String string17;
            String string18;
            String string19;
            String string20;
            boolean bl;
            boolean bl2;
            boolean bl3;
            Long l9;
            int n45;
            Long l10;
            String string21;
            String string22;
            String string23;
            String string24;
            String string25;
            boolean bl4;
            Object object4;
            Object object5;
            Object object6;
            Long l11;
            Object object7;
            Object object8;
            Object object9;
            Object object10;
            Object object11;
            long l12;
            Object object12;
            int n46;
            String string26;
            String string27;
            int n47;
            String string28;
            int n48;
            if ((n48 = e9.A0()) == 0) {
                e9.close();
                return arrayList;
            }
            n48 = e9.isNull(n12);
            String string29 = null;
            String string30 = n48 != 0 ? null : (string28 = e9.n0(n12));
            n48 = e9.isNull(n10);
            String string31 = n48 != 0 ? null : (string28 = e9.n0(n10));
            long l13 = e9.getLong(n13);
            n48 = e9.isNull(n14);
            String string32 = n48 != 0 ? null : (string28 = e9.n0(n14));
            n48 = e9.isNull(n15);
            String string33 = n48 != 0 ? null : (string28 = e9.n0(n15));
            n48 = e9.isNull(n16);
            if (n48 != 0) {
                n48 = n10;
                n47 = n13;
                string27 = null;
            } else {
                string28 = e9.n0(n16);
                n47 = n13;
                string27 = string28;
                n48 = n10;
            }
            l8 = e9.getLong(n17);
            n10 = (int)l8;
            n13 = e9.isNull(n18) ? 1 : 0;
            if (n13 != 0) {
                string26 = null;
            } else {
                object2 = e9.n0(n18);
                string26 = object2;
            }
            n13 = e9.isNull(n19) ? 1 : 0;
            if (n13 != 0) {
                n46 = n14;
                object12 = null;
            } else {
                n46 = n14;
                l12 = e9.getLong(n19);
                n13 = (int)l12;
                object12 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n20) ? 1 : 0;
            if (n13 != 0) {
                object11 = null;
            } else {
                l12 = e9.getLong(n20);
                n13 = (int)l12;
                object11 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n21) ? 1 : 0;
            if (n13 != 0) {
                object10 = null;
            } else {
                l12 = e9.getLong(n21);
                n13 = (int)l12;
                object10 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n22) ? 1 : 0;
            if (n13 != 0) {
                object9 = null;
            } else {
                l12 = e9.getLong(n22);
                n13 = (int)l12;
                object9 = object2 = Integer.valueOf(n13);
            }
            long l14 = e9.getLong(n23);
            n13 = e9.isNull(n24) ? 1 : 0;
            if (n13 != 0) {
                n13 = n25;
                object8 = null;
            } else {
                object8 = object2 = e9.n0(n24);
                n13 = n25;
            }
            n14 = e9.isNull(n13) ? 1 : 0;
            if (n14 != 0) {
                n14 = n8;
                object7 = null;
            } else {
                long l15 = e9.getLong(n13);
                object7 = object3 = Long.valueOf(l15);
                n14 = n8;
            }
            boolean bl5 = e9.isNull(n14);
            if (bl5) {
                n25 = n12;
                l11 = null;
            } else {
                long l16 = e9.getLong(n14);
                object6 = l16;
                n25 = n12;
                l11 = object6;
            }
            n12 = n9;
            bl5 = e9.isNull(n9);
            if (bl5) {
                n12 = n26;
                object5 = null;
            } else {
                object6 = e9.n0(n9);
                n12 = n26;
                object5 = object6;
            }
            n26 = e9.isNull(n12) ? 1 : 0;
            if (n26 != 0) {
                n26 = n13;
                n8 = n14;
                n13 = n27;
                object4 = null;
            } else {
                n26 = n13;
                n8 = n14;
                l12 = e9.getLong(n12);
                n13 = (int)l12;
                object4 = object2 = Integer.valueOf(n13);
                n13 = n27;
            }
            n27 = n15;
            long l17 = e9.getLong(n13);
            n14 = (int)l17;
            if (n14 != 0) {
                n14 = n28;
                bl4 = true;
            } else {
                n14 = n28;
                bl4 = false;
            }
            n28 = e9.isNull(n14) ? 1 : 0;
            if (n28 != 0) {
                n15 = n29;
                string25 = null;
            } else {
                string25 = string24 = e9.n0(n14);
                n15 = n29;
            }
            n29 = e9.isNull(n15) ? 1 : 0;
            if (n29 != 0) {
                n29 = n12;
                n12 = n30;
                string23 = null;
            } else {
                String string34;
                string23 = string34 = e9.n0(n15);
                n29 = n12;
                n12 = n30;
            }
            n30 = e9.isNull(n12) ? 1 : 0;
            if (n30 != 0) {
                n30 = n12;
                n12 = n31;
                string22 = null;
            } else {
                String string35;
                string22 = string35 = e9.n0(n12);
                n30 = n12;
                n12 = n31;
            }
            n31 = e9.isNull(n12) ? 1 : 0;
            if (n31 != 0) {
                n31 = n12;
                n12 = n32;
                string21 = null;
            } else {
                String string36;
                string21 = string36 = e9.n0(n12);
                n31 = n12;
                n12 = n32;
            }
            long l18 = e9.getLong(n12);
            n32 = n12;
            n12 = n33;
            n33 = e9.isNull(n33) ? 1 : 0;
            if (n33 != 0) {
                n33 = n12;
                n12 = n34;
                l10 = null;
            } else {
                Long l19;
                long l20 = e9.getLong(n12);
                l10 = l19 = Long.valueOf(l20);
                n33 = n12;
                n12 = n34;
            }
            n34 = e9.isNull(n12) ? 1 : 0;
            if (n34 != 0) {
                n34 = n12;
                n45 = n14;
                n12 = n35;
                l9 = null;
            } else {
                long l21 = e9.getLong(n12);
                Long l22 = l21;
                n45 = n14;
                l9 = l22;
                n34 = n12;
                n12 = n35;
            }
            n35 = n13;
            l12 = e9.getLong(n12);
            n13 = (int)l12;
            if (n13 != 0) {
                n13 = n36;
                bl3 = true;
            } else {
                n13 = n36;
                bl3 = false;
            }
            n36 = n15;
            l17 = e9.getLong(n13);
            n14 = (int)l17;
            if (n14 != 0) {
                n14 = n37;
                bl2 = true;
            } else {
                n14 = n37;
                bl2 = false;
            }
            n37 = n16;
            long l23 = e9.getLong(n14);
            n15 = (int)l23;
            if (n15 != 0) {
                n15 = n38;
                bl = true;
            } else {
                n15 = n38;
                bl = false;
            }
            n16 = e9.isNull(n15) ? 1 : 0;
            if (n16 != 0) {
                n16 = n39;
                string20 = null;
            } else {
                string20 = string5 = e9.n0(n15);
                n16 = n39;
            }
            n28 = e9.isNull(n16) ? 1 : 0;
            if (n28 != 0) {
                n28 = n12;
                n12 = n40;
                string19 = null;
            } else {
                string19 = string24 = e9.n0(n16);
                n28 = n12;
                n12 = n40;
            }
            n38 = e9.isNull(n12) ? 1 : 0;
            if (n38 != 0) {
                n40 = n12;
                n12 = n41;
                string18 = null;
            } else {
                string17 = e9.n0(n12);
                n40 = n12;
                string18 = string17;
                n12 = n41;
            }
            n38 = e9.isNull(n12) ? 1 : 0;
            if (n38 != 0) {
                n41 = n12;
                n12 = n42;
                string16 = null;
            } else {
                string17 = e9.n0(n12);
                n41 = n12;
                string16 = string17;
                n12 = n42;
            }
            n38 = e9.isNull(n12) ? 1 : 0;
            if (n38 != 0) {
                n42 = n12;
                n12 = n43;
                string15 = null;
            } else {
                string17 = e9.n0(n12);
                n42 = n12;
                string15 = string17;
                n12 = n43;
            }
            n38 = e9.isNull(n12) ? 1 : 0;
            if (n38 != 0) {
                n43 = n12;
                n12 = n44;
                string14 = null;
            } else {
                string17 = e9.n0(n12);
                n43 = n12;
                string14 = string17;
                n12 = n44;
            }
            n38 = e9.isNull(n12) ? 1 : 0;
            if (n38 == 0) {
                string29 = e9.n0(n12);
            }
            n44 = n12;
            object6 = object;
            object = new UGCVideoDetailPlayBean(string30, string31, l13, string32, string33, string27, n10, string26, (Integer)object12, (Integer)object11, (Integer)object10, (Integer)object9, l14, (String)object8, (Long)object7, l11, (String)object5, (Integer)object4, bl4, string25, string23, string22, string21, l18, l10, l9, bl3, bl2, bl, string20, string19, string18, string16, string15, string14, string29);
            arrayList.add(object);
            n12 = n25;
            n38 = n15;
            n39 = n16;
            n25 = n26;
            n15 = n27;
            n26 = n29;
            n27 = n35;
            n29 = n36;
            n16 = n37;
            n10 = n48;
            n36 = n13;
            n37 = n14;
            n35 = n28;
            n13 = n47;
            n14 = n46;
            n28 = n45;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List T(int n8, int n9, b b9) {
        Throwable throwable2;
        AutoCloseable autoCloseable;
        block58: {
            ArrayList<Object> arrayList = "SELECT * FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' AND rowid IN (SELECT rowid FROM (SELECT rowid, collectionId, MAX(timeStamp) as maxTimeStamp FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId NOT LIKE 'SINGLE_%' GROUP BY collectionId)) ORDER BY timeStamp DESC LIMIT ? OFFSET ?";
            autoCloseable = b9;
            autoCloseable = b9.D0((String)((Object)arrayList));
            int n10 = n8;
            long l8 = n8;
            n10 = 1;
            try {
                int n11;
                autoCloseable.c(n10, l8);
                int n12 = 2;
                int n13 = n9;
                long l9 = n9;
                autoCloseable.c(n12, l9);
                String string2 = "collectionId";
                n12 = k.d((z3.e)autoCloseable, string2);
                Object object = "ugcVideoId";
                n13 = k.d((z3.e)autoCloseable, (String)object);
                Object object2 = "progress";
                int n14 = k.d((z3.e)autoCloseable, (String)object2);
                String string3 = "title";
                int n15 = k.d((z3.e)autoCloseable, string3);
                String string4 = "coverUrl";
                int n16 = k.d((z3.e)autoCloseable, string4);
                String string5 = "thumbnail";
                int n17 = k.d((z3.e)autoCloseable, string5);
                String string6 = "position";
                int n18 = k.d((z3.e)autoCloseable, string6);
                String string7 = "type";
                int n19 = k.d((z3.e)autoCloseable, string7);
                String string8 = "cateLev1Id";
                int n20 = k.d((z3.e)autoCloseable, string8);
                String string9 = "cateLev2Id";
                int n21 = k.d((z3.e)autoCloseable, string9);
                String string10 = "cateLev3Id";
                int n22 = k.d((z3.e)autoCloseable, string10);
                String string11 = "cateLev4Id";
                int n23 = k.d((z3.e)autoCloseable, string11);
                String string12 = "timeStamp";
                int n24 = k.d((z3.e)autoCloseable, string12);
                String string13 = "subtitleSelectId";
                int n25 = k.d((z3.e)autoCloseable, string13);
                arrayList = "totalDuration";
                n9 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "subjectDurationSeconds";
                int n26 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "averageHueLight";
                int n27 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "subjectType";
                int n28 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "hasDelete";
                int n29 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "playMode";
                int n30 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadUrl";
                int n31 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadResid";
                int n32 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadFilePath";
                int n33 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadSize";
                int n34 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdStartTimeStamp";
                int n35 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdEndTimeStamp";
                int n36 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardPlayed";
                int n37 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardUnlock";
                int n38 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardFree";
                int n39 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "ops";
                int n40 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "uid";
                int n41 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "userName";
                int n42 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "userAvatar";
                int n43 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "description";
                int n44 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "videoStyle";
                int n45 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "kidId";
                int n46 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = new ArrayList<Object>();
                while ((n11 = autoCloseable.A0()) != 0) {
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    Object object3;
                    boolean bl;
                    boolean bl2;
                    boolean bl3;
                    Long l10;
                    int n47;
                    Long l11;
                    String string19;
                    String string20;
                    String string21;
                    String string22;
                    String string23;
                    boolean bl4;
                    long l12;
                    Object object4;
                    String string24;
                    Object object5;
                    Long l13;
                    Object object6;
                    Object object7;
                    Object object8;
                    Object object9;
                    Object object10;
                    Object object11;
                    int n48;
                    String string25;
                    String string26;
                    int n49;
                    String string27;
                    n11 = autoCloseable.isNull(n12);
                    String string28 = null;
                    String string29 = n11 != 0 ? null : (string27 = autoCloseable.n0(n12));
                    n11 = autoCloseable.isNull(n13);
                    String string30 = n11 != 0 ? null : (string27 = autoCloseable.n0(n13));
                    long l14 = autoCloseable.getLong(n14);
                    n11 = autoCloseable.isNull(n15);
                    String string31 = n11 != 0 ? null : (string27 = autoCloseable.n0(n15));
                    n11 = autoCloseable.isNull(n16);
                    String string32 = n11 != 0 ? null : (string27 = autoCloseable.n0(n16));
                    n11 = autoCloseable.isNull(n17);
                    if (n11 != 0) {
                        n11 = n12;
                        n49 = n13;
                        string26 = null;
                    } else {
                        string27 = autoCloseable.n0(n17);
                        n49 = n13;
                        string26 = string27;
                        n11 = n12;
                    }
                    l8 = autoCloseable.getLong(n18);
                    n12 = (int)l8;
                    n13 = autoCloseable.isNull(n19) ? 1 : 0;
                    if (n13 != 0) {
                        string25 = null;
                    } else {
                        object = autoCloseable.n0(n19);
                        string25 = object;
                    }
                    n13 = autoCloseable.isNull(n20) ? 1 : 0;
                    if (n13 != 0) {
                        n48 = n14;
                        object11 = null;
                    } else {
                        n48 = n14;
                        l9 = autoCloseable.getLong(n20);
                        n13 = (int)l9;
                        object11 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n21) ? 1 : 0;
                    if (n13 != 0) {
                        object10 = null;
                    } else {
                        l9 = autoCloseable.getLong(n21);
                        n13 = (int)l9;
                        object10 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n22) ? 1 : 0;
                    if (n13 != 0) {
                        object9 = null;
                    } else {
                        l9 = autoCloseable.getLong(n22);
                        n13 = (int)l9;
                        object9 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n23) ? 1 : 0;
                    if (n13 != 0) {
                        object8 = null;
                    } else {
                        l9 = autoCloseable.getLong(n23);
                        n13 = (int)l9;
                        object8 = object = Integer.valueOf(n13);
                    }
                    long l15 = autoCloseable.getLong(n24);
                    n13 = autoCloseable.isNull(n25) ? 1 : 0;
                    if (n13 != 0) {
                        n13 = n9;
                        object7 = null;
                    } else {
                        object7 = object = autoCloseable.n0(n25);
                        n13 = n9;
                    }
                    n14 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n14 != 0) {
                        n14 = n26;
                        object6 = null;
                    } else {
                        long l16 = autoCloseable.getLong(n13);
                        object6 = object2 = Long.valueOf(l16);
                        n14 = n26;
                    }
                    boolean bl5 = autoCloseable.isNull(n14);
                    if (bl5) {
                        n9 = n13;
                        n13 = n27;
                        l13 = null;
                    } else {
                        long l17 = autoCloseable.getLong(n14);
                        object5 = l17;
                        n9 = n13;
                        n13 = n27;
                        l13 = object5;
                    }
                    n27 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n27 != 0) {
                        n27 = n13;
                        n13 = n28;
                        string24 = null;
                    } else {
                        String string33;
                        string24 = string33 = autoCloseable.n0(n13);
                        n27 = n13;
                        n13 = n28;
                    }
                    n28 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n28 != 0) {
                        n28 = n14;
                        n26 = n15;
                        n14 = n29;
                        object4 = null;
                    } else {
                        n28 = n14;
                        n26 = n15;
                        l12 = autoCloseable.getLong(n13);
                        n14 = (int)l12;
                        object4 = object2 = Integer.valueOf(n14);
                        n14 = n29;
                    }
                    n29 = n16;
                    long l18 = autoCloseable.getLong(n14);
                    n15 = (int)l18;
                    if (n15 != 0) {
                        n15 = n30;
                        bl4 = true;
                    } else {
                        n15 = n30;
                        bl4 = false;
                    }
                    n30 = autoCloseable.isNull(n15) ? 1 : 0;
                    if (n30 != 0) {
                        n16 = n31;
                        string23 = null;
                    } else {
                        string23 = string22 = autoCloseable.n0(n15);
                        n16 = n31;
                    }
                    n31 = autoCloseable.isNull(n16) ? 1 : 0;
                    if (n31 != 0) {
                        n31 = n13;
                        n13 = n32;
                        string21 = null;
                    } else {
                        String string34;
                        string21 = string34 = autoCloseable.n0(n16);
                        n31 = n13;
                        n13 = n32;
                    }
                    n32 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n32 != 0) {
                        n32 = n13;
                        n13 = n33;
                        string20 = null;
                    } else {
                        String string35;
                        string20 = string35 = autoCloseable.n0(n13);
                        n32 = n13;
                        n13 = n33;
                    }
                    n33 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n33 != 0) {
                        n33 = n13;
                        n13 = n34;
                        string19 = null;
                    } else {
                        String string36;
                        string19 = string36 = autoCloseable.n0(n13);
                        n33 = n13;
                        n13 = n34;
                    }
                    long l19 = autoCloseable.getLong(n13);
                    n34 = n13;
                    n13 = n35;
                    n35 = autoCloseable.isNull(n35) ? 1 : 0;
                    if (n35 != 0) {
                        n35 = n13;
                        n13 = n36;
                        l11 = null;
                    } else {
                        Long l20;
                        long l21 = autoCloseable.getLong(n13);
                        l11 = l20 = Long.valueOf(l21);
                        n35 = n13;
                        n13 = n36;
                    }
                    n36 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n36 != 0) {
                        n36 = n13;
                        n47 = n15;
                        n13 = n37;
                        l10 = null;
                    } else {
                        long l22 = autoCloseable.getLong(n13);
                        Long l23 = l22;
                        n47 = n15;
                        l10 = l23;
                        n36 = n13;
                        n13 = n37;
                    }
                    n37 = n14;
                    l12 = autoCloseable.getLong(n13);
                    n14 = (int)l12;
                    if (n14 != 0) {
                        n14 = n38;
                        bl3 = true;
                    } else {
                        n14 = n38;
                        bl3 = false;
                    }
                    n38 = n16;
                    l18 = autoCloseable.getLong(n14);
                    n15 = (int)l18;
                    n16 = n13;
                    if (n15 != 0) {
                        n15 = n39;
                        bl2 = true;
                    } else {
                        n15 = n39;
                        bl2 = false;
                    }
                    n39 = n14;
                    l9 = autoCloseable.getLong(n15);
                    n13 = (int)l9;
                    if (n13 != 0) {
                        n13 = n40;
                        bl = true;
                    } else {
                        n13 = n40;
                        bl = false;
                    }
                    n14 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n14 != 0) {
                        n14 = n41;
                        object3 = null;
                    } else {
                        object3 = object2 = autoCloseable.n0(n13);
                        n14 = n41;
                    }
                    n30 = autoCloseable.isNull(n14) ? 1 : 0;
                    if (n30 != 0) {
                        n40 = n13;
                        n13 = n42;
                        string18 = null;
                    } else {
                        string22 = autoCloseable.n0(n14);
                        n40 = n13;
                        string18 = string22;
                        n13 = n42;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n42 = n13;
                        n13 = n43;
                        string17 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n42 = n13;
                        string17 = string22;
                        n13 = n43;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n43 = n13;
                        n13 = n44;
                        string16 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n43 = n13;
                        string16 = string22;
                        n13 = n44;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n44 = n13;
                        n13 = n45;
                        string15 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n44 = n13;
                        string15 = string22;
                        n13 = n45;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n45 = n13;
                        n13 = n46;
                        string14 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n45 = n13;
                        string14 = string22;
                        n13 = n46;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 == 0) {
                        string28 = autoCloseable.n0(n13);
                    }
                    n46 = n13;
                    object5 = object;
                    object = new UGCVideoDetailPlayBean(string29, string30, l14, string31, string32, string26, n12, string25, (Integer)object11, (Integer)object10, (Integer)object9, (Integer)object8, l15, (String)object7, (Long)object6, l13, string24, (Integer)object4, bl4, string23, string21, string20, string19, l19, l11, l10, bl3, bl2, bl, (String)object3, string18, string17, string16, string15, string14, string28);
                    arrayList.add(object);
                    n41 = n14;
                    n12 = n11;
                    n13 = n49;
                    n14 = n48;
                    n30 = n47;
                    int n50 = n15;
                    n15 = n26;
                    n26 = n28;
                    n28 = n31;
                    n31 = n38;
                    n38 = n39;
                    n39 = n50;
                    int n51 = n37;
                    n37 = n16;
                    n16 = n29;
                    n29 = n51;
                }
            }
            catch (Throwable throwable2) {
                break block58;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean U(String string2, b b9) {
        Throwable throwable2;
        z3.e e9;
        block56: {
            int n8;
            Object object;
            String string3;
            block55: {
                string3 = string2;
                object = b9;
                e9 = b9.D0("SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId = ? AND collectionId NOT LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block55;
                    }
                    catch (Throwable throwable2) {
                        break block56;
                    }
                }
                e9.j(n8, string2);
            }
            string3 = "collectionId";
            int n9 = k.d(e9, string3);
            Object object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string4 = "progress";
            int n11 = k.d(e9, string4);
            String string5 = "title";
            int n12 = k.d(e9, string5);
            String string6 = "coverUrl";
            int n13 = k.d(e9, string6);
            String string7 = "thumbnail";
            int n14 = k.d(e9, string7);
            String string8 = "position";
            int n15 = k.d(e9, string8);
            String string9 = "type";
            int n16 = k.d(e9, string9);
            String string10 = "cateLev1Id";
            int n17 = k.d(e9, string10);
            String string11 = "cateLev2Id";
            int n18 = k.d(e9, string11);
            String string12 = "cateLev3Id";
            int n19 = k.d(e9, string12);
            String string13 = "cateLev4Id";
            int n20 = k.d(e9, string13);
            String string14 = "timeStamp";
            int n21 = k.d(e9, string14);
            String string15 = "subtitleSelectId";
            int n22 = k.d(e9, string15);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                Object object23;
                String string16;
                bl = e9.isNull(n9);
                String string17 = bl ? null : (string3 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string18 = n9 != 0 ? null : (string3 = e9.n0(n10));
                long l9 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string3 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string3 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string3 = e9.n0(n14));
                long l10 = e9.getLong(n15);
                n9 = (int)l10;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string16 = null;
                } else {
                    object2 = e9.n0(n16);
                    string16 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l10 = e9.getLong(n17);
                    n10 = (int)l10;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l10 = e9.getLong(n18);
                    n10 = (int)l10;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l10 = e9.getLong(n19);
                    n10 = (int)l10;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l10 = e9.getLong(n20);
                    n10 = (int)l10;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l11 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l10);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l10);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l10 = e9.getLong(n10);
                    n10 = (int)l10;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l10 = e9.getLong(n10);
                n10 = (int)l10;
                n11 = 0;
                string4 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l12 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string22 = object3;
                object3 = new UGCVideoDetailPlayBean(string17, string18, l9, string19, string20, string21, n9, string16, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l11, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l12, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string22);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean V(String string2, b b9) {
        Throwable throwable2;
        z3.e e9;
        block56: {
            int n8;
            Object object;
            String string3;
            block55: {
                string3 = string2;
                object = b9;
                e9 = b9.D0("SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE collectionId = ? ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block55;
                    }
                    catch (Throwable throwable2) {
                        break block56;
                    }
                }
                e9.j(n8, string2);
            }
            string3 = "collectionId";
            int n9 = k.d(e9, string3);
            Object object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string4 = "progress";
            int n11 = k.d(e9, string4);
            String string5 = "title";
            int n12 = k.d(e9, string5);
            String string6 = "coverUrl";
            int n13 = k.d(e9, string6);
            String string7 = "thumbnail";
            int n14 = k.d(e9, string7);
            String string8 = "position";
            int n15 = k.d(e9, string8);
            String string9 = "type";
            int n16 = k.d(e9, string9);
            String string10 = "cateLev1Id";
            int n17 = k.d(e9, string10);
            String string11 = "cateLev2Id";
            int n18 = k.d(e9, string11);
            String string12 = "cateLev3Id";
            int n19 = k.d(e9, string12);
            String string13 = "cateLev4Id";
            int n20 = k.d(e9, string13);
            String string14 = "timeStamp";
            int n21 = k.d(e9, string14);
            String string15 = "subtitleSelectId";
            int n22 = k.d(e9, string15);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                Object object23;
                String string16;
                bl = e9.isNull(n9);
                String string17 = bl ? null : (string3 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string18 = n9 != 0 ? null : (string3 = e9.n0(n10));
                long l9 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string3 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string3 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string3 = e9.n0(n14));
                long l10 = e9.getLong(n15);
                n9 = (int)l10;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string16 = null;
                } else {
                    object2 = e9.n0(n16);
                    string16 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l10 = e9.getLong(n17);
                    n10 = (int)l10;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l10 = e9.getLong(n18);
                    n10 = (int)l10;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l10 = e9.getLong(n19);
                    n10 = (int)l10;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l10 = e9.getLong(n20);
                    n10 = (int)l10;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l11 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l10);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l10);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l10 = e9.getLong(n10);
                    n10 = (int)l10;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l10 = e9.getLong(n10);
                n10 = (int)l10;
                n11 = 0;
                string4 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l12 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string22 = object3;
                object3 = new UGCVideoDetailPlayBean(string17, string18, l9, string19, string20, string21, n9, string16, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l11, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l12, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string22);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean W(String string2, String string3, b b9) {
        Throwable throwable2;
        z3.e e9;
        block58: {
            int n8;
            Object object;
            Object object2;
            String string4;
            block57: {
                string4 = string2;
                object2 = string3;
                object = b9;
                e9 = b9.D0("SELECT * FROM UGC_VIDEO_DETAIL_PLAY WHERE ugcVideoId = ? AND collectionId = ? ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block57;
                    }
                    catch (Throwable throwable2) {
                        break block58;
                    }
                }
                e9.j(n8, string2);
            }
            int n9 = 2;
            if (object2 == null) {
                e9.g(n9);
            } else {
                e9.j(n9, (String)object2);
            }
            string4 = "collectionId";
            n9 = k.d(e9, string4);
            object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string5 = "progress";
            int n11 = k.d(e9, string5);
            String string6 = "title";
            int n12 = k.d(e9, string6);
            String string7 = "coverUrl";
            int n13 = k.d(e9, string7);
            String string8 = "thumbnail";
            int n14 = k.d(e9, string8);
            String string9 = "position";
            int n15 = k.d(e9, string9);
            String string10 = "type";
            int n16 = k.d(e9, string10);
            String string11 = "cateLev1Id";
            int n17 = k.d(e9, string11);
            String string12 = "cateLev2Id";
            int n18 = k.d(e9, string12);
            String string13 = "cateLev3Id";
            int n19 = k.d(e9, string13);
            String string14 = "cateLev4Id";
            int n20 = k.d(e9, string14);
            String string15 = "timeStamp";
            int n21 = k.d(e9, string15);
            String string16 = "subtitleSelectId";
            int n22 = k.d(e9, string16);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                long l9;
                Object object23;
                String string17;
                bl = e9.isNull(n9);
                String string18 = bl ? null : (string4 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string4 = e9.n0(n10));
                long l10 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string4 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string4 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string22 = n9 != 0 ? null : (string4 = e9.n0(n14));
                long l11 = e9.getLong(n15);
                n9 = (int)l11;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string17 = null;
                } else {
                    object2 = e9.n0(n16);
                    string17 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l9 = e9.getLong(n17);
                    n10 = (int)l9;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l9 = e9.getLong(n18);
                    n10 = (int)l9;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l9 = e9.getLong(n19);
                    n10 = (int)l9;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l9 = e9.getLong(n20);
                    n10 = (int)l9;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l12 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l9);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l9);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l9 = e9.getLong(n10);
                    n10 = (int)l9;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l9 = e9.getLong(n10);
                n10 = (int)l9;
                n11 = 0;
                string5 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l13 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string23 = object3;
                object3 = new UGCVideoDetailPlayBean(string18, string19, l10, string20, string21, string22, n9, string17, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l12, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l13, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string23);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean X(String string2, String string3, b b9) {
        Throwable throwable2;
        z3.e e9;
        block58: {
            int n8;
            Object object;
            Object object2;
            String string4;
            block57: {
                string4 = string2;
                object2 = string3;
                object = b9;
                e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND kidId = ? ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block57;
                    }
                    catch (Throwable throwable2) {
                        break block58;
                    }
                }
                e9.j(n8, string2);
            }
            int n9 = 2;
            if (object2 == null) {
                e9.g(n9);
            } else {
                e9.j(n9, (String)object2);
            }
            string4 = "collectionId";
            n9 = k.d(e9, string4);
            object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string5 = "progress";
            int n11 = k.d(e9, string5);
            String string6 = "title";
            int n12 = k.d(e9, string6);
            String string7 = "coverUrl";
            int n13 = k.d(e9, string7);
            String string8 = "thumbnail";
            int n14 = k.d(e9, string8);
            String string9 = "position";
            int n15 = k.d(e9, string9);
            String string10 = "type";
            int n16 = k.d(e9, string10);
            String string11 = "cateLev1Id";
            int n17 = k.d(e9, string11);
            String string12 = "cateLev2Id";
            int n18 = k.d(e9, string12);
            String string13 = "cateLev3Id";
            int n19 = k.d(e9, string13);
            String string14 = "cateLev4Id";
            int n20 = k.d(e9, string14);
            String string15 = "timeStamp";
            int n21 = k.d(e9, string15);
            String string16 = "subtitleSelectId";
            int n22 = k.d(e9, string16);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                long l9;
                Object object23;
                String string17;
                bl = e9.isNull(n9);
                String string18 = bl ? null : (string4 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string4 = e9.n0(n10));
                long l10 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string4 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string4 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string22 = n9 != 0 ? null : (string4 = e9.n0(n14));
                long l11 = e9.getLong(n15);
                n9 = (int)l11;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string17 = null;
                } else {
                    object2 = e9.n0(n16);
                    string17 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l9 = e9.getLong(n17);
                    n10 = (int)l9;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l9 = e9.getLong(n18);
                    n10 = (int)l9;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l9 = e9.getLong(n19);
                    n10 = (int)l9;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l9 = e9.getLong(n20);
                    n10 = (int)l9;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l12 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l9);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l9);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l9 = e9.getLong(n10);
                    n10 = (int)l9;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l9 = e9.getLong(n10);
                n10 = (int)l9;
                n11 = 0;
                string5 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l13 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string23 = object3;
                object3 = new UGCVideoDetailPlayBean(string18, string19, l10, string20, string21, string22, n9, string17, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l12, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l13, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string23);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean Y(String string2, b b9) {
        Throwable throwable2;
        z3.e e9;
        block56: {
            int n8;
            Object object;
            String string3;
            block55: {
                string3 = string2;
                object = b9;
                e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND (kidId IS NULL OR kidId = '') ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block55;
                    }
                    catch (Throwable throwable2) {
                        break block56;
                    }
                }
                e9.j(n8, string2);
            }
            string3 = "collectionId";
            int n9 = k.d(e9, string3);
            Object object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string4 = "progress";
            int n11 = k.d(e9, string4);
            String string5 = "title";
            int n12 = k.d(e9, string5);
            String string6 = "coverUrl";
            int n13 = k.d(e9, string6);
            String string7 = "thumbnail";
            int n14 = k.d(e9, string7);
            String string8 = "position";
            int n15 = k.d(e9, string8);
            String string9 = "type";
            int n16 = k.d(e9, string9);
            String string10 = "cateLev1Id";
            int n17 = k.d(e9, string10);
            String string11 = "cateLev2Id";
            int n18 = k.d(e9, string11);
            String string12 = "cateLev3Id";
            int n19 = k.d(e9, string12);
            String string13 = "cateLev4Id";
            int n20 = k.d(e9, string13);
            String string14 = "timeStamp";
            int n21 = k.d(e9, string14);
            String string15 = "subtitleSelectId";
            int n22 = k.d(e9, string15);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                Object object23;
                String string16;
                bl = e9.isNull(n9);
                String string17 = bl ? null : (string3 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string18 = n9 != 0 ? null : (string3 = e9.n0(n10));
                long l9 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string3 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string3 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string3 = e9.n0(n14));
                long l10 = e9.getLong(n15);
                n9 = (int)l10;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string16 = null;
                } else {
                    object2 = e9.n0(n16);
                    string16 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l10 = e9.getLong(n17);
                    n10 = (int)l10;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l10 = e9.getLong(n18);
                    n10 = (int)l10;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l10 = e9.getLong(n19);
                    n10 = (int)l10;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l10 = e9.getLong(n20);
                    n10 = (int)l10;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l11 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l10);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l10 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l10);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l10 = e9.getLong(n10);
                    n10 = (int)l10;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l10 = e9.getLong(n10);
                n10 = (int)l10;
                n11 = 0;
                string4 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l12 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string22 = object3;
                object3 = new UGCVideoDetailPlayBean(string17, string18, l9, string19, string20, string21, n9, string16, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l11, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l12, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string22);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean Z(String string2, String string3, String string4, b b9) {
        Throwable throwable2;
        z3.e e9;
        block60: {
            int n8;
            Object object;
            String string5;
            Object object2;
            String string6;
            block59: {
                string6 = string2;
                object2 = string3;
                string5 = string4;
                object = b9;
                e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND ugcVideoId = ? AND kidId = ? ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block59;
                    }
                    catch (Throwable throwable2) {
                        break block60;
                    }
                }
                e9.j(n8, string2);
            }
            int n9 = 2;
            if (object2 == null) {
                e9.g(n9);
            } else {
                e9.j(n9, (String)object2);
            }
            n9 = 3;
            if (string5 == null) {
                e9.g(n9);
            } else {
                e9.j(n9, string5);
            }
            string6 = "collectionId";
            n9 = k.d(e9, string6);
            object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            string5 = "progress";
            int n11 = k.d(e9, string5);
            String string7 = "title";
            int n12 = k.d(e9, string7);
            String string8 = "coverUrl";
            int n13 = k.d(e9, string8);
            String string9 = "thumbnail";
            int n14 = k.d(e9, string9);
            String string10 = "position";
            int n15 = k.d(e9, string10);
            String string11 = "type";
            int n16 = k.d(e9, string11);
            String string12 = "cateLev1Id";
            int n17 = k.d(e9, string12);
            String string13 = "cateLev2Id";
            int n18 = k.d(e9, string13);
            String string14 = "cateLev3Id";
            int n19 = k.d(e9, string14);
            String string15 = "cateLev4Id";
            int n20 = k.d(e9, string15);
            String string16 = "timeStamp";
            int n21 = k.d(e9, string16);
            String string17 = "subtitleSelectId";
            int n22 = k.d(e9, string17);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                long l9;
                Object object23;
                String string18;
                bl = e9.isNull(n9);
                String string19 = bl ? null : (string6 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string6 = e9.n0(n10));
                long l10 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string6 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string22 = n9 != 0 ? null : (string6 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string23 = n9 != 0 ? null : (string6 = e9.n0(n14));
                long l11 = e9.getLong(n15);
                n9 = (int)l11;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string18 = null;
                } else {
                    object2 = e9.n0(n16);
                    string18 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l9 = e9.getLong(n17);
                    n10 = (int)l9;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l9 = e9.getLong(n18);
                    n10 = (int)l9;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l9 = e9.getLong(n19);
                    n10 = (int)l9;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l9 = e9.getLong(n20);
                    n10 = (int)l9;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l12 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l9);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l9);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l9 = e9.getLong(n10);
                    n10 = (int)l9;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l9 = e9.getLong(n10);
                n10 = (int)l9;
                n11 = 0;
                string5 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l13 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string24 = object3;
                object3 = new UGCVideoDetailPlayBean(string19, string20, l10, string21, string22, string23, n9, string18, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l12, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l13, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string24);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ UGCVideoDetailPlayBean a0(String string2, String string3, b b9) {
        Throwable throwable2;
        z3.e e9;
        block58: {
            int n8;
            Object object;
            Object object2;
            String string4;
            block57: {
                string4 = string2;
                object2 = string3;
                object = b9;
                e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE collectionId = ? AND ugcVideoId = ? AND (kidId IS NULL OR kidId = '') ORDER BY timeStamp DESC LIMIT 1");
                n8 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n8);
                        break block57;
                    }
                    catch (Throwable throwable2) {
                        break block58;
                    }
                }
                e9.j(n8, string2);
            }
            int n9 = 2;
            if (object2 == null) {
                e9.g(n9);
            } else {
                e9.j(n9, (String)object2);
            }
            string4 = "collectionId";
            n9 = k.d(e9, string4);
            object2 = "ugcVideoId";
            int n10 = k.d(e9, (String)object2);
            String string5 = "progress";
            int n11 = k.d(e9, string5);
            String string6 = "title";
            int n12 = k.d(e9, string6);
            String string7 = "coverUrl";
            int n13 = k.d(e9, string7);
            String string8 = "thumbnail";
            int n14 = k.d(e9, string8);
            String string9 = "position";
            int n15 = k.d(e9, string9);
            String string10 = "type";
            int n16 = k.d(e9, string10);
            String string11 = "cateLev1Id";
            int n17 = k.d(e9, string11);
            String string12 = "cateLev2Id";
            int n18 = k.d(e9, string12);
            String string13 = "cateLev3Id";
            int n19 = k.d(e9, string13);
            String string14 = "cateLev4Id";
            int n20 = k.d(e9, string14);
            String string15 = "timeStamp";
            int n21 = k.d(e9, string15);
            String string16 = "subtitleSelectId";
            int n22 = k.d(e9, string16);
            object = "totalDuration";
            int n23 = n8 = k.d(e9, (String)object);
            object = "subjectDurationSeconds";
            int n24 = n8 = k.d(e9, (String)object);
            object = "averageHueLight";
            int n25 = n8 = k.d(e9, (String)object);
            object = "subjectType";
            int n26 = n8 = k.d(e9, (String)object);
            object = "hasDelete";
            int n27 = n8 = k.d(e9, (String)object);
            object = "playMode";
            int n28 = n8 = k.d(e9, (String)object);
            object = "downloadUrl";
            int n29 = n8 = k.d(e9, (String)object);
            object = "downloadResid";
            int n30 = n8 = k.d(e9, (String)object);
            object = "downloadFilePath";
            int n31 = n8 = k.d(e9, (String)object);
            object = "downloadSize";
            int n32 = n8 = k.d(e9, (String)object);
            object = "lastAdStartTimeStamp";
            int n33 = n8 = k.d(e9, (String)object);
            object = "lastAdEndTimeStamp";
            int n34 = n8 = k.d(e9, (String)object);
            object = "rewardPlayed";
            int n35 = n8 = k.d(e9, (String)object);
            object = "rewardUnlock";
            int n36 = n8 = k.d(e9, (String)object);
            object = "rewardFree";
            int n37 = n8 = k.d(e9, (String)object);
            object = "ops";
            int n38 = n8 = k.d(e9, (String)object);
            object = "uid";
            int n39 = n8 = k.d(e9, (String)object);
            object = "userName";
            int n40 = n8 = k.d(e9, (String)object);
            object = "userAvatar";
            int n41 = n8 = k.d(e9, (String)object);
            object = "description";
            int n42 = n8 = k.d(e9, (String)object);
            object = "videoStyle";
            int n43 = n8 = k.d(e9, (String)object);
            object = "kidId";
            n8 = k.d(e9, (String)object);
            boolean bl = e9.A0();
            Object object3 = null;
            if (bl) {
                Object object4;
                Object object5;
                Object object6;
                Object object7;
                Object object8;
                boolean bl2;
                boolean bl3;
                boolean bl4;
                Object object9;
                long l8;
                Object object10;
                Object object11;
                Object object12;
                Object object13;
                Object object14;
                boolean bl5;
                Object object15;
                Object object16;
                Object object17;
                Object object18;
                Object object19;
                Object object20;
                Object object21;
                Object object22;
                long l9;
                Object object23;
                String string17;
                bl = e9.isNull(n9);
                String string18 = bl ? null : (string4 = e9.n0(n9));
                n9 = e9.isNull(n10) ? 1 : 0;
                String string19 = n9 != 0 ? null : (string4 = e9.n0(n10));
                long l10 = e9.getLong(n11);
                n9 = e9.isNull(n12) ? 1 : 0;
                String string20 = n9 != 0 ? null : (string4 = e9.n0(n12));
                n9 = e9.isNull(n13) ? 1 : 0;
                String string21 = n9 != 0 ? null : (string4 = e9.n0(n13));
                n9 = e9.isNull(n14) ? 1 : 0;
                String string22 = n9 != 0 ? null : (string4 = e9.n0(n14));
                long l11 = e9.getLong(n15);
                n9 = (int)l11;
                n10 = e9.isNull(n16) ? 1 : 0;
                if (n10 != 0) {
                    string17 = null;
                } else {
                    object2 = e9.n0(n16);
                    string17 = object2;
                }
                n10 = e9.isNull(n17) ? 1 : 0;
                if (n10 != 0) {
                    object23 = null;
                } else {
                    l9 = e9.getLong(n17);
                    n10 = (int)l9;
                    object23 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n18) ? 1 : 0;
                if (n10 != 0) {
                    object22 = null;
                } else {
                    l9 = e9.getLong(n18);
                    n10 = (int)l9;
                    object22 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n19) ? 1 : 0;
                if (n10 != 0) {
                    object21 = null;
                } else {
                    l9 = e9.getLong(n19);
                    n10 = (int)l9;
                    object21 = object2 = Integer.valueOf(n10);
                }
                n10 = e9.isNull(n20) ? 1 : 0;
                if (n10 != 0) {
                    object20 = null;
                } else {
                    l9 = e9.getLong(n20);
                    n10 = (int)l9;
                    object20 = object2 = Integer.valueOf(n10);
                }
                long l12 = e9.getLong(n21);
                n10 = e9.isNull(n22) ? 1 : 0;
                if (n10 != 0) {
                    n10 = n23;
                    object19 = null;
                } else {
                    object19 = object2 = e9.n0(n22);
                    n10 = n23;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n24;
                    object18 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object18 = object2 = Long.valueOf(l9);
                    n10 = n24;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n25;
                    object17 = null;
                } else {
                    l9 = e9.getLong(n10);
                    object17 = object2 = Long.valueOf(l9);
                    n10 = n25;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n26;
                    object16 = null;
                } else {
                    object16 = object2 = e9.n0(n10);
                    n10 = n26;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n27;
                    object15 = null;
                } else {
                    l9 = e9.getLong(n10);
                    n10 = (int)l9;
                    object15 = object2 = Integer.valueOf(n10);
                    n10 = n27;
                }
                l9 = e9.getLong(n10);
                n10 = (int)l9;
                n11 = 0;
                string5 = null;
                if (n10 != 0) {
                    n10 = n28;
                    bl5 = true;
                } else {
                    bl5 = false;
                    n10 = n28;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n29;
                    object14 = null;
                } else {
                    object14 = object2 = e9.n0(n10);
                    n10 = n29;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n30;
                    object13 = null;
                } else {
                    object13 = object2 = e9.n0(n10);
                    n10 = n30;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n31;
                    object12 = null;
                } else {
                    object12 = object2 = e9.n0(n10);
                    n10 = n31;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n32;
                    object11 = null;
                } else {
                    object11 = object2 = e9.n0(n10);
                    n10 = n32;
                }
                long l13 = e9.getLong(n10);
                n10 = n33;
                n12 = e9.isNull(n33) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n34;
                    object10 = null;
                } else {
                    l8 = e9.getLong(n33);
                    object10 = object2 = Long.valueOf(l8);
                    n10 = n34;
                }
                n12 = e9.isNull(n10) ? 1 : 0;
                if (n12 != 0) {
                    n10 = n35;
                    object9 = null;
                } else {
                    l8 = e9.getLong(n10);
                    object9 = object2 = Long.valueOf(l8);
                    n10 = n35;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n36;
                    bl4 = true;
                } else {
                    bl4 = false;
                    n10 = n36;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n37;
                    bl3 = true;
                } else {
                    bl3 = false;
                    n10 = n37;
                }
                l8 = e9.getLong(n10);
                n10 = (int)l8;
                if (n10 != 0) {
                    n10 = n38;
                    bl2 = true;
                } else {
                    bl2 = false;
                    n10 = n38;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n39;
                    object8 = null;
                } else {
                    object8 = object2 = e9.n0(n10);
                    n10 = n39;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n40;
                    object7 = null;
                } else {
                    object7 = object2 = e9.n0(n10);
                    n10 = n40;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n41;
                    object6 = null;
                } else {
                    object6 = object2 = e9.n0(n10);
                    n10 = n41;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n42;
                    object5 = null;
                } else {
                    object5 = object2 = e9.n0(n10);
                    n10 = n42;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                if (n11 != 0) {
                    n10 = n43;
                    object4 = null;
                } else {
                    object4 = object2 = e9.n0(n10);
                    n10 = n43;
                }
                n11 = e9.isNull(n10) ? 1 : 0;
                Object object24 = n11 != 0 ? null : (object2 = e9.n0(n10));
                n10 = e9.isNull(n8) ? 1 : 0;
                if (n10 == 0) {
                    object3 = e9.n0(n8);
                }
                String string23 = object3;
                object3 = new UGCVideoDetailPlayBean(string18, string19, l10, string20, string21, string22, n9, string17, (Integer)object23, (Integer)object22, (Integer)object21, (Integer)object20, l12, (String)object19, (Long)object18, (Long)object17, (String)object16, (Integer)object15, bl5, (String)object14, (String)object13, (String)object12, (String)object11, l13, (Long)object10, (Long)object9, bl4, bl3, bl2, (String)object8, (String)object7, (String)object6, (String)object5, (String)object4, (String)object24, string23);
            }
            e9.close();
            return object3;
        }
        e9.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List b0(String string2, int n8, int n9, b b9) {
        int n10;
        z3.e e9;
        ArrayList<Object> arrayList;
        Object object;
        block60: {
            Throwable throwable2;
            block61: {
                object = string2;
                arrayList = b9;
                e9 = b9.D0("SELECT * FROM ugc_video_detail_play WHERE kidId = ? AND coverUrl IS NOT NULL AND collectionId LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT ? OFFSET ?");
                n10 = 1;
                if (string2 == null) {
                    try {
                        e9.g(n10);
                        break block60;
                    }
                    catch (Throwable throwable2) {
                        break block61;
                    }
                }
                e9.j(n10, string2);
                break block60;
            }
            e9.close();
            throw throwable2;
        }
        int n11 = 2;
        int n12 = n8;
        long l8 = n8;
        e9.c(n11, l8);
        n11 = 3;
        n12 = n9;
        l8 = n9;
        e9.c(n11, l8);
        object = "collectionId";
        n11 = k.d(e9, (String)object);
        String string3 = "ugcVideoId";
        n12 = k.d(e9, string3);
        Object object2 = "progress";
        int n13 = k.d(e9, (String)object2);
        Object object3 = "title";
        int n14 = k.d(e9, (String)object3);
        String string4 = "coverUrl";
        int n15 = k.d(e9, string4);
        String string5 = "thumbnail";
        int n16 = k.d(e9, string5);
        String string6 = "position";
        int n17 = k.d(e9, string6);
        String string7 = "type";
        int n18 = k.d(e9, string7);
        String string8 = "cateLev1Id";
        int n19 = k.d(e9, string8);
        String string9 = "cateLev2Id";
        int n20 = k.d(e9, string9);
        String string10 = "cateLev3Id";
        int n21 = k.d(e9, string10);
        String string11 = "cateLev4Id";
        int n22 = k.d(e9, string11);
        String string12 = "timeStamp";
        int n23 = k.d(e9, string12);
        String string13 = "subtitleSelectId";
        int n24 = k.d(e9, string13);
        arrayList = "totalDuration";
        int n25 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "subjectDurationSeconds";
        n8 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "averageHueLight";
        n9 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "subjectType";
        int n26 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "hasDelete";
        int n27 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "playMode";
        int n28 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadUrl";
        int n29 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadResid";
        int n30 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadFilePath";
        int n31 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "downloadSize";
        int n32 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdStartTimeStamp";
        int n33 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "lastAdEndTimeStamp";
        int n34 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardPlayed";
        int n35 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardUnlock";
        int n36 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "rewardFree";
        int n37 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "ops";
        int n38 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "uid";
        int n39 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "userName";
        int n40 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "userAvatar";
        int n41 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "description";
        int n42 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "videoStyle";
        int n43 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = "kidId";
        int n44 = n10 = k.d(e9, (String)((Object)arrayList));
        arrayList = new ArrayList<Object>();
        while (true) {
            String string14;
            String string15;
            String string16;
            String string17;
            String string18;
            String string19;
            String string20;
            boolean bl;
            boolean bl2;
            boolean bl3;
            Long l9;
            int n45;
            Long l10;
            String string21;
            String string22;
            String string23;
            String string24;
            String string25;
            boolean bl4;
            Object object4;
            Object object5;
            Object object6;
            Long l11;
            Object object7;
            Object object8;
            Object object9;
            Object object10;
            Object object11;
            long l12;
            Object object12;
            int n46;
            String string26;
            String string27;
            int n47;
            String string28;
            int n48;
            if ((n48 = e9.A0()) == 0) {
                e9.close();
                return arrayList;
            }
            n48 = e9.isNull(n11);
            String string29 = null;
            String string30 = n48 != 0 ? null : (string28 = e9.n0(n11));
            n48 = e9.isNull(n12);
            String string31 = n48 != 0 ? null : (string28 = e9.n0(n12));
            long l13 = e9.getLong(n13);
            n48 = e9.isNull(n14);
            String string32 = n48 != 0 ? null : (string28 = e9.n0(n14));
            n48 = e9.isNull(n15);
            String string33 = n48 != 0 ? null : (string28 = e9.n0(n15));
            n48 = e9.isNull(n16);
            if (n48 != 0) {
                n48 = n12;
                n47 = n13;
                string27 = null;
            } else {
                string28 = e9.n0(n16);
                n47 = n13;
                string27 = string28;
                n48 = n12;
            }
            l8 = e9.getLong(n17);
            n12 = (int)l8;
            n13 = e9.isNull(n18) ? 1 : 0;
            if (n13 != 0) {
                string26 = null;
            } else {
                object2 = e9.n0(n18);
                string26 = object2;
            }
            n13 = e9.isNull(n19) ? 1 : 0;
            if (n13 != 0) {
                n46 = n14;
                object12 = null;
            } else {
                n46 = n14;
                l12 = e9.getLong(n19);
                n13 = (int)l12;
                object12 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n20) ? 1 : 0;
            if (n13 != 0) {
                object11 = null;
            } else {
                l12 = e9.getLong(n20);
                n13 = (int)l12;
                object11 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n21) ? 1 : 0;
            if (n13 != 0) {
                object10 = null;
            } else {
                l12 = e9.getLong(n21);
                n13 = (int)l12;
                object10 = object2 = Integer.valueOf(n13);
            }
            n13 = e9.isNull(n22) ? 1 : 0;
            if (n13 != 0) {
                object9 = null;
            } else {
                l12 = e9.getLong(n22);
                n13 = (int)l12;
                object9 = object2 = Integer.valueOf(n13);
            }
            long l14 = e9.getLong(n23);
            n13 = e9.isNull(n24) ? 1 : 0;
            if (n13 != 0) {
                n13 = n25;
                object8 = null;
            } else {
                object8 = object2 = e9.n0(n24);
                n13 = n25;
            }
            n14 = e9.isNull(n13) ? 1 : 0;
            if (n14 != 0) {
                n14 = n8;
                object7 = null;
            } else {
                long l15 = e9.getLong(n13);
                object7 = object3 = Long.valueOf(l15);
                n14 = n8;
            }
            boolean bl5 = e9.isNull(n14);
            if (bl5) {
                n25 = n11;
                l11 = null;
            } else {
                long l16 = e9.getLong(n14);
                object6 = l16;
                n25 = n11;
                l11 = object6;
            }
            n11 = n9;
            bl5 = e9.isNull(n9);
            if (bl5) {
                n11 = n26;
                object5 = null;
            } else {
                object6 = e9.n0(n9);
                n11 = n26;
                object5 = object6;
            }
            n26 = e9.isNull(n11) ? 1 : 0;
            if (n26 != 0) {
                n26 = n13;
                n8 = n14;
                n13 = n27;
                object4 = null;
            } else {
                n26 = n13;
                n8 = n14;
                l12 = e9.getLong(n11);
                n13 = (int)l12;
                object4 = object2 = Integer.valueOf(n13);
                n13 = n27;
            }
            n27 = n15;
            long l17 = e9.getLong(n13);
            n14 = (int)l17;
            if (n14 != 0) {
                n14 = n28;
                bl4 = true;
            } else {
                n14 = n28;
                bl4 = false;
            }
            n28 = e9.isNull(n14) ? 1 : 0;
            if (n28 != 0) {
                n15 = n29;
                string25 = null;
            } else {
                string25 = string24 = e9.n0(n14);
                n15 = n29;
            }
            n29 = e9.isNull(n15) ? 1 : 0;
            if (n29 != 0) {
                n29 = n11;
                n11 = n30;
                string23 = null;
            } else {
                String string34;
                string23 = string34 = e9.n0(n15);
                n29 = n11;
                n11 = n30;
            }
            n30 = e9.isNull(n11) ? 1 : 0;
            if (n30 != 0) {
                n30 = n11;
                n11 = n31;
                string22 = null;
            } else {
                String string35;
                string22 = string35 = e9.n0(n11);
                n30 = n11;
                n11 = n31;
            }
            n31 = e9.isNull(n11) ? 1 : 0;
            if (n31 != 0) {
                n31 = n11;
                n11 = n32;
                string21 = null;
            } else {
                String string36;
                string21 = string36 = e9.n0(n11);
                n31 = n11;
                n11 = n32;
            }
            long l18 = e9.getLong(n11);
            n32 = n11;
            n11 = n33;
            n33 = e9.isNull(n33) ? 1 : 0;
            if (n33 != 0) {
                n33 = n11;
                n11 = n34;
                l10 = null;
            } else {
                Long l19;
                long l20 = e9.getLong(n11);
                l10 = l19 = Long.valueOf(l20);
                n33 = n11;
                n11 = n34;
            }
            n34 = e9.isNull(n11) ? 1 : 0;
            if (n34 != 0) {
                n34 = n11;
                n45 = n14;
                n11 = n35;
                l9 = null;
            } else {
                long l21 = e9.getLong(n11);
                Long l22 = l21;
                n45 = n14;
                l9 = l22;
                n34 = n11;
                n11 = n35;
            }
            n35 = n13;
            l12 = e9.getLong(n11);
            n13 = (int)l12;
            if (n13 != 0) {
                n13 = n36;
                bl3 = true;
            } else {
                n13 = n36;
                bl3 = false;
            }
            n36 = n15;
            l17 = e9.getLong(n13);
            n14 = (int)l17;
            if (n14 != 0) {
                n14 = n37;
                bl2 = true;
            } else {
                n14 = n37;
                bl2 = false;
            }
            n37 = n16;
            long l23 = e9.getLong(n14);
            n15 = (int)l23;
            if (n15 != 0) {
                n15 = n38;
                bl = true;
            } else {
                n15 = n38;
                bl = false;
            }
            n16 = e9.isNull(n15) ? 1 : 0;
            if (n16 != 0) {
                n16 = n39;
                string20 = null;
            } else {
                string20 = string5 = e9.n0(n15);
                n16 = n39;
            }
            n28 = e9.isNull(n16) ? 1 : 0;
            if (n28 != 0) {
                n28 = n11;
                n11 = n40;
                string19 = null;
            } else {
                string19 = string24 = e9.n0(n16);
                n28 = n11;
                n11 = n40;
            }
            n38 = e9.isNull(n11) ? 1 : 0;
            if (n38 != 0) {
                n40 = n11;
                n11 = n41;
                string18 = null;
            } else {
                string17 = e9.n0(n11);
                n40 = n11;
                string18 = string17;
                n11 = n41;
            }
            n38 = e9.isNull(n11) ? 1 : 0;
            if (n38 != 0) {
                n41 = n11;
                n11 = n42;
                string16 = null;
            } else {
                string17 = e9.n0(n11);
                n41 = n11;
                string16 = string17;
                n11 = n42;
            }
            n38 = e9.isNull(n11) ? 1 : 0;
            if (n38 != 0) {
                n42 = n11;
                n11 = n43;
                string15 = null;
            } else {
                string17 = e9.n0(n11);
                n42 = n11;
                string15 = string17;
                n11 = n43;
            }
            n38 = e9.isNull(n11) ? 1 : 0;
            if (n38 != 0) {
                n43 = n11;
                n11 = n44;
                string14 = null;
            } else {
                string17 = e9.n0(n11);
                n43 = n11;
                string14 = string17;
                n11 = n44;
            }
            n38 = e9.isNull(n11) ? 1 : 0;
            if (n38 == 0) {
                string29 = e9.n0(n11);
            }
            n44 = n11;
            object6 = object;
            object = new UGCVideoDetailPlayBean(string30, string31, l13, string32, string33, string27, n12, string26, (Integer)object12, (Integer)object11, (Integer)object10, (Integer)object9, l14, (String)object8, (Long)object7, l11, (String)object5, (Integer)object4, bl4, string25, string23, string22, string21, l18, l10, l9, bl3, bl2, bl, string20, string19, string18, string16, string15, string14, string29);
            arrayList.add(object);
            n11 = n25;
            n38 = n15;
            n39 = n16;
            n25 = n26;
            n15 = n27;
            n26 = n29;
            n27 = n35;
            n29 = n36;
            n16 = n37;
            n12 = n48;
            n36 = n13;
            n37 = n14;
            n35 = n28;
            n13 = n47;
            n14 = n46;
            n28 = n45;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ List c0(int n8, int n9, b b9) {
        Throwable throwable2;
        AutoCloseable autoCloseable;
        block58: {
            ArrayList<Object> arrayList = "SELECT * FROM ugc_video_detail_play WHERE (kidId IS NULL OR kidId = '') AND coverUrl IS NOT NULL AND collectionId LIKE 'SINGLE_%' ORDER BY timeStamp DESC LIMIT ? OFFSET ?";
            autoCloseable = b9;
            autoCloseable = b9.D0((String)((Object)arrayList));
            int n10 = n8;
            long l8 = n8;
            n10 = 1;
            try {
                int n11;
                autoCloseable.c(n10, l8);
                int n12 = 2;
                int n13 = n9;
                long l9 = n9;
                autoCloseable.c(n12, l9);
                String string2 = "collectionId";
                n12 = k.d((z3.e)autoCloseable, string2);
                Object object = "ugcVideoId";
                n13 = k.d((z3.e)autoCloseable, (String)object);
                Object object2 = "progress";
                int n14 = k.d((z3.e)autoCloseable, (String)object2);
                String string3 = "title";
                int n15 = k.d((z3.e)autoCloseable, string3);
                String string4 = "coverUrl";
                int n16 = k.d((z3.e)autoCloseable, string4);
                String string5 = "thumbnail";
                int n17 = k.d((z3.e)autoCloseable, string5);
                String string6 = "position";
                int n18 = k.d((z3.e)autoCloseable, string6);
                String string7 = "type";
                int n19 = k.d((z3.e)autoCloseable, string7);
                String string8 = "cateLev1Id";
                int n20 = k.d((z3.e)autoCloseable, string8);
                String string9 = "cateLev2Id";
                int n21 = k.d((z3.e)autoCloseable, string9);
                String string10 = "cateLev3Id";
                int n22 = k.d((z3.e)autoCloseable, string10);
                String string11 = "cateLev4Id";
                int n23 = k.d((z3.e)autoCloseable, string11);
                String string12 = "timeStamp";
                int n24 = k.d((z3.e)autoCloseable, string12);
                String string13 = "subtitleSelectId";
                int n25 = k.d((z3.e)autoCloseable, string13);
                arrayList = "totalDuration";
                n9 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "subjectDurationSeconds";
                int n26 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "averageHueLight";
                int n27 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "subjectType";
                int n28 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "hasDelete";
                int n29 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "playMode";
                int n30 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadUrl";
                int n31 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadResid";
                int n32 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadFilePath";
                int n33 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "downloadSize";
                int n34 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdStartTimeStamp";
                int n35 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "lastAdEndTimeStamp";
                int n36 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardPlayed";
                int n37 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardUnlock";
                int n38 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "rewardFree";
                int n39 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "ops";
                int n40 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "uid";
                int n41 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "userName";
                int n42 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "userAvatar";
                int n43 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "description";
                int n44 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "videoStyle";
                int n45 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = "kidId";
                int n46 = n10 = k.d((z3.e)autoCloseable, (String)((Object)arrayList));
                arrayList = new ArrayList<Object>();
                while ((n11 = autoCloseable.A0()) != 0) {
                    String string14;
                    String string15;
                    String string16;
                    String string17;
                    String string18;
                    Object object3;
                    boolean bl;
                    boolean bl2;
                    boolean bl3;
                    Long l10;
                    int n47;
                    Long l11;
                    String string19;
                    String string20;
                    String string21;
                    String string22;
                    String string23;
                    boolean bl4;
                    long l12;
                    Object object4;
                    String string24;
                    Object object5;
                    Long l13;
                    Object object6;
                    Object object7;
                    Object object8;
                    Object object9;
                    Object object10;
                    Object object11;
                    int n48;
                    String string25;
                    String string26;
                    int n49;
                    String string27;
                    n11 = autoCloseable.isNull(n12);
                    String string28 = null;
                    String string29 = n11 != 0 ? null : (string27 = autoCloseable.n0(n12));
                    n11 = autoCloseable.isNull(n13);
                    String string30 = n11 != 0 ? null : (string27 = autoCloseable.n0(n13));
                    long l14 = autoCloseable.getLong(n14);
                    n11 = autoCloseable.isNull(n15);
                    String string31 = n11 != 0 ? null : (string27 = autoCloseable.n0(n15));
                    n11 = autoCloseable.isNull(n16);
                    String string32 = n11 != 0 ? null : (string27 = autoCloseable.n0(n16));
                    n11 = autoCloseable.isNull(n17);
                    if (n11 != 0) {
                        n11 = n12;
                        n49 = n13;
                        string26 = null;
                    } else {
                        string27 = autoCloseable.n0(n17);
                        n49 = n13;
                        string26 = string27;
                        n11 = n12;
                    }
                    l8 = autoCloseable.getLong(n18);
                    n12 = (int)l8;
                    n13 = autoCloseable.isNull(n19) ? 1 : 0;
                    if (n13 != 0) {
                        string25 = null;
                    } else {
                        object = autoCloseable.n0(n19);
                        string25 = object;
                    }
                    n13 = autoCloseable.isNull(n20) ? 1 : 0;
                    if (n13 != 0) {
                        n48 = n14;
                        object11 = null;
                    } else {
                        n48 = n14;
                        l9 = autoCloseable.getLong(n20);
                        n13 = (int)l9;
                        object11 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n21) ? 1 : 0;
                    if (n13 != 0) {
                        object10 = null;
                    } else {
                        l9 = autoCloseable.getLong(n21);
                        n13 = (int)l9;
                        object10 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n22) ? 1 : 0;
                    if (n13 != 0) {
                        object9 = null;
                    } else {
                        l9 = autoCloseable.getLong(n22);
                        n13 = (int)l9;
                        object9 = object = Integer.valueOf(n13);
                    }
                    n13 = autoCloseable.isNull(n23) ? 1 : 0;
                    if (n13 != 0) {
                        object8 = null;
                    } else {
                        l9 = autoCloseable.getLong(n23);
                        n13 = (int)l9;
                        object8 = object = Integer.valueOf(n13);
                    }
                    long l15 = autoCloseable.getLong(n24);
                    n13 = autoCloseable.isNull(n25) ? 1 : 0;
                    if (n13 != 0) {
                        n13 = n9;
                        object7 = null;
                    } else {
                        object7 = object = autoCloseable.n0(n25);
                        n13 = n9;
                    }
                    n14 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n14 != 0) {
                        n14 = n26;
                        object6 = null;
                    } else {
                        long l16 = autoCloseable.getLong(n13);
                        object6 = object2 = Long.valueOf(l16);
                        n14 = n26;
                    }
                    boolean bl5 = autoCloseable.isNull(n14);
                    if (bl5) {
                        n9 = n13;
                        n13 = n27;
                        l13 = null;
                    } else {
                        long l17 = autoCloseable.getLong(n14);
                        object5 = l17;
                        n9 = n13;
                        n13 = n27;
                        l13 = object5;
                    }
                    n27 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n27 != 0) {
                        n27 = n13;
                        n13 = n28;
                        string24 = null;
                    } else {
                        String string33;
                        string24 = string33 = autoCloseable.n0(n13);
                        n27 = n13;
                        n13 = n28;
                    }
                    n28 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n28 != 0) {
                        n28 = n14;
                        n26 = n15;
                        n14 = n29;
                        object4 = null;
                    } else {
                        n28 = n14;
                        n26 = n15;
                        l12 = autoCloseable.getLong(n13);
                        n14 = (int)l12;
                        object4 = object2 = Integer.valueOf(n14);
                        n14 = n29;
                    }
                    n29 = n16;
                    long l18 = autoCloseable.getLong(n14);
                    n15 = (int)l18;
                    if (n15 != 0) {
                        n15 = n30;
                        bl4 = true;
                    } else {
                        n15 = n30;
                        bl4 = false;
                    }
                    n30 = autoCloseable.isNull(n15) ? 1 : 0;
                    if (n30 != 0) {
                        n16 = n31;
                        string23 = null;
                    } else {
                        string23 = string22 = autoCloseable.n0(n15);
                        n16 = n31;
                    }
                    n31 = autoCloseable.isNull(n16) ? 1 : 0;
                    if (n31 != 0) {
                        n31 = n13;
                        n13 = n32;
                        string21 = null;
                    } else {
                        String string34;
                        string21 = string34 = autoCloseable.n0(n16);
                        n31 = n13;
                        n13 = n32;
                    }
                    n32 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n32 != 0) {
                        n32 = n13;
                        n13 = n33;
                        string20 = null;
                    } else {
                        String string35;
                        string20 = string35 = autoCloseable.n0(n13);
                        n32 = n13;
                        n13 = n33;
                    }
                    n33 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n33 != 0) {
                        n33 = n13;
                        n13 = n34;
                        string19 = null;
                    } else {
                        String string36;
                        string19 = string36 = autoCloseable.n0(n13);
                        n33 = n13;
                        n13 = n34;
                    }
                    long l19 = autoCloseable.getLong(n13);
                    n34 = n13;
                    n13 = n35;
                    n35 = autoCloseable.isNull(n35) ? 1 : 0;
                    if (n35 != 0) {
                        n35 = n13;
                        n13 = n36;
                        l11 = null;
                    } else {
                        Long l20;
                        long l21 = autoCloseable.getLong(n13);
                        l11 = l20 = Long.valueOf(l21);
                        n35 = n13;
                        n13 = n36;
                    }
                    n36 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n36 != 0) {
                        n36 = n13;
                        n47 = n15;
                        n13 = n37;
                        l10 = null;
                    } else {
                        long l22 = autoCloseable.getLong(n13);
                        Long l23 = l22;
                        n47 = n15;
                        l10 = l23;
                        n36 = n13;
                        n13 = n37;
                    }
                    n37 = n14;
                    l12 = autoCloseable.getLong(n13);
                    n14 = (int)l12;
                    if (n14 != 0) {
                        n14 = n38;
                        bl3 = true;
                    } else {
                        n14 = n38;
                        bl3 = false;
                    }
                    n38 = n16;
                    l18 = autoCloseable.getLong(n14);
                    n15 = (int)l18;
                    n16 = n13;
                    if (n15 != 0) {
                        n15 = n39;
                        bl2 = true;
                    } else {
                        n15 = n39;
                        bl2 = false;
                    }
                    n39 = n14;
                    l9 = autoCloseable.getLong(n15);
                    n13 = (int)l9;
                    if (n13 != 0) {
                        n13 = n40;
                        bl = true;
                    } else {
                        n13 = n40;
                        bl = false;
                    }
                    n14 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n14 != 0) {
                        n14 = n41;
                        object3 = null;
                    } else {
                        object3 = object2 = autoCloseable.n0(n13);
                        n14 = n41;
                    }
                    n30 = autoCloseable.isNull(n14) ? 1 : 0;
                    if (n30 != 0) {
                        n40 = n13;
                        n13 = n42;
                        string18 = null;
                    } else {
                        string22 = autoCloseable.n0(n14);
                        n40 = n13;
                        string18 = string22;
                        n13 = n42;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n42 = n13;
                        n13 = n43;
                        string17 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n42 = n13;
                        string17 = string22;
                        n13 = n43;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n43 = n13;
                        n13 = n44;
                        string16 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n43 = n13;
                        string16 = string22;
                        n13 = n44;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n44 = n13;
                        n13 = n45;
                        string15 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n44 = n13;
                        string15 = string22;
                        n13 = n45;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 != 0) {
                        n45 = n13;
                        n13 = n46;
                        string14 = null;
                    } else {
                        string22 = autoCloseable.n0(n13);
                        n45 = n13;
                        string14 = string22;
                        n13 = n46;
                    }
                    n30 = autoCloseable.isNull(n13) ? 1 : 0;
                    if (n30 == 0) {
                        string28 = autoCloseable.n0(n13);
                    }
                    n46 = n13;
                    object5 = object;
                    object = new UGCVideoDetailPlayBean(string29, string30, l14, string31, string32, string26, n12, string25, (Integer)object11, (Integer)object10, (Integer)object9, (Integer)object8, l15, (String)object7, (Long)object6, l13, string24, (Integer)object4, bl4, string23, string21, string20, string19, l19, l11, l10, bl3, bl2, bl, (String)object3, string18, string17, string16, string15, string14, string28);
                    arrayList.add(object);
                    n41 = n14;
                    n12 = n11;
                    n13 = n49;
                    n14 = n48;
                    n30 = n47;
                    int n50 = n15;
                    n15 = n26;
                    n26 = n28;
                    n28 = n31;
                    n31 = n38;
                    n38 = n39;
                    n39 = n50;
                    int n51 = n37;
                    n37 = n16;
                    n16 = n29;
                    n29 = n51;
                }
            }
            catch (Throwable throwable2) {
                break block58;
            }
            autoCloseable.close();
            return arrayList;
        }
        autoCloseable.close();
        throw throwable2;
    }

    private /* synthetic */ Unit d0(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, b b9) {
        this.b.d(b9, uGCVideoDetailPlayBean);
        return Unit.a;
    }

    private /* synthetic */ Unit e0(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, b b9) {
        this.d.c(b9, uGCVideoDetailPlayBean);
        return Unit.a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit f0(long l8, String string2, long l9, int n8, String string3, b autoCloseable) {
        Throwable throwable2;
        block6: {
            int n9;
            block5: {
                block4: {
                    String string4 = "UPDATE UGC_VIDEO_DETAIL_PLAY SET progress = ?, ugcVideoId= ?, timeStamp =?, position = ? WHERE collectionId = ? ";
                    autoCloseable = autoCloseable.D0(string4);
                    int n10 = 1;
                    try {
                        autoCloseable.c(n10, l8);
                        n9 = 2;
                        if (string2 != null) break block4;
                        autoCloseable.g(n9);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n9, string2);
            }
            n9 = 3;
            autoCloseable.c(n9, l9);
            n9 = 4;
            long l10 = n8;
            autoCloseable.c(n9, l10);
            n9 = 5;
            if (string3 == null) {
                autoCloseable.g(n9);
            } else {
                autoCloseable.j(n9, string3);
            }
            autoCloseable.A0();
            Unit unit = Unit.a;
            autoCloseable.close();
            return unit;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit g0(String object, String string2, b autoCloseable) {
        Throwable throwable2;
        block6: {
            block5: {
                String string3 = "UPDATE UGC_VIDEO_DETAIL_PLAY SET subtitleSelectId = ? WHERE collectionId = ? ";
                autoCloseable = autoCloseable.D0(string3);
                int n8 = 1;
                if (object == null) {
                    try {
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, (String)object);
            }
            int n9 = 2;
            if (string2 == null) {
                autoCloseable.g(n9);
            } else {
                autoCloseable.j(n9, string2);
            }
            autoCloseable.A0();
            object = Unit.a;
            autoCloseable.close();
            return object;
        }
        autoCloseable.close();
        throw throwable2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ Unit h0(long l8, String string2, String string3, b autoCloseable) {
        Throwable throwable2;
        block6: {
            int n8;
            block5: {
                block4: {
                    String string4 = "UPDATE UGC_VIDEO_DETAIL_PLAY SET totalDuration = ?, ugcVideoId= ? WHERE collectionId = ? ";
                    autoCloseable = autoCloseable.D0(string4);
                    int n9 = 1;
                    try {
                        autoCloseable.c(n9, l8);
                        n8 = 2;
                        if (string2 != null) break block4;
                        autoCloseable.g(n8);
                        break block5;
                    }
                    catch (Throwable throwable2) {
                        break block6;
                    }
                }
                autoCloseable.j(n8, string2);
            }
            n8 = 3;
            if (string3 == null) {
                autoCloseable.g(n8);
            } else {
                autoCloseable.j(n8, string3);
            }
            autoCloseable.A0();
            Unit unit = Unit.a;
            autoCloseable.close();
            return unit;
        }
        autoCloseable.close();
        throw throwable2;
    }

    public static /* synthetic */ Unit x(long l8, String string2, String string3, b b9) {
        return n0.h0(l8, string2, string3, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean y(String string2, b b9) {
        return n0.V(string2, b9);
    }

    public static /* synthetic */ UGCVideoDetailPlayBean z(String string2, b b9) {
        return n0.Y(string2, b9);
    }

    public Object a(Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        b0 b02 = new b0();
        return androidx.room.util.b.f(roomDatabase, false, true, b02, continuation);
    }

    public Object b(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        a0 a02 = new a0(string3, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, a02, continuation);
    }

    public Object c(String string2, Continuation continuation) {
        return UGCVideoDetailPlayDao$DefaultImpls.b(this, string2, continuation);
    }

    public Object d(int n8, int n9, Continuation continuation) {
        return UGCVideoDetailPlayDao$DefaultImpls.c(this, n8, n9, continuation);
    }

    public Object e(String string2, String string3, long l8, long l9, int n8, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        m0 m02 = new m0(l9, string3, l8, n8, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, m02, continuation);
    }

    public Object f(int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        e0 e02 = new e0(n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, e02, continuation);
    }

    public Object g(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        x x8 = new x(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, x8, continuation);
    }

    public Object h(String string2, String string3, long l8, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        y y8 = new y(l8, string3, string2);
        return androidx.room.util.b.f(roomDatabase, false, true, y8, continuation);
    }

    public Object i(int n8, int n9, String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        v v8 = new v(string2, n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, v8, continuation);
    }

    public Object j(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        z z8 = new z(string2);
        return androidx.room.util.b.f(roomDatabase, false, true, z8, continuation);
    }

    public Object k(String string2, String string3, long l8, long l9, Continuation continuation) {
        return UGCVideoDetailPlayDao$DefaultImpls.e(this, string2, string3, l8, l9, continuation);
    }

    public Object l(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        l0 l02 = new l0(string2, string3);
        return androidx.room.util.b.f(roomDatabase, true, false, l02, continuation);
    }

    public Object m(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        w w8 = new w(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, w8, continuation);
    }

    public Object n(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        return UGCVideoDetailPlayDao$DefaultImpls.d(this, uGCVideoDetailPlayBean, continuation);
    }

    public Object o(int n8, int n9, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        h0 h02 = new h0(n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, h02, continuation);
    }

    public Object p(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        uGCVideoDetailPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        f0 f02 = new f0(this, uGCVideoDetailPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, f02, continuation);
    }

    public Object q(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        d0 d02 = new d0(string2, string3);
        return androidx.room.util.b.f(roomDatabase, true, false, d02, continuation);
    }

    public Object r(String string2, Continuation continuation) {
        return UGCVideoDetailPlayDao$DefaultImpls.a(this, string2, continuation);
    }

    public Object s(String string2, String string3, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        i0 i02 = new i0(string3, string2);
        return androidx.room.util.b.f(roomDatabase, true, false, i02, continuation);
    }

    public Object t(String string2, String string3, String string4, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        c0 c02 = new c0(string2, string3, string4);
        return androidx.room.util.b.f(roomDatabase, true, false, c02, continuation);
    }

    public Object u(String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        j0 j02 = new j0(string2);
        return androidx.room.util.b.f(roomDatabase, true, false, j02, continuation);
    }

    public Object v(UGCVideoDetailPlayBean uGCVideoDetailPlayBean, Continuation continuation) {
        uGCVideoDetailPlayBean.getClass();
        RoomDatabase roomDatabase = this.a;
        g0 g02 = new g0(this, uGCVideoDetailPlayBean);
        return androidx.room.util.b.f(roomDatabase, false, true, g02, continuation);
    }

    public Object w(int n8, int n9, String string2, Continuation continuation) {
        RoomDatabase roomDatabase = this.a;
        k0 k02 = new k0(string2, n9, n8);
        return androidx.room.util.b.f(roomDatabase, true, false, k02, continuation);
    }
}

