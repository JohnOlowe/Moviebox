package com.transsion.usercenter.message;

import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.lifecycle.c0;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import bg.c;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.view.TitleLayout;
import com.tn.lib.widget.TnTextView;
import com.transsion.baseui.fragment.BaseListFragment;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$mipmap;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.message.bean.MessageEntity;
import com.transsion.usercenter.message.model.PagerEntity;
import com.transsion.usercenter.message.model.ResponseMessage;
import com.transsion.usercenter.profile.bean.ProfileNewMessage;
import com.transsion.usercenter.profile.f;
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
import rw.d;
import rw.e;
import rw.h;
import rw.i;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 92\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0004J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0018\u0010\u0004R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8BX\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\u0016\u0010&\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0018\u0010,\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00102\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0018\u00106\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u0004\u0018\u0001038\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b7\u00105¨\u0006;"}, d2 = {"Lcom/transsion/usercenter/message/UserMessageFragment;", "Lcom/transsion/baseui/fragment/BaseListFragment;", "Lcom/transsion/usercenter/message/bean/MessageEntity;", "<init>", "()V", "", "c1", "", "s0", "()Ljava/lang/String;", "getPageStateLayoutTitle", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "m0", "()Lcom/chad/library/adapter/base/BaseQuickAdapter;", "initViewData", "initViewModel", "initListener", "G0", "loadMore", "lazyLoadData", "retryLoadData", "Lsw/d;", "b", "Lkotlin/Lazy;", "V0", "()Lsw/d;", "mViewModel", "Lcom/transsion/usercenter/profile/f;", "c", "W0", "()Lcom/transsion/usercenter/profile/f;", "noticeViewModel", "d", "Ljava/lang/String;", "allType", "e", "mPage", "Landroid/view/View;", "f", "Landroid/view/View;", "header", "Landroidx/appcompat/widget/LinearLayoutCompat;", "g", "Landroidx/appcompat/widget/LinearLayoutCompat;", "mLikeLL", "h", "mCommentLL", "Landroidx/appcompat/widget/AppCompatTextView;", "i", "Landroidx/appcompat/widget/AppCompatTextView;", "mLikeText", "j", "mCommentText", "k", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UserMessageFragment extends BaseListFragment<MessageEntity> {

    /* renamed from: k  reason: collision with root package name */
    public static final a f69153k = new a((DefaultConstructorMarker) null);

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f69154b = LazyKt.b(new d(this));

    /* renamed from: c  reason: collision with root package name */
    private final Lazy f69155c = LazyKt.b(new e(this));

    /* renamed from: d  reason: collision with root package name */
    private String f69156d = "ALL";

    /* renamed from: e  reason: collision with root package name */
    private String f69157e = "1";

    /* renamed from: f  reason: collision with root package name */
    private View f69158f;

    /* renamed from: g  reason: collision with root package name */
    private LinearLayoutCompat f69159g;

    /* renamed from: h  reason: collision with root package name */
    private LinearLayoutCompat f69160h;

    /* renamed from: i  reason: collision with root package name */
    private AppCompatTextView f69161i;

    /* renamed from: j  reason: collision with root package name */
    private AppCompatTextView f69162j;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UserMessageFragment a() {
            return new UserMessageFragment();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f69163a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f69163a = function1;
        }

        public final Function a() {
            return this.f69163a;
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
            this.f69163a.invoke(obj);
        }
    }

    private final sw.d V0() {
        return (sw.d) this.f69154b.getValue();
    }

    private final f W0() {
        return (f) this.f69155c.getValue();
    }

    /* access modifiers changed from: private */
    public static final void X0(UserMessageFragment userMessageFragment, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        MessageEntity messageEntity;
        Intrinsics.h(baseQuickAdapter, "adapter");
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        Object item = baseQuickAdapter.getItem(i11);
        Intrinsics.f(item, "null cannot be cast to non-null type com.transsion.usercenter.message.bean.MessageEntity");
        MessageEntity messageEntity2 = (MessageEntity) item;
        int id2 = view.getId();
        if (id2 == R$id.rlLayout) {
            BaseQuickAdapter p02 = userMessageFragment.p0();
            if (p02 != null && (messageEntity = (MessageEntity) p02.getItem(i11)) != null) {
                if (Intrinsics.c(messageEntity2.getType(), com.transsion.usercenter.message.adapter.a.I)) {
                    Navigator.x(TheRouter.c("/profile/message_detail").K("msg_content", messageEntity.getContent()).K("msg_nickname", messageEntity.getNickname()).K("msg_create_time", messageEntity.getCreatedAt()), userMessageFragment.requireContext(), (c) null, 2, (Object) null);
                } else {
                    Navigator.x(TheRouter.c("/post/detail").K("id", messageEntity.getTopicId()).K(WebConstants.PAGE_FROM, "system_message").z("video_load_more", false), userMessageFragment.requireContext(), (c) null, 2, (Object) null);
                }
            }
        } else if ((id2 == R$id.imAvatar || id2 == R$id.tvNickName) && !Intrinsics.c(messageEntity2.getType(), com.transsion.usercenter.message.adapter.a.I)) {
            Navigator.x(TheRouter.c("/profile/user_profile").K("userId", messageEntity2.getSendUid()), userMessageFragment.requireContext(), (c) null, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit Y0(UserMessageFragment userMessageFragment, ProfileNewMessage profileNewMessage) {
        TitleLayout titleLayout;
        TnTextView titleView;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        String str;
        if (profileNewMessage != null) {
            String str2 = "99+";
            if (profileNewMessage.getLikeCnt() > 0 && (appCompatTextView2 = userMessageFragment.f69161i) != null) {
                String string = userMessageFragment.getString(R$string.profile_like);
                if (profileNewMessage.getLikeCnt() < 99) {
                    str = String.valueOf(profileNewMessage.getLikeCnt());
                } else {
                    str = str2;
                }
                appCompatTextView2.setText(string + "(" + str + ")");
            }
            if (profileNewMessage.getCommentCnt() > 0 && (appCompatTextView = userMessageFragment.f69162j) != null) {
                String string2 = userMessageFragment.getString(com.transsion.baseui.R$string.name_comments);
                if (profileNewMessage.getCommentCnt() < 99) {
                    str2 = String.valueOf(profileNewMessage.getCommentCnt());
                }
                appCompatTextView.setText(string2 + "(" + str2 + ")");
            }
            bk.b bVar = (bk.b) userMessageFragment.getMViewBinding();
            if (!(bVar == null || (titleLayout = bVar.f50318e) == null || (titleView = titleLayout.getTitleView()) == null)) {
                if (profileNewMessage.getSystemCnt() + profileNewMessage.getLikeCnt() + profileNewMessage.getCommentCnt() > 0) {
                    titleView.setCompoundDrawablesWithIntrinsicBounds(0, 0, R$mipmap.user_message_icon_new, 0);
                    titleView.setCompoundDrawablePadding(8);
                } else {
                    titleView.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit Z0(UserMessageFragment userMessageFragment, ResponseMessage responseMessage) {
        List<MessageEntity> list;
        PagerEntity pager;
        if (!(responseMessage == null || (pager = responseMessage.getPager()) == null)) {
            if (pager.getHasMore()) {
                userMessageFragment.f69157e = pager.getNextPage();
                userMessageFragment.B0();
            } else {
                BaseListFragment.D0(userMessageFragment, false, 1, (Object) null);
            }
        }
        if (responseMessage == null || (list = responseMessage.getList()) == null) {
            userMessageFragment.N0();
        } else if (userMessageFragment.A0()) {
            userMessageFragment.I0(false);
            if (list.isEmpty()) {
                BaseListFragment.K0(userMessageFragment, (View) null, 1, (Object) null);
            } else {
                BaseQuickAdapter p02 = userMessageFragment.p0();
                if (p02 != null) {
                    p02.n1(list);
                }
            }
        } else {
            BaseQuickAdapter p03 = userMessageFragment.p0();
            if (p03 != null) {
                p03.q(list);
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final sw.d a1(UserMessageFragment userMessageFragment) {
        return (sw.d) new v0((y0) userMessageFragment).a(sw.d.class);
    }

    /* access modifiers changed from: private */
    public static final f b1(UserMessageFragment userMessageFragment) {
        return (f) new v0((y0) userMessageFragment).a(f.class);
    }

    /* JADX WARNING: type inference failed for: r0v13, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void c1() {
        /*
            r7 = this;
            android.content.Context r0 = r7.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            int r1 = com.transsion.usercenter.R$layout.user_message_header_layout
            r2 = 0
            android.view.View r0 = r0.inflate(r1, r2)
            r7.f69158f = r0
            if (r0 == 0) goto L_0x001c
            int r1 = com.transsion.usercenter.R$id.ll_like
            android.view.View r0 = r0.findViewById(r1)
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            goto L_0x001d
        L_0x001c:
            r0 = r2
        L_0x001d:
            r7.f69159g = r0
            android.view.View r0 = r7.f69158f
            if (r0 == 0) goto L_0x002c
            int r1 = com.transsion.usercenter.R$id.ll_comment
            android.view.View r0 = r0.findViewById(r1)
            androidx.appcompat.widget.LinearLayoutCompat r0 = (androidx.appcompat.widget.LinearLayoutCompat) r0
            goto L_0x002d
        L_0x002c:
            r0 = r2
        L_0x002d:
            r7.f69160h = r0
            android.view.View r0 = r7.f69158f
            if (r0 == 0) goto L_0x003c
            int r1 = com.transsion.usercenter.R$id.tv_like
            android.view.View r0 = r0.findViewById(r1)
            androidx.appcompat.widget.AppCompatTextView r0 = (androidx.appcompat.widget.AppCompatTextView) r0
            goto L_0x003d
        L_0x003c:
            r0 = r2
        L_0x003d:
            r7.f69161i = r0
            android.view.View r0 = r7.f69158f
            if (r0 == 0) goto L_0x004c
            int r1 = com.transsion.usercenter.R$id.tv_comment
            android.view.View r0 = r0.findViewById(r1)
            r2 = r0
            androidx.appcompat.widget.AppCompatTextView r2 = (androidx.appcompat.widget.AppCompatTextView) r2
        L_0x004c:
            r7.f69162j = r2
            androidx.appcompat.widget.LinearLayoutCompat r0 = r7.f69159g
            if (r0 == 0) goto L_0x005a
            rw.f r1 = new rw.f
            r1.<init>(r7)
            r0.setOnClickListener(r1)
        L_0x005a:
            androidx.appcompat.widget.LinearLayoutCompat r0 = r7.f69160h
            if (r0 == 0) goto L_0x0066
            rw.g r1 = new rw.g
            r1.<init>(r7)
            r0.setOnClickListener(r1)
        L_0x0066:
            android.view.View r0 = r7.f69158f
            if (r0 == 0) goto L_0x0086
            com.chad.library.adapter.base.BaseQuickAdapter r1 = r7.p0()
            if (r1 == 0) goto L_0x007c
            android.view.View r2 = r7.f69158f
            kotlin.jvm.internal.Intrinsics.e(r2)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            com.chad.library.adapter.base.BaseQuickAdapter.k1(r1, r2, r3, r4, r5, r6)
        L_0x007c:
            com.chad.library.adapter.base.BaseQuickAdapter r0 = r7.p0()
            if (r0 == 0) goto L_0x0086
            r1 = 1
            r0.m1(r1)
        L_0x0086:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.message.UserMessageFragment.c1():void");
    }

    /* access modifiers changed from: private */
    public static final void d1(UserMessageFragment userMessageFragment, View view) {
        Navigator.x(TheRouter.c("/profile/user_room_message").K("msgType", "like"), userMessageFragment.requireContext(), (c) null, 2, (Object) null);
        AppCompatTextView appCompatTextView = userMessageFragment.f69161i;
        if (appCompatTextView != null) {
            appCompatTextView.setText(userMessageFragment.getString(R$string.profile_like));
        }
    }

    /* access modifiers changed from: private */
    public static final void e1(UserMessageFragment userMessageFragment, View view) {
        Navigator.x(TheRouter.c("/profile/user_room_message").K("msgType", "comment"), userMessageFragment.requireContext(), (c) null, 2, (Object) null);
        AppCompatTextView appCompatTextView = userMessageFragment.f69162j;
        if (appCompatTextView != null) {
            appCompatTextView.setText(userMessageFragment.getString(com.transsion.baseui.R$string.name_comments));
        }
    }

    public void G0() {
        I0(true);
        this.f69157e = "1";
        lazyLoadData();
    }

    public String getPageStateLayoutTitle() {
        String string = getString(R$string.messages_title_name);
        Intrinsics.g(string, "getString(...)");
        return string;
    }

    public void initListener() {
        super.initListener();
        BaseQuickAdapter p02 = p0();
        if (p02 != null) {
            p02.l(R$id.rlLayout, R$id.imAvatar, R$id.tvNickName);
        }
        BaseQuickAdapter p03 = p0();
        if (p03 != null) {
            p03.s1(new rw.c(this));
        }
    }

    public void initViewData() {
        super.initViewData();
        c1();
        BaseListFragment.K0(this, (View) null, 1, (Object) null);
        I0(true);
    }

    public void initViewModel() {
        V0().d().j(this, new b(new h(this)));
        W0().g().j(this, new b(new i(this)));
    }

    public void lazyLoadData() {
        if (Intrinsics.c(this.f69157e, "1")) {
            W0().d();
        }
        V0().f(this.f69157e, UserMessageType.SYSTEM.getValue());
    }

    public void loadMore() {
        if (!Intrinsics.c(this.f69157e, "1")) {
            lazyLoadData();
        } else {
            BaseListFragment.D0(this, false, 1, (Object) null);
        }
    }

    public BaseQuickAdapter m0() {
        return new com.transsion.usercenter.message.adapter.a(0, 1, (DefaultConstructorMarker) null);
    }

    public hj.b newLogViewConfig() {
        return new hj.b("system_message", false, 2, (DefaultConstructorMarker) null);
    }

    public void retryLoadData() {
        loadMore();
    }

    public String s0() {
        String string = getString(R$string.messages_title_name);
        Intrinsics.g(string, "getString(...)");
        return string;
    }
}
