/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.text.TextUtils;
import android.view.View;
import ao.e;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.player.mediasession.MediaItem;
import com.transsion.player.orplayer.f;
import com.transsion.videodetail.music.bean.MusicLikedUITypeEnum;
import com.transsion.videodetail.music.ui.BaseMusicLikedFragment;
import com.transsion.videodetail.music.widget.MusicLikedListEmptyView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kx.a;

public final class MusicDetailLikedFragment
extends BaseMusicLikedFragment {
    private Function2 d;
    private f e;
    private Function2 f;
    private String g;

    private final void M0(e object, String object2) {
        block11: {
            block13: {
                Object object3;
                block12: {
                    int n8;
                    Object object4;
                    block10: {
                        Comparable<StringBuilder> comparable;
                        block9: {
                            object = this.t0();
                            object3 = null;
                            if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block9;
                            object4 = this.d;
                            if (object4 != null) {
                                int n9 = this.p0() + 1;
                                comparable = n9;
                                n8 = object.size();
                                object = n8;
                                object4.invoke(comparable, object);
                                object = Unit.a;
                            } else {
                                n8 = 0;
                                object = null;
                            }
                            if (object != null) break block10;
                        }
                        object = a.a;
                        object4 = this.getClassTag();
                        comparable = new Comparable<StringBuilder>();
                        ((StringBuilder)comparable).append((String)object4);
                        ((StringBuilder)comparable).append(" --> onDataSet() --> \u8fd9\u4e2a\u65f6\u5019\u5217\u8868\u8fd8\u6ca1\u6709\u6570\u636e\u5c55\u793a --> from = ");
                        ((StringBuilder)comparable).append((String)object2);
                        object4 = ((StringBuilder)comparable).toString();
                        ((a)object).c((String)object4);
                    }
                    if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object = this.g)) ? 1 : 0)) != 0 || (n8 = (int)(TextUtils.equals((CharSequence)object2, (CharSequence)(object = "onMusicChange()")) ? 1 : 0)) != 0) break block11;
                    object = this.t0();
                    if (object == null || (object = ((BaseQuickAdapter)object).getData()) == null) break block12;
                    object2 = this.g;
                    int n10 = this.q0((String)object2);
                    object4 = this.d;
                    if (object4 != null) {
                        object2 = ++n10;
                        n8 = object.size();
                        object = n8;
                        object4.invoke(object2, object);
                        object3 = Unit.a;
                    }
                    if (object3 != null) break block13;
                }
                object = a.a;
                object2 = this.getClassTag();
                object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(" --> onDataSet() --> \u8fd9\u4e2a\u65f6\u5019\u5217\u8868\u8fd8\u6ca1\u6709\u6570\u636e\u5c55\u793a");
                object2 = ((StringBuilder)object3).toString();
                ((a)object).c((String)object2);
            }
            this.g = object = "";
        }
    }

    public void E0() {
        e e9 = this.s0();
        this.M0(e9, "onDataSet()");
    }

    public void F0(BaseQuickAdapter object, View object2, int n8) {
        Intrinsics.h(object, "adapter");
        Intrinsics.h(object2, "view");
        object = a.a;
        object2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onItemChildClick() --> position = ");
        stringBuilder.append(n8);
        stringBuilder.append(" --> \u5185\u90e8\u5904\u7406\u6392\u5e8f");
        object2 = stringBuilder.toString();
        ((a)object).b((String)object2);
    }

    public void G0(String string2, String string3, boolean bl) {
        boolean bl2;
        Object object = this.s0();
        if (object != null && (object = ((e)object).i()) != null) {
            object = ((MediaItem)object).getSubjectId();
        } else {
            bl2 = false;
            object = null;
        }
        bl2 = TextUtils.equals((CharSequence)object, string2);
        String string4 = " --> path = ";
        String string5 = " --> onItemChildClick() --> subjectId = ";
        if (bl2) {
            a a9 = a.a;
            object = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object);
            stringBuilder.append(string5);
            stringBuilder.append(string2);
            stringBuilder.append(string4);
            stringBuilder.append(string3);
            stringBuilder.append(" --> \u5f53\u524d\u6b63\u5728\u64ad\u653e");
            string2 = stringBuilder.toString();
            a9.b(string2);
            return;
        }
        object = this.getPageName();
        this.K0((String)object, bl);
        Object object2 = a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(string5);
        stringBuilder.append(string2);
        stringBuilder.append(string4);
        stringBuilder.append(string3);
        stringBuilder.append(" --> \u5f53\u524d\u9875\u9762\u5237\u65b0");
        object = stringBuilder.toString();
        ((a)object2).b((String)object);
        object2 = this.f;
        if (object2 != null) {
            object2.invoke(string2, string3);
        }
    }

    public void H0(e e9) {
        this.M0(e9, "onMusicChange()");
    }

    public final void N0(Function2 function2) {
        this.f = function2;
    }

    public final void O0(String string2, Function2 function2) {
        this.g = string2;
        this.d = function2;
    }

    public final void P0(f f9) {
        Intrinsics.h(f9, "listener");
        this.e = f9;
    }

    public String getPageName() {
        return "music_detail_liked_fragment";
    }

    public void initViewData() {
        super.initViewData();
        Object object = (jx.e)this.getMViewBinding();
        int n8 = 8;
        if (object != null && (object = ((jx.e)object).g) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (jx.e)this.getMViewBinding()) != null && (object = ((jx.e)object).f) != null) {
            ((View)object).setVisibility(n8);
        }
        if ((object = (jx.e)this.getMViewBinding()) != null && (object = ((jx.e)object).b) != null) {
            MusicLikedUITypeEnum musicLikedUITypeEnum = MusicLikedUITypeEnum.MUSIC_DETAIL;
            ((MusicLikedListEmptyView)object).setMusicLikedUIType(musicLikedUITypeEnum);
        }
    }

    public void loadDefaultData() {
        super.loadDefaultData();
    }

    public void onCompletion(e e9) {
        super.onCompletion(e9);
        f f9 = this.e;
        if (f9 != null) {
            f9.onCompletion(e9);
        }
    }

    public void onVideoPause(e e9) {
        super.onVideoPause(e9);
        f f9 = this.e;
        if (f9 != null) {
            f9.onVideoPause(e9);
        }
    }

    public void onVideoStart(e e9) {
        super.onVideoStart(e9);
        f f9 = this.e;
        if (f9 != null) {
            f9.onVideoStart(e9);
        }
    }

    public void showEmpty() {
        super.showEmpty();
        Function2 function2 = this.d;
        if (function2 != null) {
            Integer n8 = 0;
            Integer n9 = 0;
            function2.invoke(n8, n9);
        }
    }

    public MusicLikedUITypeEnum x0() {
        return MusicLikedUITypeEnum.MUSIC_DETAIL;
    }
}

