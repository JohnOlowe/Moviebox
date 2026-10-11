package com.transsion.moviedetail.activity;

import an.c;
import an.d;
import an.e;
import an.f;
import an.g;
import an.i;
import an.j;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.LinearLayoutManager;
import cn.b;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.cloud.tmc.integration.event.EventConstants;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.moviedetailapi.bean.Staff;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.helper.FileHelper;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import com.transsion.web.R$string;
import com.transsion.web.share.ImageShareDialog;
import com.transsnet.flow.event.AppScopeVMlProvider;
import com.transsnet.flow.event.FlowEventBus;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.y0;
import oh.c;

@SourceDebugExtension
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\u00072\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004JI\u0010\u0018\u001a\u00020\u000728\u0010\u0017\u001a4\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0015\u0012\u0013\u0018\u00010\u0015¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u00070\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001a\u0010\u0004J\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010!\u001a\u00020\u00072\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0011H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0011H\u0016¢\u0006\u0004\b*\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006/"}, d2 = {"Lcom/transsion/moviedetail/activity/MoviePosterActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lcn/b;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Subject;", "info", "", "v0", "(Lcom/transsion/moviedetailapi/bean/Subject;)V", "", "Lcom/transsion/moviedetailapi/bean/Staff;", "staffList", "w0", "(Ljava/util/List;)V", "o0", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "exit", "Ljava/io/File;", "imgFile", "callback", "saveToAlbum", "(Lkotlin/jvm/functions/Function2;)V", "imageShareClick", "Landroid/net/Uri;", "imageUri", "shareImage", "(Landroid/net/Uri;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "m0", "()Lcn/b;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "isTranslucent", "()Z", "isStatusDark", "a", "Lcom/transsion/moviedetailapi/bean/Subject;", "mMovieDetailBean", "b", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MoviePosterActivity extends BaseActivity<b> {

    /* renamed from: b  reason: collision with root package name */
    public static final a f55837b = new a((DefaultConstructorMarker) null);

    /* renamed from: a  reason: collision with root package name */
    private Subject f55838a;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void imageShareClick() {
        ((b) getMViewBinding()).f50722e.setEnabled(false);
        saveToAlbum(new g(this, System.currentTimeMillis()));
    }

    /* access modifiers changed from: private */
    public static final Unit n0(MoviePosterActivity moviePosterActivity, long j11, boolean z10, File file) {
        if (file != null) {
            String packageName = moviePosterActivity.getApplication().getPackageName();
            Uri uriForFile = FileProvider.getUriForFile(moviePosterActivity, packageName + ".download.fileprovider", file);
            Intrinsics.e(uriForFile);
            moviePosterActivity.shareImage(uriForFile);
        } else {
            h.f33286a.k(R$string.share_failed_tips);
        }
        ((b) moviePosterActivity.getMViewBinding()).f50722e.setEnabled(true);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("share: 耗时=");
        sb2.append(System.currentTimeMillis() - j11);
        return Unit.f74408a;
    }

    private final void o0() {
        ((b) getMViewBinding()).f50720c.setOnClickListener(new c(this));
        ((b) getMViewBinding()).f50721d.setOnClickListener(new d(this));
        ((b) getMViewBinding()).f50722e.setOnClickListener(new e(this));
        ((b) getMViewBinding()).f50719b.setOnClickListener(new f(this));
    }

    /* access modifiers changed from: private */
    public static final void p0(MoviePosterActivity moviePosterActivity, View view) {
        moviePosterActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void q0(MoviePosterActivity moviePosterActivity, View view) {
        Cover cover;
        float f11;
        Subject subject = moviePosterActivity.f55838a;
        if (subject != null && (cover = subject.getCover()) != null) {
            com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "movie_poster", "preview", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
            ImageInfo imageInfo = new ImageInfo();
            imageInfo.bigImageUrl = cover.getUrl();
            imageInfo.thumbnailUrl = cover.getThumbnail();
            Integer height = cover.getHeight();
            float f12 = 0.0f;
            if (height != null) {
                f11 = (float) height.intValue();
            } else {
                f11 = 0.0f;
            }
            imageInfo.imageViewHeight = f11;
            Integer width = cover.getWidth();
            if (width != null) {
                f12 = (float) width.intValue();
            }
            imageInfo.imageViewWidth = f12;
            ImagePreviewActivity.Companion.a(moviePosterActivity, 0, CollectionsKt.q(imageInfo));
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(MoviePosterActivity moviePosterActivity, View view) {
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "movie_poster", "save_picture", (String) null, (String) null, (String) null, (String) null, 60, (Object) null);
        moviePosterActivity.saveToAlbum(new i());
    }

    /* access modifiers changed from: private */
    public static final Unit s0(boolean z10, File file) {
        if (z10) {
            uh.b.f35468a.d(com.transsion.ninegridview.R$string.has_been_saved);
        } else {
            uh.b.f35468a.d(com.transsion.ninegridview.R$string.image_save_success);
        }
        return Unit.f74408a;
    }

    private final void saveToAlbum(Function2 function2) {
        String str;
        Cover cover;
        FileHelper fileHelper = FileHelper.f56571a;
        c.a aVar = oh.c.f34725a;
        AppCompatImageView appCompatImageView = ((b) getMViewBinding()).f50720c;
        Intrinsics.g(appCompatImageView, "ivCover");
        Bitmap a11 = aVar.a(appCompatImageView);
        Subject subject = this.f55838a;
        if (subject == null || (cover = subject.getCover()) == null) {
            str = null;
        } else {
            str = cover.getUrl();
        }
        fileHelper.r(this, a11, fileHelper.j(str), function2);
    }

    private final void shareImage(Uri uri) {
        try {
            if (getSupportFragmentManager().k0("ImageShareDialog") == null) {
                ImageShareDialog a11 = ImageShareDialog.f70200f.a(uri);
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                a11.show(supportFragmentManager, "ImageShareDialog");
            }
        } catch (Exception unused) {
            h.f33286a.k(R$string.share_failed_tips);
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(MoviePosterActivity moviePosterActivity, View view) {
        com.transsion.baselib.helper.a.j(com.transsion.baselib.helper.a.f52514a, "movie_poster", "share", "", (String) null, (String) null, (String) null, 56, (Object) null);
        moviePosterActivity.imageShareClick();
    }

    /* access modifiers changed from: private */
    public static final Unit u0(MoviePosterActivity moviePosterActivity, j jVar) {
        Intrinsics.h(jVar, "it");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("PostEventPlayRecord: ");
        sb2.append(jVar);
        moviePosterActivity.v0(jVar.a());
        return Unit.f74408a;
    }

    private final void v0(Subject subject) {
        String str;
        if (subject != null) {
            this.f55838a = subject;
            ((b) getMViewBinding()).f50728k.setText(subject.getTitle());
            ((b) getMViewBinding()).f50727j.setText(subject.getDescription());
            AppCompatImageView appCompatImageView = ((b) getMViewBinding()).f50720c;
            Intrinsics.g(appCompatImageView, "ivCover");
            Cover cover = subject.getCover();
            if (cover == null || (str = cover.getUrl()) == null) {
                str = "";
            }
            yp.a.c(appCompatImageView, str, 0.0f, 2, (Object) null);
            w0(subject.getStaffList());
        }
    }

    private final void w0(List list) {
        if (list != null) {
            TextView textView = ((b) getMViewBinding()).f50729l;
            String string = getString(com.transsion.moviedetail.R$string.starring);
            int size = list.size();
            textView.setText(string + "(" + size + ")");
            ((b) getMViewBinding()).f50724g.setLayoutManager(new LinearLayoutManager(this, 0, false));
            ((b) getMViewBinding()).f50724g.addItemDecoration(new ig.d(a0.a(8.0f)));
            com.transsion.moviedetail.adapter.a aVar = new com.transsion.moviedetail.adapter.a(list);
            aVar.w1(new an.h(list, this));
            ((b) getMViewBinding()).f50724g.setAdapter(aVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void x0(List list, MoviePosterActivity moviePosterActivity, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        String str;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, "<unused var>");
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", "staff");
        hashMap.put(EventConstants.KEY_SOURCE, hj.i.f61672a.i());
        Staff staff = (Staff) CollectionsKt.l0(list, i11);
        if (staff == null || (str = staff.getStaffId()) == null) {
            str = "";
        }
        hashMap.put("related_staff_id", str);
        com.transsion.baselib.helper.a.f52514a.i("movie_poster", hashMap);
        Navigator c11 = TheRouter.c("/movie/staff");
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.moviedetailapi.bean.Staff");
        Navigator.x(c11.J("staff", (Staff) item), moviePosterActivity, (bg.c) null, 2, (Object) null);
    }

    public boolean isStatusDark() {
        return false;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* renamed from: m0 */
    public b getViewBinding() {
        b c11 = b.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("movie_poster", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super.onCreate(bundle);
        an.b bVar = new an.b(this);
        a2 d11 = y0.c().d();
        Lifecycle.State state = Lifecycle.State.STARTED;
        String name = j.class.getName();
        Intrinsics.g(name, "getName(...)");
        ((FlowEventBus) AppScopeVMlProvider.INSTANCE.getApplicationScopeViewModel(FlowEventBus.class)).observeEvent(this, name, state, d11, true, bVar);
        o0();
        ViewGroup.LayoutParams layoutParams = ((b) getMViewBinding()).f50719b.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = com.blankj.utilcode.util.d.c();
            ((b) getMViewBinding()).f50719b.setLayoutParams(marginLayoutParams);
        }
    }
}
