package com.transsion.player.longvideo.member;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import com.therouter.TheRouter;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.memberapi.MemberSource;
import com.transsion.memberapi.OpType;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.R$string;
import ej.f;
import hj.i;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ok.b;
import ok.c;
import zm.a;
import zm.b;
import zx.e;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ!\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/transsion/player/longvideo/member/LongVodMemberNoFreeResolutionView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "getClassTag", "()Ljava/lang/String;", "", "c", "()V", "d", "Lgo/a;", "bean", "pageName", "showCover", "(Lgo/a;Ljava/lang/String;)V", "Lzm/b;", "listener", "setListener", "(Lzm/b;)V", "a", "Ljava/lang/String;", "b", "Lgo/a;", "Lzm/b;", "LongVideo_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated
/* compiled from: source */
public final class LongVodMemberNoFreeResolutionView extends FrameLayout {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public String f57065a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public go.a f57066b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public b f57067c;

    /* compiled from: source */
    public static final class a implements zm.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodMemberNoFreeResolutionView f57068a;

        /* renamed from: com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a$a  reason: collision with other inner class name */
        /* compiled from: source */
        public static final class C0689a implements zm.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ LongVodMemberNoFreeResolutionView f57069a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ AppCompatActivity f57070b;

            /* renamed from: com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a$a$a  reason: collision with other inner class name */
            /* compiled from: source */
            public static final class C0690a implements e {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ LongVodMemberNoFreeResolutionView f57071a;

                C0690a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
                    this.f57071a = longVodMemberNoFreeResolutionView;
                }

                public void a(boolean z10) {
                    if (z10) {
                        this.f57071a.d();
                    }
                }
            }

            C0689a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, AppCompatActivity appCompatActivity) {
                this.f57069a = longVodMemberNoFreeResolutionView;
                this.f57070b = appCompatActivity;
            }

            public void a() {
                k kVar = k.f57114a;
                String access$getClassTag = this.f57069a.getClassTag();
                kVar.a(access$getClassTag + " --> llUnlockBtn{} --> ka开通会员失败 --> 商业化逻辑");
                ResolutionMemberManager resolutionMemberManager = ResolutionMemberManager.f57094a;
                FragmentManager supportFragmentManager = this.f57070b.getSupportFragmentManager();
                Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
                resolutionMemberManager.h(supportFragmentManager, MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR, this.f57069a.f57066b, this.f57069a.f57065a, new C0690a(this.f57069a));
            }

            public void onSuccess() {
                this.f57069a.d();
                k kVar = k.f57114a;
                String access$getClassTag = this.f57069a.getClassTag();
                kVar.a(access$getClassTag + " --> llUnlockBtn{} --> ka开通会员成功");
            }
        }

        /* compiled from: source */
        public static final class b implements ok.b {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ LongVodMemberNoFreeResolutionView f57072a;

            b(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
                this.f57072a = longVodMemberNoFreeResolutionView;
            }

            public void a(boolean z10) {
                b.a.a(this, z10);
            }

            public void onFail() {
                k kVar = k.f57114a;
                String access$getClassTag = this.f57072a.getClassTag();
                kVar.a(access$getClassTag + " --> llUnlockBtn{} --> 三合一弹窗 失败");
            }

            public void onSuccess() {
                this.f57072a.d();
                k kVar = k.f57114a;
                String access$getClassTag = this.f57072a.getClassTag();
                kVar.a(access$getClassTag + " --> showTreasureDialog() --> 三合一弹窗 成功");
            }
        }

        a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
            this.f57068a = longVodMemberNoFreeResolutionView;
        }

        /* access modifiers changed from: private */
        public static final Unit h(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, Object obj) {
            c cVar = c.f62876a;
            String access$getClassTag = longVodMemberNoFreeResolutionView.getClassTag();
            cVar.a(access$getClassTag + " --> checkMemberRights() --> sceneType = MemberSceneType.SCENE_PREDL --> success");
            return Unit.f74408a;
        }

        public void a(MemberCheckResult memberCheckResult) {
            AppCompatActivity appCompatActivity;
            Context context = this.f57068a.getContext();
            if (context instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context;
            } else {
                appCompatActivity = null;
            }
            AppCompatActivity appCompatActivity2 = appCompatActivity;
            if (appCompatActivity2 != null) {
                LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView = this.f57068a;
                IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
                if (iMemberApi != null) {
                    IMemberApi.a.c(iMemberApi, appCompatActivity2, MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR, new C0689a(longVodMemberNoFreeResolutionView, appCompatActivity2), false, (String) null, 24, (Object) null);
                }
            }
        }

        public void b(MemberCheckResult memberCheckResult) {
            a.C0734a.d(this, memberCheckResult);
        }

        public void c(MemberCheckResult memberCheckResult) {
            a.C0734a.g(this, memberCheckResult);
            ITaskCenterApi iTaskCenterApi = (ITaskCenterApi) TheRouter.d(ITaskCenterApi.class, new Object[0]);
            if (iTaskCenterApi != null) {
                iTaskCenterApi.d("", memberCheckResult, new b(this.f57068a));
            }
        }

        public void d(MemberCheckResult memberCheckResult) {
            a.C0734a.e(this, memberCheckResult);
        }

        public void e() {
            this.f57068a.d();
            c cVar = c.f62876a;
            String access$getClassTag = this.f57068a.getClassTag();
            cVar.a(access$getClassTag + " --> checkMemberRights() --> passed() --> 会员权益通过验证 --> 继续下载任务");
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                iMemberApi.n(OpType.OP_DOWNLOAD, new b(this.f57068a));
            }
        }

        public void f(MemberCheckResult memberCheckResult) {
            a.C0734a.a(this, memberCheckResult);
            c cVar = c.f62876a;
            String access$getClassTag = this.f57068a.getClassTag();
            cVar.b(access$getClassTag + " --> triggerDownload() --> showCheckMemberRights() --> notImplement() --> 当前类型没有实现");
        }

        public void onFail(String str) {
            Intrinsics.h(str, "errorMsg");
            a.C0734a.b(this, str);
            c cVar = c.f62876a;
            String access$getClassTag = this.f57068a.getClassTag();
            cVar.b(access$getClassTag + " --> checkMemberRights() --> showCheckMemberRightsDialog() --> " + str);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodMemberNoFreeResolutionView(Context context) {
        this(context, (AttributeSet) null, 2, (DefaultConstructorMarker) null);
        Intrinsics.h(context, "context");
    }

    /* access modifiers changed from: private */
    public static final void b(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, View view) {
        String str;
        c cVar = c.f62876a;
        String classTag = longVodMemberNoFreeResolutionView.getClassTag();
        cVar.a(classTag + " --> llUnlockBtn{} --> 开通会员按钮点击");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("module_name", "clarity_unlock");
        go.a aVar = longVodMemberNoFreeResolutionView.f57066b;
        if (aVar != null) {
            str = aVar.o();
        } else {
            str = null;
        }
        linkedHashMap.put("subject_id", str);
        i iVar = i.f61672a;
        String str2 = longVodMemberNoFreeResolutionView.f57065a;
        if (str2 == null) {
            str2 = "vip_resolution";
        }
        iVar.p(str2, linkedHashMap);
        longVodMemberNoFreeResolutionView.c();
    }

    private final void c() {
        c cVar = c.f62876a;
        String classTag = getClassTag();
        MemberSceneType memberSceneType = MemberSceneType.SCENE_PREDL;
        cVar.a(classTag + " --> showDialog() --> 接口校验 --> sceneType = " + memberSceneType);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            iMemberApi.z(MemberSceneType.SCENE_START_RESOLUTION, 0, new a(this));
        }
    }

    /* access modifiers changed from: private */
    public final void d() {
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LongVodMemberNoFreeResolutionView$unlock$1(this, (Continuation<? super LongVodMemberNoFreeResolutionView$unlock$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = LongVodMemberNoFreeResolutionView.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void setListener(zm.b bVar) {
        this.f57067c = bVar;
    }

    public final void showCover(go.a aVar, String str) {
        String str2;
        setVisibility(0);
        this.f57066b = aVar;
        this.f57065a = str;
        ImageView imageView = (ImageView) findViewById(R$id.ivCover);
        if (imageView != null) {
            f.a aVar2 = f.f61182a;
            Context context = getContext();
            Intrinsics.g(context, "getContext(...)");
            f.b m11 = aVar2.m(context);
            if (aVar != null) {
                str2 = aVar.c();
            } else {
                str2 = null;
            }
            m11.g(str2).k(true).a(6).d(imageView);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LongVodMemberNoFreeResolutionView(Context context, AttributeSet attributeSet, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LongVodMemberNoFreeResolutionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.h(context, "context");
        View inflate = LayoutInflater.from(context).inflate(R$layout.long_vod_member_no_free_resolution_view, this, false);
        addView(inflate);
        TextView textView = (TextView) inflate.findViewById(R$id.tvUnlockTip);
        if (textView != null) {
            String d11 = q.f57122a.d();
            String string = context.getString(R$string.long_vod_unlock_720p_up_quality_with_premium, new Object[]{d11});
            Intrinsics.g(string, "getString(...)");
            textView.setText(string);
        }
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R$id.llUnlockBtn);
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new a(this));
        }
    }
}
