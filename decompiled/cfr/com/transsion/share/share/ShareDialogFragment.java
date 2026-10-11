/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.share;

import android.app.Activity;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.os.BaseBundle;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsCompat$Type;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Adapter;
import com.blankj.utilcode.util.PermissionUtils;
import com.transsion.share.R$id;
import com.transsion.share.R$layout;
import com.transsion.share.R$mipmap;
import com.transsion.share.R$string;
import com.transsion.share.R$style;
import com.transsion.share.bean.PostType;
import com.transsion.share.bean.ShareBean;
import com.transsion.share.bean.ShareType;
import com.transsion.share.share.ShareDialogFragment$a;
import com.transsion.share.share.ShareDialogFragment$b;
import com.transsion.share.share.ShareDialogFragment$c;
import com.transsion.share.share.ShareDialogFragment$d;
import com.transsion.share.share.a;
import com.transsion.share.share.a$a;
import hj.b;
import hj.i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kr.c;
import kr.d;
import kr.e;
import kr.f;
import kr.g;
import kr.h;
import kr.j;
import kr.k;
import kr.l;
import kr.o;
import kr.p;
import nh.m;

public final class ShareDialogFragment
extends DialogFragment {
    public static final ShareDialogFragment$a s;
    private ir.b a;
    private RecyclerView b;
    private long c;
    private boolean d;
    private boolean e;
    private boolean f;
    private PostType g;
    private String h;
    private String i;
    private String j;
    private String k;
    private a l;
    private final Lazy m;
    private jr.a n;
    private String o;
    private String p;
    private String q;
    private String r;

    static {
        ShareDialogFragment$a shareDialogFragment$a;
        s = shareDialogFragment$a = new ShareDialogFragment$a(null);
    }

    public ShareDialogFragment() {
        int n8 = R$layout.player_share_dialog;
        super(n8);
        Object object = new d();
        this.m = object = LazyKt.b((Function0)object);
        this.o = object = "";
        this.p = object;
        this.q = object;
        this.r = object;
    }

    private final void A0(ShareBean object) {
        int n8;
        Object object2;
        if (object != null) {
            object2 = ((ShareBean)object).getShareType();
        } else {
            n8 = 0;
            object2 = null;
        }
        if (object2 == null) {
            n8 = -1;
        } else {
            int[] nArray = ShareDialogFragment$b.a;
            n8 = ((Enum)object2).ordinal();
            n8 = nArray[n8];
        }
        int n9 = 2;
        switch (n8) {
            default: {
                break;
            }
            case 6: {
                object = this.l;
                if (object != null) {
                    object2 = this.o;
                    object.d((String)object2);
                }
                object = "checkout";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                break;
            }
            case 5: {
                FragmentActivity fragmentActivity;
                String string2 = ((ShareBean)object).getShortUrl();
                if (string2 != null && (fragmentActivity = this.getActivity()) != null) {
                    String string3 = ((ShareBean)object).getDesc();
                    String string4 = ((ShareBean)object).getTitle();
                    String string5 = "org.telegram.messenger";
                    ShareDialogFragment shareDialogFragment = this;
                    this.H0(string5, fragmentActivity, string2, string3, string4);
                }
                if ((object = this.l) != null) {
                    object2 = this.o;
                    object.e((String)object2);
                }
                object = "Telegram";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                break;
            }
            case 4: {
                FragmentActivity fragmentActivity;
                String string6 = ((ShareBean)object).getShortUrl();
                if (string6 != null && (fragmentActivity = this.getActivity()) != null) {
                    String string7 = ((ShareBean)object).getDesc();
                    String string8 = ((ShareBean)object).getTitle();
                    String string9 = "com.whatsapp";
                    ShareDialogFragment shareDialogFragment = this;
                    this.H0(string9, fragmentActivity, string6, string7, string8);
                }
                if ((object = this.l) != null) {
                    object2 = this.o;
                    object.e((String)object2);
                }
                object = "whatsup";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                break;
            }
            case 3: {
                object = ((ShareBean)object).getShortUrl();
                if (object != null) {
                    String string10;
                    object = ClipData.newPlainText("Simple test", (CharSequence)object);
                    object2 = this.getContext();
                    if (object2 != null) {
                        string10 = "clipboard";
                        object2 = ((Context)object2).getSystemService(string10);
                    } else {
                        n8 = 0;
                        object2 = null;
                    }
                    Intrinsics.f(object2, "null cannot be cast to non-null type android.content.ClipboardManager");
                    ((ClipboardManager)object2).setPrimaryClip((ClipData)object);
                    object = hr.a.a;
                    n8 = R$string.player_copy_link_success;
                    object2 = this.getString(n8);
                    string10 = "getString(...)";
                    Intrinsics.g(object2, string10);
                    ((hr.a)object).f((String)object2);
                    this.dismiss();
                }
                if ((object = this.l) != null) {
                    object2 = this.o;
                    object.e((String)object2);
                }
                object = "copylink";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                break;
            }
            case 2: {
                object2 = this.l;
                if (object2 != null) {
                    String string11 = ((ShareBean)object).getDownUrl();
                    String string12 = ((ShareBean)object).getTitle();
                    String string13 = "";
                    object = ((ShareBean)object).getCoverUrl();
                    object2.c(string11, string12, string13, (String)object);
                }
                object = "download";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                this.dismiss();
                break;
            }
            case 1: {
                object = this.l;
                if (object != null) {
                    object2 = this.o;
                    a$a.a((a)object, (String)object2, null, n9, null);
                }
                object = "delete ";
                ShareDialogFragment.t0(this, (String)object, null, n9, null);
                this.dismiss();
            }
        }
    }

    private final void B0(View object) {
        Object object2;
        int n8 = R$id.iv_close;
        Object object3 = ((View)object).findViewById(n8);
        if (object3 != null) {
            object2 = new g(this);
            ((View)object3).setOnClickListener((View.OnClickListener)object2);
        }
        n8 = R$id.share_list;
        object3 = (RecyclerView)((View)object).findViewById(n8);
        this.b = object3;
        object2 = this.q0();
        object3 = new c((List)object2);
        object2 = this.b;
        if (object2 != null) {
            object = ((View)object).getContext();
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager((Context)object, 0, false);
            ((RecyclerView)object2).setLayoutManager(linearLayoutManager);
            ((RecyclerView)object2).setAdapter((RecyclerView$Adapter)object3);
        }
        object = new ShareDialogFragment$c(this);
        ((c)object3).k((kr.a)object);
    }

    private static final void C0(ShareDialogFragment shareDialogFragment, View view) {
        shareDialogFragment.dismiss();
    }

    private static final Unit D0(ShareDialogFragment shareDialogFragment, ShareBean object) {
        if (object == null) {
            object = shareDialogFragment.n;
            object = object != null && (object = ((jr.a)object).c()) != null ? shareDialogFragment.u0((ShareType)((Object)object)) : null;
            shareDialogFragment.A0((ShareBean)object);
            return Unit.a;
        }
        shareDialogFragment.A0((ShareBean)object);
        return Unit.a;
    }

    private static final b E0() {
        b b9 = new b("share_panel", false, 2, null);
        return b9;
    }

    private static final void F0(ShareDialogFragment shareDialogFragment) {
        shareDialogFragment.x0();
    }

    private final void H0(String object, Activity activity, String string2, String object2, String string3) {
        boolean bl;
        boolean bl2 = TextUtils.isEmpty((CharSequence)object2);
        String string4 = "\n";
        if (!bl2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            stringBuilder.append(string4);
            stringBuilder.append(string2);
            string2 = stringBuilder.toString();
        }
        if (!(bl = TextUtils.isEmpty(string3))) {
            object2 = new StringBuilder();
            ((StringBuilder)object2).append(string3);
            ((StringBuilder)object2).append(string4);
            ((StringBuilder)object2).append(string2);
            string2 = ((StringBuilder)object2).toString();
        }
        if (bl = TextUtils.equals((CharSequence)object, (CharSequence)(object2 = "com.whatsapp"))) {
            object = kr.p.a;
            object2 = new e(this);
            ((p)object).d(activity, string2, (Function1)object2);
        } else {
            object2 = "org.telegram.messenger";
            boolean bl3 = TextUtils.equals((CharSequence)object, (CharSequence)object2);
            if (bl3) {
                object = kr.p.a;
                object2 = new f(this);
                ((p)object).c(activity, string2, (Function1)object2);
            }
        }
    }

    private static final Unit I0(ShareDialogFragment object, boolean bl) {
        if (bl) {
            ((DialogFragment)object).dismissAllowingStateLoss();
        } else {
            hr.a a9 = hr.a.a;
            int n8 = R$string.tip_app_not_install;
            object = ((Fragment)object).getString(n8);
            String string2 = "getString(...)";
            Intrinsics.g(object, string2);
            a9.f((String)object);
        }
        return Unit.a;
    }

    private static final Unit J0(ShareDialogFragment object, boolean bl) {
        if (bl) {
            ((DialogFragment)object).dismissAllowingStateLoss();
        } else {
            hr.a a9 = hr.a.a;
            int n8 = R$string.tip_app_not_install;
            object = ((Fragment)object).getString(n8);
            String string2 = "getString(...)";
            Intrinsics.g(object, string2);
            a9.f((String)object);
        }
        return Unit.a;
    }

    private final void L0(FragmentManager fragmentManager, String string2) {
        block6: {
            IllegalStateException illegalStateException2;
            block8: {
                Exception exception2;
                block7: {
                    block5: {
                        fragmentManager.g0();
                        boolean bl = this.isAdded();
                        if (bl) break block5;
                        Fragment fragment = fragmentManager.k0(string2);
                        if (fragment != null) break block5;
                        try {
                            this.show(fragmentManager, string2);
                            break block6;
                        }
                        catch (Exception exception2) {
                            break block7;
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block8;
                        }
                    }
                    return;
                }
                exception2.printStackTrace();
                break block6;
            }
            illegalStateException2.printStackTrace();
        }
    }

    private final void M0() {
        int n8 = R$string.system_settings;
        String string2 = this.getString(n8);
        Object object = new StringBuilder();
        Object object2 = "\"";
        ((StringBuilder)object).append((String)object2);
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append((String)object2);
        string2 = ((StringBuilder)object).toString();
        object = hr.a.a.b();
        Object object3 = new StringBuilder();
        object3.append((String)object2);
        object3.append((String)object);
        object3.append((String)object2);
        object = object3.toString();
        int n9 = R$string.permission_deny_down_tip;
        object3 = new Object[]{object, string2};
        string2 = this.getString(n9, object3);
        Intrinsics.g(string2, "getString(...)");
        object = kr.o.a;
        object2 = this.requireContext();
        Intrinsics.g(object2, "requireContext(...)");
        object3 = new j(this);
        ((o)object).f((Context)object2, "", string2, (Function0)object3);
    }

    private static final Unit N0(ShareDialogFragment y02) {
        o o8 = kr.o.a;
        if ((y02 = y02.getActivity()) == null) {
            return Unit.a;
        }
        kr.o.j(o8, (Activity)((Object)y02), 0, 2, null);
        return Unit.a;
    }

    public static /* synthetic */ void X(ShareDialogFragment shareDialogFragment, View view) {
        ShareDialogFragment.C0(shareDialogFragment, view);
    }

    public static /* synthetic */ Unit Y(ShareDialogFragment shareDialogFragment, ShareBean shareBean) {
        return ShareDialogFragment.D0(shareDialogFragment, shareBean);
    }

    public static /* synthetic */ Unit Z(ShareDialogFragment shareDialogFragment, boolean bl) {
        return ShareDialogFragment.J0(shareDialogFragment, bl);
    }

    public static /* synthetic */ Unit a0(ShareDialogFragment shareDialogFragment, boolean bl) {
        return ShareDialogFragment.I0(shareDialogFragment, bl);
    }

    public static /* synthetic */ WindowInsetsCompat b0(int n8, View view, View view2, WindowInsetsCompat windowInsetsCompat) {
        return ShareDialogFragment.y0(n8, view, view2, windowInsetsCompat);
    }

    public static /* synthetic */ Unit c0(ShareDialogFragment shareDialogFragment) {
        return ShareDialogFragment.N0(shareDialogFragment);
    }

    public static /* synthetic */ void d0(View view) {
        ShareDialogFragment.z0(view);
    }

    public static /* synthetic */ b e0() {
        return ShareDialogFragment.E0();
    }

    public static /* synthetic */ void f0(ShareDialogFragment shareDialogFragment) {
        ShareDialogFragment.F0(shareDialogFragment);
    }

    public static final /* synthetic */ boolean g0(ShareDialogFragment shareDialogFragment, String[] stringArray) {
        return shareDialogFragment.r0(stringArray);
    }

    private final b getLogViewConfig() {
        return (b)this.m.getValue();
    }

    public static final /* synthetic */ String h0(ShareDialogFragment shareDialogFragment) {
        return shareDialogFragment.o;
    }

    public static final /* synthetic */ PostType i0(ShareDialogFragment shareDialogFragment) {
        return shareDialogFragment.g;
    }

    private final void initViewModel() {
        Object object = new v0(this);
        object = (ir.b)((v0)object).a(ir.b.class);
        LiveData liveData = ((ir.b)object).g();
        u u8 = this.getViewLifecycleOwner();
        h h9 = new h(this);
        ShareDialogFragment$d shareDialogFragment$d = new ShareDialogFragment$d(h9);
        liveData.j(u8, shareDialogFragment$d);
        this.a = object;
    }

    public static final /* synthetic */ String j0(ShareDialogFragment shareDialogFragment) {
        return shareDialogFragment.i;
    }

    public static final /* synthetic */ a k0(ShareDialogFragment shareDialogFragment) {
        return shareDialogFragment.l;
    }

    public static final /* synthetic */ void l0(ShareDialogFragment shareDialogFragment, jr.a a9) {
        shareDialogFragment.w0(a9);
    }

    public static final /* synthetic */ void m0(ShareDialogFragment shareDialogFragment, jr.a a9) {
        shareDialogFragment.n = a9;
    }

    private final String n0() {
        int n8;
        PostType postType = this.g;
        if (postType == null) {
            n8 = -1;
        } else {
            int[] nArray = ShareDialogFragment$b.b;
            n8 = postType.ordinal();
            n8 = nArray[n8];
        }
        switch (n8) {
            default: {
                return "";
            }
            case 8: {
                return "/ugc_shorts/detail";
            }
            case 7: {
                return "/ugc_video/detail";
            }
            case 6: {
                return "/live/detail";
            }
            case 5: {
                return "/shorts/detail";
            }
            case 4: {
                return "/movie/staff";
            }
            case 3: {
                return "/room/detail";
            }
            case 2: {
                return "/movie/detail";
            }
            case 1: 
        }
        return "/post/detail";
    }

    private final String o0() {
        Object object;
        int n8;
        int n9 = 2;
        int n10 = 1;
        Object object2 = this.g;
        if (object2 == null) {
            n8 = -1;
        } else {
            object = ShareDialogFragment$b.b;
            n8 = object2.ordinal();
            n8 = object[n8];
        }
        int n11 = 0;
        object = null;
        if (n8 != n10) {
            if (n8 != n9) {
                n9 = 3;
                if (n8 != n9) {
                    return "";
                }
                Context context = this.getContext();
                if (context != null) {
                    n10 = R$string.share_long_link_group_s;
                    object = context.getString(n10);
                }
                Intrinsics.e(object);
                return object;
            }
            object2 = this.getContext();
            if (object2 != null) {
                n11 = R$string.share_long_link_sub_no_duration;
                String string2 = this.p;
                String string3 = this.q;
                Object[] objectArray = new Object[n9];
                objectArray[0] = string2;
                objectArray[n10] = string3;
                object = ((Context)object2).getString(n11, objectArray);
            }
            Intrinsics.e(object);
            return object;
        }
        Context context = this.getContext();
        if (context != null) {
            n10 = R$string.share_long_link_post_s;
            object = context.getString(n10);
        }
        Intrinsics.e(object);
        return object;
    }

    private final String p0() {
        String string2 = hr.a.a.c();
        boolean bl = TextUtils.isEmpty(string2);
        if (bl) {
            string2 = "0";
        }
        Object object = vg.a.a.b();
        CharSequence charSequence = this.n0();
        Object object2 = this.getContext();
        object2 = object2 != null ? ((Context)object2).getPackageName() : null;
        String string3 = this.o;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append("?type=");
        stringBuilder.append((String)charSequence);
        stringBuilder.append("&package_name=");
        stringBuilder.append((String)object2);
        stringBuilder.append("&id=");
        stringBuilder.append(string3);
        stringBuilder.append("&uid=");
        stringBuilder.append(string2);
        string2 = stringBuilder.toString();
        object = lg.a.a;
        charSequence = new StringBuilder();
        ((StringBuilder)charSequence).append("share long link:");
        ((StringBuilder)charSequence).append(string2);
        object2 = ((StringBuilder)charSequence).toString();
        lg.a$a.f((lg.a$a)object, "ShareDialogFragment", (String)object2, false, 4, null);
        return string2;
    }

    private final List q0() {
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object = ShareType.WHATSAPP;
        int n8 = R$mipmap.share_ic_whatsapp;
        int n9 = R$string.player_whatsapp;
        String string2 = this.getString(n9);
        String string3 = "getString(...)";
        Intrinsics.g(string2, string3);
        Object object2 = new jr.a((ShareType)((Object)object), n8, string2);
        arrayList.add(object2);
        object = ShareType.TELEGRAM;
        n8 = R$mipmap.share_ic_telegram;
        n9 = R$string.player_telegram;
        string2 = this.getString(n9);
        Intrinsics.g(string2, string3);
        object2 = new jr.a((ShareType)((Object)object), n8, string2);
        arrayList.add(object2);
        object = ShareType.COPY_LINK;
        n8 = R$mipmap.share_ic_copy_link;
        n9 = R$string.share_copy_link;
        string2 = this.getString(n9);
        Intrinsics.g(string2, string3);
        object2 = new jr.a((ShareType)((Object)object), n8, string2);
        arrayList.add(object2);
        int n10 = this.e;
        if (n10 != 0) {
            object2 = this.k;
            if (object2 != null && (n10 = object2.length()) != 0) {
                object2 = this.k;
                if (object2 == null) {
                    n10 = R$string.player_download;
                    object2 = this.getString(n10);
                    Intrinsics.g(object2, string3);
                }
            } else {
                n10 = R$string.player_download;
                object2 = this.getString(n10);
            }
            Intrinsics.e(object2);
            ShareType shareType = ShareType.DOWNLOAD;
            n9 = R$mipmap.share_ic_download;
            object = new jr.a(shareType, n9, (String)object2);
            arrayList.add(object);
        }
        if ((n10 = this.d) != 0) {
            object = ShareType.DELETE;
            n8 = R$mipmap.share_ic_delete;
            n9 = R$string.player_delete;
            string2 = this.getString(n9);
            Intrinsics.g(string2, string3);
            object2 = new jr.a((ShareType)((Object)object), n8, string2);
            arrayList.add(object2);
        }
        if ((n10 = (int)(this.f ? 1 : 0)) != 0) {
            object = ShareType.CHECKOUT;
            n8 = R$mipmap.share_ic_checkout;
            n9 = R$string.player_check_out;
            string2 = this.getString(n9);
            Intrinsics.g(string2, string3);
            object2 = new jr.a((ShareType)((Object)object), n8, string2);
            arrayList.add(object2);
        }
        if ((n10 = (int)(Intrinsics.c(object2 = hr.a.a.c(), object = this.h) ? 1 : 0)) == 0 && (object2 = this.i) != null && (n10 = object2.length()) != 0) {
            object = ShareType.REPORT;
            n8 = R$mipmap.share_ic_report;
            n9 = R$string.player_report;
            string2 = this.getString(n9);
            Intrinsics.g(string2, string3);
            object2 = new jr.a((ShareType)((Object)object), n8, string2);
            arrayList.add(object2);
        }
        return arrayList;
    }

    private final boolean r0(String[] stringArray) {
        int n8 = stringArray.length;
        return PermissionUtils.s(Arrays.copyOf(stringArray, n8));
    }

    private final void s0(String string2, String string3) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        String string4 = "module_name";
        hashMap.put(string4, string2);
        if (string3 != null) {
            string2 = hashMap.put("fail_msg", string3);
        }
        string2 = this.v0();
        string3 = this.o;
        hashMap.put(string2, string3);
        string2 = this.j;
        if (string2 == null) {
            string2 = "";
        }
        hashMap.put("ops", string2);
        hj.i.a.p("share_panel", hashMap);
    }

    static /* synthetic */ void t0(ShareDialogFragment shareDialogFragment, String string2, String string3, int n8, Object object) {
        if ((n8 &= 2) != 0) {
            string3 = "";
        }
        shareDialogFragment.s0(string2, string3);
    }

    private final ShareBean u0(ShareType object) {
        ShareBean shareBean = new ShareBean();
        shareBean.setShareType((ShareType)((Object)object));
        object = this.p0();
        shareBean.setShortUrl((String)object);
        object = this.o0();
        shareBean.setDesc((String)object);
        return shareBean;
    }

    private final String v0() {
        block7: {
            String string2 = this.r;
            int n8 = string2.hashCode();
            switch (n8) {
                default: {
                    break;
                }
                case 2092022001: {
                    String string3 = "postdetail";
                    string2.equals(string3);
                    break;
                }
                case 2036233184: {
                    String string4 = "usercenter";
                    boolean bl = string2.equals(string4);
                    if (!bl) break;
                    return "host_uid";
                }
                case 1232204688: {
                    String string5 = "groupdetail";
                    boolean bl = string2.equals(string5);
                    if (!bl) break;
                    return "group_id";
                }
                case 584244349: {
                    String string6 = "subjectdetail";
                    boolean bl = string2.equals(string6);
                    if (!bl) break;
                    return "subject_id";
                }
                case -1348386821: {
                    String string7 = "UGCVideoDetail";
                    boolean bl = string2.equals(string7);
                    if (bl) break block7;
                }
            }
            return "post_id";
        }
        return "ugc_video_id";
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    private final void w0(jr.a object) {
        void var4_8;
        Object object2;
        ShareType shareType;
        String string2;
        long l8;
        ShareType shareType2;
        ShareType shareType3;
        ShareType shareType4;
        ShareType shareType5;
        if (object == null) {
            return;
        }
        Object object3 = nh.m.a;
        boolean bl = ((m)object3).e();
        if (!(bl || (shareType5 = ((jr.a)object).c()) != (shareType4 = ShareType.DELETE) && (shareType3 = ((jr.a)object).c()) != (shareType2 = ShareType.DOWNLOAD))) {
            object = hr.a.a;
            int n8 = R$string.player_no_network_tip2;
            object3 = this.getString(n8);
            Intrinsics.g(object3, "getString(...)");
            ((hr.a)object).f((String)object3);
            return;
        }
        boolean bl2 = ((m)object3).e();
        if (!bl2) {
            object = ((jr.a)object).c();
            object = this.u0((ShareType)((Object)object));
            this.A0((ShareBean)object);
            return;
        }
        this.c = l8 = System.currentTimeMillis();
        object3 = this.getArguments();
        String string3 = "";
        if (object3 == null || (object3 = ((BaseBundle)object3).getString(string2 = "subjectId")) == null) {
            object3 = string3;
        }
        this.o = object3;
        object3 = hr.a.a.c();
        boolean bl3 = TextUtils.isEmpty((CharSequence)object3);
        String string4 = "0";
        if (bl3) {
            object3 = string4;
        }
        if ((shareType = ((jr.a)object).c()) == (object2 = ShareType.TELEGRAM)) {
            String string5 = "Telegram";
        } else {
            ShareType shareType6 = ((jr.a)object).c();
            if (shareType6 == (object2 = ShareType.WHATSAPP)) {
                String string6 = "WhatsApp";
            }
        }
        void var12_22 = var4_8;
        object2 = this.a;
        if (object2 != null) {
            ShareType shareType7 = ((jr.a)object).c();
            String string7 = this.n0();
            String string8 = this.o;
            Object object4 = object3 == null ? string4 : object3;
            ((ir.b)object2).h(shareType7, string7, string8, (String)object4, (String)var12_22);
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void x0() {
        block18: {
            block19: {
                block17: {
                    var1_1 = this.getDialog();
                    if (var1_1 == null || (var1_1 = var1_1.getWindow()) == null) break block18;
                    if ((var1_1 = var1_1.getDecorView()) == null) {
                        return;
                    }
                    var2_2 = this.getView();
                    if (var2_2 == null) {
                        return;
                    }
                    var3_3 = this.requireContext();
                    var4_4 = "requireContext(...)";
                    Intrinsics.g(var3_3, var4_4);
                    var5_5 = com.blankj.utilcode.util.d.a();
                    var6_6 = var2_2 instanceof ViewGroup;
                    var7_7 = null;
                    if (var6_6) {
                        var8_8 = var2_2;
                        var8_8 = (ViewGroup)var2_2;
                        var8_8.setFitsSystemWindows(false);
                        var9_9 = var8_8.getBackground();
                        if (var9_9 == null) {
                            var10_10 = var8_8.getChildCount();
                            if (var10_10 > 0) {
                                var9_9 = var8_8.getChildAt(0);
                            } else {
                                var10_10 = 0;
                                var9_9 = null;
                            }
                            if (var9_9 != null && (var9_9 = var9_9.getBackground()) != null) {
                                var8_8.setBackground((Drawable)var9_9);
                            } else {
                                var2_2.setBackgroundColor(0);
                            }
                        }
                    }
                    var8_8 = new k(var5_5, (View)var2_2);
                    ViewCompat.setOnApplyWindowInsetsListener((View)var1_1, (OnApplyWindowInsetsListener)var8_8);
                    if (var5_5 <= 0) break block19;
                    if (!var6_6) ** GOTO lbl45
                    var8_8 = var2_2;
                    var8_8 = (ViewGroup)var2_2;
                    var10_10 = var8_8.getChildCount();
                    if (var10_10 <= 0) ** GOTO lbl45
                    var10_10 = (var8_8 = var8_8.getChildAt(0)) instanceof ViewGroup;
                    if (var10_10 != 0) {
                        var8_8 = (ViewGroup)var8_8;
                    } else {
                        while (true) {
                            var8_8 = null;
                            break block17;
                            break;
                        }
lbl45:
                        // 2 sources

                        if (!var6_6) ** continue;
                        var8_8 = var2_2;
                        var8_8 = (ViewGroup)var2_2;
                    }
                }
                if (var8_8 != null) {
                    var10_10 = var8_8.getPaddingLeft();
                    var11_11 = var8_8.getPaddingTop();
                    var12_12 = var8_8.getPaddingRight();
                    var13_13 = var8_8.getPaddingBottom();
                    if (var13_13 >= var5_5) {
                        var5_5 = var13_13;
                    }
                    var13_13 = var8_8.getPaddingBottom();
                    if (var13_13 != var5_5) {
                        var8_8.setPadding(var10_10, var11_11, var12_12, var5_5);
                    }
                }
                if (var6_6 && (var3_3 = (var2_2 = (ViewGroup)var2_2).getBackground()) == null) {
                    var5_5 = var2_2.getChildCount();
                    if (var5_5 > 0) {
                        var7_7 = var2_2.getChildAt(0);
                    }
                    if (var7_7 != null && (var3_3 = var7_7.getBackground()) != null) {
                        var2_2.setBackground((Drawable)var3_3);
                    }
                }
            }
            ViewCompat.requestApplyInsets((View)var1_1);
            var2_2 = new l((View)var1_1);
            var14_14 = 100;
            var1_1.postDelayed((Runnable)var2_2, var14_14);
        }
    }

    /*
     * Unable to fully structure code
     */
    private static final WindowInsetsCompat y0(int var0, View var1_1, View var2_2, WindowInsetsCompat var3_3) {
        block11: {
            Intrinsics.h(var2_2, "v");
            Intrinsics.h(var3_3, "insets");
            var4_4 = WindowInsetsCompat$Type.navigationBars();
            var5_5 = var3_3.getInsets(var4_4);
            var6_6 = "getInsets(...)";
            Intrinsics.g(var5_5, var6_6);
            var7_7 = WindowInsetsCompat$Type.systemGestures();
            var8_8 = var3_3.getInsets(var7_7);
            Intrinsics.g(var8_8, var6_6);
            var4_4 = var5_5.d;
            var9_9 = 0;
            var6_6 = null;
            if (var4_4 > 0) {
                while (true) {
                    var0 = var4_4;
                    break;
                }
            } else {
                if ((var4_4 = var8_8.d) > 0) ** continue;
                if (var0 <= 0) {
                    var0 = 0;
                }
            }
            var2_2.setPadding(0, 0, 0, 0);
            if (var0 <= 0) break block11;
            var10_10 = var1_1 instanceof ViewGroup;
            var4_4 = 0;
            var5_5 = null;
            if (var10_10 == 0) ** GOTO lbl-1000
            var8_8 = var1_1;
            var8_8 = (ViewGroup)var1_1;
            var11_11 = var8_8.getChildCount();
            if (var11_11 > 0) {
                var1_1 = var8_8.getChildAt(0);
                var10_10 = var1_1 instanceof ViewGroup;
                if (var10_10 != 0) {
                    var5_5 = var1_1;
                    var5_5 = (ViewGroup)var1_1;
                }
            } else if (var10_10 != 0) {
                var5_5 = var1_1;
                var5_5 = (ViewGroup)var1_1;
            }
            if (var5_5 != null) {
                var12_12 = var5_5.getPaddingLeft();
                var10_10 = var5_5.getPaddingTop();
                var9_9 = var5_5.getPaddingRight();
                var7_7 = var5_5.getPaddingBottom();
                if (var7_7 >= var0) {
                    var0 = var7_7;
                }
                var7_7 = var5_5.getPaddingBottom();
                if (var7_7 != var0) {
                    var5_5.setPadding(var12_12, var10_10, var9_9, var0);
                }
            }
        }
        return var3_3;
    }

    private static final void z0(View view) {
        ViewCompat.requestApplyInsets(view);
    }

    public final void G0(a a9) {
        Intrinsics.h(a9, "callback");
        this.l = a9;
    }

    public final void K0(Context object, String string2) {
        block8: {
            boolean bl = object instanceof FragmentActivity;
            if (bl) {
                Object object2 = object;
                object2 = (FragmentActivity)object;
                boolean bl2 = ((Activity)object2).isFinishing();
                if (!bl2 && !(bl = ((Activity)object2).isDestroyed())) {
                    IllegalStateException illegalStateException2;
                    block10: {
                        object = (FragmentActivity)object;
                        object = ((FragmentActivity)object).getSupportFragmentManager();
                        object2 = "getSupportFragmentManager(...)";
                        Intrinsics.g(object, (String)object2);
                        try {
                            this.L0((FragmentManager)object, string2);
                            break block8;
                        }
                        catch (Exception exception) {
                        }
                        catch (IllegalStateException illegalStateException2) {
                            break block10;
                        }
                        exception.printStackTrace();
                        break block8;
                    }
                    illegalStateException2.printStackTrace();
                }
            }
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        Intrinsics.h(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        this.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.shareDialogTheme;
        this.setStyle(0, n8);
    }

    public Dialog onCreateDialog(Bundle object) {
        object = super.onCreateDialog((Bundle)object);
        Intrinsics.g(object, "onCreateDialog(...)");
        Window window = ((Dialog)object).getWindow();
        if (window != null) {
            int n8 = R$style.share_dialog_animations;
            window.setWindowAnimations(n8);
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            layoutParams.width = -1;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return object;
    }

    public void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        boolean bl;
        super.onPause();
        b b9 = this.getLogViewConfig();
        if (b9 != null && (bl = b9.d())) {
            i i8 = hj.i.a;
            i8.B(b9);
        }
    }

    public void onRequestPermissionsResult(int n8, String[] stringArray, int[] nArray) {
        Intrinsics.h(stringArray, "permissions");
        String string2 = "grantResults";
        Intrinsics.h(nArray, string2);
        super.onRequestPermissionsResult(n8, stringArray, nArray);
        int n9 = 11;
        if (n8 == n9) {
            Object object = kr.o.a;
            n8 = ((o)object).k(nArray) ? 1 : 0;
            if (n8 != 0) {
                object = this.n;
                if (object != null) {
                    this.w0((jr.a)object);
                }
            } else {
                this.M0();
            }
        }
    }

    public void onResume() {
        super.onResume();
        b b9 = this.getLogViewConfig();
        if (b9 != null) {
            long l8 = SystemClock.elapsedRealtime();
            b9.o(l8);
            boolean bl = b9.c();
            if (bl) {
                i i8 = hj.i.a;
                i8.C(b9);
            }
        }
    }

    public void onStart() {
        Object object;
        super.onStart();
        int n8 = Build.VERSION.SDK_INT;
        int n9 = 35;
        if (n8 >= n9 && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n9 = 0;
            WindowCompat.setDecorFitsSystemWindows((Window)object, false);
            ((Window)object).setNavigationBarColor(0);
            ((Window)object).setStatusBarColor(0);
            object = ((Window)object).getDecorView();
            kr.i i8 = new kr.i(this);
            ((View)object).post(i8);
        }
    }

    public void onViewCreated(View object, Bundle object2) {
        String string2;
        String string3;
        boolean bl;
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getArguments();
        boolean bl2 = true;
        if (object2 != null && (bl = ((BaseBundle)object2).getBoolean(string3 = "subject_delete")) == bl2) {
            bl = bl2;
        } else {
            bl = false;
            object2 = null;
        }
        this.d = bl;
        object2 = this.getArguments();
        if (object2 != null && (bl = ((BaseBundle)object2).getBoolean(string3 = "subject_download")) == bl2) {
            bl = bl2;
        } else {
            bl = false;
            object2 = null;
        }
        this.e = bl;
        object2 = this.getArguments();
        if (object2 != null && (bl = ((BaseBundle)object2).getBoolean(string3 = "subject_checkout")) == bl2) {
            bl = bl2;
        } else {
            bl = false;
            object2 = null;
        }
        this.f = bl;
        object2 = this.getArguments();
        if (object2 == null || (object2 = ((BaseBundle)object2).getString(string3 = "subjectId")) == null) {
            object2 = "";
        }
        this.o = object2;
        object2 = this.getArguments();
        string3 = null;
        if (object2 != null) {
            string2 = "postType";
            object2 = ((Bundle)object2).getSerializable(string2);
        } else {
            bl = false;
            object2 = null;
        }
        object2 = (PostType)((Object)object2);
        this.g = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "share_title";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.p = object2 = String.valueOf(object2);
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "share_score";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.q = object2 = String.valueOf(object2);
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "source";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.r = object2 = String.valueOf(object2);
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "author_id";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.h = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "report_type";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.i = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            string2 = "ops";
            object2 = ((BaseBundle)object2).getString(string2);
        } else {
            bl = false;
            object2 = null;
        }
        this.j = object2;
        object2 = this.getArguments();
        if (object2 != null) {
            string3 = ((BaseBundle)object2).getString("download_name");
        }
        this.k = string3;
        this.B0((View)object);
        this.initViewModel();
        object = this.getLogViewConfig();
        if (object != null) {
            ((b)object).k(bl2);
        }
        if ((object = this.getLogViewConfig()) != null) {
            ((b)object).l(false);
        }
    }
}

