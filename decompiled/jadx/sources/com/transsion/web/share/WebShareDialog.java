package com.transsion.web.share;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.blankj.utilcode.util.a0;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.cloud.tmc.integration.event.EventConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.q;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.R$string;
import com.transsion.web.api.WebConstants;
import hj.i;
import ig.d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 52\u00020\u0001:\u00036\u001e7B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u001b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR$\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\bR\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u0016\u0010(\u001a\u00020\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'Rk\u00104\u001aK\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b*\u0012\b\b\u0005\u0012\u0004\b\b(+\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b*\u0012\b\b\u0005\u0012\u0004\b\b(,\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b*\u0012\b\b\u0005\u0012\u0004\b\b(-\u0012\u0004\u0012\u00020\u0006\u0018\u00010)8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00068"}, d2 = {"Lcom/transsion/web/share/WebShareDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "name", "", "s0", "(Ljava/lang/String;)V", "", "isShow", "t0", "(Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "c", "Ljava/lang/String;", "getSource", "()Ljava/lang/String;", "setSource", "source", "d", "dialogName", "e", "Z", "isShowTitle", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "packageName", "backUpPackageName", "txt", "f", "Lkotlin/jvm/functions/Function3;", "getClickCallback", "()Lkotlin/jvm/functions/Function3;", "r0", "(Lkotlin/jvm/functions/Function3;)V", "clickCallback", "g", "a", "b", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WebShareDialog extends BaseDialog {

    /* renamed from: g  reason: collision with root package name */
    public static final a f70207g = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private String f70208c;

    /* renamed from: d  reason: collision with root package name */
    private String f70209d = "web_share_panel";

    /* renamed from: e  reason: collision with root package name */
    private boolean f70210e = true;

    /* renamed from: f  reason: collision with root package name */
    private Function3 f70211f;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WebShareDialog a(String str) {
            Intrinsics.h(str, "jsonObject");
            WebShareDialog webShareDialog = new WebShareDialog();
            Bundle bundle = new Bundle();
            bundle.putString("json", str);
            webShareDialog.setArguments(bundle);
            return webShareDialog;
        }

        private a() {
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/web/share/WebShareDialog$b;", "Lcom/chad/library/adapter/base/BaseQuickAdapter;", "Lcom/transsion/web/share/WebShareDialog$c;", "Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;", "<init>", "()V", "holder", "item", "", "B1", "(Lcom/chad/library/adapter/base/viewholder/BaseViewHolder;Lcom/transsion/web/share/WebShareDialog$c;)V", "Web_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class b extends BaseQuickAdapter {
        public b() {
            super(R$layout.item_share, (List) null, 2, (DefaultConstructorMarker) null);
        }

        /* access modifiers changed from: protected */
        /* renamed from: B1 */
        public void F(BaseViewHolder baseViewHolder, c cVar) {
            Intrinsics.h(baseViewHolder, "holder");
            Intrinsics.h(cVar, WebConstants.FIELD_ITEM);
            TextView textView = (TextView) baseViewHolder.getView(R$id.tv_share);
            textView.setText(cVar.a());
            textView.setCompoundDrawablesWithIntrinsicBounds(0, cVar.c(), 0, 0);
        }
    }

    /* access modifiers changed from: private */
    public static final void p0(WebShareDialog webShareDialog, View view) {
        webShareDialog.dismiss();
    }

    /* access modifiers changed from: private */
    public static final void q0(List list, WebShareDialog webShareDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        Intrinsics.h(baseQuickAdapter, "<unused var>");
        Intrinsics.h(view, "<unused var>");
        c cVar = (c) list.get(i11);
        Function3 function3 = webShareDialog.f70211f;
        if (function3 != null) {
            function3.invoke(cVar.d(), cVar.b(), cVar.e());
        }
        HashMap hashMap = new HashMap();
        hashMap.put("module_name", bVar.getContext().getString(cVar.a()));
        String str = webShareDialog.f70208c;
        if (str == null) {
            str = "";
        }
        hashMap.put(EventConstants.KEY_SOURCE, str);
        hashMap.put("dialog_name", webShareDialog.f70209d);
        i.f61672a.p("MbShareDialog", hashMap);
        webShareDialog.dismiss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        com.google.android.material.bottomsheet.c cVar = new com.google.android.material.bottomsheet.c(requireContext);
        Window window = cVar.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = com.transsion.baseui.util.a.f52697a.b(requireContext);
            attributes.height = -2;
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        return cVar;
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.h(layoutInflater, "inflater");
        return layoutInflater.inflate(R$layout.dialog_share, viewGroup, false);
    }

    public void onViewCreated(View view, Bundle bundle) {
        String str;
        View findViewById;
        HashMap g11;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            str = arguments.getString("json");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = "{}";
        }
        JSONObject jSONObject = new JSONObject(str);
        String optString = jSONObject.optString(CampaignEx.JSON_KEY_TITLE);
        this.f70208c = jSONObject.optString("H5Source");
        hj.b logViewConfig = getLogViewConfig();
        if (!(logViewConfig == null || (g11 = logViewConfig.g()) == null)) {
            String str2 = this.f70208c;
            if (str2 == null) {
                str2 = "";
            }
            g11.put(EventConstants.KEY_SOURCE, str2);
        }
        if (!this.f70210e && (findViewById = view.findViewById(R$id.ll_title)) != null) {
            findViewById.setVisibility(8);
        }
        TextView textView = (TextView) view.findViewById(R$id.tv_title);
        if (textView != null) {
            textView.setText(optString);
        }
        ArrayList arrayList = new ArrayList();
        String optString2 = jSONObject.optString("WhatsApp");
        Intrinsics.e(optString2);
        if (optString2.length() > 0) {
            arrayList.add(new c(R$mipmap.player_ic_whatsapp, R$string.whatsapp, optString2, "com.whatsapp", (String) null, 16, (DefaultConstructorMarker) null));
        }
        String optString3 = jSONObject.optString("Telegram");
        Intrinsics.e(optString3);
        if (optString3.length() > 0) {
            arrayList.add(new c(R$mipmap.player_ic_telegram, R$string.telegram, optString3, "org.telegram.messenger", "org.telegram.messenger.web"));
        }
        String optString4 = jSONObject.optString("CopyLink");
        Intrinsics.e(optString4);
        if (optString4.length() > 0) {
            arrayList.add(new c(R$mipmap.player_ic_copy_link, R$string.copy_link, optString4, "", (String) null, 16, (DefaultConstructorMarker) null));
        }
        View findViewById2 = view.findViewById(R$id.ll_title);
        if (findViewById2 != null) {
            q.c(findViewById2, (float) com.blankj.utilcode.util.i.e(6.0f));
        }
        View findViewById3 = view.findViewById(R$id.iv_close);
        if (findViewById3 != null) {
            findViewById3.setOnClickListener(new e(this));
        }
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R$id.share_list);
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new d(a0.a(16.0f)));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            b bVar = new b();
            bVar.q1(arrayList);
            bVar.w1(new f(arrayList, this, bVar));
            recyclerView.setAdapter(bVar);
        }
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", this.f70209d);
        i.f61672a.r("MbShareDialog", hashMap);
    }

    public final void r0(Function3 function3) {
        this.f70211f = function3;
    }

    public final void s0(String str) {
        Intrinsics.h(str, "name");
        this.f70209d = str;
    }

    public final void t0(boolean z10) {
        this.f70210e = z10;
    }

    /* compiled from: source */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final int f70212a;

        /* renamed from: b  reason: collision with root package name */
        private final int f70213b;

        /* renamed from: c  reason: collision with root package name */
        private final String f70214c;

        /* renamed from: d  reason: collision with root package name */
        private final String f70215d;

        /* renamed from: e  reason: collision with root package name */
        private final String f70216e;

        public c(int i11, int i12, String str, String str2, String str3) {
            Intrinsics.h(str, "txt");
            Intrinsics.h(str2, "packageName");
            this.f70212a = i11;
            this.f70213b = i12;
            this.f70214c = str;
            this.f70215d = str2;
            this.f70216e = str3;
        }

        public final int a() {
            return this.f70213b;
        }

        public final String b() {
            return this.f70216e;
        }

        public final int c() {
            return this.f70212a;
        }

        public final String d() {
            return this.f70215d;
        }

        public final String e() {
            return this.f70214c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f70212a == cVar.f70212a && this.f70213b == cVar.f70213b && Intrinsics.c(this.f70214c, cVar.f70214c) && Intrinsics.c(this.f70215d, cVar.f70215d) && Intrinsics.c(this.f70216e, cVar.f70216e)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int i11;
            int hashCode = ((((((this.f70212a * 31) + this.f70213b) * 31) + this.f70214c.hashCode()) * 31) + this.f70215d.hashCode()) * 31;
            String str = this.f70216e;
            if (str == null) {
                i11 = 0;
            } else {
                i11 = str.hashCode();
            }
            return hashCode + i11;
        }

        public String toString() {
            int i11 = this.f70212a;
            int i12 = this.f70213b;
            String str = this.f70214c;
            String str2 = this.f70215d;
            String str3 = this.f70216e;
            return "ShareItem(iconRes=" + i11 + ", appNameRes=" + i12 + ", txt=" + str + ", packageName=" + str2 + ", backPackageName=" + str3 + ")";
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ c(int i11, int i12, String str, String str2, String str3, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, i12, str, str2, (i13 & 16) != 0 ? null : str3);
        }
    }
}
