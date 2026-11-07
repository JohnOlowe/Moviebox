package hx;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.List;

/**
 * Full-screen dark settings dialog opened from:
 *   Me -> Settings -> Your app and preferences -> Advanced Settings
 *
 * Houses the Download Output Directory path paster/setter (DownloadPathInputView),
 * History Matcher launcher, and Movie Synopses overview.
 */
public final class AdvancedSettingsDialog {

    private AdvancedSettingsDialog() {}

    public static void show(Context rawContext) {
        final Activity activity = findActivity(rawContext);
        final Context ctx = activity != null ? activity : rawContext;
        if (ctx == null) return;
        if (activity != null && (activity.isFinishing() || activity.isDestroyed())) return;

        final Dialog dialog = new Dialog(ctx, android.R.style.Theme_Black_NoTitleBar);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        LinearLayout root = new LinearLayout(ctx);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#121318"));

        // Top Bar matching MovieBox Settings page
        LinearLayout topBar = new LinearLayout(ctx);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);
        topBar.setBackgroundColor(Color.parseColor("#171922"));
        topBar.setPadding(dp(ctx, 12), dp(ctx, 12), dp(ctx, 16), dp(ctx, 12));

        TextView backBtn = new TextView(ctx);
        backBtn.setText("\u2190");
        backBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 20);
        backBtn.setTypeface(Typeface.DEFAULT_BOLD);
        backBtn.setTextColor(Color.WHITE);
        backBtn.setGravity(Gravity.CENTER);
        backBtn.setPadding(dp(ctx, 10), dp(ctx, 4), dp(ctx, 14), dp(ctx, 4));
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });
        topBar.addView(backBtn, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView titleTv = new TextView(ctx);
        titleTv.setText("Advanced Settings");
        titleTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 17);
        titleTv.setTypeface(Typeface.DEFAULT_BOLD);
        titleTv.setTextColor(Color.WHITE);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        topBar.addView(titleTv, titleLp);

        root.addView(topBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        View headerDivider = new View(ctx);
        headerDivider.setBackgroundColor(Color.parseColor("#1FFFFFFF"));
        root.addView(headerDivider, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(ctx, 1)));

        ScrollView scroll = new ScrollView(ctx);
        scroll.setFillViewport(true);
        LinearLayout body = new LinearLayout(ctx);
        body.setOrientation(LinearLayout.VERTICAL);
        int pad = dp(ctx, 16);
        body.setPadding(pad, pad, pad, dp(ctx, 28));
        scroll.addView(body, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f));

        // Section 1: Download Output Path & History Matcher
        TextView sec1Header = new TextView(ctx);
        sec1Header.setText("Download Path & History Matcher");
        sec1Header.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        sec1Header.setTypeface(Typeface.DEFAULT_BOLD);
        sec1Header.setTextColor(Color.parseColor("#9AA0B4"));
        LinearLayout.LayoutParams s1Lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        s1Lp.bottomMargin = dp(ctx, 8);
        body.addView(sec1Header, s1Lp);

        DownloadPathInputView pathView = new DownloadPathInputView(ctx);
        LinearLayout.LayoutParams pvLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        pvLp.bottomMargin = dp(ctx, 8);
        body.addView(pathView, pvLp);

        TextView folderHint = new TextView(ctx);
        folderHint.setText("Subfolders automatically managed inside your output directory:\n"
                + "  • d/ — Downloaded movies & series (.mp4)\n"
                + "  • subtitle/ & subtitle_zip/ — Downloaded subtitles (.srt)\n"
                + "  • synopsis/ — Movie synopses & cast lists (.json)");
        folderHint.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        folderHint.setTextColor(Color.parseColor("#8A92A6"));
        folderHint.setLineSpacing(0f, 1.2f);
        LinearLayout.LayoutParams fhLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        fhLp.bottomMargin = dp(ctx, 18);
        body.addView(folderHint, fhLp);

        // Section 2: Movie Synopses Quick Status Card
        TextView sec2Header = new TextView(ctx);
        sec2Header.setText("Movie Synopses (synopsis/)");
        sec2Header.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        sec2Header.setTypeface(Typeface.DEFAULT_BOLD);
        sec2Header.setTextColor(Color.parseColor("#9AA0B4"));
        LinearLayout.LayoutParams s2Lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        s2Lp.bottomMargin = dp(ctx, 8);
        body.addView(sec2Header, s2Lp);

        LinearLayout synCard = new LinearLayout(ctx);
        synCard.setOrientation(LinearLayout.VERTICAL);
        synCard.setPadding(dp(ctx, 14), dp(ctx, 12), dp(ctx, 14), dp(ctx, 12));
        GradientDrawable synBg = new GradientDrawable();
        synBg.setColor(Color.parseColor("#22242E"));
        synBg.setCornerRadius(dp(ctx, 8));
        synBg.setStroke(dp(ctx, 1), Color.parseColor("#26FFFFFF"));
        synCard.setBackground(synBg);

        final TextView synStatsTv = new TextView(ctx);
        synStatsTv.setText("Checking movie synopses…");
        synStatsTv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12.5f);
        synStatsTv.setTextColor(Color.parseColor("#E6EAF5"));
        synStatsTv.setLineSpacing(0f, 1.2f);
        synCard.addView(synStatsTv, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final TextView openMatcherBtn = new TextView(ctx);
        openMatcherBtn.setText("Open History Matcher & Synopsis Downloader");
        openMatcherBtn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        openMatcherBtn.setTypeface(Typeface.DEFAULT_BOLD);
        openMatcherBtn.setTextColor(Color.parseColor("#6BFFB8"));
        openMatcherBtn.setGravity(Gravity.CENTER);
        openMatcherBtn.setPadding(dp(ctx, 12), dp(ctx, 9), dp(ctx, 12), dp(ctx, 9));
        GradientDrawable omBg = new GradientDrawable();
        omBg.setColor(Color.parseColor("#182B26"));
        omBg.setCornerRadius(dp(ctx, 6));
        omBg.setStroke(dp(ctx, 1), Color.parseColor("#00C88C"));
        openMatcherBtn.setBackground(omBg);
        openMatcherBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DownloadHistoryPortDialog.showBrowser(ctx);
            }
        });
        LinearLayout.LayoutParams omLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        omLp.topMargin = dp(ctx, 10);
        synCard.addView(openMatcherBtn, omLp);

        body.addView(synCard, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final Runnable refreshSynStats = new Runnable() {
            @Override
            public void run() {
                DownloadHistoryManager.loadLocalHistoryAsync(ctx, new DownloadHistoryManager.LocalHistoryListener() {
                    @Override
                    public void onReady(boolean ready) {
                        List<DownloadHistoryManager.HistoryEntry> entries =
                                DownloadHistoryManager.getEntries(ctx);
                        SynopsisManager.SynopsisStats st =
                                SynopsisManager.computeHistoryStats(ctx, entries);
                        String text = "Completion: " + st.percent + "%  •  "
                                + st.downloadedCount + " downloaded  •  "
                                + st.remainingCount + " remaining"
                                + "\nNew movie downloads automatically save <movie_name>.json to synopsis/.";
                        synStatsTv.setText(text);
                    }
                });
            }
        };
        refreshSynStats.run();

        dialog.setContentView(root);
        Window w = dialog.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#121318")));
            w.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            w.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
                    | WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);
        }
        try {
            dialog.show();
        } catch (Throwable t) {
            Toast.makeText(ctx, "Could not open Advanced Settings", Toast.LENGTH_SHORT).show();
        }
    }

    private static Activity findActivity(Context ctx) {
        while (ctx instanceof ContextWrapper) {
            if (ctx instanceof Activity) return (Activity) ctx;
            ctx = ((ContextWrapper) ctx).getBaseContext();
        }
        return null;
    }

    private static int dp(Context ctx, float value) {
        return Math.round(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, value, ctx.getResources().getDisplayMetrics()));
    }
}
