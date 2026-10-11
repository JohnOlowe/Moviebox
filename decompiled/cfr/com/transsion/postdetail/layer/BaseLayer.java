/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.layer;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.postdetail.layer.BaseLayer$special$$inlined$viewModels$default$1;
import com.transsion.postdetail.layer.BaseLayer$special$$inlined$viewModels$default$2;
import com.transsion.postdetail.layer.BaseLayer$special$$inlined$viewModels$default$3;
import com.transsion.postdetail.layer.a;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.viewmodel.PostDetailViewModel;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import lg.a$a;

public abstract class BaseLayer {
    private final String a;
    private g b;
    private String c;
    private PostSubjectItem d;
    private final Lazy e;
    private ORPlayerView f;
    private ImageView g;
    private a h;
    private boolean i;

    public BaseLayer(Fragment object) {
        Intrinsics.h(object, "fragment");
        Object object2 = this.getClass().getSimpleName();
        this.a = object2;
        object2 = new BaseLayer$special$$inlined$viewModels$default$1((Fragment)object);
        KClass kClass = Reflection.b(PostDetailViewModel.class);
        BaseLayer$special$$inlined$viewModels$default$2 baseLayer$special$$inlined$viewModels$default$2 = new BaseLayer$special$$inlined$viewModels$default$2((Function0)object2);
        BaseLayer$special$$inlined$viewModels$default$3 baseLayer$special$$inlined$viewModels$default$3 = new BaseLayer$special$$inlined$viewModels$default$3((Function0)object2, (Fragment)object);
        this.e = object = FragmentViewModelLazyKt.a((Fragment)object, kClass, baseLayer$special$$inlined$viewModels$default$2, baseLayer$special$$inlined$viewModels$default$3);
    }

    public final void F(LayerFlag layerFlag, Object ... objectArray) {
        Intrinsics.h((Object)layerFlag, "flag");
        Intrinsics.h(objectArray, "params");
        a a9 = this.h;
        if (a9 != null) {
            int n8 = objectArray.length;
            objectArray = Arrays.copyOf(objectArray, n8);
            a9.h(layerFlag, objectArray);
        }
    }

    protected final ImageView G() {
        return this.g;
    }

    protected final g H() {
        return this.b;
    }

    protected final ORPlayerView I() {
        return this.f;
    }

    protected final boolean J() {
        return this.i;
    }

    protected final void K(ImageView imageView) {
        this.g = imageView;
    }

    public final void L(a a9) {
        this.h = a9;
    }

    public void M(g g9, ORPlayerView oRPlayerView) {
        Intrinsics.h(g9, "orPlayer");
        Intrinsics.h(oRPlayerView, "orPlayerView");
        a$a a$a = lg.a.a;
        String string2 = this.a;
        Intrinsics.g(string2, "TAG");
        a$a.f(a$a, string2, "setPlayer----->", false, 4, null);
        this.b = g9;
        this.f = oRPlayerView;
    }

    public final void N(String string2, PostSubjectItem postSubjectItem) {
        Intrinsics.h(string2, "postId");
        a$a a$a = lg.a.a;
        String string3 = this.a;
        Intrinsics.g(string3, "TAG");
        a$a.f(a$a, string3, "setPostData----->", false, 4, null);
        this.c = string2;
        this.d = postSubjectItem;
    }

    protected final void O(String string2) {
        this.c = string2;
    }

    protected final void P(boolean bl) {
        this.i = bl;
    }
}

