package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.BaseProviderMultiAdapter;
import com.chad.library.adapter.base.BaseQuickAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import r6.f;
import r6.h;
import r6.i;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\f\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/transsion/usercenter/setting/adapter/b;", "Lcom/chad/library/adapter/base/BaseProviderMultiAdapter;", "Lvw/a;", "Lr6/i;", "", "dataList", "<init>", "(Ljava/util/List;)V", "", "data", "", "position", "N1", "(Ljava/util/List;I)I", "G", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class b extends BaseProviderMultiAdapter<vw.a> implements i {
    public static final a G = new a((DefaultConstructorMarker) null);
    public static final int H = 1;
    public static final int I = 2;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b(List<vw.a> list) {
        super(CollectionsKt.U0(list));
        Intrinsics.h(list, "dataList");
        F1(new a());
        F1(new c());
    }

    /* access modifiers changed from: protected */
    public int N1(List<vw.a> list, int i11) {
        Intrinsics.h(list, "data");
        if (i11 == 0) {
            return 1;
        }
        return 2;
    }

    public /* bridge */ /* synthetic */ f b(BaseQuickAdapter baseQuickAdapter) {
        return h.a(this, baseQuickAdapter);
    }
}
