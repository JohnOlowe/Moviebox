/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import android.view.View;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.layer.BaseLayer;
import com.transsion.postdetail.layer.a$a;
import com.transsion.postdetail.layer.a$b;
import com.transsion.postdetail.layer.a$c;
import com.transsion.postdetail.layer.a$d;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.videofloat.bean.FloatActionType;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import vo.b;
import vo.c;
import vo.d;
import vo.d$a;

public final class a {
    private final String a;
    private final List b;

    public a() {
        ArrayList arrayList;
        this.a = "LayerManager";
        this.b = arrayList = new ArrayList();
    }

    public static final /* synthetic */ void a(a a9, BaseLayer baseLayer, LayerFlag layerFlag, Object ... objectArray) {
        a9.i(baseLayer, layerFlag, objectArray);
    }

    public static final /* synthetic */ void b(a a9, d d9, LayerFlag layerFlag, Object ... objectArray) {
        a9.j(d9, layerFlag, objectArray);
    }

    public static final /* synthetic */ void c(a a9, f f9, LayerFlag layerFlag, Object ... objectArray) {
        a9.k(f9, layerFlag, objectArray);
    }

    private final void f(vo.a a9) {
        Object object = this.b;
        boolean bl = object.isEmpty();
        if (!bl) {
            boolean bl2;
            boolean bl3;
            object = this.b;
            Object object2 = new ArrayList();
            object = object.iterator();
            while (bl3 = object.hasNext()) {
                Object e9;
                Object object3 = e9 = object.next();
                object3 = (BaseLayer)e9;
                boolean bl4 = a9.a(object3);
                if (!bl4) continue;
                object2.add(e9);
            }
            object = object2.iterator();
            while (bl2 = object.hasNext()) {
                object2 = (BaseLayer)object.next();
                try {
                    a9.b(object2);
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
            }
        }
    }

    private final void i(BaseLayer baseLayer, LayerFlag object, Object ... object2) {
        Object object3 = a$a.a;
        int n8 = object.ordinal();
        n8 = object3[n8];
        object3 = null;
        int n9 = 2;
        int n10 = 1;
        if (n8 != n10) {
            if (n8 != n9) {
                n9 = 3;
                if (n8 == n9 && (n8 = ((Object[])object2).length) == n10) {
                    object = object2[0];
                    object2 = "null cannot be cast to non-null type com.transsion.postdetail.layer.LayerManager";
                    Intrinsics.f(object, (String)object2);
                    object = (a)object;
                    baseLayer.L((a)object);
                }
            } else {
                n8 = ((Object[])object2).length;
                if (n8 == n9) {
                    object = object2[0];
                    Intrinsics.f(object, "null cannot be cast to non-null type kotlin.String");
                    object = (String)object;
                    object2 = object2[n10];
                    object3 = "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem";
                    Intrinsics.f(object2, (String)object3);
                    object2 = (PostSubjectItem)object2;
                    baseLayer.N((String)object, (PostSubjectItem)object2);
                }
            }
        } else {
            n8 = ((Object[])object2).length;
            if (n8 == n9) {
                object = object2[0];
                Intrinsics.f(object, "null cannot be cast to non-null type com.transsion.player.orplayer.ORPlayer");
                object = (g)object;
                object2 = object2[n10];
                object3 = "null cannot be cast to non-null type com.transsion.player.ui.ORPlayerView";
                Intrinsics.f(object2, (String)object3);
                object2 = (ORPlayerView)object2;
                baseLayer.M((g)object, (ORPlayerView)object2);
            }
        }
    }

    private final void j(d d9, LayerFlag layerFlag, Object ... objectArray) {
        Object object = a$a.a;
        int n8 = layerFlag.ordinal();
        int bl = object[n8];
        Object object2 = "null cannot be cast to non-null type android.view.View";
        int n9 = 3;
        Object object3 = "null cannot be cast to non-null type com.transsion.baselib.db.download.DownloadBean";
        String string2 = "null cannot be cast to non-null type com.transsion.postdetail.layer.local.LocalUiType";
        String string3 = "null cannot be cast to non-null type kotlin.Boolean";
        int n10 = 2;
        String string4 = "null cannot be cast to non-null type kotlin.String";
        int n11 = 1;
        switch (bl) {
            default: {
                break;
            }
            case 50: {
                boolean bl2;
                Object object4;
                boolean bl3 = d9.isVisible();
                if (!bl3 || (object4 = ArraysKt.X(objectArray)) == null || !(bl2 = object4 instanceof Boolean)) break;
                object4 = (Boolean)object4;
                boolean bl4 = (Boolean)object4;
                d9.j(bl4);
                break;
            }
            case 49: {
                boolean bl5;
                Object object5;
                boolean bl6 = d9.isVisible();
                if (!bl6 || (object5 = ArraysKt.X(objectArray)) == null || !(bl5 = object5 instanceof Boolean)) break;
                object5 = (Boolean)object5;
                boolean bl7 = (Boolean)object5;
                d9.t(bl7);
                break;
            }
            case 48: {
                boolean bl8;
                Object object6;
                boolean bl9 = d9.isVisible();
                if (!bl9 || (object6 = ArraysKt.X(objectArray)) == null || !(bl8 = object6 instanceof FloatActionType)) break;
                object6 = (FloatActionType)((Object)object6);
                d9.e((FloatActionType)((Object)object6));
                break;
            }
            case 47: {
                boolean bl10;
                Object object7 = ArraysKt.X(objectArray);
                if (object7 == null || !(bl10 = object7 instanceof Integer)) break;
                object7 = (Number)object7;
                int n12 = ((Number)object7).intValue();
                d9.B(n12);
                break;
            }
            case 46: {
                boolean bl11;
                Object object8 = ArraysKt.X(objectArray);
                if (object8 == null || !(bl11 = object8 instanceof Float)) break;
                object8 = (Number)object8;
                float f9 = ((Number)object8).floatValue();
                d9.o(f9);
                break;
            }
            case 45: {
                d9.d();
                break;
            }
            case 44: {
                int n13;
                boolean bl12 = d9.isVisible();
                if (!bl12 || (n13 = objectArray.length) != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, string4);
                object = (String)object;
                Object object9 = objectArray[n11];
                Intrinsics.f(object9, string4);
                object9 = (String)object9;
                d9.u((String)object, (String)object9);
                break;
            }
            case 43: {
                int n14 = objectArray.length;
                if (n14 != n11) break;
                Object object10 = objectArray[0];
                object = "null cannot be cast to non-null type com.transsion.postdetail.layer.listener.SeriesEvent";
                Intrinsics.f(object10, (String)object);
                object10 = (c)object10;
                d9.C((c)object10);
                break;
            }
            case 42: {
                int n15 = objectArray.length;
                if (n15 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, string4);
                object = (String)object;
                Object object11 = objectArray[n11];
                Intrinsics.f(object11, string4);
                object11 = (String)object11;
                d9.h((String)object, (String)object11);
                break;
            }
            case 41: {
                int n16 = objectArray.length;
                if (n16 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, string3);
                object = (Boolean)object;
                boolean bl13 = (Boolean)object;
                Object object12 = objectArray[n11];
                Intrinsics.f(object12, string4);
                object12 = (String)object12;
                d9.f(bl13, (String)object12);
                break;
            }
            case 40: {
                d9.g();
                break;
            }
            case 39: {
                int n17 = objectArray.length;
                if (n17 != n11) break;
                Object object13 = objectArray[0];
                Intrinsics.f(object13, string3);
                object13 = (Boolean)object13;
                boolean bl14 = (Boolean)object13;
                d9.v(bl14);
                break;
            }
            case 38: {
                d9.s();
                break;
            }
            case 37: {
                int n18 = objectArray.length;
                if (n18 == n11) {
                    Object object14 = objectArray[0];
                    Intrinsics.f(object14, string4);
                    object14 = (String)object14;
                    int n19 = 2;
                    object3 = null;
                    long l8 = 0L;
                    d$a.l(d9, (String)object14, l8, n19, null);
                    break;
                }
                int n20 = objectArray.length;
                if (n20 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, string4);
                object = (String)object;
                Object object15 = objectArray[n11];
                object2 = "null cannot be cast to non-null type kotlin.Long";
                Intrinsics.f(object15, (String)object2);
                object15 = (Long)object15;
                long l9 = (Long)object15;
                d9.i((String)object, l9);
                break;
            }
            case 36: {
                int n21 = objectArray.length;
                if (n21 != n11) break;
                Object object16 = objectArray[0];
                Intrinsics.f(object16, (String)object3);
                object16 = (DownloadBean)object16;
                d9.E((DownloadBean)object16);
                break;
            }
            case 35: {
                int n22 = objectArray.length;
                if (n22 != n11) break;
                Object object17 = objectArray[0];
                Intrinsics.f(object17, string4);
                object17 = (String)object17;
                d9.x((String)object17);
                break;
            }
            case 34: {
                int n23 = objectArray.length;
                if (n23 != n11) break;
                Object object18 = objectArray[0];
                object = "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.Int, kotlin.Int>";
                Intrinsics.f(object18, (String)object);
                object18 = TypeIntrinsics.d(object18);
                d9.l((Map)object18);
                break;
            }
            case 33: {
                int n24 = objectArray.length;
                if (n24 != n11) break;
                Object object19 = objectArray[0];
                object = "null cannot be cast to non-null type com.transsion.subtitle.VideoSubtitleControl";
                Intrinsics.f(object19, (String)object);
                object19 = (VideoSubtitleControl)object19;
                d9.A((VideoSubtitleControl)object19);
                break;
            }
            case 32: {
                int n25 = objectArray.length;
                if (n25 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, string3);
                object = (Boolean)object;
                boolean bl15 = (Boolean)object;
                Object object20 = objectArray[n11];
                Intrinsics.f(object20, string3);
                object20 = (Boolean)object20;
                boolean bl16 = (Boolean)object20;
                d9.b(bl15, bl16);
                break;
            }
            case 31: {
                d9.c();
                break;
            }
            case 30: {
                boolean bl17 = d9.isVisible();
                if (!bl17) break;
                d9.z();
                break;
            }
            case 29: {
                boolean bl18 = d9.isVisible();
                if (!bl18) break;
                d9.n();
                break;
            }
            case 28: {
                boolean bl19 = d9.isVisible();
                if (!bl19) break;
                d9.onViewPause();
                break;
            }
            case 27: {
                boolean bl20 = d9.isVisible();
                if (!bl20) break;
                d9.onViewResume();
                break;
            }
            case 26: {
                boolean bl21 = d9.isVisible();
                if (!bl21) break;
                d9.onBackPressed();
                break;
            }
            case 25: {
                int n26 = objectArray.length;
                if (n26 != n11) break;
                Object object21 = objectArray[0];
                Intrinsics.f(object21, string4);
                object21 = (String)object21;
                d9.updateTitle((String)object21);
                break;
            }
            case 24: {
                int n27 = objectArray.length;
                if (n27 != n9) break;
                object = objectArray[0];
                Intrinsics.f(object, (String)object3);
                object = (DownloadBean)object;
                object2 = objectArray[n11];
                Intrinsics.f(object2, string4);
                object2 = (String)object2;
                Object object22 = objectArray[n10];
                Intrinsics.f(object22, string3);
                object22 = (Boolean)object22;
                boolean bl22 = (Boolean)object22;
                d9.k((DownloadBean)object, (String)object2, bl22);
                break;
            }
            case 23: {
                int n28 = objectArray.length;
                if (n28 != n11) break;
                Object object23 = objectArray[0];
                object = "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.PostSubjectItem";
                Intrinsics.f(object23, (String)object);
                object23 = (PostSubjectItem)object23;
                d9.w((PostSubjectItem)object23);
                break;
            }
            case 22: {
                int n29 = objectArray.length;
                if (n29 != n11) break;
                Object object24 = objectArray[0];
                object = "null cannot be cast to non-null type com.transsion.postdetail.layer.listener.LayerEvent";
                Intrinsics.f(object24, (String)object);
                object24 = (b)object24;
                d9.D((b)object24);
                break;
            }
            case 21: {
                int n30 = objectArray.length;
                if (n30 != n11) break;
                Object object25 = objectArray[0];
                Intrinsics.f(object25, string2);
                object25 = (LocalUiType)((Object)object25);
                d9.a((LocalUiType)((Object)object25));
                break;
            }
            case 20: {
                int n31 = objectArray.length;
                if (n31 != n11) break;
                Object object26 = objectArray[0];
                Intrinsics.f(object26, string2);
                object26 = (LocalUiType)((Object)object26);
                d9.m((LocalUiType)((Object)object26));
                break;
            }
            case 19: {
                int n32 = objectArray.length;
                if (n32 != n10) break;
                object = objectArray[0];
                object2 = "null cannot be cast to non-null type kotlin.Int";
                Intrinsics.f(object, (String)object2);
                object = (Integer)object;
                int n33 = (Integer)object;
                Object object27 = objectArray[n11];
                Intrinsics.f(object27, (String)object2);
                object27 = (Integer)object27;
                int n34 = (Integer)object27;
                d9.q(n33, n34);
                break;
            }
            case 18: {
                int n35 = objectArray.length;
                n8 = 5;
                if (n35 != n8) break;
                object = objectArray[0];
                Intrinsics.f(object, string4);
                object = (String)object;
                object2 = objectArray[n11];
                Intrinsics.f(object2, string4);
                object2 = (String)object2;
                object3 = objectArray[n10];
                Intrinsics.f(object3, string4);
                object3 = (String)object3;
                Object object28 = objectArray[n9];
                Intrinsics.f(object28, string3);
                object28 = (Boolean)object28;
                boolean bl23 = (Boolean)object28;
                Object object29 = objectArray[4];
                Intrinsics.f(object29, string3);
                boolean bl24 = (Boolean)object29;
                object29 = object;
                object = object2;
                object2 = object3;
                d9.p((String)object29, (String)object, (String)object3, bl23, bl24);
                break;
            }
            case 17: {
                int n36 = objectArray.length;
                if (n36 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, (String)object2);
                object = (View)object;
                Object object30 = objectArray[n11];
                Intrinsics.f(object30, string2);
                object30 = (LocalUiType)((Object)object30);
                d9.r((View)object, (LocalUiType)((Object)object30));
                break;
            }
            case 16: {
                int n37 = objectArray.length;
                if (n37 != n10) break;
                object = objectArray[0];
                Intrinsics.f(object, (String)object2);
                object = (View)object;
                Object object31 = objectArray[n11];
                Intrinsics.f(object31, string3);
                object31 = (Boolean)object31;
                boolean bl25 = (Boolean)object31;
                d9.y((View)object, bl25);
            }
        }
    }

    private final void k(f f9, LayerFlag object, Object ... object2) {
        Object object3 = a$a.a;
        int n8 = ((Enum)object).ordinal();
        n8 = object3[n8];
        int n9 = 2;
        int n10 = 1;
        switch (n8) {
            default: {
                break;
            }
            case 15: {
                f9.onPlayerReset();
                break;
            }
            case 14: {
                f9.onLoopingStart();
                break;
            }
            case 13: {
                n8 = ((Object[])object2).length;
                if (n8 != n10) break;
                object = object2[0];
                object2 = "null cannot be cast to non-null type com.transsion.player.orplayer.PlayError";
                Intrinsics.f(object, (String)object2);
                object = (PlayError)object;
                f$a.r(f9, (PlayError)object, null, n9, null);
                break;
            }
            case 12: {
                n8 = ((Object[])object2).length;
                if (n8 != n10) break;
                object = object2[0];
                object2 = "null cannot be cast to non-null type kotlin.Long";
                Intrinsics.f(object, (String)object2);
                object = (Long)object;
                long l8 = (Long)object;
                int n11 = 2;
                object3 = f9;
                f$a.z(f9, l8, null, n11, null);
                break;
            }
            case 11: {
                f$a.G(f9, null, n10, null);
                break;
            }
            case 10: {
                f$a.J(f9, null, n10, null);
                break;
            }
            case 9: {
                f$a.l(f9, null, n10, null);
                break;
            }
            case 8: {
                f$a.j(f9, null, n10, null);
                break;
            }
            case 7: {
                n8 = ((Object[])object2).length;
                if (n8 != n9) break;
                object = object2[0];
                object3 = "null cannot be cast to non-null type kotlin.Int";
                Intrinsics.f(object, (String)object3);
                object = (Integer)object;
                n8 = (Integer)object;
                object2 = object2[n10];
                Intrinsics.f(object2, (String)object3);
                object2 = (Integer)object2;
                int n12 = (Integer)object2;
                f9.onVideoSizeChanged(n8, n12);
                break;
            }
            case 6: {
                f$a.f(f9, null, n10, null);
                break;
            }
            case 5: {
                f9.onRenderFirstFrame();
                break;
            }
            case 4: {
                f9.initPlayer();
            }
        }
    }

    public final void d(BaseLayer baseLayer) {
        Intrinsics.h(baseLayer, "layer");
        Object object = this.b;
        boolean bl = object.contains(baseLayer);
        if (bl) {
            lg.a$a a$a = lg.a.a;
            String string2 = this.a;
            object = new StringBuilder();
            ((StringBuilder)object).append(baseLayer);
            ((StringBuilder)object).append(" is already add");
            String string3 = ((StringBuilder)object).toString();
            lg.a$a.f(a$a, string2, string3, false, 4, null);
            return;
        }
        this.b.add(baseLayer);
    }

    public final void e(LayerFlag layerFlag, Object ... objectArray) {
        Intrinsics.h((Object)layerFlag, "flag");
        Intrinsics.h(objectArray, "params");
        a$b a$b = new a$b(this, layerFlag, objectArray);
        this.f(a$b);
    }

    public final void g(LayerFlag layerFlag, Object ... objectArray) {
        Intrinsics.h((Object)layerFlag, "flag");
        Intrinsics.h(objectArray, "params");
        a$c a$c = new a$c(this, layerFlag, objectArray);
        this.f(a$c);
    }

    public final void h(LayerFlag layerFlag, Object ... objectArray) {
        Intrinsics.h((Object)layerFlag, "flag");
        Intrinsics.h(objectArray, "params");
        a$d a$d = new a$d(this, layerFlag, objectArray);
        this.f(a$d);
    }
}

