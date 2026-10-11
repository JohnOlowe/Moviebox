/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.activity;

import an.e;
import an.f;
import an.g;
import an.h;
import an.i;
import an.j;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import androidx.recyclerview.widget.RecyclerView$l;
import androidx.recyclerview.widget.RecyclerView$m;
import cn.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.dialog.BaseDialogFragment;
import com.transsion.moviedetail.R$string;
import com.transsion.moviedetail.activity.MoviePosterActivity$a;
import com.transsion.moviedetail.adapter.a;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.ninegridview.preview.ImagePreviewActivity$a;
import com.transsion.web.share.ImageShareDialog;
import com.transsion.web.share.ImageShareDialog$a;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import ig.d;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import oh.c;
import oh.c$a;
import uh.b$a;

public final class MoviePosterActivity
extends BaseActivity {
    public static final MoviePosterActivity$a b;
    private Subject a;

    static {
        MoviePosterActivity$a moviePosterActivity$a;
        b = moviePosterActivity$a = new MoviePosterActivity$a(null);
    }

    public static /* synthetic */ void e0(MoviePosterActivity moviePosterActivity, View view) {
        MoviePosterActivity.q0(moviePosterActivity, view);
    }

    public static /* synthetic */ void f0(MoviePosterActivity moviePosterActivity, View view) {
        MoviePosterActivity.r0(moviePosterActivity, view);
    }

    public static /* synthetic */ void g0(MoviePosterActivity moviePosterActivity, View view) {
        MoviePosterActivity.t0(moviePosterActivity, view);
    }

    public static /* synthetic */ Unit h0(MoviePosterActivity moviePosterActivity, j j8) {
        return MoviePosterActivity.u0(moviePosterActivity, j8);
    }

    public static /* synthetic */ Unit i0(MoviePosterActivity moviePosterActivity, long l8, boolean bl, File file) {
        return MoviePosterActivity.n0(moviePosterActivity, l8, bl, file);
    }

    private final void imageShareClick() {
        ((b)this.getMViewBinding()).e.setEnabled(false);
        long l8 = System.currentTimeMillis();
        g g9 = new g(this, l8);
        this.saveToAlbum(g9);
    }

    public static /* synthetic */ Unit j0(boolean bl, File file) {
        return MoviePosterActivity.s0(bl, file);
    }

    public static /* synthetic */ void k0(List list2, MoviePosterActivity moviePosterActivity, BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        MoviePosterActivity.x0(list2, moviePosterActivity, baseQuickAdapter, view, n8);
    }

    public static /* synthetic */ void l0(MoviePosterActivity moviePosterActivity, View view) {
        MoviePosterActivity.p0(moviePosterActivity, view);
    }

    private static final Unit n0(MoviePosterActivity object, long l8, boolean bl, File file) {
        if (file != null) {
            Object object2 = ((Context)((Activity)object).getApplication()).getPackageName();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(".download.fileprovider");
            object2 = stringBuilder.toString();
            object2 = FileProvider.getUriForFile((Context)object, (String)object2, file);
            Intrinsics.e(object2);
            super.shareImage((Uri)object2);
        } else {
            com.tn.lib.widget.toast.core.h h9 = com.tn.lib.widget.toast.core.h.a;
            int n8 = com.transsion.web.R$string.share_failed_tips;
            h9.k(n8);
        }
        ((b)((BaseCommonActivity)object).getMViewBinding()).e.setEnabled(true);
        long l9 = System.currentTimeMillis() - l8;
        object = new StringBuilder();
        ((StringBuilder)object).append("share: \u8017\u65f6=");
        ((StringBuilder)object).append(l9);
        return Unit.a;
    }

    private final void o0() {
        AppCompatImageView appCompatImageView = ((b)this.getMViewBinding()).c;
        View.OnClickListener onClickListener = new an.c(this);
        appCompatImageView.setOnClickListener(onClickListener);
        appCompatImageView = ((b)this.getMViewBinding()).d;
        onClickListener = new an.d(this);
        appCompatImageView.setOnClickListener(onClickListener);
        appCompatImageView = ((b)this.getMViewBinding()).e;
        onClickListener = new e(this);
        appCompatImageView.setOnClickListener(onClickListener);
        appCompatImageView = ((b)this.getMViewBinding()).b;
        onClickListener = new f(this);
        appCompatImageView.setOnClickListener(onClickListener);
    }

    private static final void p0(MoviePosterActivity moviePosterActivity, View view) {
        moviePosterActivity.finish();
    }

    private static final void q0(MoviePosterActivity moviePosterActivity, View view) {
        Object object = moviePosterActivity.a;
        if (object != null && (object = ((Subject)object).getCover()) != null) {
            int n8;
            float f9;
            Object object2 = com.transsion.baselib.helper.a.a;
            int n9 = 60;
            com.transsion.baselib.helper.a.j((com.transsion.baselib.helper.a)object2, "movie_poster", "preview", null, null, null, null, n9, null);
            object2 = new ImageInfo();
            Object object3 = ((Cover)object).getUrl();
            ((ImageInfo)object2).bigImageUrl = object3;
            object3 = ((Cover)object).getThumbnail();
            ((ImageInfo)object2).thumbnailUrl = object3;
            object3 = ((Cover)object).getHeight();
            float f10 = 0.0f;
            if (object3 != null) {
                int n10 = (Integer)object3;
                f9 = n10;
            } else {
                boolean bl = false;
                object3 = null;
                f9 = 0.0f;
            }
            ((ImageInfo)object2).imageViewHeight = f9;
            object = ((Cover)object).getWidth();
            if (object != null) {
                n8 = (Integer)object;
                f10 = n8;
            }
            ((ImageInfo)object2).imageViewWidth = f10;
            n8 = 1;
            object = new ImageInfo[n8];
            object[0] = object2;
            object = CollectionsKt.q((Object[])object);
            object2 = ImagePreviewActivity.Companion;
            ((ImagePreviewActivity$a)object2).a(moviePosterActivity, 0, (List)object);
        }
    }

    private static final void r0(MoviePosterActivity moviePosterActivity, View object) {
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.a, "movie_poster", "save_picture", null, null, null, null, 60, null);
        object = new i();
        moviePosterActivity.saveToAlbum((Function2)object);
    }

    private static final Unit s0(boolean bl, File file) {
        if (bl) {
            b$a b$a = uh.b.a;
            int n8 = com.transsion.ninegridview.R$string.has_been_saved;
            b$a.d(n8);
        } else {
            b$a b$a = uh.b.a;
            int n9 = com.transsion.ninegridview.R$string.image_save_success;
            b$a.d(n9);
        }
        return Unit.a;
    }

    private final void saveToAlbum(Function2 function2) {
        FileHelper fileHelper = FileHelper.a;
        Object object = c.a;
        Object object2 = ((b)this.getMViewBinding()).c;
        String string2 = "ivCover";
        Intrinsics.g(object2, string2);
        object = ((c$a)object).a((ImageView)object2);
        object2 = this.a;
        object2 = object2 != null && (object2 = ((Subject)object2).getCover()) != null ? ((Cover)object2).getUrl() : null;
        object2 = fileHelper.j((String)object2);
        fileHelper.r(this, (Bitmap)object, (String)object2, function2);
    }

    private final void shareImage(Uri object) {
        Object object2;
        String string2;
        block8: {
            string2 = "ImageShareDialog";
            object2 = this.getSupportFragmentManager();
            object2 = ((FragmentManager)object2).k0(string2);
            if (object2 == null) break block8;
            return;
        }
        object2 = ImageShareDialog.f;
        object = ((ImageShareDialog$a)object2).a((Uri)object);
        object2 = this.getSupportFragmentManager();
        String string3 = "getSupportFragmentManager(...)";
        Intrinsics.g(object2, string3);
        try {
            ((BaseDialogFragment)object).show((FragmentManager)object2, string2);
        }
        catch (Exception exception) {
            object = com.tn.lib.widget.toast.core.h.a;
            int n8 = com.transsion.web.R$string.share_failed_tips;
            ((com.tn.lib.widget.toast.core.h)object).k(n8);
        }
    }

    private static final void t0(MoviePosterActivity moviePosterActivity, View view) {
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.a, "movie_poster", "share", "", null, null, null, 56, null);
        moviePosterActivity.imageShareClick();
    }

    private static final Unit u0(MoviePosterActivity moviePosterActivity, j object) {
        Intrinsics.h(object, "it");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PostEventPlayRecord: ");
        stringBuilder.append(object);
        object = ((j)object).a();
        moviePosterActivity.v0((Subject)object);
        return Unit.a;
    }

    private final void v0(Subject object) {
        if (object != null) {
            this.a = object;
            View view = ((b)this.getMViewBinding()).k;
            Object object2 = ((Subject)object).getTitle();
            view.setText((CharSequence)object2);
            view = ((b)this.getMViewBinding()).j;
            object2 = ((Subject)object).getDescription();
            view.setText((CharSequence)object2);
            view = ((b)this.getMViewBinding()).c;
            Intrinsics.g(view, "ivCover");
            object2 = ((Subject)object).getCover();
            if (object2 == null || (object2 = ((Cover)object2).getUrl()) == null) {
                object2 = "";
            }
            int n8 = 2;
            yp.a.c((ImageView)view, (String)object2, 0.0f, n8, null);
            object = ((Subject)object).getStaffList();
            this.w0((List)object);
        }
    }

    private final void w0(List list2) {
        if (list2 == null) {
            return;
        }
        Object object = ((b)this.getMViewBinding()).l;
        int n8 = R$string.starring;
        Object object2 = this.getString(n8);
        int n9 = list2.size();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append("(");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        object2 = stringBuilder.toString();
        ((TextView)object).setText((CharSequence)object2);
        object = ((b)this.getMViewBinding()).g;
        object2 = new LinearLayoutManager(this, 0, false);
        ((RecyclerView)object).setLayoutManager((RecyclerView$m)object2);
        object = ((b)this.getMViewBinding()).g;
        n9 = a0.a(8.0f);
        object2 = new d(n9);
        ((RecyclerView)object).addItemDecoration((RecyclerView$l)object2);
        object = new a(list2);
        object2 = new h(list2, this);
        ((BaseQuickAdapter)object).w1((p6.d)object2);
        ((b)this.getMViewBinding()).g.setAdapter((RecyclerView$Adapter)object);
    }

    private static final void x0(List object, MoviePosterActivity moviePosterActivity, BaseQuickAdapter object2, View hashMap, int n8) {
        Intrinsics.h(object2, "adapter");
        Intrinsics.h(hashMap, "<unused var>");
        hashMap = new HashMap<String, String>();
        String string2 = "staff";
        hashMap.put("module_name", string2);
        String string3 = hj.i.a.i();
        String string4 = "source";
        hashMap.put(string4, string3);
        object = (Staff)CollectionsKt.l0((List)object, n8);
        if (object == null || (object = ((Staff)object).getStaffId()) == null) {
            object = "";
        }
        hashMap.put("related_staff_id", (String)object);
        com.transsion.baselib.helper.a.a.i("movie_poster", hashMap);
        object = TheRouter.c("/movie/staff");
        object2 = ((BaseQuickAdapter)object2).getItem(n8);
        Intrinsics.f(object2, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
        object2 = (Staff)object2;
        Navigator.x(((Navigator)object).J(string2, (Serializable)object2), moviePosterActivity, null, 2, null);
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    public b m0() {
        b b9 = cn.b.c(this.getLayoutInflater());
        Intrinsics.g(b9, "inflate(...)");
        return b9;
    }

    public hj.b newLogViewConfig() {
        hj.b b9 = new hj.b("movie_poster", false, 2, null);
        return b9;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        an.b b9 = new an.b(this);
        a2 a22 = y0.c().d();
        Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
        Object object2 = object = AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class);
        object2 = (FlowEventBus)object;
        String string2 = j.class.getName();
        Intrinsics.g(string2, "getName(...)");
        boolean bl = true;
        ((FlowEventBus)object2).observeEvent(this, string2, lifecycle$State, a22, bl, b9);
        this.o0();
        object = ((b)this.getMViewBinding()).b.getLayoutParams();
        int n8 = object instanceof ViewGroup.MarginLayoutParams;
        object = n8 != 0 ? (ViewGroup.MarginLayoutParams)object : null;
        if (object != null) {
            ((ViewGroup.MarginLayoutParams)object).topMargin = n8 = com.blankj.utilcode.util.d.c();
            object2 = ((b)this.getMViewBinding()).b;
            ((View)object2).setLayoutParams((ViewGroup.LayoutParams)object);
        }
    }
}

