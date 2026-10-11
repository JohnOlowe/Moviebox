/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle;

import android.view.ViewGroup;
import com.avery.subtitle.widget.SimpleSubtitleView;
import com.tencent.mmkv.MMKV;
import com.transsion.baselib.report.launch.b;
import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.subtitle.VideoSubtitleControl;
import com.transsion.subtitle.a;
import com.transsion.subtitle.helper.LocalVideoUiType;
import com.transsion.subtitle.helper.f;
import com.transsion.subtitle_download.db.SubtitleDownloadTable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class VideoSubtitleControl$c
implements hu.b {
    final /* synthetic */ VideoSubtitleControl a;

    VideoSubtitleControl$c(VideoSubtitleControl videoSubtitleControl) {
        this.a = videoSubtitleControl;
    }

    public SimpleSubtitleView a() {
        return (SimpleSubtitleView)VideoSubtitleControl.u(this.a).get("bottom");
    }

    public void b(boolean bl) {
        VideoSubtitleControl.x(this.a, bl);
        VideoSubtitleControl.A(this.a, null, bl);
    }

    public void c(String string2) {
        Intrinsics.h(string2, "msg");
        Function1 function1 = VideoSubtitleControl.n(this.a);
        if (function1 != null) {
            function1.invoke(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public void d(eu.a object, long l8) {
        boolean bl;
        Object object2;
        if (object != null) {
            object2 = this.a;
            VideoSubtitleControl.B((VideoSubtitleControl)object2, (eu.a)object);
        }
        if (object != null) {
            object = ((eu.a)object).a();
        } else {
            bl = false;
            object = null;
        }
        if (object != null) {
            int n8 = ((String)object).hashCode();
            String string2 = "top";
            if (n8 != 0) {
                int n9 = 50770;
                if (n8 != n9) {
                    int n10 = 51560;
                    if (n8 == n10 && (bl = ((String)object).equals(object2 = "2nd"))) {
                        object = VideoSubtitleControl.u(this.a);
                        object2 = "bottom";
                        if ((object = (SimpleSubtitleView)object.get(object2)) == null) return;
                        ((SimpleSubtitleView)object).subtitleDelay(l8);
                        return;
                    }
                } else {
                    object2 = "1st";
                    bl = ((String)object).equals(object2);
                    if (bl) {
                        object = (SimpleSubtitleView)VideoSubtitleControl.u(this.a).get(string2);
                        if (object == null) return;
                        ((SimpleSubtitleView)object).subtitleDelay(l8);
                        return;
                    }
                }
            } else {
                object2 = "";
                bl = ((String)object).equals(object2);
                if (bl) {
                    object = (SimpleSubtitleView)VideoSubtitleControl.u(this.a).get(string2);
                    if (object == null) return;
                    ((SimpleSubtitleView)object).subtitleDelay(l8);
                    return;
                }
            }
        }
        object = com.transsion.subtitle.a.a;
        String string3 = this.a.getClass().getSimpleName();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string3);
        stringBuilder.append(" --> onSubtitleDelay() --> \u5f02\u5e38");
        string3 = stringBuilder.toString();
        ((a)object).a(string3);
    }

    public SimpleSubtitleView e() {
        return (SimpleSubtitleView)VideoSubtitleControl.u(this.a).get("top");
    }

    public void f(boolean bl) {
        VideoSubtitleControl.D(this.a, bl);
        VideoSubtitleControl.y(this.a, bl);
    }

    public boolean g() {
        return VideoSubtitleControl.w(this.a);
    }

    public ViewGroup getSubtitleViewGroup() {
        return VideoSubtitleControl.t(this.a);
    }

    public void h(DubsInfo dubsInfo) {
        Intrinsics.h(dubsInfo, "info");
        VideoSubtitleControl.f(this.a).invoke(dubsInfo);
    }

    public f i() {
        return VideoSubtitleControl.l(this.a);
    }

    public List j() {
        return VideoSubtitleControl.p(this.a);
    }

    public void k(eu.a object, eu.a a9, boolean bl, eu.a a10) {
        Object object2;
        boolean bl2;
        Object object3;
        boolean bl3;
        Object object4;
        VideoSubtitleControl.D(this.a, bl);
        Object object5 = com.transsion.subtitle.a.a;
        Object object6 = this.a.getClass().getSimpleName();
        String string2 = null;
        if (object != null && (object4 = ((eu.a)object).b()) != null) {
            object4 = ((SubtitleDownloadTable)object4).getName();
        } else {
            bl3 = false;
            object4 = null;
        }
        if (a9 != null && (object3 = a9.b()) != null) {
            object3 = ((SubtitleDownloadTable)object3).getName();
        } else {
            bl2 = false;
            object3 = null;
        }
        object2 = a10 != null && (object2 = a10.b()) != null ? ((SubtitleDownloadTable)object2).getName() : null;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object6);
        object6 = " --> onSubtitleSelect() --> isOpenBilingual = ";
        stringBuilder.append((String)object6);
        stringBuilder.append(bl);
        stringBuilder.append(" --> top = ");
        stringBuilder.append((String)object4);
        stringBuilder.append(" --> bottom = ");
        stringBuilder.append((String)object3);
        stringBuilder.append(" --> selected = ");
        stringBuilder.append((String)object2);
        Object object7 = stringBuilder.toString();
        ((a)object5).a((String)object7);
        object7 = VideoSubtitleControl.r(this.a);
        object5 = "";
        if (object == null || (object6 = ((eu.a)object).b()) == null || (object6 = ((SubtitleDownloadTable)object6).getLanName()) == null) {
            object6 = object5;
        }
        if (object != null && (object4 = ((eu.a)object).b()) != null && (object4 = ((SubtitleDownloadTable)object4).getLan()) != null) {
            object5 = object4;
        }
        bl3 = true;
        bl2 = object != null && (object3 = ((eu.a)object).b()) != null ? ((SubtitleDownloadTable)object3).getType() : bl3;
        object3 = bl2 ? 1 : 0;
        object7.invoke(object6, object5, object3);
        object7 = VideoSubtitleControl.s(this.a);
        object5 = object != null && (object5 = ((eu.a)object).b()) != null ? ((SubtitleDownloadTable)object5).getLan() : null;
        if (a9 != null && (object6 = a9.b()) != null) {
            string2 = ((SubtitleDownloadTable)object6).getLan();
        }
        object7.invoke(object5, string2);
        object7 = this.a;
        object5 = (SimpleSubtitleView)VideoSubtitleControl.u((VideoSubtitleControl)object7).get("top");
        VideoSubtitleControl.E((VideoSubtitleControl)object7, (eu.a)object, (SimpleSubtitleView)object5, bl3);
        object7 = this.a;
        object5 = (SimpleSubtitleView)VideoSubtitleControl.u((VideoSubtitleControl)object7).get("bottom");
        object6 = null;
        VideoSubtitleControl.E((VideoSubtitleControl)object7, a9, (SimpleSubtitleView)object5, false);
        object7 = VideoSubtitleControl.q(this.a);
        object7.clear();
        if (object != null) {
            object7 = VideoSubtitleControl.q(this.a);
            object7.add(object);
        }
        if (a9 != null) {
            object = VideoSubtitleControl.q(this.a);
            object.add(a9);
        }
        VideoSubtitleControl.z(this.a, a10);
    }

    public boolean l() {
        MMKV mMKV = b.a.b();
        int n8 = 10;
        int n9 = mMKV.getInt("subtitle_options_position", n8);
        f f9 = VideoSubtitleControl.l(this.a);
        if (f9 != null) {
            LocalVideoUiType localVideoUiType = VideoSubtitleControl.i(this.a);
            ViewGroup viewGroup = VideoSubtitleControl.t(this.a);
            f9.j(localVideoUiType, viewGroup, n9);
        }
        return Intrinsics.c(VideoSubtitleControl.h(this.a), "Off") ^ true;
    }
}

