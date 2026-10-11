/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.member;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.therouter.TheRouter;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSceneType;
import com.transsion.player.longvideo.R$id;
import com.transsion.player.longvideo.R$layout;
import com.transsion.player.longvideo.R$string;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$a;
import com.transsion.player.longvideo.member.LongVodMemberNoFreeResolutionView$unlock$1;
import com.transsion.player.longvideo.member.a;
import com.transsion.player.longvideo.member.q;
import ej.f;
import ej.f$a;
import ej.f$b;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import ok.c;
import zm.b;

public final class LongVodMemberNoFreeResolutionView
extends FrameLayout {
    private String a;
    private go.a b;
    private b c;

    public LongVodMemberNoFreeResolutionView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 2, null);
    }

    public LongVodMemberNoFreeResolutionView(Context object, AttributeSet object2) {
        int n8;
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2);
        object2 = LayoutInflater.from((Context)object);
        int n9 = R$layout.long_vod_member_no_free_resolution_view;
        String string2 = null;
        object2 = ((LayoutInflater)object2).inflate(n9, (ViewGroup)this, false);
        this.addView((View)object2);
        n9 = R$id.tvUnlockTip;
        TextView textView = (TextView)((View)object2).findViewById(n9);
        if (textView != null) {
            String string3 = q.a.d();
            int n10 = R$string.long_vod_unlock_720p_up_quality_with_premium;
            int n11 = 1;
            Object[] objectArray = new Object[n11];
            objectArray[0] = string3;
            object = ((Context)object).getString(n10, objectArray);
            string2 = "getString(...)";
            Intrinsics.g(object, string2);
            textView.setText((CharSequence)object);
        }
        if ((object = (LinearLayout)((View)object2).findViewById(n8 = R$id.llUnlockBtn)) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public /* synthetic */ LongVodMemberNoFreeResolutionView(Context context, AttributeSet attributeSet, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 2) != 0) {
            attributeSet = null;
        }
        this(context, attributeSet);
    }

    public static /* synthetic */ void a(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, View view) {
        LongVodMemberNoFreeResolutionView.b(longVodMemberNoFreeResolutionView, view);
    }

    public static final /* synthetic */ go.a access$getBean$p(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        return longVodMemberNoFreeResolutionView.b;
    }

    public static final /* synthetic */ String access$getClassTag(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        return longVodMemberNoFreeResolutionView.getClassTag();
    }

    public static final /* synthetic */ b access$getListener$p(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        return longVodMemberNoFreeResolutionView.c;
    }

    public static final /* synthetic */ String access$getPageName$p(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        return longVodMemberNoFreeResolutionView.a;
    }

    public static final /* synthetic */ void access$unlock(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView) {
        longVodMemberNoFreeResolutionView.d();
    }

    private static final void b(LongVodMemberNoFreeResolutionView longVodMemberNoFreeResolutionView, View linkedHashMap) {
        linkedHashMap = ok.c.a;
        Object object = longVodMemberNoFreeResolutionView.getClassTag();
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object);
        charSequence.append(" --> llUnlockBtn{} --> \u5f00\u901a\u4f1a\u5458\u6309\u94ae\u70b9\u51fb");
        object = charSequence.toString();
        ((c)((Object)linkedHashMap)).a((String)object);
        linkedHashMap = new LinkedHashMap<String, StringBuilder>();
        charSequence = "clarity_unlock";
        linkedHashMap.put("module_name", (StringBuilder)charSequence);
        object = longVodMemberNoFreeResolutionView.b;
        object = object != null ? ((go.a)object).o() : null;
        linkedHashMap.put("subject_id", (StringBuilder)object);
        object = hj.i.a;
        charSequence = longVodMemberNoFreeResolutionView.a;
        if (charSequence == null) {
            charSequence = "vip_resolution";
        }
        ((hj.i)object).p((String)charSequence, linkedHashMap);
        longVodMemberNoFreeResolutionView.c();
    }

    private final void c() {
        Object object = ok.c.a;
        Object object2 = this.getClassTag();
        Object object3 = MemberSceneType.SCENE_PREDL;
        Object object4 = new StringBuilder();
        ((StringBuilder)object4).append((String)object2);
        ((StringBuilder)object4).append(" --> showDialog() --> \u63a5\u53e3\u6821\u9a8c --> sceneType = ");
        ((StringBuilder)object4).append(object3);
        object2 = ((StringBuilder)object4).toString();
        ((c)object).a((String)object2);
        object = null;
        object2 = new Object[]{};
        object3 = IMemberApi.class;
        object2 = (IMemberApi)TheRouter.d((Class)object3, (Object[])object2);
        if (object2 != null) {
            object3 = MemberSceneType.SCENE_START_RESOLUTION;
            object = 0;
            object4 = new LongVodMemberNoFreeResolutionView$a(this);
            object2.z((MemberSceneType)((Object)object3), (Integer)object, (zm.a)object4);
        }
    }

    private final void d() {
        n0 n02 = o0.a(y0.c());
        LongVodMemberNoFreeResolutionView$unlock$1 longVodMemberNoFreeResolutionView$unlock$1 = new LongVodMemberNoFreeResolutionView$unlock$1(this, null);
        i.d(n02, null, null, longVodMemberNoFreeResolutionView$unlock$1, 3, null);
    }

    private final String getClassTag() {
        String string2 = LongVodMemberNoFreeResolutionView.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public final void setListener(b b9) {
        this.c = b9;
    }

    public final void showCover(go.a object, String object2) {
        int n8 = 0;
        Object object3 = null;
        this.setVisibility(0);
        this.b = object;
        this.a = object2;
        int n9 = R$id.ivCover;
        object2 = (ImageView)this.findViewById(n9);
        if (object2 != null) {
            object3 = f.a;
            Context context = this.getContext();
            String string2 = "getContext(...)";
            Intrinsics.g(context, string2);
            object3 = ((f$a)object3).m(context);
            object = object != null ? ((go.a)object).c() : null;
            object = ((f$b)object3).g((String)object).k(true);
            n8 = 6;
            object = ((f$b)object).a(n8);
            ((f$b)object).d((ImageView)object2);
        }
    }
}

