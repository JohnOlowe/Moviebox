package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.transsion.moviedetailapi.PostRankType;
import com.transsion.moviedetailapi.bean.PostSubjectBean;
import com.transsion.moviedetailapi.bean.PostSubjectItem;
import com.transsion.postdetail.ui.adapter.PostAdapterFrom;
import com.transsion.postdetail.viewmodel.RoomPostViewModel;
import java.util.HashMap;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0006\b\u0016\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0010J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0019¨\u0006!"}, d2 = {"Lcom/transsion/postdetail/ui/fragment/RoomPostNewestFragment;", "Lcom/transsion/postdetail/ui/fragment/RoomPostBaseFragment;", "<init>", "()V", "", "initViewData", "initViewModel", "Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "postAdapterFrom", "()Lcom/transsion/postdetail/ui/adapter/PostAdapterFrom;", "Lcom/transsion/moviedetailapi/bean/PostSubjectItem;", "item", "onItemHeaderClick", "(Lcom/transsion/moviedetailapi/bean/PostSubjectItem;)V", "", "onItemHeaderModuleName", "()Ljava/lang/String;", "", "isFirstLoad", "isRefresh", "loadData", "(ZZ)V", "pageName", "subpageName", "isSwipeRefreshEnable", "()Z", "isNeedInsertPublishPost", "", "tabIndex", "()I", "isStaggeredPost", "Companion", "a", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public class RoomPostNewestFragment extends RoomPostBaseFragment {
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private static final String GROUP_ID = "id";
    public static final String SUBPAGE_NAME = "room_detail_newest";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RoomPostNewestFragment a(String str) {
            RoomPostNewestFragment roomPostNewestFragment = new RoomPostNewestFragment();
            Bundle bundle = new Bundle();
            bundle.putString("id", str);
            roomPostNewestFragment.setArguments(bundle);
            return roomPostNewestFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f58500a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f58500a = function1;
        }

        public final Function a() {
            return this.f58500a;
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
            this.f58500a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit initViewModel$lambda$1(RoomPostNewestFragment roomPostNewestFragment, PostSubjectBean postSubjectBean) {
        roomPostNewestFragment.updateData(postSubjectBean);
        return Unit.f74408a;
    }

    public void initViewData() {
        String str;
        hj.b logViewConfig;
        HashMap g11;
        super.initViewData();
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("id");
        } else {
            str = null;
        }
        setMGroupId(str);
        String mGroupId = getMGroupId();
        if (mGroupId != null && (logViewConfig = getLogViewConfig()) != null && (g11 = logViewConfig.g()) != null) {
            String str2 = (String) g11.put("group_id", mGroupId);
        }
    }

    public void initViewModel() {
        b0 H;
        RoomPostViewModel mViewModel = getMViewModel();
        if (mViewModel != null && (H = mViewModel.H()) != null) {
            H.j(this, new b(new b5(this)));
        }
    }

    public boolean isNeedInsertPublishPost() {
        return false;
    }

    public boolean isStaggeredPost() {
        return false;
    }

    public boolean isSwipeRefreshEnable() {
        return true;
    }

    public void loadData(boolean z10, boolean z11) {
        RoomPostViewModel mViewModel;
        String mGroupId = getMGroupId();
        if (mGroupId != null && (mViewModel = getMViewModel()) != null) {
            mViewModel.M(z11, mGroupId, getMPage(), 8, PostRankType.POST_RANK_TYPE_NEW.getValue(), z11);
        }
    }

    public void onItemHeaderClick(PostSubjectItem postSubjectItem) {
        openUserCenter(postSubjectItem);
    }

    public String onItemHeaderModuleName() {
        return "user_center";
    }

    public String pageName() {
        return "room_detail";
    }

    public PostAdapterFrom postAdapterFrom() {
        return PostAdapterFrom.DETAIL;
    }

    public String subpageName() {
        return SUBPAGE_NAME;
    }

    public int tabIndex() {
        return 1;
    }
}
