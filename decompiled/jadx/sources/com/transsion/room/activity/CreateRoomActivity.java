package com.transsion.room.activity;

import ak.x;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.c0;
import com.blankj.utilcode.util.ThreadUtils;
import com.blankj.utilcode.util.a0;
import com.google.android.material.imageview.ShapeableImageView;
import com.therouter.TheRouter;
import com.therouter.router.Navigator;
import com.tn.lib.widget.R$string;
import com.tn.lib.widget.toast.core.h;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.moviedetailapi.bean.RoomNet;
import com.transsion.publish.api.IPublishApi;
import com.transsion.room.R$drawable;
import com.transsion.room.bean.CheckNameBean;
import com.transsion.upload.bean.UploadFileType;
import com.transsion.upload.bean.UploadTstTokenStorageType;
import ej.f;
import f.j;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import lg.a;
import nh.m;
import zp.g;

@SourceDebugExtension
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 M2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0017\u0010\u000e\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8\u0002XD¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u001d8\u0002XD¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010%\u001a\u00020\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020'\u0018\u00010&8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001d\u00100\u001a\u0004\u0018\u00010+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00105\u001a\u0002018BX\u0002¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0018\u0010>\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010C\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u00107R$\u0010H\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bD\u00107\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\nR$\u0010L\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bI\u00107\u001a\u0004\bJ\u0010F\"\u0004\bK\u0010\n¨\u0006N"}, d2 = {"Lcom/transsion/room/activity/CreateRoomActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lbq/a;", "<init>", "()V", "", "x0", "", "groupId", "w0", "(Ljava/lang/String;)V", "initView", "q0", "path", "F0", "s0", "", "isTranslucent", "()Z", "isStatusDark", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "v0", "()Lbq/a;", "Lhj/b;", "newLogViewConfig", "()Lhj/b;", "", "a", "I", "TITLE_MAX", "b", "DESC_MAX", "c", "Z", "nameExist", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "d", "Landroidx/activity/result/b;", "photoLaunch", "Lcom/transsion/publish/api/IPublishApi;", "e", "Lkotlin/Lazy;", "t0", "()Lcom/transsion/publish/api/IPublishApi;", "publishApi", "Lcom/transsion/room/viewmodel/d;", "f", "u0", "()Lcom/transsion/room/viewmodel/d;", "roomCreateModel", "g", "Ljava/lang/String;", "avatorUrl", "h", "bucket", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "i", "Lcom/transsion/moviedetailapi/bean/RoomItem;", "roomItem", "j", "Ljava/lang/Boolean;", "FROM_EDIT", "k", "currentGroupId", "l", "getName", "()Ljava/lang/String;", "setName", "name", "m", "getDesc", "setDesc", "desc", "n", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class CreateRoomActivity extends BaseActivity<bq.a> {

    /* renamed from: n  reason: collision with root package name */
    public static final a f60198n = new a((DefaultConstructorMarker) null);

    /* renamed from: o  reason: collision with root package name */
    private static final String f60199o = "field_from";

    /* renamed from: a  reason: collision with root package name */
    private final int f60200a = 50;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final int f60201b = 1000;

    /* renamed from: c  reason: collision with root package name */
    private boolean f60202c;

    /* renamed from: d  reason: collision with root package name */
    private androidx.activity.result.b f60203d;

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f60204e = LazyKt.b(new zp.a());

    /* renamed from: f  reason: collision with root package name */
    private final Lazy f60205f = LazyKt.b(new zp.b());
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public String f60206g = "";
    /* access modifiers changed from: private */

    /* renamed from: h  reason: collision with root package name */
    public String f60207h = "";

    /* renamed from: i  reason: collision with root package name */
    private RoomItem f60208i;

    /* renamed from: j  reason: collision with root package name */
    private Boolean f60209j = Boolean.FALSE;

    /* renamed from: k  reason: collision with root package name */
    private String f60210k;

    /* renamed from: l  reason: collision with root package name */
    private String f60211l;

    /* renamed from: m  reason: collision with root package name */
    private String f60212m;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    static final class d implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f60215a;

        d(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f60215a = function1;
        }

        public final Function a() {
            return this.f60215a;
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
            this.f60215a.invoke(obj);
        }
    }

    /* compiled from: source */
    public static final class e implements cw.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CreateRoomActivity f60216a;

        e(CreateRoomActivity createRoomActivity) {
            this.f60216a = createRoomActivity;
        }

        public void a(String str, long j11, long j12) {
            Intrinsics.h(str, "localFilePath");
        }

        public void b(String str, String str2, String str3) {
            Intrinsics.h(str, "localFilePath");
            Intrinsics.h(str2, "url");
            Intrinsics.h(str3, "bucket");
            this.f60216a.f60206g = str2;
            this.f60216a.f60207h = str3;
            this.f60216a.q0();
        }

        public void c(String str, String str2, String str3, UploadTstTokenStorageType uploadTstTokenStorageType) {
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.g(aVar, "uploadKey: " + str + "; clientMessage:" + str2 + "; serviceMessage: " + str3, false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(CreateRoomActivity createRoomActivity, View view) {
        CharSequence charSequence;
        if (!com.transsion.baseui.util.c.f52699a.a(view.getId(), 2000) && ((bq.a) createRoomActivity.getMViewBinding()).f50449f.isEnabled()) {
            Editable text = ((bq.a) createRoomActivity.getMViewBinding()).f50446c.getText();
            CharSequence charSequence2 = null;
            if (text != null) {
                charSequence = StringsKt.n1(text);
            } else {
                charSequence = null;
            }
            createRoomActivity.f60211l = String.valueOf(charSequence);
            Editable text2 = ((bq.a) createRoomActivity.getMViewBinding()).f50445b.getText();
            if (text2 != null) {
                charSequence2 = StringsKt.n1(text2);
            }
            createRoomActivity.f60212m = String.valueOf(charSequence2);
            if (m.f34545a.e()) {
                String str = createRoomActivity.f60211l;
                if (str != null) {
                    createRoomActivity.u0().e(str);
                    return;
                }
                return;
            }
            h.f33286a.l(createRoomActivity.getString(R$string.no_network_toast));
        }
    }

    /* access modifiers changed from: private */
    public static final void B0(CreateRoomActivity createRoomActivity, ActivityResult activityResult) {
        String str;
        Intrinsics.h(activityResult, "it");
        if (activityResult.getResultCode() == -1) {
            Intent data = activityResult.getData();
            if (data != null) {
                str = data.getStringExtra("clip_result");
            } else {
                str = null;
            }
            a.C0299a aVar = lg.a.f27369a;
            a.C0299a.f(aVar, "photoLaunch", "result:" + str, false, 4, (Object) null);
            if (str != null) {
                createRoomActivity.F0(str);
                return;
            }
            return;
        }
        a.C0299a.f(lg.a.f27369a, "photoLaunch", "fail", false, 4, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void C0(CreateRoomActivity createRoomActivity, View view) {
        Intent h11;
        androidx.activity.result.b bVar;
        IPublishApi t02 = createRoomActivity.t0();
        if (t02 != null && (h11 = t02.h(createRoomActivity)) != null && (bVar = createRoomActivity.f60203d) != null) {
            bVar.a(h11);
        }
    }

    /* access modifiers changed from: private */
    public static final IPublishApi D0() {
        return (IPublishApi) TheRouter.d(IPublishApi.class, new Object[0]);
    }

    /* access modifiers changed from: private */
    public static final com.transsion.room.viewmodel.d E0() {
        return new com.transsion.room.viewmodel.d();
    }

    private final void F0(String str) {
        f.b c11 = f.f61182a.m(this).g(str).i(R$drawable.ic_avatar_default).m(a0.a(96.0f)).c(a0.a(96.0f));
        ShapeableImageView shapeableImageView = ((bq.a) getMViewBinding()).f50447d;
        Intrinsics.g(shapeableImageView, "ivAvatar");
        c11.d(shapeableImageView);
        cw.c.f72861a.f(str, UploadFileType.OBJECT_NAME_IMAGE, true, new e(this));
    }

    private final void initView() {
        RoomItem roomItem;
        String str;
        String str2;
        String avatar;
        Bundle extras = getIntent().getExtras();
        String str3 = null;
        if (extras != null) {
            roomItem = (RoomItem) extras.getParcelable("field_key");
        } else {
            roomItem = null;
        }
        this.f60208i = roomItem;
        if (roomItem != null) {
            str = roomItem.getGroupId();
        } else {
            str = null;
        }
        this.f60210k = str;
        RoomItem roomItem2 = this.f60208i;
        if (!(roomItem2 == null || (avatar = roomItem2.getAvatar()) == null)) {
            f.b c11 = f.f61182a.m(this).g(avatar).i(R$drawable.ic_avatar_default).m(a0.a(96.0f)).c(a0.a(96.0f));
            ShapeableImageView shapeableImageView = ((bq.a) getMViewBinding()).f50447d;
            Intrinsics.g(shapeableImageView, "ivAvatar");
            c11.d(shapeableImageView);
            this.f60206g = avatar;
        }
        AppCompatEditText appCompatEditText = ((bq.a) getMViewBinding()).f50446c;
        RoomItem roomItem3 = this.f60208i;
        if (roomItem3 != null) {
            str2 = roomItem3.getName();
        } else {
            str2 = null;
        }
        appCompatEditText.setText(str2);
        AppCompatEditText appCompatEditText2 = ((bq.a) getMViewBinding()).f50445b;
        RoomItem roomItem4 = this.f60208i;
        if (roomItem4 != null) {
            str3 = roomItem4.getDescription();
        }
        appCompatEditText2.setText(str3);
        if (this.f60208i != null) {
            this.f60209j = Boolean.TRUE;
            ((bq.a) getMViewBinding()).f50449f.setEnabled(true);
        }
        this.f60203d = registerForActivityResult(new j(), new zp.e(this));
        ((bq.a) getMViewBinding()).f50447d.setOnClickListener(new zp.f(this));
        ((bq.a) getMViewBinding()).f50446c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f60200a)});
        ((bq.a) getMViewBinding()).f50445b.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f60201b)});
        ((bq.a) getMViewBinding()).f50446c.addTextChangedListener(new b(this));
        ((bq.a) getMViewBinding()).f50445b.addTextChangedListener(new c(this));
        ((bq.a) getMViewBinding()).f50449f.setOnClickListener(new g(this));
    }

    /* access modifiers changed from: private */
    public final void q0() {
        ThreadUtils.k(new zp.h(this));
    }

    /* access modifiers changed from: private */
    public static final void r0(CreateRoomActivity createRoomActivity) {
        CharSequence charSequence;
        Editable text = ((bq.a) createRoomActivity.getMViewBinding()).f50446c.getText();
        if (text != null) {
            charSequence = StringsKt.n1(text);
        } else {
            charSequence = null;
        }
        int length = String.valueOf(charSequence).length();
        if (length <= 0 || TextUtils.isEmpty(createRoomActivity.f60206g)) {
            ((bq.a) createRoomActivity.getMViewBinding()).f50449f.setEnabled(false);
            return;
        }
        ((bq.a) createRoomActivity.getMViewBinding()).f50449f.setEnabled(true);
        if (length >= createRoomActivity.f60200a) {
            h.f33286a.l(createRoomActivity.getString(com.transsion.room.R$string.str_community_title_limit));
        }
    }

    private final void s0() {
        String str;
        String str2;
        String str3 = "";
        if (Intrinsics.c(this.f60209j, Boolean.TRUE)) {
            RoomItem roomItem = this.f60208i;
            if (roomItem != null) {
                str = roomItem.getGroupId();
            } else {
                str = null;
            }
            String str4 = str;
            this.f60210k = str4;
            String str5 = this.f60211l;
            if (str5 != null && str4 != null) {
                com.transsion.room.viewmodel.d u02 = u0();
                String valueOf = String.valueOf(this.f60206g);
                String str6 = this.f60212m;
                if (str6 == null) {
                    str2 = str3;
                } else {
                    str2 = str6;
                }
                u02.o(str4, str5, valueOf, str2, this.f60207h);
                return;
            }
            return;
        }
        String str7 = this.f60211l;
        if (str7 != null) {
            com.transsion.room.viewmodel.d u03 = u0();
            String valueOf2 = String.valueOf(this.f60206g);
            String str8 = this.f60212m;
            if (str8 != null) {
                str3 = str8;
            }
            u03.g(str7, valueOf2, str3, this.f60207h);
        }
    }

    private final IPublishApi t0() {
        return (IPublishApi) this.f60204e.getValue();
    }

    private final com.transsion.room.viewmodel.d u0() {
        return (com.transsion.room.viewmodel.d) this.f60205f.getValue();
    }

    private final void w0(String str) {
        Navigator.x(TheRouter.c("/room/detail").K("id", str), this, (bg.c) null, 2, (Object) null);
    }

    private final void x0() {
        u0().j().j(this, new d(new zp.c(this)));
        u0().h().j(this, new d(new zp.d(this)));
    }

    /* access modifiers changed from: private */
    public static final Unit y0(CreateRoomActivity createRoomActivity, RoomNet roomNet) {
        if (roomNet != null) {
            hj.b logViewConfig = createRoomActivity.getLogViewConfig();
            if (logViewConfig != null) {
                logViewConfig.k(true);
            }
            if (Intrinsics.c(roomNet.getGroupId(), "update")) {
                createRoomActivity.setResult(-1);
                createRoomActivity.finish();
            } else {
                String groupId = roomNet.getGroupId();
                if (groupId != null) {
                    createRoomActivity.w0(groupId);
                    createRoomActivity.setResult(-1);
                    createRoomActivity.finish();
                }
            }
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit z0(CreateRoomActivity createRoomActivity, CheckNameBean checkNameBean) {
        if (checkNameBean != null) {
            boolean isExist = checkNameBean.isExist();
            createRoomActivity.f60202c = isExist;
            if (!isExist || TextUtils.equals(checkNameBean.getGroupId(), createRoomActivity.f60210k)) {
                createRoomActivity.s0();
            } else {
                uh.b.f35468a.e(createRoomActivity.getString(com.transsion.room.R$string.str_rooms_duplicate));
            }
        }
        return Unit.f74408a;
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public hj.b newLogViewConfig() {
        return new hj.b("createaroom", false, 2, (DefaultConstructorMarker) null);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        NestedScrollView b11 = ((bq.a) getMViewBinding()).getRoot();
        Intrinsics.g(b11, "getRoot(...)");
        jg.c.e(b11);
        initView();
        x0();
    }

    /* renamed from: v0 */
    public bq.a getViewBinding() {
        bq.a c11 = bq.a.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    /* compiled from: source */
    public static final class b implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CreateRoomActivity f60213a;

        b(CreateRoomActivity createRoomActivity) {
            this.f60213a = createRoomActivity;
        }

        public void afterTextChanged(Editable editable) {
            this.f60213a.q0();
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }

    /* compiled from: source */
    public static final class c implements TextWatcher {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ CreateRoomActivity f60214a;

        c(CreateRoomActivity createRoomActivity) {
            this.f60214a = createRoomActivity;
        }

        public void afterTextChanged(Editable editable) {
            Integer num;
            if (editable != null) {
                num = Integer.valueOf(editable.length());
            } else {
                num = null;
            }
            if (num != null && num.intValue() >= this.f60214a.f60201b) {
                h.f33286a.l(this.f60214a.getString(com.transsion.room.R$string.str_community_desc_limit));
            }
        }

        public void beforeTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }

        public void onTextChanged(CharSequence charSequence, int i11, int i12, int i13) {
        }
    }
}
