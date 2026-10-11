/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.c0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import com.blankj.utilcode.util.i;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.material.R$id;
import com.tn.lib.dialog.BaseDialog;
import com.transsion.baseui.R$style;
import com.transsion.moviedetailapi.SubjectType;
import com.transsion.videodetail.R$layout;
import com.transsion.videodetail.VideoDetailEpisodeSelectDialog$a;
import com.transsion.videodetail.VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1;
import com.transsion.videodetail.VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2;
import com.transsion.videodetail.VideoDetailViewModel;
import com.transsion.videodetail.a1;
import com.transsion.videodetail.adapter.b;
import com.transsion.videodetail.adapter.c;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.x0;
import com.transsion.videodetail.y0;
import com.transsion.videodetail.z0;
import java.util.List;
import jx.a;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p6.d;

public final class VideoDetailEpisodeSelectDialog
extends BaseDialog {
    private a a;
    private GridLayoutManager b;
    private b c;
    private final Lazy d;
    private long e;

    public VideoDetailEpisodeSelectDialog() {
        int n8 = R$layout.dialog_episode;
        super(n8);
        Object object = Reflection.b(VideoDetailViewModel.class);
        VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1 videoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1 = new VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1(this);
        VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2 videoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2 = new VideoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2(this);
        this.d = object = FragmentViewModelLazyKt.a(this, (KClass)object, videoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$1, videoDetailEpisodeSelectDialog$special$$inlined$activityViewModels$default$2);
    }

    public static /* synthetic */ Unit Z(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, List list2) {
        return VideoDetailEpisodeSelectDialog.g0(videoDetailEpisodeSelectDialog, list2);
    }

    public static /* synthetic */ Unit a0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, VideoDetailMediaSource videoDetailMediaSource) {
        return VideoDetailEpisodeSelectDialog.h0(videoDetailEpisodeSelectDialog, videoDetailMediaSource);
    }

    public static /* synthetic */ void b0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, View view) {
        VideoDetailEpisodeSelectDialog.e0(videoDetailEpisodeSelectDialog, view);
    }

    public static /* synthetic */ void c0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, b b9, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        VideoDetailEpisodeSelectDialog.f0(videoDetailEpisodeSelectDialog, b9, baseQuickAdapter, view, n8);
    }

    private final VideoDetailViewModel d0() {
        return (VideoDetailViewModel)this.d.getValue();
    }

    private static final void e0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, View view) {
        videoDetailEpisodeSelectDialog.dismiss();
    }

    private static final void f0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog, b object, BaseQuickAdapter object2, View view, int n8) {
        block3: {
            long l8;
            block2: {
                String string2 = "<unused var>";
                Intrinsics.h(object2, string2);
                Intrinsics.h(view, string2);
                l8 = videoDetailEpisodeSelectDialog.e;
                long l9 = 0L;
                long l10 = l8 == l9 ? 0 : (l8 < l9 ? -1 : 1);
                if (l10 == false) break block2;
                l8 = System.currentTimeMillis();
                l9 = videoDetailEpisodeSelectDialog.e;
                long l11 = (l8 -= l9) - (l9 = 1000L);
                l10 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l10 <= 0) break block3;
            }
            videoDetailEpisodeSelectDialog.e = l8 = System.currentTimeMillis();
            object2 = videoDetailEpisodeSelectDialog.d0();
            object = (VideoDetailMediaSource)((BaseQuickAdapter)object).f0(n8);
            ((VideoDetailViewModel)object2).C((VideoDetailMediaSource)object);
            videoDetailEpisodeSelectDialog.dismissAllowingStateLoss();
        }
    }

    private static final Unit g0(VideoDetailEpisodeSelectDialog object, List collection) {
        int n8;
        Object object2 = ((VideoDetailEpisodeSelectDialog)object).a;
        if (object2 != null && (object2 = ((a)object2).c) != null) {
            jg.c.g((View)object2);
        }
        if (collection == null) {
            return Unit.a;
        }
        int n9 = collection.size();
        if (n9 >= (n8 = 24) && (object2 = ((VideoDetailEpisodeSelectDialog)object).a) != null && (object2 = ((a)object2).d) != null) {
            ViewGroup.LayoutParams layoutParams = ((View)object2).getLayoutParams();
            if (layoutParams != null) {
                int n10;
                layoutParams = (ConstraintLayout$b)layoutParams;
                float f9 = 430.0f;
                ((ViewGroup.MarginLayoutParams)layoutParams).height = n10 = i.e(f9);
                ((View)object2).setLayoutParams(layoutParams);
            } else {
                object = new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                throw object;
            }
        }
        if ((object = ((VideoDetailEpisodeSelectDialog)object).c) != null) {
            collection = collection;
            ((BaseQuickAdapter)object).q(collection);
        }
        return Unit.a;
    }

    private static final Unit h0(VideoDetailEpisodeSelectDialog object, VideoDetailMediaSource videoDetailMediaSource) {
        object = ((VideoDetailEpisodeSelectDialog)object).c;
        if (object != null) {
            ((b)object).H1(videoDetailMediaSource);
        }
        return Unit.a;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        Context context = this.requireContext();
        int n8 = R$style.BottomDialogTheme;
        object = new com.google.android.material.bottomsheet.c(context, n8);
        ((com.google.android.material.bottomsheet.c)object).k().U0(3);
        ((com.google.android.material.bottomsheet.c)object).k().T0(true);
        return object;
    }

    public void onResume() {
        super.onResume();
        Object object = this.getDialog();
        if (object != null && (object = ((Dialog)object).getWindow()) != null) {
            int n8;
            ((Window)object).getAttributes().gravity = 80;
            WindowManager.LayoutParams layoutParams = ((Window)object).getAttributes();
            layoutParams.height = n8 = -2;
            int n9 = R$id.design_bottom_sheet;
            if ((object = ((Window)object).findViewById(n9)) != null) {
                n9 = 17170445;
                ((View)object).setBackgroundResource(n9);
            }
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = jx.a.a((View)object);
        object2 = ((a)object).b;
        Object object3 = new x0(this);
        ((View)object2).setOnClickListener((View.OnClickListener)object3);
        object2 = ((a)object).c;
        Intrinsics.g(object2, "pbLoading");
        jg.c.k((View)object2);
        object2 = ((a)object).d;
        int n8 = i.e(12.0f);
        object3 = new c(n8);
        ((RecyclerView)object2).addItemDecoration((RecyclerView$l)object3);
        object2 = ((a)object).d;
        Object object4 = this.requireContext();
        this.b = object3 = new GridLayoutManager((Context)object4, 3);
        ((RecyclerView)object2).setLayoutManager((RecyclerView$m)object3);
        object2 = ((a)object).d;
        n8 = SubjectType.TV.getValue();
        int n9 = R$layout.item_video_detail_sel_dialog_episode;
        this.c = object3 = new b(n8, false, n9);
        object4 = new y0(this, (b)object3);
        ((BaseQuickAdapter)object3).w1((d)object4);
        ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        this.a = object;
        object = this.d0().s();
        object2 = new z0(this);
        object3 = new VideoDetailEpisodeSelectDialog$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
        object = this.d0().x();
        object2 = new a1(this);
        object3 = new VideoDetailEpisodeSelectDialog$a((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }
}

