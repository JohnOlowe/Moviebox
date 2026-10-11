package com.transsion.usercenter.message;

import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.c0;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.usercenter.message.model.PagerEntity;
import com.transsion.usercenter.message.model.ResponseMessage;
import com.transsion.web.api.WebConstants;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import rw.j;
import rw.k;
import rw.l;
import sw.d;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 '2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0004J\u000f\u0010\u0019\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0004R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010$\u001a\u00020\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010!R\u0018\u0010&\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b%\u0010!¨\u0006)"}, d2 = {"Lcom/transsion/usercenter/message/UserRoomMessageFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/usercenter/message/bean/MessageEntity;", "<init>", "()V", "", "getPageName", "()Ljava/lang/String;", "s0", "getPageStateLayoutTitle", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "", "initViewData", "initViewModel", "initListener", "G0", "loadMore", "lazyLoadData", "retryLoadData", "receiveArguments", "Lsw/d;", "b", "Lkotlin/Lazy;", "R0", "()Lsw/d;", "mViewModel", "c", "Ljava/lang/String;", "allType", "d", "mPage", "e", "msgType", "f", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserRoomMessageFragment extends BaseListFragment<MessageEntity> {

    /* renamed from: f  reason: collision with root package name */
    public static final a f69165f = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69166b = LazyKt.b(new j());

    /* renamed from: c  reason: collision with root package name */
    private String f69167c = "ALL";

    /* renamed from: d  reason: collision with root package name */
    private String f69168d = "1";

    /* renamed from: e  reason: collision with root package name */
    private String f69169e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserRoomMessageFragment a(String str) {
            UserRoomMessageFragment userRoomMessageFragment = new UserRoomMessageFragment();
            Bundle bundle = new Bundle();
            bundle.putString("msgType", str);
            userRoomMessageFragment.setArguments(bundle);
            return userRoomMessageFragment;
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69170a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69170a = function1;
        }

        public final Function a() {
            return this.f69170a;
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
            this.f69170a.invoke(obj);
        }
    }

    private final d R0() {
        return (d) this.f69166b.getValue();
    }

    /* access modifiers changed from: private */
    public static final void S0(UserRoomMessageFragment userRoomMessageFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        MessageEntity messageEntity;
        boolean z10;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.usercenter.message.bean.MessageEntity");
        MessageEntity messageEntity2 = (MessageEntity) item;
        int id2 = view.getId();
        if (id2 == R$id.clLayout) {
            BaseQuickAdapter p02 = userRoomMessageFragment.p0();
            if (p02 != null && (messageEntity = (MessageEntity) p02.getItem(i11)) != null) {
                if (Intrinsics.c(messageEntity2.getType(), com.transsion.usercenter.message.adapter.a.I)) {
                    Navigator.x(TheRouter.c("/profile/message_detail").K("msg_content", messageEntity.getContent()).K("msg_nickname", messageEntity.getNickname()).K("msg_create_time", messageEntity.getCreatedAt()), userRoomMessageFragment.requireContext(), (c) null, 2, (Object) null);
                    return;
                }
                if (messageEntity.getCommentId().length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (messageEntity.getCommentId().length() > 0 && Intrinsics.c(messageEntity.getCommentStatus(), "DELETED")) {
                    h.f33286a.l(userRoomMessageFragment.getString(R$string.comment_deleted_tips));
                } else if (Intrinsics.c(messageEntity.getTopicType(), "UGC_VIDEO")) {
                    Navigator.x(TheRouter.c("/ugc_video/detail").K("id", messageEntity.getTopicId()).F("ugc_bottom_fragment_selected", 1), userRoomMessageFragment.requireContext(), (c) null, 2, (Object) null);
                } else {
                    Navigator.x(TheRouter.c("/post/detail").K("id", messageEntity.getTopicId()).K(WebConstants.PAGE_FROM, "system_message").K("comment_id", messageEntity.getCommentId()).z("video_load_more", false).z("from_comment", z10), userRoomMessageFragment.requireContext(), (c) null, 2, (Object) null);
                }
            }
        } else if (id2 == R$id.iv_avatar && !Intrinsics.c(messageEntity2.getType(), com.transsion.usercenter.message.adapter.a.I)) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", messageEntity2.getSendUid()), userRoomMessageFragment.requireContext(), (c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit T0(UserRoomMessageFragment userRoomMessageFragment, ResponseMessage responseMessage) {
        List<MessageEntity> list;
        PagerEntity pager;
        if (!(responseMessage == null || (pager = responseMessage.getPager()) == null)) {
            if (pager.getHasMore()) {
                userRoomMessageFragment.f69168d = pager.getNextPage();
                userRoomMessageFragment.B0();
            } else {
                BaseListFragment.D0(userRoomMessageFragment, false, 1, (Object) null);
            }
        }
        if (responseMessage == null || (list = responseMessage.getList()) == null) {
            userRoomMessageFragment.N0();
        } else if (userRoomMessageFragment.A0()) {
            userRoomMessageFragment.I0(false);
            if (list.isEmpty()) {
                BaseListFragment.K0(userRoomMessageFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = userRoomMessageFragment.p0();
                if (p02 != null) {
                    p02.n1(list);
                }
            }
        } else {
            BaseQuickAdapter p03 = userRoomMessageFragment.p0();
            if (p03 != null) {
                p03.q(list);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final d U0() {
        return new d();
    }

    private final String getPageName() {
        String str = this.f69169e;
        if (!Intrinsics.c(str, "like") && Intrinsics.c(str, "comment")) {
            return "comment_message";
        }
        return "like_message";
    }

    public void G0() {
        I0(true);
        this.f69168d = "1";
        lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        String string = getString(R$string.user_messaeg_title);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void initListener() {
        super.initListener();
        BaseQuickAdapter p02 = p0();
        if (p02 != null) {
            p02.l(R$id.clLayout, R$id.iv_avatar);
        }
        BaseQuickAdapter p03 = p0();
        if (p03 != null) {
            p03.s1(new l(this));
        }
    }

    public void initViewData() {
        super.initViewData();
        BaseListFragment.K0(this, (View) null, 1, (Object) null);
        I0(true);
    }

    public void initViewModel() {
        R0().d().j(this, new b(new k(this)));
    }

    public void lazyLoadData() {
        UserMessageType userMessageType;
        d R0 = R0();
        String str = this.f69168d;
        if (Intrinsics.c(this.f69169e, "like")) {
            userMessageType = UserMessageType.LIKE;
        } else {
            userMessageType = UserMessageType.COMMENT;
        }
        R0.f(str, userMessageType.getValue());
    }

    public void loadMore() {
        if (!Intrinsics.c(this.f69168d, "1")) {
            lazyLoadData();
        } else {
            BaseListFragment.D0(this, false, 1, (Object) null);
        }
    }

    public BaseQuickAdapter m0() {
        return new com.transsion.usercenter.message.adapter.b(0, 1, (DefaultConstructorMarker) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b(getPageName(), false, 2, (DefaultConstructorMarker) null);
    }

    public void receiveArguments() {
        String str;
        super.receiveArguments();
        Bundle arguments = getArguments();
        if (arguments == null || (str = arguments.getString("msgType")) == null) {
            str = "like";
        }
        this.f69169e = str;
    }

    public void retryLoadData() {
        loadMore();
    }

    public String s0() {
        if (Intrinsics.c(this.f69169e, "like")) {
            return "Likes";
        }
        return "Comments";
    }
}
