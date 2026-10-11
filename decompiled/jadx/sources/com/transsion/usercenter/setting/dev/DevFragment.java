package com.transsion.usercenter.setting.dev;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.c0;
import bk.b;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baseui.fragment.BaseListFragment;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0004R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001d\u001a\u00020\u00028\u0002XD¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, d2 = {"Lcom/transsion/usercenter/setting/dev/DevFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "", "<init>", "()V", "s0", "()Ljava/lang/String;", "getPageStateLayoutTitle", "", "isShowPageStateLayoutTitle", "()Z", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "G0", "loadMore", "initViewModel", "lazyLoadData", "retryLoadData", "", "b", "I", "page", "c", "pageSize", "d", "Ljava/lang/String;", "id", "e", "Z", "isSetRvEmptyLayout", "Lcom/transsion/usercenter/setting/dev/f;", "f", "Lkotlin/Lazy;", "R0", "()Lcom/transsion/usercenter/setting/dev/f;", "mViewModel", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class DevFragment extends BaseListFragment<String> {

    /* renamed from: b  reason: collision with root package name */
    private int f69492b;

    /* renamed from: c  reason: collision with root package name */
    private int f69493c = 10;

    /* renamed from: d  reason: collision with root package name */
    private final String f69494d = "ID:001";

    /* renamed from: e  reason: collision with root package name */
    private boolean f69495e;

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f69496f = LazyKt.b(new a());

    /* compiled from: source */
    static final class a implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69497a;

        a(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69497a = function1;
        }

        public final Function a() {
            return this.f69497a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f69497a.invoke(obj);
        }
    }

    private final f R0() {
        return (f) this.f69496f.getValue();
    }

    /* access modifiers changed from: private */
    public static final Unit S0(DevFragment devFragment, List list) {
        int i11;
        int i12;
        List<Object> data;
        List<Object> data2;
        devFragment.changeLoadingState(false);
        if (devFragment.f69495e) {
            BaseListFragment.K0(devFragment, (View) null, 1, (Object) null);
            devFragment.I0(false);
            return Unit.f74408a;
        }
        devFragment.f69492b++;
        if (devFragment.A0()) {
            if (list == null) {
                BaseListFragment.K0(devFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = devFragment.p0();
                if (p02 != null) {
                    p02.n1(list);
                }
            }
            devFragment.I0(false);
            return Unit.f74408a;
        }
        if (list == null) {
            devFragment.E0();
        } else {
            BaseQuickAdapter p03 = devFragment.p0();
            if (p03 == null || (data2 = p03.getData()) == null) {
                i11 = 0;
            } else {
                i11 = data2.size();
            }
            if (i11 > 20) {
                devFragment.E0();
                return Unit.f74408a;
            }
            BaseQuickAdapter p04 = devFragment.p0();
            if (p04 == null || (data = p04.getData()) == null) {
                i12 = 0;
            } else {
                i12 = data.size();
            }
            if (i12 > 30) {
                BaseListFragment.D0(devFragment, false, 1, (Object) null);
            } else {
                BaseQuickAdapter p05 = devFragment.p0();
                if (p05 != null) {
                    p05.q(list);
                }
                devFragment.B0();
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void T0(DevFragment devFragment) {
        devFragment.R0().e(devFragment.f69492b, devFragment.f69493c, devFragment.f69494d);
    }

    /* access modifiers changed from: private */
    public static final f U0() {
        return new f();
    }

    public void G0() {
        this.f69492b = 0;
        lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        return "无网络、无数据的时候展示的标题";
    }

    public void initViewModel() {
        R0().d().j(this, new a(new c(this)));
    }

    public boolean isShowPageStateLayoutTitle() {
        return true;
    }

    public void lazyLoadData() {
        ConstraintLayout b11;
        BaseListFragment.M0(this, (View) null, 1, (Object) null);
        b bVar = (b) getMViewBinding();
        if (bVar != null && (b11 = bVar.getRoot()) != null) {
            b11.postDelayed(new b(this), 3000);
        }
    }

    public void loadMore() {
        lazyLoadData();
    }

    public BaseQuickAdapter m0() {
        return new d();
    }

    public void retryLoadData() {
        uh.b.f35468a.e("联网重试");
        lazyLoadData();
    }

    public String s0() {
        return "我是标题";
    }
}
