package com.transsion.postdetail.layer;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import lg.a;

/* compiled from: source */
public abstract class BaseLayer {

    /* renamed from: a  reason: collision with root package name */
    private final String f57768a = getClass().getSimpleName();

    /* renamed from: b  reason: collision with root package name */
    private g f57769b;

    /* renamed from: c  reason: collision with root package name */
    private String f57770c;

    /* renamed from: d  reason: collision with root package name */
    private PostSubjectItem f57771d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f57772e;

    /* renamed from: f  reason: collision with root package name */
    private ORPlayerView f57773f;

    /* renamed from: g  reason: collision with root package name */
    private ImageView f57774g;

    /* renamed from: h  reason: collision with root package name */
    private a f57775h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f57776i;

    public BaseLayer(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        BaseLayer$special$$inlined$viewModels$default$1 baseLayer$special$$inlined$viewModels$default$1 = new BaseLayer$special$$inlined$viewModels$default$1(fragment);
        this.f57772e = FragmentViewModelLazyKt.a(fragment, Reflection.b(PostDetailViewModel.class), new BaseLayer$special$$inlined$viewModels$default$2(baseLayer$special$$inlined$viewModels$default$1), new BaseLayer$special$$inlined$viewModels$default$3(baseLayer$special$$inlined$viewModels$default$1, fragment));
    }

    public final void F(LayerFlag layerFlag, Object... objArr) {
        Intrinsics.h(layerFlag, "flag");
        Intrinsics.h(objArr, "params");
        a aVar = this.f57775h;
        if (aVar != null) {
            aVar.h(layerFlag, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* access modifiers changed from: protected */
    public final ImageView G() {
        return this.f57774g;
    }

    /* access modifiers changed from: protected */
    public final g H() {
        return this.f57769b;
    }

    /* access modifiers changed from: protected */
    public final ORPlayerView I() {
        return this.f57773f;
    }

    /* access modifiers changed from: protected */
    public final boolean J() {
        return this.f57776i;
    }

    /* access modifiers changed from: protected */
    public final void K(ImageView imageView) {
        this.f57774g = imageView;
    }

    public final void L(a aVar) {
        this.f57775h = aVar;
    }

    public void M(g gVar, ORPlayerView oRPlayerView) {
        Intrinsics.h(gVar, "orPlayer");
        Intrinsics.h(oRPlayerView, "orPlayerView");
        a.C0299a aVar = a.f27369a;
        String str = this.f57768a;
        Intrinsics.g(str, "TAG");
        a.C0299a.f(aVar, str, "setPlayer----->", false, 4, (Object) null);
        this.f57769b = gVar;
        this.f57773f = oRPlayerView;
    }

    public final void N(String str, PostSubjectItem postSubjectItem) {
        Intrinsics.h(str, "postId");
        a.C0299a aVar = a.f27369a;
        String str2 = this.f57768a;
        Intrinsics.g(str2, "TAG");
        a.C0299a.f(aVar, str2, "setPostData----->", false, 4, (Object) null);
        this.f57770c = str;
        this.f57771d = postSubjectItem;
    }

    /* access modifiers changed from: protected */
    public final void O(String str) {
        this.f57770c = str;
    }

    /* access modifiers changed from: protected */
    public final void P(boolean z10) {
        this.f57776i = z10;
    }
}
