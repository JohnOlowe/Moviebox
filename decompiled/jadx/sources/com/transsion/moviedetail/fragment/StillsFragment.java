package com.transsion.moviedetail.fragment;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import cn.o;
import com.bumptech.glide.Glide;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsion.core.utils.e;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.ninegridview.ImageInfo;
import com.transsion.ninegridview.preview.ImagePreviewActivity;
import ej.f;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0004¨\u0006\u0016"}, d2 = {"Lcom/transsion/moviedetail/fragment/StillsFragment;", "Lcom/transsion/baseui/fragment/BaseFragment;", "Lcn/o;", "<init>", "()V", "Lcom/transsion/moviedetailapi/bean/Cover;", "cover", "", "d0", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "Landroid/view/LayoutInflater;", "inflater", "c0", "(Landroid/view/LayoutInflater;)Lcn/o;", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "initView", "(Landroid/view/View;Landroid/os/Bundle;)V", "lazyLoadData", "a", "MovieDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class StillsFragment extends BaseFragment<o> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f55982a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StillsFragment a(Cover cover) {
            Intrinsics.h(cover, "cover");
            StillsFragment stillsFragment = new StillsFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("cover", cover);
            stillsFragment.setArguments(bundle);
            return stillsFragment;
        }

        private a() {
        }
    }

    private final void d0(Cover cover) {
        String str;
        o oVar = (o) getMViewBinding();
        if (oVar != null) {
            int f11 = e.f();
            f.a aVar = f.f61182a;
            String url = cover.getUrl();
            if (url == null) {
                url = "";
            }
            String e11 = f.a.e(aVar, url, f11, false, false, 12, (Object) null);
            String thumbnail = cover.getThumbnail();
            if (thumbnail == null) {
                str = "";
            } else {
                str = thumbnail;
            }
            com.transsion.base.image.blurhash.e.d(com.transsion.base.image.blurhash.e.f52292a, str, 0, 0, new n1(oVar), 6, (Object) null);
            Glide.with(requireContext()).load(e11).into((ImageView) oVar.f50847c);
            oVar.f50847c.setOnClickListener(new o1(cover, this));
            return;
        }
    }

    /* access modifiers changed from: private */
    public static final Unit e0(o oVar, BitmapDrawable bitmapDrawable) {
        Intrinsics.h(bitmapDrawable, "it");
        oVar.f50846b.setImageDrawable(bitmapDrawable);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void f0(Cover cover, StillsFragment stillsFragment, View view) {
        float f11;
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
        List q11 = CollectionsKt.q(imageInfo);
        ImagePreviewActivity.a aVar = ImagePreviewActivity.Companion;
        Context requireContext = stillsFragment.requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        aVar.a(requireContext, 0, q11);
    }

    /* renamed from: c0 */
    public o getViewBinding(LayoutInflater layoutInflater) {
        Intrinsics.h(layoutInflater, "inflater");
        o c11 = o.c(layoutInflater);
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
    }

    public void lazyLoadData() {
        Serializable serializable;
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("cover");
        } else {
            serializable = null;
        }
        Cover cover = (Cover) serializable;
        if (cover != null) {
            d0(cover);
        }
    }
}
