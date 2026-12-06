package hx;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Interactive Search, Picture Gallery & Trailer/Stream Preview Matcher Dialog
 * for the 485 ported download history entries.
 */
public final class DownloadHistoryPortDialog {

    private static final int FILTER_ALL = 0;
    private static final int FILTER_UNIQUE_EXACT = 1;
    private static final int FILTER_NOT_UNIQUE_EXACT = 2;
    private static final int FILTER_NEEDS_REVIEW = 3;
    private static final int FILTER_UNVERIFIED = 4;
    private static final int FILTER_VERIFIED = 5;
    private static final int FILTER_SERIES = 6;
    private static final int FILTER_SAME_NAME = 7;
    private static final int FILTER_PREVIEWS = 8;

    private static volatile Handler mainHandler;
    private static final ExecutorService SEARCH_POOL = Executors.newFixedThreadPool(2);
    private static final ExecutorService IO_POOL = Executors.newFixedThreadPool(2); // explicit saves / choices
    private static final ExecutorService DETAILS_POOL = Executors.newFixedThreadPool(2);
    private static final ExecutorService CATALOG_ACTIONS = Executors.newFixedThreadPool(2);
    private static final ExecutorService IMAGE_POOL = Executors.newFixedThreadPool(4);
    private static final ExecutorService MEDIA_POOL = Executors.newFixedThreadPool(2);
    private static final HistoryMatcherCache<Bitmap> THUMB_CACHE = new HistoryMatcherCache<Bitmap>(48, 600000L);
    private static final HistoryMatcherCache<Bitmap> FULL_IMAGE_CACHE = new HistoryMatcherCache<Bitmap>(2, 180000L);
    private static final HistoryMatcherCache<Boolean> FAILED_IMAGES = new HistoryMatcherCache<Boolean>(64, 15000L);
    private static final ConcurrentHashMap<Integer, Boolean> MATCH_SAVING = new ConcurrentHashMap<Integer, Boolean>();

    private static boolean active(Context ctx, HistoryMatcherRequests.Operation operation) {
        if (operation != null && operation.isCancelled()) return false;
        Activity activity = unwrapActivity(ctx);
        return activity == null || (!activity.isFinishing() && !activity.isDestroyed());
    }

    private static Handler getMainHandler() {
        Handler h = mainHandler;
        if (h == null) {
            h = new Handler(Looper.getMainLooper());
            mainHandler = h;
        }
        return h;
    }

    private DownloadHistoryPortDialog() {}

    public static void showBrowser(Context context) {
        showInternal(context, 1, true);
    }

    public static void showForRank(Context context, int rank) {
        showInternal(context, rank > 0 ? rank : 1, false);
    }

    private static Activity unwrapActivity(Context context) {
        Context c = context;
        while (c instanceof ContextWrapper) {
            if (c instanceof Activity) return (Activity) c;
            c = ((ContextWrapper) c).getBaseContext();
        }
        return null;
    }

    private static void showInternal(Context context, final int initialRank, final boolean startWithDrawerOpen) {
        final Activity activity = unwrapActivity(context);
        final Context dialogCtx = activity != null ? activity : context;
        if (dialogCtx == null) return;

        DownloadHistoryManager.recordActivityContext(dialogCtx);
        // Build/show the dialog before disk I/O. Local history is independent of catalog/Room work.
        final List<DownloadHistoryManager.HistoryEntry> allEntries =
                new ArrayList<DownloadHistoryManager.HistoryEntry>();

        final boolean[] closed = new boolean[]{false};
        final DownloadHistoryManager.ExactScanJob[] exactJob = new DownloadHistoryManager.ExactScanJob[1];
        final Dialog dialog = new Dialog(dialogCtx);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        LinearLayout root = new LinearLayout(dialogCtx);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#121318"));
        root.setPadding(dp(dialogCtx, 12), dp(dialogCtx, 10), dp(dialogCtx, 12), dp(dialogCtx, 10));

        // --- 1. TOP HEADER BAR ---
        LinearLayout topBar = new LinearLayout(dialogCtx);
        topBar.setOrientation(LinearLayout.HORIZONTAL);
        topBar.setGravity(Gravity.CENTER_VERTICAL);

        final TextView tvHeaderTitle = new TextView(dialogCtx);
        tvHeaderTitle.setText("History Matcher (485)");
        tvHeaderTitle.setTextColor(Color.WHITE);
        tvHeaderTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
        tvHeaderTitle.setTypeface(Typeface.DEFAULT_BOLD);
        LinearLayout.LayoutParams titleLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        topBar.addView(tvHeaderTitle, titleLp);

        final TextView btnToggleBrowser = createPillButton(dialogCtx,
                startWithDrawerOpen ? "Hide List ▲" : "Browse 485 ▼", "#2A2D3A", "#FFFFFF");
        LinearLayout.LayoutParams toggleLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 30));
        toggleLp.rightMargin = dp(dialogCtx, 6);
        topBar.addView(btnToggleBrowser, toggleLp);

        TextView btnReseed = createPillButton(dialogCtx, "Restore 485", "#1E3A2F", "#6BFFB8");
        LinearLayout.LayoutParams reseedLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 30));
        reseedLp.rightMargin = dp(dialogCtx, 6);

        TextView btnClose = createPillButton(dialogCtx, "✕", "#2A2D3A", "#FF8A8A");
        LinearLayout.LayoutParams closeLp = new LinearLayout.LayoutParams(
                dp(dialogCtx, 32), dp(dialogCtx, 30));
        topBar.addView(btnClose, closeLp);

        root.addView(topBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // The toolbar is the only fixed region. History, controls, player and candidates share
        // one continuous viewport, so neither a short screen nor the keyboard hides the results.
        final boolean[] scrollTouching = new boolean[1];
        final long[] lastScrollMotion = new long[1];
        final ScrollView mainScroll = new ScrollView(dialogCtx) {
            @Override public boolean dispatchTouchEvent(android.view.MotionEvent event) {
                int action = event.getActionMasked();
                if (action == android.view.MotionEvent.ACTION_DOWN || action == android.view.MotionEvent.ACTION_MOVE)
                    scrollTouching[0] = true;
                else if (action == android.view.MotionEvent.ACTION_UP || action == android.view.MotionEvent.ACTION_CANCEL)
                    scrollTouching[0] = false;
                return super.dispatchTouchEvent(event);
            }
            @Override protected void onScrollChanged(int x, int y, int oldX, int oldY) {
                super.onScrollChanged(x, y, oldX, oldY);
                lastScrollMotion[0] = android.os.SystemClock.uptimeMillis();
            }
        };
        mainScroll.setFillViewport(true);
        mainScroll.setClipToPadding(false);
        final LinearLayout content = new LinearLayout(dialogCtx);
        content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(0, 0, 0, dp(dialogCtx, 24));
        content.setFocusableInTouchMode(true);
        mainScroll.addView(content, new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(mainScroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f));

        HorizontalScrollView actionsScroll = new HorizontalScrollView(dialogCtx);
        actionsScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout exactActions = new LinearLayout(dialogCtx);
        exactActions.setOrientation(LinearLayout.HORIZONTAL);
        final TextView btnCheckExact = createPillButton(dialogCtx, "Check exact matches", "#273344", "#B8DBFF");
        final TextView btnVerifyExact = createPillButton(dialogCtx, "Verify unique exact", "#1E3A2F", "#6BFFB8");
        LinearLayout.LayoutParams exactLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 34));
        exactLp.setMargins(0, dp(dialogCtx, 6), dp(dialogCtx, 6), 0);
        exactActions.addView(btnCheckExact, exactLp);
        exactActions.addView(btnVerifyExact, new LinearLayout.LayoutParams(exactLp));
        exactActions.addView(btnReseed, reseedLp);
        actionsScroll.addView(exactActions);
        content.addView(actionsScroll);
        final TextView tvExactProgress = new TextView(dialogCtx);
        tvExactProgress.setText("Check names to separate unique exact matches from items needing review.");
        tvExactProgress.setTextColor(Color.parseColor("#ADB9CB"));
        tvExactProgress.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tvExactProgress.setPadding(0, dp(dialogCtx, 4), 0, 0);
        content.addView(tvExactProgress);

        // --- 2. COLLAPSIBLE 485-ENTRY BROWSER DRAWER ---
        final LinearLayout browserDrawer = new LinearLayout(dialogCtx);
        browserDrawer.setOrientation(LinearLayout.VERTICAL);
        browserDrawer.setBackground(roundRect("#1A1C24", dp(dialogCtx, 8), "#2C3040"));
        browserDrawer.setPadding(dp(dialogCtx, 8), dp(dialogCtx, 8), dp(dialogCtx, 8), dp(dialogCtx, 8));
        browserDrawer.setVisibility(startWithDrawerOpen ? View.VISIBLE : View.GONE);
        LinearLayout.LayoutParams drawerLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        drawerLp.topMargin = dp(dialogCtx, 8);

        final EditText etFilterHistory = new EditText(dialogCtx);
        etFilterHistory.setHint("Filter 485 items by name or #rank (e.g. Mean Girls, Superman, #84)...");
        etFilterHistory.setHintTextColor(Color.parseColor("#77888898"));
        etFilterHistory.setTextColor(Color.WHITE);
        etFilterHistory.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        etFilterHistory.setSingleLine(true);
        etFilterHistory.setBackground(roundRect("#101218", dp(dialogCtx, 6), "#33384A"));
        etFilterHistory.setPadding(dp(dialogCtx, 10), dp(dialogCtx, 6), dp(dialogCtx, 10), dp(dialogCtx, 6));
        browserDrawer.addView(etFilterHistory, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(dialogCtx, 34)));

        HorizontalScrollView chipScroll = new HorizontalScrollView(dialogCtx);
        chipScroll.setHorizontalScrollBarEnabled(false);
        LinearLayout chipRow = new LinearLayout(dialogCtx);
        chipRow.setOrientation(LinearLayout.HORIZONTAL);
        chipRow.setPadding(0, dp(dialogCtx, 6), 0, dp(dialogCtx, 6));

        final int[] activeFilterMode = new int[]{FILTER_ALL};
        final String[] filterLabels = new String[]{
                "All (485)",
                "Unique exact",
                "Not unique exact",
                "Unverified · needs review",
                "Unverified",
                "Verified ✓",
                "TV Series",
                "Same Name / Multi",
                "Previews (<65MB)"
        };
        final TextView[] filterChips = new TextView[filterLabels.length];
        for (int i = 0; i < filterLabels.length; i++) {
            final int mode = i;
            TextView chip = createPillButton(dialogCtx, filterLabels[i],
                    i == 0 ? "#00C88C" : "#252836", i == 0 ? "#000000" : "#D0D4E0");
            LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 26));
            cp.rightMargin = dp(dialogCtx, 6);
            chipRow.addView(chip, cp);
            filterChips[i] = chip;
        }
        chipScroll.addView(chipRow);
        browserDrawer.addView(chipScroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final LinearLayout historyListContainer = new LinearLayout(dialogCtx);
        historyListContainer.setOrientation(LinearLayout.VERTICAL);
        browserDrawer.addView(historyListContainer, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        content.addView(browserDrawer, drawerLp);

        // --- 2b. MOVIE SYNOPSIS BATCH BAR (%, DOWNLOADED, REMAINING + DOWNLOAD REMAINING) ---
        LinearLayout synopsisBar = new LinearLayout(dialogCtx);
        synopsisBar.setOrientation(LinearLayout.HORIZONTAL);
        synopsisBar.setGravity(Gravity.CENTER_VERTICAL);
        synopsisBar.setBackground(roundRect("#17202C", dp(dialogCtx, 8), "#2B435E"));
        synopsisBar.setPadding(dp(dialogCtx, 10), dp(dialogCtx, 7), dp(dialogCtx, 10), dp(dialogCtx, 7));
        LinearLayout.LayoutParams synBarLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        synBarLp.topMargin = dp(dialogCtx, 8);

        final TextView tvSynopsisStats = new TextView(dialogCtx);
        tvSynopsisStats.setText("Movie Synopses: —% · 0 downloaded · 0 remaining");
        tvSynopsisStats.setTextColor(Color.parseColor("#CFE6FF"));
        tvSynopsisStats.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        LinearLayout.LayoutParams synStatsLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        synStatsLp.rightMargin = dp(dialogCtx, 8);
        synopsisBar.addView(tvSynopsisStats, synStatsLp);

        final TextView btnDownloadRemainingSynopses = createPillButton(
                dialogCtx, "Download Remaining", "#1E4D78", "#8AD2FF");
        synopsisBar.addView(btnDownloadRemainingSynopses, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28)));

        content.addView(synopsisBar, synBarLp);

        // --- 3. SELECTED HISTORY ENTRY CARD + PREV/NEXT NAVIGATION ---
        LinearLayout entryCard = new LinearLayout(dialogCtx);
        entryCard.setOrientation(LinearLayout.VERTICAL);
        entryCard.setBackground(roundRect("#1B1E28", dp(dialogCtx, 8), "#32374A"));
        entryCard.setPadding(dp(dialogCtx, 10), dp(dialogCtx, 8), dp(dialogCtx, 10), dp(dialogCtx, 8));
        LinearLayout.LayoutParams entryCardLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        entryCardLp.topMargin = dp(dialogCtx, 8);

        LinearLayout navRow = new LinearLayout(dialogCtx);
        navRow.setOrientation(LinearLayout.HORIZONTAL);
        navRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView btnPrevRank = createPillButton(dialogCtx, "◀ Prev", "#272B3A", "#FFFFFF");
        navRow.addView(btnPrevRank, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28)));

        final TextView tvEntryRankTitle = new TextView(dialogCtx);
        tvEntryRankTitle.setTextColor(Color.parseColor("#6BFFB8"));
        tvEntryRankTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        tvEntryRankTitle.setTypeface(Typeface.DEFAULT_BOLD);
        tvEntryRankTitle.setGravity(Gravity.CENTER);
        tvEntryRankTitle.setPadding(dp(dialogCtx, 8), 0, dp(dialogCtx, 8), 0);
        navRow.addView(tvEntryRankTitle, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        TextView btnNextRank = createPillButton(dialogCtx, "Next ▶", "#272B3A", "#FFFFFF");
        navRow.addView(btnNextRank, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28)));

        entryCard.addView(navRow, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final TextView tvEntryMeta = new TextView(dialogCtx);
        tvEntryMeta.setTextColor(Color.parseColor("#D0D4E0"));
        tvEntryMeta.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvEntryMeta.setPadding(0, dp(dialogCtx, 4), 0, dp(dialogCtx, 2));
        entryCard.addView(tvEntryMeta);

        LinearLayout statusRow = new LinearLayout(dialogCtx);
        statusRow.setOrientation(LinearLayout.HORIZONTAL);
        statusRow.setGravity(Gravity.CENTER_VERTICAL);

        final TextView tvEntryMatchStatus = new TextView(dialogCtx);
        tvEntryMatchStatus.setTextColor(Color.parseColor("#FFD166"));
        tvEntryMatchStatus.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        statusRow.addView(tvEntryMatchStatus, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        final TextView btnEntrySynopsis = createPillButton(dialogCtx, "Download Synopsis", "#1E3A56", "#8AD2FF");
        btnEntrySynopsis.setVisibility(View.GONE);
        LinearLayout.LayoutParams entrySynLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 24));
        entrySynLp.rightMargin = dp(dialogCtx, 6);
        statusRow.addView(btnEntrySynopsis, entrySynLp);

        final TextView btnEntryFixMatch = createPillButton(dialogCtx, "Fix Match", "#3A2E16", "#FFD166");
        btnEntryFixMatch.setVisibility(View.GONE);
        LinearLayout.LayoutParams fixLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 24));
        fixLp.rightMargin = dp(dialogCtx, 6);
        statusRow.addView(btnEntryFixMatch, fixLp);

        TextView btnMarkRemoved = createPillButton(dialogCtx, "Mark Removed", "#3A2226", "#FF9E9E");
        statusRow.addView(btnMarkRemoved, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 24)));

        entryCard.addView(statusRow, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        content.addView(entryCard, entryCardLp);

        // --- 4. EXACT NAME SEARCH BAR ---
        LinearLayout searchBar = new LinearLayout(dialogCtx);
        searchBar.setOrientation(LinearLayout.HORIZONTAL);
        searchBar.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams searchBarLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        searchBarLp.topMargin = dp(dialogCtx, 8);

        final EditText etSearchCatalog = new EditText(dialogCtx);
        etSearchCatalog.setHint("Exact movie/series name to search...");
        etSearchCatalog.setHintTextColor(Color.parseColor("#77888898"));
        etSearchCatalog.setTextColor(Color.WHITE);
        etSearchCatalog.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        etSearchCatalog.setSingleLine(true);
        etSearchCatalog.setBackground(roundRect("#1B1E28", dp(dialogCtx, 6), "#3A4058"));
        etSearchCatalog.setPadding(dp(dialogCtx, 10), dp(dialogCtx, 6), dp(dialogCtx, 10), dp(dialogCtx, 6));
        LinearLayout.LayoutParams searchInputLp = new LinearLayout.LayoutParams(
                0, dp(dialogCtx, 36), 1.0f);
        searchInputLp.rightMargin = dp(dialogCtx, 6);
        searchBar.addView(etSearchCatalog, searchInputLp);

        TextView btnSearchCatalog = createPillButton(dialogCtx, "Search Exact", "#00C88C", "#000000");
        searchBar.addView(btnSearchCatalog, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 36)));

        content.addView(searchBar, searchBarLp);

        // --- 5. BUILT-IN TRAILER & STREAM PREVIEW VIDEO PLAYER ---
        final LinearLayout videoPlayerBox = new LinearLayout(dialogCtx);
        videoPlayerBox.setOrientation(LinearLayout.VERTICAL);
        videoPlayerBox.setBackground(roundRect("#0B0C10", dp(dialogCtx, 8), "#00C88C"));
        videoPlayerBox.setPadding(dp(dialogCtx, 8), dp(dialogCtx, 6), dp(dialogCtx, 8), dp(dialogCtx, 8));
        videoPlayerBox.setVisibility(View.GONE);
        LinearLayout.LayoutParams playerBoxLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        playerBoxLp.topMargin = dp(dialogCtx, 8);

        LinearLayout playerHeader = new LinearLayout(dialogCtx);
        playerHeader.setOrientation(LinearLayout.HORIZONTAL);
        playerHeader.setGravity(Gravity.CENTER_VERTICAL);

        final TextView tvPlayerStatus = new TextView(dialogCtx);
        tvPlayerStatus.setTextColor(Color.parseColor("#6BFFB8"));
        tvPlayerStatus.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvPlayerStatus.setTypeface(Typeface.DEFAULT_BOLD);
        playerHeader.addView(tvPlayerStatus, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        TextView btnClosePlayer = createPillButton(dialogCtx, "Stop Player ✕", "#2A2D3A", "#FF8A8A");
        playerHeader.addView(btnClosePlayer, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 24)));
        videoPlayerBox.addView(playerHeader);

        FrameLayout videoFrame = new FrameLayout(dialogCtx);
        videoFrame.setBackgroundColor(Color.BLACK);
        LinearLayout.LayoutParams vfLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(dialogCtx, 195));
        vfLp.topMargin = dp(dialogCtx, 4);

        final VideoView videoView = new VideoView(dialogCtx);
        FrameLayout.LayoutParams vvLp = new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT, Gravity.CENTER);
        videoFrame.addView(videoView, vvLp);
        videoPlayerBox.addView(videoFrame, vfLp);

        LinearLayout playerControls = new LinearLayout(dialogCtx);
        playerControls.setOrientation(LinearLayout.HORIZONTAL);
        playerControls.setGravity(Gravity.CENTER_VERTICAL);
        playerControls.setPadding(0, dp(dialogCtx, 6), 0, 0);

        final TextView btnPlayPause = createPillButton(dialogCtx, "Pause", "#272B3A", "#FFFFFF");
        playerControls.addView(btnPlayPause, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28)));

        TextView btnRew = createPillButton(dialogCtx, "-15s", "#272B3A", "#D0D4E0");
        LinearLayout.LayoutParams rewLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28));
        rewLp.leftMargin = dp(dialogCtx, 6);
        playerControls.addView(btnRew, rewLp);

        TextView btnFf = createPillButton(dialogCtx, "+30s", "#272B3A", "#D0D4E0");
        LinearLayout.LayoutParams ffLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28));
        ffLp.leftMargin = dp(dialogCtx, 6);
        playerControls.addView(btnFf, ffLp);

        final SeekBar seekBar = new SeekBar(dialogCtx);
        LinearLayout.LayoutParams sbLp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        sbLp.leftMargin = dp(dialogCtx, 6);
        playerControls.addView(seekBar, sbLp);

        final TextView tvTimePos = new TextView(dialogCtx);
        tvTimePos.setTextColor(Color.parseColor("#B0B4C0"));
        tvTimePos.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tvTimePos.setText("0:00");
        playerControls.addView(tvTimePos);

        videoPlayerBox.addView(playerControls);
        content.addView(videoPlayerBox, playerBoxLp);

        // --- 6. CANDIDATE RESULTS SCROLL AREA ---
        final TextView tvResultsHeader = new TextView(dialogCtx);
        tvResultsHeader.setTextColor(Color.parseColor("#A0A6B8"));
        tvResultsHeader.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        tvResultsHeader.setPadding(0, dp(dialogCtx, 6), 0, dp(dialogCtx, 4));
        content.addView(tvResultsHeader);

        final LinearLayout candidatesContainer = new LinearLayout(dialogCtx);
        candidatesContainer.setOrientation(LinearLayout.VERTICAL);
        content.addView(candidatesContainer, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        // --- STATE & CALLBACKS ---
        final int[] currentRank = new int[]{Math.max(1, initialRank)};
        final java.util.concurrent.atomic.AtomicInteger searchSeq = new java.util.concurrent.atomic.AtomicInteger();
        final HistoryMatcherRequests.Operation[] searchOperation = new HistoryMatcherRequests.Operation[1];
        final boolean[] refreshNextSearch = new boolean[1];
        final int[] historyLimit = new int[]{80};
        final String[] historyFilterKey = new String[]{""};
        final boolean[] playerTracking = new boolean[]{false};

        final Runnable updateSeekLoop = new Runnable() {
            @Override
            public void run() {
                if (!playerTracking[0]) return;
                try {
                    if (videoView.isPlaying()) {
                        int pos = videoView.getCurrentPosition();
                        int dur = videoView.getDuration();
                        if (dur > 0) {
                            seekBar.setMax(dur);
                            seekBar.setProgress(pos);
                            tvTimePos.setText(formatMs(pos) + "/" + formatMs(dur));
                        }
                    }
                } catch (Throwable ignored) {}
                getMainHandler().postDelayed(this, 500L);
            }
        };

        final Runnable stopVideoPlayer = new Runnable() {
            @Override
            public void run() {
                playerTracking[0] = false;
                try {
                    videoView.stopPlayback();
                } catch (Throwable ignored) {}
                videoPlayerBox.setVisibility(View.GONE);
            }
        };

        btnClosePlayer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopVideoPlayer.run();
            }
        });

        btnPlayPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (videoView.isPlaying()) {
                        videoView.pause();
                        btnPlayPause.setText("Play");
                    } else {
                        videoView.start();
                        btnPlayPause.setText("Pause");
                    }
                } catch (Throwable ignored) {}
            }
        });

        btnRew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    int pos = Math.max(0, videoView.getCurrentPosition() - 15000);
                    videoView.seekTo(pos);
                } catch (Throwable ignored) {}
            }
        });

        btnFf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    int dur = videoView.getDuration();
                    int pos = videoView.getCurrentPosition() + 30000;
                    if (dur > 0) pos = Math.min(dur - 1000, pos);
                    videoView.seekTo(Math.max(0, pos));
                } catch (Throwable ignored) {}
            }
        });

        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar sb, int progress, boolean fromUser) {
                if (fromUser) {
                    try {
                        videoView.seekTo(progress);
                        tvTimePos.setText(formatMs(progress));
                    } catch (Throwable ignored) {}
                }
            }

            @Override
            public void onStartTrackingTouch(SeekBar sb) {}

            @Override
            public void onStopTrackingTouch(SeekBar sb) {}
        });

        final Runnable[] refreshEntryHeaderRef = new Runnable[1];
        final Runnable[] runCatalogSearchRef = new Runnable[1];
        final Runnable[] rebuildHistoryDrawerListRef = new Runnable[1];
        final Runnable[] afterVerificationRef = new Runnable[1];
        final SynopsisManager.BatchHandle[] synopsisBatchHandle = new SynopsisManager.BatchHandle[1];
        final Runnable[] refreshSynopsisSummaryRef = new Runnable[1];

        refreshSynopsisSummaryRef[0] = new Runnable() {
            @Override
            public void run() {
                if (closed[0] || allEntries.isEmpty()) return;
                SynopsisManager.SynopsisStats st = SynopsisManager.computeHistoryStats(dialogCtx, allEntries);
                String summary = "Movie Synopses: " + st.percent + "% · "
                        + st.downloadedCount + " downloaded · "
                        + st.remainingCount + " remaining";
                if (st.unmatchedMovies > 0) {
                    summary += " (" + st.unmatchedMovies + " unmatched)";
                }
                setTextIfChanged(tvSynopsisStats, summary);
                if (synopsisBatchHandle[0] != null && !synopsisBatchHandle[0].isCancelled()) {
                    setTextIfChanged(btnDownloadRemainingSynopses, "Stop (" + st.remainingCount + ")");
                    btnDownloadRemainingSynopses.setBackground(roundRect("#4A2328", dp(dialogCtx, 14), "#FF8A8A"));
                    btnDownloadRemainingSynopses.setTextColor(Color.parseColor("#FFB4B4"));
                    btnDownloadRemainingSynopses.setEnabled(true);
                } else if (st.remainingCount <= 0 && st.matchedMovies > 0) {
                    setTextIfChanged(btnDownloadRemainingSynopses, "All Downloaded ✓");
                    btnDownloadRemainingSynopses.setBackground(roundRect("#183329", dp(dialogCtx, 14), "#00C88C"));
                    btnDownloadRemainingSynopses.setTextColor(Color.parseColor("#6BFFB8"));
                    btnDownloadRemainingSynopses.setEnabled(false);
                } else {
                    setTextIfChanged(btnDownloadRemainingSynopses, "Download Remaining (" + st.remainingCount + ")");
                    btnDownloadRemainingSynopses.setBackground(roundRect("#1E4D78", dp(dialogCtx, 14), "#4BA3E3"));
                    btnDownloadRemainingSynopses.setTextColor(Color.parseColor("#8AD2FF"));
                    btnDownloadRemainingSynopses.setEnabled(st.remainingCount > 0);
                }
            }
        };

        refreshEntryHeaderRef[0] = new Runnable() {
            @Override
            public void run() {
                DownloadHistoryManager.HistoryEntry entry =
                        DownloadHistoryManager.getEntryByRank(currentRank[0]);
                if (entry == null) return;
                DownloadHistoryManager.MatchRecord match =
                        DownloadHistoryManager.getMatchRecord(entry.rank);

                setTextIfChanged(tvHeaderTitle, "History Matcher (#" + entry.rank + " / " + allEntries.size() + ")");
                setTextIfChanged(tvEntryRankTitle, "#" + entry.rank + " · " + entry.uiTitle);

                StringBuilder meta = new StringBuilder();
                meta.append("Exact Name: ").append(entry.cleanTitle);
                if (!entry.disambiguationNote.isEmpty()) {
                    meta.append("  (").append(entry.disambiguationNote).append(")");
                }
                meta.append("\nType: ").append(entry.type);
                if (entry.resolution > 0) meta.append(" · ").append(entry.resolution).append("P");
                if (entry.episodes > 1) meta.append(" · ").append(entry.episodes).append(" EPs");
                meta.append(" · Original size: ").append(entry.sizeText);
                meta.append(" · Watch: ").append(entry.watchStatus);
                if (entry.isPreviewCandidate) {
                    meta.append(" · [SMALL SIZE / POSSIBLE PREVIEW]");
                } else if (entry.isDuplicateName) {
                    meta.append(" · [SAME-NAME / MULTI-ENTRY]");
                }
                if (match != null && match.matchedSubjectType == 1 && match.selectedMovieResolution > 0) {
                    meta.append(" · Selected quality: ").append(match.selectedMovieResolution).append("P");
                }
                if (match != null && !match.nativeResources.isEmpty()) {
                    meta.append("\nCatalog selection: ").append(match.nativeResources.size()).append(" file(s) · ")
                            .append(DownloadHistoryManager.formatBytes(HistoryResources.totalSize(match.nativeResources)));
                    if (match.matchedSubjectType == 2) meta.append(match.nativeSyncComplete
                            ? " · Highest available quality per episode" : " · Checking highest qualities…");
                }
                setTextIfChanged(tvEntryMeta, meta.toString());

                boolean trailerOnly = match != null
                        && match.catalogCapability == CatalogSubjectCapability.NO_RESOURCES;
                btnEntryFixMatch.setVisibility(trailerOnly ? View.VISIBLE : View.GONE);
                if (match != null && match.markedRemoved) {
                    setTextIfChanged(tvEntryMatchStatus, "Status: Marked as Removed from Catalog (Offline History Preserved)");
                    tvEntryMatchStatus.setTextColor(Color.parseColor("#FF9E9E"));
                } else if (trailerOnly) {
                    String alt = match.catalogAlternateTitle == null ? "" : match.catalogAlternateTitle.trim();
                    StringBuilder sb = new StringBuilder("⚠ Catalog entry has a trailer but no files — 0 B is expected");
                    if (!alt.isEmpty()) sb.append("\n\"").append(alt).append("\" has the same title and the real episodes");
                    sb.append("\nTap \"Fix Match\" to re-link; nothing on disk is deleted.");
                    setTextIfChanged(tvEntryMatchStatus, sb.toString());
                    tvEntryMatchStatus.setTextColor(Color.parseColor("#FFD166"));
                } else if (match != null && !match.subjectId.isEmpty() && !match.subjectId.startsWith("ported_")) {
                    String prefix = match.userConfirmed
                            ? (match.autoVerified ? "✓ Exact-name verified: " : "✓ User Verified: ") : "Auto-Matched: ";
                    String yr = FileNameHelper.extractYear(match.releaseDate);
                    String cleanSid = CloudFrontPlayInfoClient.stripRankSuffix(match.subjectId);
                    List<Integer> mergedRanks = DownloadHistoryManager.getMergedRanksForSubjectId(cleanSid);
                    StringBuilder statusSb = new StringBuilder();
                    statusSb.append(prefix).append(match.matchedTitle);
                    if (yr != null) statusSb.append(" (").append(yr).append(")");
                    statusSb.append(" [ID: ").append(cleanSid).append("]");
                    if (match.selectedEpisodesSpec != null && !match.selectedEpisodesSpec.isEmpty()) {
                        String epDesc = DownloadHistoryManager.describeSelectedEpisodes(match.selectedEpisodesSpec);
                        if (!epDesc.isEmpty()) {
                            statusSb.append(" · ").append(epDesc);
                        }
                    }
                    if (mergedRanks.size() > 1) {
                        statusSb.append(" · Merged Ranks: ").append(mergedRanks.toString());
                    } else if (match.candidateCount > 1) {
                        statusSb.append(" · ").append(match.candidateCount).append(" candidates");
                    }
                    if (match.exactMatchCount >= 0) {
                        statusSb.append("\nExact title hits: ").append(match.exactMatchCount)
                                .append(match.exactMatchComplete ? " (checked)" : " (search incomplete)");
                    }
                    if (match.userConfirmed) statusSb.append("\n").append(match.nativeSyncMessage);
                    setTextIfChanged(tvEntryMatchStatus, statusSb.toString());
                    tvEntryMatchStatus.setTextColor(match.userConfirmed
                            ? Color.parseColor("#6BFFB8")
                            : Color.parseColor("#FFD166"));
                } else {
                    setTextIfChanged(tvEntryMatchStatus, "Status: Unmatched — Select the right movie/series below");
                    tvEntryMatchStatus.setTextColor(Color.parseColor("#FFB46B"));
                }

                if (SynopsisManager.isMovieEntry(entry, match)) {
                    btnEntrySynopsis.setVisibility(View.VISIBLE);
                    if (SynopsisManager.isMatchedMovieEntry(entry, match)) {
                        java.io.File existingSyn = SynopsisManager.getExistingMovieSynopsisFile(dialogCtx, entry, match);
                        btnEntrySynopsis.setEnabled(true);
                        btnEntrySynopsis.setAlpha(1.0f);
                        if (existingSyn != null) {
                            setTextIfChanged(btnEntrySynopsis, "✓ Synopsis JSON");
                            btnEntrySynopsis.setBackground(roundRect("#183329", dp(dialogCtx, 12), "#00C88C"));
                            btnEntrySynopsis.setTextColor(Color.parseColor("#6BFFB8"));
                        } else {
                            setTextIfChanged(btnEntrySynopsis, "Download Synopsis");
                            btnEntrySynopsis.setBackground(roundRect("#1E3A56", dp(dialogCtx, 12), "#4BA3E3"));
                            btnEntrySynopsis.setTextColor(Color.parseColor("#8AD2FF"));
                        }
                    } else {
                        setTextIfChanged(btnEntrySynopsis, "Synopsis (Match First)");
                        btnEntrySynopsis.setBackground(roundRect("#252834", dp(dialogCtx, 12), "#3A3F52"));
                        btnEntrySynopsis.setTextColor(Color.parseColor("#8890A4"));
                        btnEntrySynopsis.setEnabled(false);
                        btnEntrySynopsis.setAlpha(0.75f);
                    }
                } else {
                    btnEntrySynopsis.setVisibility(View.GONE);
                }
                if (refreshSynopsisSummaryRef[0] != null) {
                    refreshSynopsisSummaryRef[0].run();
                }
            }
        };

        final boolean[] suppressAutoSearch = new boolean[]{false};
        final Runnable debouncedSearchRunnable = new Runnable() {
            @Override
            public void run() {
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    browserDrawer.setVisibility(View.GONE);
                    btnToggleBrowser.setText("Browse 485 ▼");
                }
                if (runCatalogSearchRef[0] != null) {
                    runCatalogSearchRef[0].run();
                }
            }
        };

        runCatalogSearchRef[0] = new Runnable() {
            @Override public void run() {
                getMainHandler().removeCallbacks(debouncedSearchRunnable);
                if (closed[0]) return;
                final DownloadHistoryManager.HistoryEntry entry = DownloadHistoryManager.getEntryByRank(currentRank[0]);
                final String query = etSearchCatalog.getText().toString().trim();
                if (entry == null || query.isEmpty()) return;
                if (searchOperation[0] != null) searchOperation[0].cancel();
                final HistoryMatcherRequests.Operation operation = new HistoryMatcherRequests.Operation();
                searchOperation[0] = operation;
                final int mySeq = searchSeq.incrementAndGet();
                final boolean refresh = refreshNextSearch[0]; refreshNextSearch[0] = false;
                tvResultsHeader.setText("Searching MovieBox catalog for \"" + query + "\"…");
                candidatesContainer.removeAllViews();
                ProgressBar spinner = new ProgressBar(dialogCtx);
                LinearLayout.LayoutParams spLp = new LinearLayout.LayoutParams(dp(dialogCtx, 36), dp(dialogCtx, 36));
                spLp.gravity = Gravity.CENTER_HORIZONTAL; spLp.topMargin = dp(dialogCtx, 20);
                candidatesContainer.addView(spinner, spLp);
                SEARCH_POOL.execute(new Runnable() {
                    @Override public void run() {
                        if (operation.isCancelled()) return;
                        String fallback = query.equalsIgnoreCase(entry.cleanTitle) ? entry.altSearchTitle : "";
                        final HistoryMatcherCatalog.SearchResult result = HistoryMatcherCatalog.search(
                                query, 0, entry.getSubjectType(), fallback, operation, refresh);
                        if (operation.isCancelled()) return;
                        getMainHandler().post(new Runnable() {
                            @Override public void run() {
                                if (operation.isCancelled() || closed[0] || searchSeq.get() != mySeq) return;
                                candidatesContainer.removeAllViews();
                                final List<DownloadHistoryManager.CandidateSubject> candidates = result.candidates;
                                if (candidates.isEmpty()) {
                                    tvResultsHeader.setText(result.validResponse ? "No catalog matches found for \"" + query + "\". Try another title."
                                            : result.message);
                                    return;
                                }
                                tvResultsHeader.setText("Found " + candidates.size() + " candidate(s) for \"" + query + "\""
                                        + (result.cached ? " · cached" : "")
                                        + (result.message.isEmpty() ? "" : " · " + result.message) + " — Compare and select:");
                                DownloadHistoryManager.MatchRecord current = DownloadHistoryManager.getMatchRecord(entry.rank);
                                final String activeSid = current == null ? "" : current.subjectId;
                                final Runnable onVerified = new Runnable() {
                                    @Override public void run() {
                                        // A completed save must not take over a later query, entry or closed dialog.
                                        if (closed[0] || operation.isCancelled() || searchSeq.get() != mySeq
                                                || currentRank[0] != entry.rank) return;
                                        afterVerificationRef[0].run();
                                    }
                                };
                                final int[] shown = new int[]{0};
                                final TextView more = createPillButton(dialogCtx, "More results", "#273344", "#B8DBFF");
                                final Runnable append = new Runnable() {
                                    @Override public void run() {
                                        if (operation.isCancelled()) return;
                                        candidatesContainer.removeView(more);
                                        int start = shown[0], end = Math.min(candidates.size(), start + 8);
                                        for (int i = start; i < end; i++) {
                                            DownloadHistoryManager.CandidateSubject cand = candidates.get(i);
                                            candidatesContainer.addView(buildCandidateCard(dialogCtx, entry, cand, candidates.size(),
                                                    activeSid.equals(cand.subjectId), videoPlayerBox, tvPlayerStatus, videoView,
                                                    btnPlayPause, playerTracking, updateSeekLoop, onVerified, operation, i < start + 2));
                                        }
                                        shown[0] = end;
                                        if (end < candidates.size()) {
                                            more.setText("Show more matches (" + end + "/" + candidates.size() + ")");
                                            candidatesContainer.addView(more);
                                        }
                                    }
                                };
                                more.setOnClickListener(new View.OnClickListener() {
                                    @Override public void onClick(View view) { append.run(); }
                                });
                                append.run();
                            }
                        });
                    }
                });
            }
        };

        etSearchCatalog.setImeOptions(android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH);
        etSearchCatalog.setOnEditorActionListener(new TextView.OnEditorActionListener() {
            @Override
            public boolean onEditorAction(TextView v, int actionId, android.view.KeyEvent event) {
                if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEARCH
                        || actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE
                        || (event != null && event.getKeyCode() == android.view.KeyEvent.KEYCODE_ENTER
                                && event.getAction() == android.view.KeyEvent.ACTION_DOWN)) {
                    if (browserDrawer.getVisibility() == View.VISIBLE) {
                        browserDrawer.setVisibility(View.GONE);
                        btnToggleBrowser.setText("Browse 485 ▼");
                    }
                    runCatalogSearchRef[0].run();
                    return true;
                }
                return false;
            }
        });
        etSearchCatalog.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (suppressAutoSearch[0]) return;
                searchSeq.incrementAndGet();
                if (searchOperation[0] != null) searchOperation[0].cancel();
                getMainHandler().removeCallbacks(debouncedSearchRunnable);
                candidatesContainer.removeAllViews();
                tvResultsHeader.setText(s != null && s.toString().trim().length() >= 2 ? "Waiting for search…" : "Enter a movie or series title.");
                if (s != null && s.toString().trim().length() >= 2) {
                    getMainHandler().postDelayed(debouncedSearchRunnable, 300L);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        final Runnable selectRankAction = new Runnable() {
            @Override
            public void run() {
                stopVideoPlayer.run();
                refreshEntryHeaderRef[0].run();
                DownloadHistoryManager.HistoryEntry entry =
                        DownloadHistoryManager.getEntryByRank(currentRank[0]);
                if (entry != null) {
                    suppressAutoSearch[0] = true;
                    try {
                        etSearchCatalog.setText(entry.cleanTitle);
                        etSearchCatalog.setSelection(entry.cleanTitle.length());
                    } finally {
                        suppressAutoSearch[0] = false;
                    }
                    runCatalogSearchRef[0].run();
                }
            }
        };

        final Runnable refreshFilterCounts = new Runnable() {
            @Override public void run() {
                int[] counts = new int[filterLabels.length];
                for (DownloadHistoryManager.HistoryEntry e : allEntries) {
                    DownloadHistoryManager.MatchRecord m = DownloadHistoryManager.getMatchRecord(e.rank);
                    for (int modeIndex = 0; modeIndex < counts.length; modeIndex++) {
                        if (matchesHistoryFilter(e, m, modeIndex)) counts[modeIndex]++;
                    }
                }
                for (int chipIndex = 0; chipIndex < filterChips.length; chipIndex++) {
                    String label = filterLabels[chipIndex].replace(" (485)", "");
                    filterChips[chipIndex].setText(label + " (" + counts[chipIndex] + ")");
                }
            }
        };

        rebuildHistoryDrawerListRef[0] = new Runnable() {
            @Override
            public void run() {
                if (closed[0]) return;
                refreshFilterCounts.run();
                if (browserDrawer.getVisibility() != View.VISIBLE) return;
                historyListContainer.removeAllViews();
                String rawQ = etFilterHistory.getText().toString().trim();
                String q = rawQ.toLowerCase(Locale.US);
                int mode = activeFilterMode[0];
                String filterKey = mode + "|" + q;
                if (!filterKey.equals(historyFilterKey[0])) { historyLimit[0] = 80; historyFilterKey[0] = filterKey; }
                int shown = 0, rendered = 0;
                int firstMatchedRank = -1;
                boolean currentInFiltered = false;

                for (int i = 0; i < allEntries.size(); i++) {
                    final DownloadHistoryManager.HistoryEntry e = allEntries.get(i);
                    DownloadHistoryManager.MatchRecord m = DownloadHistoryManager.getMatchRecord(e.rank);
                    boolean isVerified = m != null && m.userConfirmed;
                    boolean isMulti = e.isDuplicateName || (m != null && m.exactMatchCount > 1);

                    if (!matchesHistoryFilter(e, m, mode)) continue;

                    if (!matchesHistoryQuery(e, q)) continue;

                    if (firstMatchedRank < 0) firstMatchedRank = e.rank;
                    if (e.rank == currentRank[0]) currentInFiltered = true;
                    shown++;
                    if (rendered >= historyLimit[0]) continue;

                    TextView row = new TextView(dialogCtx);
                    boolean isCurrent = e.rank == currentRank[0];
                    String badge;
                    if (m != null && m.markedRemoved) {
                        badge = " [Removed]";
                    } else if (isVerified) {
                        badge = " [✓ Verified]";
                    } else if (DownloadHistoryManager.isUniqueExactMatch(e, m)) {
                        badge = " [1 exact match]";
                    } else if (m == null || m.exactMatchCount < 0) {
                        badge = " [Exact match not checked]";
                    } else if (e.isPreviewCandidate) {
                        badge = " [⚠ Preview? " + e.sizeText + "]";
                    } else if (isMulti) {
                        badge = " [⚠ Same-Name]";
                    } else if (m != null && !m.subjectId.isEmpty()) {
                        badge = " [Auto]";
                    } else {
                        badge = " [Unmatched]";
                    }
                    LinearLayout rowWrap = new LinearLayout(dialogCtx);
                    rowWrap.setOrientation(LinearLayout.HORIZONTAL);
                    rowWrap.setGravity(Gravity.CENTER_VERTICAL);
                    rowWrap.setBackground(roundRect(isCurrent ? "#00C88C" : "#14161E", dp(dialogCtx, 5),
                            isCurrent ? "#00C88C" : "#242836"));
                    rowWrap.setPadding(dp(dialogCtx, 8), dp(dialogCtx, 5), dp(dialogCtx, 6), dp(dialogCtx, 5));
                    LinearLayout.LayoutParams rLp = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    rLp.bottomMargin = dp(dialogCtx, 4);

                    row.setText("#" + e.rank + " · " + e.uiTitle + " (" + e.sizeText + " · " + e.watchStatus + ")" + badge);
                    row.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
                    row.setTextColor(isCurrent ? Color.parseColor("#000000")
                            : (isVerified ? Color.parseColor("#6BFFB8") : Color.parseColor("#E0E4F0")));
                    row.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            currentRank[0] = e.rank;
                            browserDrawer.setVisibility(View.GONE);
                            btnToggleBrowser.setText("Browse 485 ▼");
                            mainScroll.scrollTo(0, 0);
                            selectRankAction.run();
                        }
                    });
                    rowWrap.addView(row, new LinearLayout.LayoutParams(
                            0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

                    if (SynopsisManager.isMatchedMovieEntry(e, m)) {
                        final DownloadHistoryManager.MatchRecord rowMatch = m;
                        boolean hasSyn = SynopsisManager.getExistingMovieSynopsisFile(dialogCtx, e, rowMatch) != null;
                        final TextView btnRowSyn = createPillButton(dialogCtx,
                                hasSyn ? "✓ JSON" : "Synopsis",
                                hasSyn ? "#183329" : "#1E3A56",
                                hasSyn ? "#6BFFB8" : "#8AD2FF");
                        btnRowSyn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10.5f);
                        LinearLayout.LayoutParams bsLp = new LinearLayout.LayoutParams(
                                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 24));
                        bsLp.leftMargin = dp(dialogCtx, 6);
                        btnRowSyn.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                btnRowSyn.setEnabled(false);
                                btnRowSyn.setText("…");
                                SynopsisManager.downloadSingleMovieSynopsisAsync(dialogCtx, e, rowMatch, false,
                                        new SynopsisManager.SingleCallback() {
                                            @Override
                                            public void onComplete(boolean success, java.io.File file, String message) {
                                                if (closed[0]) return;
                                                btnRowSyn.setEnabled(true);
                                                if (success) {
                                                    btnRowSyn.setText("✓ JSON");
                                                    btnRowSyn.setBackground(roundRect("#183329", dp(dialogCtx, 12), "#00C88C"));
                                                    btnRowSyn.setTextColor(Color.parseColor("#6BFFB8"));
                                                } else {
                                                    btnRowSyn.setText("Retry");
                                                }
                                                refreshEntryHeaderRef[0].run();
                                                Toast.makeText(dialogCtx, message, Toast.LENGTH_SHORT).show();
                                            }
                                        });
                            }
                        });
                        rowWrap.addView(btnRowSyn, bsLp);
                    }
                    historyListContainer.addView(rowWrap, rLp);
                    rendered++;
                }
                if (rendered < shown) {
                    TextView more = createPillButton(dialogCtx, "Show next history rows (" + rendered + "/" + shown + ")", "#273344", "#B8DBFF");
                    more.setOnClickListener(new View.OnClickListener() {
                        @Override public void onClick(View view) { historyLimit[0] += 80; rebuildHistoryDrawerListRef[0].run(); }
                    });
                    historyListContainer.addView(more);
                }

                if (shown == 0 && (rawQ.isEmpty() || isUnverifiedView(mode))) {
                    TextView empty = new TextView(dialogCtx);
                    empty.setText(isUnverifiedView(mode) ? "No unverified items remain in this filter."
                            : mode == FILTER_UNIQUE_EXACT ? "No proven unique exact matches yet. Tap Check exact matches."
                            : "No history items in this group.");
                    empty.setTextColor(Color.parseColor("#ADB9CB"));
                    empty.setPadding(0, dp(dialogCtx, 10), 0, dp(dialogCtx, 10));
                    historyListContainer.addView(empty);
                }
                if (!q.isEmpty() || mode != FILTER_ALL || currentRank[0] <= 0) {
                    if (shown > 0 && !currentInFiltered && firstMatchedRank > 0
                            && !MATCH_SAVING.containsKey(currentRank[0])) {
                        searchSeq.incrementAndGet();
                        if (searchOperation[0] != null) searchOperation[0].cancel();
                        candidatesContainer.removeAllViews();
                        tvResultsHeader.setText("Choose a history row or tap Search to load its matches.");
                        currentRank[0] = firstMatchedRank;
                        refreshEntryHeaderRef[0].run();
                        DownloadHistoryManager.HistoryEntry matchedEntry =
                                DownloadHistoryManager.getEntryByRank(firstMatchedRank);
                        if (matchedEntry != null) {
                            suppressAutoSearch[0] = true;
                            try {
                                etSearchCatalog.setText(matchedEntry.cleanTitle);
                                etSearchCatalog.setSelection(matchedEntry.cleanTitle.length());
                            } finally {
                                suppressAutoSearch[0] = false;
                            }
                            getMainHandler().removeCallbacks(debouncedSearchRunnable);
                            if (shown == 1) getMainHandler().postDelayed(debouncedSearchRunnable, 350L);
                        }
                    } else if (shown == 0 && rawQ.length() >= 2 && !isUnverifiedView(mode)) {
                        TextView emptyRow = new TextView(dialogCtx);
                        emptyRow.setText("No local 485 item matches \"" + rawQ
                                + "\" — searching MovieBox catalog below...");
                        emptyRow.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
                        emptyRow.setTextColor(Color.parseColor("#FFD166"));
                        emptyRow.setPadding(dp(dialogCtx, 8), dp(dialogCtx, 6), dp(dialogCtx, 8), dp(dialogCtx, 6));
                        historyListContainer.addView(emptyRow);
                        suppressAutoSearch[0] = true;
                        try {
                            etSearchCatalog.setText(rawQ);
                            etSearchCatalog.setSelection(rawQ.length());
                        } finally {
                            suppressAutoSearch[0] = false;
                        }
                        getMainHandler().removeCallbacks(debouncedSearchRunnable);
                        getMainHandler().postDelayed(debouncedSearchRunnable, 350L);
                    }
                }
            }
        };

        afterVerificationRef[0] = new Runnable() {
            @Override public void run() {
                final int savedRank = currentRank[0];
                final int mode = activeFilterMode[0];
                final String query = etFilterHistory.getText().toString();
                DownloadHistoryManager.MatchRecord saved = DownloadHistoryManager.getMatchRecord(savedRank);
                int next = HistoryMatcherNavigation.afterVerification(new HistoryMatcherNavigation.Rows() {
                    @Override public int size() { return allEntries.size(); }
                    @Override public int rankAt(int index) { return allEntries.get(index).rank; }
                    @Override public boolean includes(int index) {
                        DownloadHistoryManager.HistoryEntry entry = allEntries.get(index);
                        return matchesHistoryFilter(entry, DownloadHistoryManager.getMatchRecord(entry.rank), mode)
                                && matchesHistoryQuery(entry, query);
                    }
                }, currentRank[0], savedRank, saved != null && saved.userConfirmed, !closed[0], isUnverifiedView(mode));
                if (next == HistoryMatcherNavigation.KEEP_CURRENT) {
                    refreshEntryHeaderRef[0].run();
                    rebuildHistoryDrawerListRef[0].run();
                    runCatalogSearchRef[0].run();
                    return;
                }
                if (next == HistoryMatcherNavigation.QUEUE_COMPLETE) {
                    stopVideoPlayer.run();
                    searchSeq.incrementAndGet();
                    if (searchOperation[0] != null) searchOperation[0].cancel();
                    getMainHandler().removeCallbacks(debouncedSearchRunnable);
                    currentRank[0] = 0;
                    suppressAutoSearch[0] = true;
                    try { etSearchCatalog.setText(""); } finally { suppressAutoSearch[0] = false; }
                    candidatesContainer.removeAllViews();
                    tvHeaderTitle.setText("History Matcher · " + filterLabels[mode]);
                    tvEntryRankTitle.setText("No more items in this view");
                    tvEntryMeta.setText("Your verification was saved. Choose another filter to continue.");
                    tvEntryMatchStatus.setText("✓ Verification saved");
                    tvEntryMatchStatus.setTextColor(Color.parseColor("#6BFFB8"));
                    tvResultsHeader.setText("No unverified items remain in this filter.");
                    rebuildHistoryDrawerListRef[0].run();
                } else {
                    currentRank[0] = next;
                    // Refresh counts/list AFTER selecting next so a rebuild cannot pick the first row.
                    rebuildHistoryDrawerListRef[0].run();
                    selectRankAction.run(); // fills the next title and starts its catalog search immediately
                }
                mainScroll.scrollTo(0, 0);
            }
        };

        for (int i = 0; i < filterChips.length; i++) {
            final int mode = i;
            filterChips[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    activeFilterMode[0] = mode;
                    for (int k = 0; k < filterChips.length; k++) {
                        boolean sel = (k == mode);
                        filterChips[k].setBackground(roundRect(
                                sel ? "#00C88C" : "#252836", dp(dialogCtx, 14), sel ? "#00C88C" : "#353A4C"));
                        filterChips[k].setTextColor(sel ? Color.BLACK : Color.parseColor("#D0D4E0"));
                    }
                    rebuildHistoryDrawerListRef[0].run();
                }
            });
        }

        final Runnable debouncedHistoryFilter = new Runnable() {
            @Override public void run() { if (!closed[0]) rebuildHistoryDrawerListRef[0].run(); }
        };
        etFilterHistory.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                getMainHandler().removeCallbacks(debouncedSearchRunnable);
                getMainHandler().removeCallbacks(debouncedHistoryFilter);
                getMainHandler().postDelayed(debouncedHistoryFilter, 180L);
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        btnToggleBrowser.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    browserDrawer.setVisibility(View.GONE);
                    btnToggleBrowser.setText("Browse 485 ▼");
                } else {
                    browserDrawer.setVisibility(View.VISIBLE);
                    btnToggleBrowser.setText("Hide List ▲");
                    rebuildHistoryDrawerListRef[0].run();
                    mainScroll.scrollTo(0, 0);
                }
            }
        });

        // Live verification/quality updates remain visible, but never rebuild rows under a
        // finger or a fling. This only coalesces ongoing redraws; initial history has no delay.
        final boolean[] drawerRefreshPending = new boolean[1];
        final long[] lastDrawerRefresh = new long[1];
        final Runnable deferredDrawerRefresh = new Runnable() {
            @Override public void run() {
                if (closed[0] || browserDrawer.getVisibility() != View.VISIBLE) {
                    drawerRefreshPending[0] = false; return;
                }
                long now = android.os.SystemClock.uptimeMillis();
                if (scrollTouching[0] || now - lastScrollMotion[0] < 180L || now - lastDrawerRefresh[0] < 350L) {
                    getMainHandler().postDelayed(this, 120L); return;
                }
                drawerRefreshPending[0] = false; lastDrawerRefresh[0] = now;
                rebuildHistoryDrawerListRef[0].run();
            }
        };
        final Runnable requestDrawerRefresh = new Runnable() {
            @Override public void run() {
                if (!drawerRefreshPending[0] && browserDrawer.getVisibility() == View.VISIBLE) {
                    drawerRefreshPending[0] = true;
                    getMainHandler().post(deferredDrawerRefresh);
                }
            }
        };

        final DownloadHistoryManager.ExactScanListener scanListener = new DownloadHistoryManager.ExactScanListener() {
            @Override public void onProgress(int checked, int total, int unique, int verified,
                    int incomplete, boolean finished, boolean cancelled) {
                if (closed[0]) return;
                String state = cancelled ? "Cancelled" : finished ? (checked == total ? "Finished" : "Stopped") : "Checking";
                tvExactProgress.setText(state + " " + checked + "/" + total + " · " + unique + " unique exact · "
                        + verified + " newly verified" + (incomplete > 0 ? " · " + incomplete + " incomplete" : "")
                        + (finished && checked < total && !cancelled ? " — check connection and retry." : ""));
                if (finished) {
                    exactJob[0] = null;
                    btnCheckExact.setText("Check exact matches");
                    btnVerifyExact.setEnabled(true);
                    btnVerifyExact.setAlpha(1.0f);
                }
                refreshEntryHeaderRef[0].run();
                requestDrawerRefresh.run();
            }
        };
        btnCheckExact.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (exactJob[0] != null) {
                    exactJob[0].cancel();
                    tvExactProgress.setText("Cancelling after the current request…");
                    return;
                }
                exactJob[0] = DownloadHistoryManager.startExactScan(dialogCtx, false, scanListener);
                if (exactJob[0] != null) {
                    btnCheckExact.setText("Cancel check");
                    btnVerifyExact.setEnabled(false);
                    btnVerifyExact.setAlpha(0.5f);
                    tvExactProgress.setText("Checking exact titles and all result pages…");
                } else tvExactProgress.setText("An exact-match check is already running.");
            }
        });
        btnVerifyExact.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (exactJob[0] != null) return;
                new android.app.AlertDialog.Builder(dialogCtx)
                        .setTitle("Verify unique exact-name matches?")
                        .setMessage("Recheck unverified titles and verify only one exact title hit of the correct type, with no year conflict. "
                                + "Ambiguous, fuzzy and incomplete searches stay unverified. Your existing choices are preserved. "
                                + "Series titles still need you to choose their episodes before native download syncing.")
                        .setNegativeButton("Cancel", null)
                        .setPositiveButton("Check & verify", new DialogInterface.OnClickListener() {
                            @Override public void onClick(DialogInterface d, int which) {
                                exactJob[0] = DownloadHistoryManager.startExactScan(dialogCtx, true, scanListener);
                                if (exactJob[0] != null) {
                                    btnCheckExact.setText("Cancel verification");
                                    btnVerifyExact.setEnabled(false);
                                    btnVerifyExact.setAlpha(0.5f);
                                    tvExactProgress.setText("Checking names before verification…");
                                } else tvExactProgress.setText("An exact-match check is already running.");
                            }
                        }).show();
            }
        });

        btnReseed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(dialogCtx, "Restoring all 485 entries into Download History...", Toast.LENGTH_SHORT).show();
                IO_POOL.execute(new Runnable() {
                    @Override
                    public void run() {
                        final boolean restored = DownloadHistoryManager.ensureSeeded(dialogCtx, true);
                        getMainHandler().post(new Runnable() {
                            @Override
                            public void run() {
                                refreshEntryHeaderRef[0].run();
                                if (browserDrawer.getVisibility() == View.VISIBLE) {
                                    rebuildHistoryDrawerListRef[0].run();
                                }
                                Toast.makeText(dialogCtx, restored
                                        ? "History restored. Verified files are syncing catalog identities and sizes in the background."
                                        : "Restore failed. Please retry; your existing downloads were preserved.", Toast.LENGTH_LONG).show();
                            }
                        });
                    }
                });
            }
        });

        btnClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                stopVideoPlayer.run();
                dialog.dismiss();
            }
        });

        btnPrevRank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentRank[0] = adjacentFilteredRank(allEntries, currentRank[0], -1,
                        activeFilterMode[0], etFilterHistory.getText().toString());
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    rebuildHistoryDrawerListRef[0].run();
                }
                selectRankAction.run();
            }
        });

        btnNextRank.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                currentRank[0] = adjacentFilteredRank(allEntries, currentRank[0], 1,
                        activeFilterMode[0], etFilterHistory.getText().toString());
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    rebuildHistoryDrawerListRef[0].run();
                }
                selectRankAction.run();
            }
        });

        btnEntryFixMatch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final int rank = currentRank[0];
                btnEntryFixMatch.setEnabled(false);
                btnEntryFixMatch.setText("Matching…");
                CATALOG_ACTIONS.execute(new Runnable() {
                    @Override public void run() {
                        boolean repaired = false;
                        try {
                            repaired = DownloadHistoryManager.repairEmptyCatalogMatch(dialogCtx, rank);
                        } catch (Throwable ignored) {}
                        final boolean ok = repaired;
                        getMainHandler().post(new Runnable() {
                            @Override public void run() {
                                if (closed[0]) return;
                                btnEntryFixMatch.setEnabled(true);
                                btnEntryFixMatch.setText("Fix Match");
                                refreshEntryHeaderRef[0].run();
                                requestDrawerRefresh.run();
                                Toast.makeText(dialogCtx, ok
                                        ? "Re-linked to the exact-title entry that has the files. Existing rows were preserved."
                                        : "No better exact-title entry was found. Use Search Exact below and pick the series/movie that lists qualities.",
                                        Toast.LENGTH_LONG).show();
                            }
                        });
                    }
                });
            }
        });

        btnMarkRemoved.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                DownloadHistoryManager.markEntryAsRemoved(dialogCtx, currentRank[0]);
                refreshEntryHeaderRef[0].run();
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    rebuildHistoryDrawerListRef[0].run();
                }
                Toast.makeText(dialogCtx,
                        "Marked #" + currentRank[0] + " as Removed (Offline History Preserved)",
                        Toast.LENGTH_SHORT).show();
            }
        });

        btnEntrySynopsis.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                final DownloadHistoryManager.HistoryEntry entry =
                        DownloadHistoryManager.getEntryByRank(currentRank[0]);
                final DownloadHistoryManager.MatchRecord match =
                        entry != null ? DownloadHistoryManager.getMatchRecord(entry.rank) : null;
                if (!SynopsisManager.isMatchedMovieEntry(entry, match)) {
                    Toast.makeText(dialogCtx, "Match this movie first to download its synopsis.", Toast.LENGTH_SHORT).show();
                    return;
                }
                btnEntrySynopsis.setEnabled(false);
                btnEntrySynopsis.setText("Downloading…");
                SynopsisManager.downloadSingleMovieSynopsisAsync(dialogCtx, entry, match, true,
                        new SynopsisManager.SingleCallback() {
                            @Override
                            public void onComplete(boolean success, java.io.File file, String message) {
                                if (closed[0]) return;
                                refreshEntryHeaderRef[0].run();
                                requestDrawerRefresh.run();
                                Toast.makeText(dialogCtx, message, Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        });

        btnDownloadRemainingSynopses.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (synopsisBatchHandle[0] != null && !synopsisBatchHandle[0].isCancelled()) {
                    synopsisBatchHandle[0].cancel();
                    synopsisBatchHandle[0] = null;
                    refreshSynopsisSummaryRef[0].run();
                    Toast.makeText(dialogCtx, "Stopping batch synopsis download…", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (allEntries.isEmpty()) return;
                synopsisBatchHandle[0] = SynopsisManager.downloadRemainingSynopsesAsync(
                        dialogCtx,
                        allEntries,
                        new SynopsisManager.BatchCallback() {
                            @Override
                            public void onProgress(
                                    SynopsisManager.SynopsisStats stats,
                                    String lastTitle,
                                    int failedCount,
                                    boolean finished,
                                    boolean cancelled) {
                                if (closed[0]) return;
                                if (finished) {
                                    synopsisBatchHandle[0] = null;
                                }
                                refreshEntryHeaderRef[0].run();
                                requestDrawerRefresh.run();
                                if (finished) {
                                    String doneMsg = cancelled
                                            ? ("Synopsis batch stopped: " + stats.percent + "% ("
                                                    + stats.downloadedCount + " downloaded, "
                                                    + stats.remainingCount + " remaining)")
                                            : ("Movie synopses: " + stats.percent + "% ("
                                                    + stats.downloadedCount + " downloaded, "
                                                    + stats.remainingCount + " remaining"
                                                    + (failedCount > 0 ? ", " + failedCount + " failed" : "") + ")");
                                    Toast.makeText(dialogCtx, doneMsg, Toast.LENGTH_LONG).show();
                                }
                            }
                        });
                refreshSynopsisSummaryRef[0].run();
            }
        });

        btnSearchCatalog.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (browserDrawer.getVisibility() == View.VISIBLE) {
                    browserDrawer.setVisibility(View.GONE);
                    btnToggleBrowser.setText("Browse 485 ▼");
                }
                refreshNextSearch[0] = true;
                runCatalogSearchRef[0].run();
            }
        });

        final Runnable onHistoryChanged = new Runnable() {
            @Override public void run() {
                if (!closed[0] && !allEntries.isEmpty()) {
                    refreshEntryHeaderRef[0].run();
                    requestDrawerRefresh.run();
                }
            }
        };
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(DialogInterface d) {
                closed[0] = true;
                searchSeq.incrementAndGet();
                if (searchOperation[0] != null) searchOperation[0].cancel();
                getMainHandler().removeCallbacks(debouncedSearchRunnable);
                getMainHandler().removeCallbacks(debouncedHistoryFilter);
                getMainHandler().removeCallbacks(updateSeekLoop);
                getMainHandler().removeCallbacks(deferredDrawerRefresh);
                DownloadHistoryManager.removeHistoryChangeListener(onHistoryChanged);
                HistoryMatcherCatalog.endInteractive();
                DownloadHistoryManager.startBackgroundCoverSync(dialogCtx.getApplicationContext());
                if (exactJob[0] != null) exactJob[0].cancel();
                if (synopsisBatchHandle[0] != null) synopsisBatchHandle[0].cancel();
                stopVideoPlayer.run();
                DownloadHistoryManager.notifyHistoryChanged();
            }
        });

        dialog.setContentView(root);
        Window win = dialog.getWindow();
        if (win != null) {
            DisplayMetrics dm = dialogCtx.getResources().getDisplayMetrics();
            WindowManager.LayoutParams wlp = win.getAttributes();
            wlp.width = (int) (dm.widthPixels * 0.96f);
            wlp.height = (int) (dm.heightPixels * 0.92f);
            win.setAttributes(wlp);
            win.setBackgroundDrawable(roundRect("#121318", dp(dialogCtx, 12), "#2C3040"));
            win.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE
                    | WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_HIDDEN);
        }

        final View[] historyControls = new View[]{btnReseed, btnCheckExact, btnVerifyExact,
                btnPrevRank, btnNextRank, btnSearchCatalog, btnMarkRemoved, btnEntrySynopsis,
                btnDownloadRemainingSynopses, etFilterHistory, etSearchCatalog};
        for (View control : historyControls) control.setEnabled(false);
        tvResultsHeader.setText("Loading local history and saved choices…");
        content.requestFocus();
        dialog.show();
        HistoryMatcherCatalog.beginInteractive();
        DownloadHistoryManager.addHistoryChangeListener(onHistoryChanged);
        final Runnable[] loadHistory = new Runnable[1];
        loadHistory[0] = new Runnable() {
            @Override public void run() {
                tvResultsHeader.setText("Loading local history and saved choices…");
                candidatesContainer.removeAllViews();
                DownloadHistoryManager.loadLocalHistoryAsync(dialogCtx, new DownloadHistoryManager.LocalHistoryListener() {
                    @Override public void onReady(boolean ready) {
                        if (closed[0] || !active(dialogCtx, null)) return;
                        if (!ready) {
                            tvResultsHeader.setText("Local history could not be loaded. Your saved choices have not been changed.");
                            TextView retry = createPillButton(dialogCtx, "Retry local history", "#273344", "#B8DBFF");
                            retry.setOnClickListener(new View.OnClickListener() {
                                @Override public void onClick(View view) { loadHistory[0].run(); }
                            });
                            candidatesContainer.addView(retry);
                            return;
                        }
                        allEntries.clear();
                        allEntries.addAll(DownloadHistoryManager.getEntries(dialogCtx)); // published, no disk/DB work
                        for (View control : historyControls) control.setEnabled(true);
                        if (DownloadHistoryManager.getEntryByRank(currentRank[0]) == null && !allEntries.isEmpty())
                            currentRank[0] = allEntries.get(0).rank;
                        rebuildHistoryDrawerListRef[0].run();
                        if (startWithDrawerOpen) {
                            refreshEntryHeaderRef[0].run();
                            tvResultsHeader.setText("Choose a history item to search its catalog matches.");
                        } else selectRankAction.run();
                        DownloadHistoryManager.ensureInitializedAsync(dialogCtx);
                    }
                });
            }
        };
        loadHistory[0].run();
    }

    private static void setTextIfChanged(TextView view, String text) {
        if (!text.contentEquals(view.getText())) view.setText(text);
    }

    private static int adjacentFilteredRank(List<DownloadHistoryManager.HistoryEntry> entries, int rank,
            int direction, int mode, String query) {
        String q = query.trim().toLowerCase(Locale.US);
        for (int step = 1; step <= entries.size(); step++) {
            int index = ((rank - 1 + direction * step) % entries.size() + entries.size()) % entries.size();
            DownloadHistoryManager.HistoryEntry e = entries.get(index);
            if (matchesHistoryFilter(e, DownloadHistoryManager.getMatchRecord(e.rank), mode)
                    && matchesHistoryQuery(e, q)) return e.rank;
        }
        return rank;
    }

    static boolean isUnverifiedView(int mode) {
        return mode == FILTER_UNVERIFIED || mode == FILTER_NEEDS_REVIEW;
    }

    static boolean matchesHistoryQuery(DownloadHistoryManager.HistoryEntry entry, String query) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.US);
        return q.isEmpty() || entry.cleanTitle.toLowerCase(Locale.US).contains(q)
                || entry.rawTitle.toLowerCase(Locale.US).contains(q) || entry.uiTitle.toLowerCase(Locale.US).contains(q)
                || String.valueOf(entry.rank).equals(q) || ("#" + entry.rank).equals(q);
    }

    static boolean matchesHistoryFilter(DownloadHistoryManager.HistoryEntry e,
            DownloadHistoryManager.MatchRecord m, int mode) {
        boolean verified = m != null && m.userConfirmed;
        switch (mode) {
            case FILTER_SAME_NAME: return e.isDuplicateName || (m != null && m.exactMatchCount > 1);
            case FILTER_PREVIEWS: return e.isPreviewCandidate;
            case FILTER_UNVERIFIED: return !verified;
            case FILTER_VERIFIED: return verified;
            case FILTER_SERIES: return e.isSeriesType();
            case FILTER_UNIQUE_EXACT: return DownloadHistoryManager.isUniqueExactMatch(e, m);
            case FILTER_NOT_UNIQUE_EXACT: return !DownloadHistoryManager.isUniqueExactMatch(e, m);
            case FILTER_NEEDS_REVIEW: return DownloadHistoryManager.needsManualReview(e, m);
            default: return true;
        }
    }

    private static View buildCandidateCard(
            final Context ctx,
            final DownloadHistoryManager.HistoryEntry entry,
            final DownloadHistoryManager.CandidateSubject cand,
            final int totalCandidates,
            final boolean isCurrentlyLinked,
            final LinearLayout videoPlayerBox,
            final TextView tvPlayerStatus,
            final VideoView videoView,
            final TextView btnPlayPause,
            final boolean[] playerTracking,
            final Runnable updateSeekLoop,
            final Runnable onVerified,
            final HistoryMatcherRequests.Operation operation,
            final boolean prefetch) {

        LinearLayout card = new LinearLayout(ctx);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setBackground(roundRect(
                isCurrentlyLinked ? "#162922" : "#1A1D26",
                dp(ctx, 8),
                isCurrentlyLinked ? "#00C88C" : "#2E3346"));
        card.setPadding(dp(ctx, 10), dp(ctx, 8), dp(ctx, 10), dp(ctx, 10));
        LinearLayout.LayoutParams cardLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        cardLp.bottomMargin = dp(ctx, 10);
        card.setLayoutParams(cardLp);

        // 1. Title + Type Badge + Exact Match Badge
        LinearLayout titleRow = new LinearLayout(ctx);
        titleRow.setOrientation(LinearLayout.HORIZONTAL);
        titleRow.setGravity(Gravity.CENTER_VERTICAL);

        TextView tvBadge = new TextView(ctx);
        boolean isExactName = cand.title.equalsIgnoreCase(entry.cleanTitle)
                || (!entry.altSearchTitle.isEmpty() && cand.title.equalsIgnoreCase(entry.altSearchTitle));
        tvBadge.setText(cand.getTypeBadge() + (isExactName ? " · EXACT NAME" : ""));
        tvBadge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 10);
        tvBadge.setTypeface(Typeface.DEFAULT_BOLD);
        tvBadge.setTextColor(Color.BLACK);
        tvBadge.setBackground(roundRect(isExactName ? "#6BFFB8" : "#FFD166", dp(ctx, 4), "#00000000"));
        tvBadge.setPadding(dp(ctx, 6), dp(ctx, 2), dp(ctx, 6), dp(ctx, 2));
        LinearLayout.LayoutParams badgeLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        badgeLp.rightMargin = dp(ctx, 6);
        titleRow.addView(tvBadge, badgeLp);

        TextView tvTitle = new TextView(ctx);
        String yr = cand.getYear();
        tvTitle.setText(cand.title + (!yr.isEmpty() ? " (" + yr + ")" : "")
                + (isCurrentlyLinked ? "  ✓ LINKED" : ""));
        tvTitle.setTextColor(Color.WHITE);
        tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        tvTitle.setTypeface(Typeface.DEFAULT_BOLD);
        titleRow.addView(tvTitle, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        card.addView(titleRow);

        // 2. Metadata Row (Release Date, Rating, Duration, Episodes, Genre, Country)
        final TextView tvSubMeta = new TextView(ctx);
        tvSubMeta.setTextColor(Color.parseColor("#B8C0D4"));
        tvSubMeta.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tvSubMeta.setPadding(0, dp(ctx, 4), 0, dp(ctx, 2));
        updateCandidateMetaText(tvSubMeta, entry, cand);
        card.addView(tvSubMeta);

        // 3. Horizontal Scrollable Pictures Strip (Cover Poster + Stills Gallery)
        HorizontalScrollView picScroll = new HorizontalScrollView(ctx);
        picScroll.setHorizontalScrollBarEnabled(true);
        final LinearLayout picStrip = new LinearLayout(ctx);
        picStrip.setOrientation(LinearLayout.HORIZONTAL);
        picStrip.setPadding(0, dp(ctx, 6), 0, dp(ctx, 6));
        picScroll.addView(picStrip);
        card.addView(picScroll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        populatePicturesStrip(ctx, picStrip, cand, operation, false);

        // 4. Synopsis / Description
        final TextView tvDesc = new TextView(ctx);
        tvDesc.setTextColor(Color.parseColor("#949CB0"));
        tvDesc.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tvDesc.setMaxLines(3);
        tvDesc.setEllipsize(TextUtils.TruncateAt.END);
        if (!cand.description.isEmpty()) {
            tvDesc.setText(cand.description);
        } else {
            tvDesc.setText("Tap 'Load More Pictures & Sizes' or 'Watch Trailer' to inspect full details.");
        }
        card.addView(tvDesc);

        // 5. Action Buttons Row 1: Watch Trailer / Preview Stream / Load Stills & Sizes
        LinearLayout mediaRow = new LinearLayout(ctx);
        mediaRow.setOrientation(LinearLayout.HORIZONTAL);
        mediaRow.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams mediaRowLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        mediaRowLp.topMargin = dp(ctx, 6);

        TextView btnWatchTrailer = createPillButton(ctx, "▶ Watch Trailer", "#243B55", "#7CC6FF");
        LinearLayout.LayoutParams wtLp = new LinearLayout.LayoutParams(
                0, dp(ctx, 30), 1.0f);
        wtLp.rightMargin = dp(ctx, 6);
        mediaRow.addView(btnWatchTrailer, wtLp);

        TextView btnPreviewStream = createPillButton(ctx, "▶ Preview Stream", "#2D264C", "#D4B2FF");
        LinearLayout.LayoutParams psLp = new LinearLayout.LayoutParams(
                0, dp(ctx, 30), 1.0f);
        psLp.rightMargin = dp(ctx, 6);
        mediaRow.addView(btnPreviewStream, psLp);

        TextView btnLoadDetails = createPillButton(ctx, "Pictures & Sizes", "#272B3A", "#D0D4E0");
        mediaRow.addView(btnLoadDetails, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(ctx, 30)));

        card.addView(mediaRow, mediaRowLp);

        final boolean isSeriesCandidate = cand.subjectType == 2;

        // 6. Action Buttons Row 2: Select Match (Keep Deleted History) / Select & Re-download
        LinearLayout selectRow = new LinearLayout(ctx);
        selectRow.setOrientation(LinearLayout.HORIZONTAL);
        selectRow.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams selectRowLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        selectRowLp.topMargin = dp(ctx, 6);

        String keepLabel;
        if (isCurrentlyLinked) {
            DownloadHistoryManager.MatchRecord saved = DownloadHistoryManager.getMatchRecord(entry.rank);
            int quality = saved == null ? 0 : DownloadHistoryManager.movieQuality(entry, saved);
            keepLabel = isSeriesCandidate ? "✓ Matched (Pick Episodes)"
                    : "✓ Selected Match" + (quality > 0 ? " · " + quality + "P" : " · Choose quality");
        } else {
            keepLabel = isSeriesCandidate ? "✓ Match & Pick Episodes" : "✓ Select This Match";
        }
        TextView btnSelectKeep = createPillButton(ctx, keepLabel, "#00C88C", "#000000");
        LinearLayout.LayoutParams skLp = new LinearLayout.LayoutParams(
                0, dp(ctx, 32), 1.0f);
        skLp.rightMargin = dp(ctx, 6);
        selectRow.addView(btnSelectKeep, skLp);

        TextView btnSelectRedownload = createPillButton(ctx,
                isSeriesCandidate ? "⬇ Pick EPs & Re-download" : "⬇ Select & Re-download",
                "#FF8C42", "#000000");
        selectRow.addView(btnSelectRedownload, new LinearLayout.LayoutParams(
                0, dp(ctx, 32), 1.0f));

        card.addView(selectRow, selectRowLp);

        // Automatically enrich candidate details asynchronously without blocking card display
        if (prefetch && !cand.detailsLoaded) {
            DETAILS_POOL.execute(new Runnable() {
                @Override
                public void run() {
                    if (operation.isCancelled()) return;
                    int prevPics = cand.pictureUrls.size();
                    DownloadHistoryManager.enrichCandidateDetails(cand, false);
                    final boolean picsAdded = cand.pictureUrls.size() > prevPics;
                    getMainHandler().post(new Runnable() {
                        @Override
                        public void run() {
                            if (!active(ctx, operation)) return;
                            updateCandidateMetaText(tvSubMeta, entry, cand);
                            if (!cand.description.isEmpty()) {
                                tvDesc.setText(cand.description);
                            }
                            if (picsAdded) {
                                populatePicturesStrip(ctx, picStrip, cand, operation, false);
                            }
                        }
                    });
                }
            });
        }

        // Button Listeners
        btnLoadDetails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ctx, "Loading full pictures, trailer & file sizes...", Toast.LENGTH_SHORT).show();
                CATALOG_ACTIONS.execute(new Runnable() {
                    @Override
                    public void run() {
                        if (operation.isCancelled()) return;
                        DownloadHistoryManager.enrichCandidateDetails(cand, false);
                        getMainHandler().post(new Runnable() {
                            @Override
                            public void run() {
                                if (!active(ctx, operation)) return;
                            updateCandidateMetaText(tvSubMeta, entry, cand);
                                if (!cand.description.isEmpty()) {
                                    tvDesc.setText(cand.description);
                                }
                                populatePicturesStrip(ctx, picStrip, cand, operation, true);
                            }
                        });
                    }
                });
            }
        });

        btnWatchTrailer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                videoPlayerBox.setVisibility(View.VISIBLE);
                tvPlayerStatus.setText("Loading trailer for " + cand.title + "...");
                MEDIA_POOL.execute(new Runnable() {
                    @Override
                    public void run() {
                        if (operation.isCancelled()) return;
                        String tUrl = cand.trailerUrl;
                        if (tUrl == null || tUrl.isEmpty()) {
                            JSONObject va = CloudFrontPlayInfoClient.fetchTrailerVideoAddress(cand.subjectId);
                            if (va != null) {
                                tUrl = va.optString("url", "");
                                cand.trailerUrl = tUrl;
                            }
                        }
                        final String finalTrailerUrl = tUrl;
                        getMainHandler().post(new Runnable() {
                            @Override
                            public void run() {
                                if (!active(ctx, operation)) return;
                                if (finalTrailerUrl != null && !finalTrailerUrl.isEmpty()) {
                                    startVideoPlayback(
                                            ctx,
                                            videoView,
                                            tvPlayerStatus,
                                            btnPlayPause,
                                            playerTracking,
                                            updateSeekLoop,
                                            "Trailer: " + cand.title + " (" + cand.getYear() + ")",
                                            finalTrailerUrl);
                                } else {
                                    // Fallback to stream preview via DashServer if catalog item has no separate trailer
                                    int se = cand.subjectType == 2 ? 1 : 0;
                                    int ep = cand.subjectType == 2 ? 1 : 0;
                                    String streamUrl = DashServer.buildUrl(cand.subjectId, se, ep, 480, 0L, "");
                                    startVideoPlayback(
                                            ctx,
                                            videoView,
                                            tvPlayerStatus,
                                            btnPlayPause,
                                            playerTracking,
                                            updateSeekLoop,
                                            "No separate trailer — Playing Stream Preview: " + cand.title,
                                            streamUrl);
                                }
                            }
                        });
                    }
                });
            }
        });

        btnPreviewStream.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                videoPlayerBox.setVisibility(View.VISIBLE);
                int se = cand.subjectType == 2 ? 1 : 0;
                int ep = cand.subjectType == 2 ? 1 : 0;
                int res = entry.resolution > 0 ? Math.min(entry.resolution, 720) : 480;
                String streamUrl = DashServer.buildUrl(cand.subjectId, se, ep, res, 0L, "");
                startVideoPlayback(
                        ctx,
                        videoView,
                        tvPlayerStatus,
                        btnPlayPause,
                        playerTracking,
                        updateSeekLoop,
                        "Stream Preview (" + res + "P): " + cand.title + " (" + cand.getYear() + ")",
                        streamUrl);
            }
        });

        btnSelectKeep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cand.subjectType == 2) {
                    showSeriesEpisodeSelectorDialog(
                            ctx, entry, cand, totalCandidates, false, onVerified, operation);
                } else {
                    confirmMovieMatch(ctx, entry, cand, totalCandidates, false, onVerified, operation);
                }
            }
        });

        btnSelectRedownload.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (cand.subjectType == 2) {
                    showSeriesEpisodeSelectorDialog(
                            ctx, entry, cand, totalCandidates, true, onVerified, operation);
                } else {
                    confirmMovieMatch(ctx, entry, cand, totalCandidates, true, onVerified, operation);
                }
            }
        });

        return card;
    }

    private static void confirmMovieMatch(final Context ctx, final DownloadHistoryManager.HistoryEntry entry,
            final DownloadHistoryManager.CandidateSubject candidate, final int totalCandidates,
            final boolean redownload, final Runnable onVerified,
            final HistoryMatcherRequests.Operation operation) {
        if (!active(ctx, operation)) return;
        if (entry.resolution > 0) {
            commitCandidateMatch(ctx, entry, candidate, totalCandidates, "", 0, redownload, onVerified, operation);
            return;
        }
        HistoryCatalogQualities qualities = HistoryMatcherCatalog.available(candidate);
        DownloadHistoryManager.MatchRecord previous = DownloadHistoryManager.getMatchRecord(entry.rank);
        int saved = previous != null && candidate.subjectId.equals(previous.subjectId) ? previous.selectedMovieResolution : 0;
        if (!qualities.isEmpty() || saved > 0) {
            showMovieQualityChoices(ctx, entry, candidate, qualities, saved, totalCandidates, redownload,
                    onVerified, operation);
            return;
        }
        final android.app.AlertDialog loading = new android.app.AlertDialog.Builder(ctx)
                .setTitle("Loading available qualities")
                .setMessage("Checking this movie's catalog. Your existing match is unchanged.")
                .setNegativeButton("Cancel", null).create();
        loading.show();
        CATALOG_ACTIONS.execute(new Runnable() {
            @Override public void run() {
                if (operation.isCancelled()) return;
                // Join an existing detail request. Refresh a completed but quality-less response.
                HistoryMatcherCatalog.enrich(candidate, candidate.detailsLoaded);
                final HistoryCatalogQualities available = HistoryMatcherCatalog.available(candidate);
                getMainHandler().post(new Runnable() {
                    @Override public void run() {
                        if (!active(ctx, operation) || !loading.isShowing()) { loading.dismiss(); return; }
                        loading.dismiss();
                        if (candidate.subjectType == 2) {
                            showSeriesEpisodeSelectorDialog(ctx, entry, candidate, totalCandidates, redownload,
                                    onVerified, operation);
                        } else if (!available.isEmpty()) {
                            showMovieQualityChoices(ctx, entry, candidate, available, 0, totalCandidates, redownload,
                                    onVerified, operation);
                        } else {
                            new android.app.AlertDialog.Builder(ctx).setTitle("Catalog qualities unavailable")
                                    .setMessage("The catalog did not return a usable quality list. Your existing selection was preserved. Retry, or verify the title now and choose its quality later.")
                                    .setPositiveButton("Retry", new DialogInterface.OnClickListener() {
                                        @Override public void onClick(DialogInterface dialog, int which) {
                                            confirmMovieMatch(ctx, entry, candidate, totalCandidates, redownload,
                                                    onVerified, operation);
                                        }
                                    }).setNeutralButton("Match title only", new DialogInterface.OnClickListener() {
                                        @Override public void onClick(DialogInterface dialog, int which) {
                                            commitCandidateMatch(ctx, entry, candidate, totalCandidates, "", 0, false,
                                                    onVerified, operation);
                                        }
                                    }).setNegativeButton("Cancel", null).show();
                        }
                    }
                });
            }
        });
    }

    private static void showMovieQualityChoices(final Context ctx, final DownloadHistoryManager.HistoryEntry entry,
            final DownloadHistoryManager.CandidateSubject candidate, HistoryCatalogQualities available, int saved,
            final int totalCandidates, final boolean redownload, final Runnable onVerified, final HistoryMatcherRequests.Operation operation) {
        if (!active(ctx, operation)) return;
        final List<HistoryCatalogQualities.Choice> qualities = new ArrayList<HistoryCatalogQualities.Choice>(available.choices());
        if (saved > 0 && available.get(saved) == null) qualities.add(new HistoryCatalogQualities.Choice(saved, 0, false));
        final int[] selected = new int[]{-1};
        String[] labels = new String[qualities.size()];
        for (int i = 0; i < labels.length; i++) {
            HistoryCatalogQualities.Choice choice = qualities.get(i);
            labels[i] = choice.label() + (choice.resolution == saved ? " (saved choice)" : "");
            if (choice.resolution == saved) selected[0] = i;
        }
        TextView title = new TextView(ctx);
        title.setText("Select original download quality\n" + candidate.title + "\nHistory: " + entry.sizeText
                + (entry.episodes > 1 ? " across " + entry.episodes + " files; individual qualities were not recorded." : "; quality was not recorded."));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        title.setPadding(dp(ctx, 20), dp(ctx, 16), dp(ctx, 20), dp(ctx, 8));
        android.app.AlertDialog chooser = new android.app.AlertDialog.Builder(ctx).setCustomTitle(title)
                .setSingleChoiceItems(labels, selected[0], new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface dialog, int which) {
                        selected[0] = which;
                        ((android.app.AlertDialog) dialog).getButton(DialogInterface.BUTTON_POSITIVE).setEnabled(true);
                    }
                }).setPositiveButton(redownload ? "Confirm & re-download" : "Confirm match", new DialogInterface.OnClickListener() {
                    @Override public void onClick(DialogInterface dialog, int which) {
                        if (selected[0] >= 0 && active(ctx, operation)) commitCandidateMatch(ctx, entry, candidate, totalCandidates,
                                "", qualities.get(selected[0]).resolution, redownload, onVerified, operation);
                    }
                }).setNegativeButton("Cancel", null).create();
        chooser.show(); chooser.getButton(DialogInterface.BUTTON_POSITIVE).setEnabled(selected[0] >= 0);
    }

    /** Saving choices has its own queue and is never blocked behind image downloads. */
    private static void commitCandidateMatch(final Context ctx, final DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.CandidateSubject candidate, final int totalCandidates,
            final String spec, final int movieQuality, final boolean redownload,
            final Runnable onVerified,
            final HistoryMatcherRequests.Operation operation) {
        if (!active(ctx, operation)) return;
        if (MATCH_SAVING.putIfAbsent(entry.rank, Boolean.TRUE) != null) {
            Toast.makeText(ctx, "This match is already being saved…", Toast.LENGTH_SHORT).show(); return;
        }
        final DownloadHistoryManager.CandidateSubject snapshot = candidate.copy();
        IO_POOL.execute(new Runnable() {
            @Override public void run() {
                boolean success = false, queued = false;
                try {
                    DownloadHistoryManager.applyMatchToEntry(ctx.getApplicationContext(), entry.rank, snapshot,
                            totalCandidates, true, spec, movieQuality);
                    success = HistoryMatcherNavigation.savedSelectionMatches(
                            DownloadHistoryManager.getMatchRecord(entry.rank),
                            CloudFrontPlayInfoClient.stripRankSuffix(snapshot.subjectId), snapshot.subjectType, spec, movieQuality);
                    if (success && redownload) queued = DownloadHistoryManager.triggerRedownload(ctx.getApplicationContext(), entry.rank);
                } catch (Exception ignored) {
                    // A failed verification stays on this row. Download queuing cannot undo a saved match.
                } finally {
                    final boolean saved = success, downloadQueued = queued;
                    if (!getMainHandler().post(new Runnable() {
                        @Override public void run() {
                            try {
                                if (!active(ctx, operation)) return;
                                if (!saved) {
                                    Toast.makeText(ctx, "Could not finish saving this match. Please retry.", Toast.LENGTH_LONG).show(); return;
                                }
                                onVerified.run();
                                Toast.makeText(ctx, "Saved match #" + entry.rank + " · " + snapshot.title
                                        + (movieQuality > 0 ? " · " + movieQuality + "P" : "")
                                        + (redownload ? (downloadQueued ? ". Download queued after exact files resolve."
                                                : ". Re-download could not be queued; retry in Downloads.")
                                                : ". Native sync continues in the background."), Toast.LENGTH_LONG).show();
                            } finally {
                                // Hold this until UI completion, not just until the worker returns: native
                                // refresh events posted by the save must not steal the next-row selection.
                                MATCH_SAVING.remove(entry.rank);
                            }
                        }
                    })) MATCH_SAVING.remove(entry.rank);
                }
            }
        });
    }

    /**
     * Interactive dialog for Series matching: lets the user choose whether the previous
     * build had the Full Series, Specific Seasons, or Specific / Randomly Selected Episodes.
     */
    private static void showSeriesEpisodeSelectorDialog(
            final Context ctx,
            final DownloadHistoryManager.HistoryEntry entry,
            final DownloadHistoryManager.CandidateSubject cand,
            final int totalCandidates,
            final boolean triggerRedownloadAfter,
            final Runnable onVerified,
            final HistoryMatcherRequests.Operation operation) {
        if (!active(ctx, operation)) return;
        Activity act = unwrapActivity(ctx);
        final Context dialogCtx = (act != null && !act.isFinishing()) ? act : ctx;
        final Dialog epDialog = new Dialog(dialogCtx);
        epDialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        DisplayMetrics dm = dialogCtx.getResources().getDisplayMetrics();
        int dialogW = (int) (dm.widthPixels * 0.94f);
        int dialogH = (int) (dm.heightPixels * 0.84f);

        LinearLayout root = new LinearLayout(dialogCtx);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackground(roundRect("#141720", dp(dialogCtx, 14), "#2D3448"));
        int pad = dp(dialogCtx, 12);
        root.setPadding(pad, pad, pad, pad);

        // Header
        TextView tvTitle = new TextView(dialogCtx);
        tvTitle.setText("Select Downloaded Seasons & Episodes — " + cand.title);
        tvTitle.setTextColor(Color.WHITE);
        tvTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14.5f);
        tvTitle.setTypeface(Typeface.DEFAULT_BOLD);
        root.addView(tvTitle, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final TextView tvSubtitle = new TextView(dialogCtx);
        tvSubtitle.setText("History #" + entry.rank + " had " + entry.episodes + " EP (" + entry.sizeText + "). "
                + "Choose Full Series, Specific Seasons, or Specific Episodes:");
        tvSubtitle.setTextColor(Color.parseColor("#AAB2C8"));
        tvSubtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
        LinearLayout.LayoutParams subLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        subLp.topMargin = dp(dialogCtx, 4);
        root.addView(tvSubtitle, subLp);

        // Quick Preset Buttons Row 1: Full Series | Screenshot Count | Random N EPs | Clear All
        LinearLayout presetRow = new LinearLayout(dialogCtx);
        presetRow.setOrientation(LinearLayout.HORIZONTAL);
        presetRow.setGravity(Gravity.CENTER_VERTICAL);
        LinearLayout.LayoutParams prLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        prLp.topMargin = dp(dialogCtx, 8);

        final TextView btnFullSeries = createPillButton(dialogCtx, "📺 Full Series", "#1F3B34", "#6BFFB8");
        LinearLayout.LayoutParams b1Lp = new LinearLayout.LayoutParams(0, dp(dialogCtx, 30), 1.0f);
        b1Lp.rightMargin = dp(dialogCtx, 4);
        presetRow.addView(btnFullSeries, b1Lp);

        final TextView btnScreenshotCount = createPillButton(
                dialogCtx, "🎯 " + entry.episodes + " EP (Default)", "#1C2F4A", "#70B5FF");
        LinearLayout.LayoutParams b2Lp = new LinearLayout.LayoutParams(0, dp(dialogCtx, 30), 1.1f);
        b2Lp.rightMargin = dp(dialogCtx, 4);
        presetRow.addView(btnScreenshotCount, b2Lp);

        final TextView btnRandomCount = createPillButton(
                dialogCtx, "🎲 Random " + entry.episodes + " EP", "#35264D", "#D4B2FF");
        LinearLayout.LayoutParams b3Lp = new LinearLayout.LayoutParams(0, dp(dialogCtx, 30), 1.0f);
        b3Lp.rightMargin = dp(dialogCtx, 4);
        presetRow.addView(btnRandomCount, b3Lp);

        final TextView btnClearAll = createPillButton(dialogCtx, "✕ Clear", "#3B2028", "#FF9E9E");
        presetRow.addView(btnClearAll, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 30)));

        root.addView(presetRow, prLp);

        // Scrollable Seasons & Episodes container
        ScrollView scroll = new ScrollView(dialogCtx);
        LinearLayout.LayoutParams scLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1.0f);
        scLp.topMargin = dp(dialogCtx, 8);
        scLp.bottomMargin = dp(dialogCtx, 8);

        final LinearLayout seasonsContainer = new LinearLayout(dialogCtx);
        seasonsContainer.setOrientation(LinearLayout.VERTICAL);
        scroll.addView(seasonsContainer, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(scroll, scLp);

        // Loading indicator while fetching season/episode catalog info
        ProgressBar loadingBar = new ProgressBar(dialogCtx);
        LinearLayout.LayoutParams lbLp = new LinearLayout.LayoutParams(dp(dialogCtx, 32), dp(dialogCtx, 32));
        lbLp.gravity = Gravity.CENTER_HORIZONTAL;
        lbLp.topMargin = dp(dialogCtx, 20);
        seasonsContainer.addView(loadingBar, lbLp);

        // Bottom Bar: Selection summary + Cancel + Confirm
        LinearLayout bottomBar = new LinearLayout(dialogCtx);
        bottomBar.setOrientation(LinearLayout.HORIZONTAL);
        bottomBar.setGravity(Gravity.CENTER_VERTICAL);

        final TextView tvSelectionSummary = new TextView(dialogCtx);
        tvSelectionSummary.setText("Loading seasons...");
        tvSelectionSummary.setTextColor(Color.parseColor("#6BFFB8"));
        tvSelectionSummary.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12f);
        tvSelectionSummary.setTypeface(Typeface.DEFAULT_BOLD);
        bottomBar.addView(tvSelectionSummary, new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        TextView btnCancel = createPillButton(dialogCtx, "Cancel", "#272B3A", "#D0D4E0");
        LinearLayout.LayoutParams cancelLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 34));
        cancelLp.rightMargin = dp(dialogCtx, 6);
        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                epDialog.dismiss();
            }
        });
        bottomBar.addView(btnCancel, cancelLp);

        final TextView btnConfirm = createPillButton(
                dialogCtx,
                triggerRedownloadAfter ? "⬇ Confirm & Re-download" : "✓ Confirm & Match",
                triggerRedownloadAfter ? "#FF8C42" : "#00C88C",
                "#000000");
        bottomBar.addView(btnConfirm, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 34)));

        root.addView(bottomBar, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final List<DownloadHistoryManager.SeasonInfo> loadedSeasons =
                new ArrayList<DownloadHistoryManager.SeasonInfo>();
        final Set<String> selectedSet = new HashSet<String>();
        final Runnable[] renderSeasonsRef = new Runnable[1];

        // Pre-populate from existing match if user already customized episodes for this rank
        DownloadHistoryManager.MatchRecord existingMatch = DownloadHistoryManager.getMatchRecord(entry.rank);
        if (existingMatch != null && existingMatch.selectedEpisodesSpec != null
                && !existingMatch.selectedEpisodesSpec.trim().isEmpty()) {
            String[] parts = existingMatch.selectedEpisodesSpec.trim().split(",");
            for (int i = 0; i < parts.length; i++) {
                String p = parts[i].trim();
                if (!p.isEmpty()) selectedSet.add(p);
            }
        }

        final Runnable applyScreenshotDefaultSelection = new Runnable() {
            @Override
            public void run() {
                selectedSet.clear();
                if ("TV Episode".equals(entry.type)) {
                    int se = entry.season > 0 ? entry.season : 1;
                    int ep = entry.singleEp > 0 ? entry.singleEp : 18;
                    selectedSet.add(se + ":" + ep);
                    return;
                }
                int targetCount = Math.max(1, entry.episodes);
                // First check if a single season has exactly targetCount episodes
                for (int i = 0; i < loadedSeasons.size(); i++) {
                    DownloadHistoryManager.SeasonInfo s = loadedSeasons.get(i);
                    if (s.episodes.size() == targetCount) {
                        for (int k = 0; k < s.episodes.size(); k++) {
                            selectedSet.add(s.se + ":" + s.episodes.get(k));
                        }
                        return;
                    }
                }
                // Check if consecutive seasons sum to targetCount
                int sum = 0;
                for (int i = 0; i < loadedSeasons.size(); i++) {
                    sum += loadedSeasons.get(i).episodes.size();
                    if (sum == targetCount) {
                        for (int j = 0; j <= i; j++) {
                            DownloadHistoryManager.SeasonInfo s = loadedSeasons.get(j);
                            for (int k = 0; k < s.episodes.size(); k++) {
                                selectedSet.add(s.se + ":" + s.episodes.get(k));
                            }
                        }
                        return;
                    }
                }
                // Otherwise select first targetCount episodes across seasons
                int rem = targetCount;
                for (int i = 0; i < loadedSeasons.size() && rem > 0; i++) {
                    DownloadHistoryManager.SeasonInfo s = loadedSeasons.get(i);
                    for (int k = 0; k < s.episodes.size() && rem > 0; k++) {
                        selectedSet.add(s.se + ":" + s.episodes.get(k));
                        rem--;
                    }
                }
                // Never pad a catalog selection with episodes that do not exist.
            }
        };

        renderSeasonsRef[0] = new Runnable() {
            @Override
            public void run() {
                seasonsContainer.removeAllViews();
                int totalCatalogEps = 0;
                for (int i = 0; i < loadedSeasons.size(); i++) {
                    totalCatalogEps += loadedSeasons.get(i).episodes.size();
                }
                boolean catalogBacked = !loadedSeasons.isEmpty();
                for (DownloadHistoryManager.SeasonInfo info : loadedSeasons) catalogBacked &= info.catalogBacked;
                tvSubtitle.setText((catalogBacked ? "Catalog has " : "Unconfirmed episode list: ") + loadedSeasons.size() + " Season(s) ("
                        + totalCatalogEps + " EP total) · Screenshot #" + entry.rank
                        + " showed " + entry.episodes + " EP (" + entry.sizeText + ").\n"
                        + "Tap a Season button to toggle a whole season, or tap any episode chip:");
                tvSelectionSummary.setText("Selected: " + selectedSet.size()
                        + " EP · Highest available quality for each; catalog sizes sync after confirming.");

                for (int sIdx = 0; sIdx < loadedSeasons.size(); sIdx++) {
                    final DownloadHistoryManager.SeasonInfo sInfo = loadedSeasons.get(sIdx);
                    LinearLayout seasonBox = new LinearLayout(dialogCtx);
                    seasonBox.setOrientation(LinearLayout.VERTICAL);
                    seasonBox.setBackground(roundRect("#1B1F2C", dp(dialogCtx, 8), "#2B3246"));
                    int sPad = dp(dialogCtx, 8);
                    seasonBox.setPadding(sPad, sPad, sPad, sPad);
                    LinearLayout.LayoutParams sbLp = new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                    sbLp.bottomMargin = dp(dialogCtx, 8);

                    int selectedInSeason = 0;
                    for (int k = 0; k < sInfo.episodes.size(); k++) {
                        String key = sInfo.se + ":" + sInfo.episodes.get(k);
                        if (selectedSet.contains(key)) selectedInSeason++;
                    }
                    final boolean allSeasonSelected =
                            !sInfo.episodes.isEmpty() && selectedInSeason == sInfo.episodes.size();

                    LinearLayout seasonHeader = new LinearLayout(dialogCtx);
                    seasonHeader.setOrientation(LinearLayout.HORIZONTAL);
                    seasonHeader.setGravity(Gravity.CENTER_VERTICAL);

                    TextView tvSeasonTitle = new TextView(dialogCtx);
                    tvSeasonTitle.setText("Season " + sInfo.se + "  (" + selectedInSeason
                            + " / " + sInfo.episodes.size() + " EP selected)");
                    tvSeasonTitle.setTextColor(allSeasonSelected
                            ? Color.parseColor("#6BFFB8")
                            : Color.WHITE);
                    tvSeasonTitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f);
                    tvSeasonTitle.setTypeface(Typeface.DEFAULT_BOLD);
                    seasonHeader.addView(tvSeasonTitle, new LinearLayout.LayoutParams(
                            0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

                    TextView btnToggleSeason = createPillButton(
                            dialogCtx,
                            allSeasonSelected ? "✓ Whole Season " + sInfo.se : "+ Select Season " + sInfo.se,
                            allSeasonSelected ? "#00C88C" : "#283044",
                            allSeasonSelected ? "#000000" : "#D0D8EA");
                    btnToggleSeason.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            for (int k = 0; k < sInfo.episodes.size(); k++) {
                                String key = sInfo.se + ":" + sInfo.episodes.get(k);
                                if (allSeasonSelected) {
                                    selectedSet.remove(key);
                                } else {
                                    selectedSet.add(key);
                                }
                            }
                            renderSeasonsRef[0].run();
                        }
                    });
                    seasonHeader.addView(btnToggleSeason, new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.WRAP_CONTENT, dp(dialogCtx, 28)));

                    seasonBox.addView(seasonHeader, new LinearLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

                    // Grid of episode chips (5 per row)
                    int cols = 5;
                    LinearLayout currentRow = null;
                    for (int k = 0; k < sInfo.episodes.size(); k++) {
                        if (k % cols == 0) {
                            currentRow = new LinearLayout(dialogCtx);
                            currentRow.setOrientation(LinearLayout.HORIZONTAL);
                            LinearLayout.LayoutParams rowLp = new LinearLayout.LayoutParams(
                                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                            rowLp.topMargin = dp(dialogCtx, 6);
                            seasonBox.addView(currentRow, rowLp);
                        }
                        final int epNum = sInfo.episodes.get(k).intValue();
                        final String key = sInfo.se + ":" + epNum;
                        final boolean isChecked = selectedSet.contains(key);

                        TextView chip = new TextView(dialogCtx);
                        chip.setText((isChecked ? "✓ " : "") + "E" + epNum);
                        chip.setGravity(Gravity.CENTER);
                        chip.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11.5f);
                        chip.setTypeface(Typeface.DEFAULT_BOLD);
                        chip.setTextColor(isChecked ? Color.BLACK : Color.parseColor("#D0D8EA"));
                        chip.setBackground(roundRect(
                                isChecked ? "#00C88C" : "#242A3A",
                                dp(dialogCtx, 6),
                                isChecked ? "#00C88C" : "#384158"));
                        chip.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                if (selectedSet.contains(key)) {
                                    selectedSet.remove(key);
                                } else {
                                    selectedSet.add(key);
                                }
                                renderSeasonsRef[0].run();
                            }
                        });

                        LinearLayout.LayoutParams chipLp = new LinearLayout.LayoutParams(
                                0, dp(dialogCtx, 30), 1.0f);
                        if (k % cols < cols - 1) {
                            chipLp.rightMargin = dp(dialogCtx, 4);
                        }
                        currentRow.addView(chip, chipLp);
                    }
                    // Pad incomplete last row with invisible spacers so chip widths stay uniform
                    int remCols = sInfo.episodes.size() % cols;
                    if (remCols > 0 && currentRow != null) {
                        for (int padIdx = remCols; padIdx < cols; padIdx++) {
                            View spacer = new View(dialogCtx);
                            LinearLayout.LayoutParams spLp = new LinearLayout.LayoutParams(
                                    0, dp(dialogCtx, 30), 1.0f);
                            if (padIdx < cols - 1) spLp.rightMargin = dp(dialogCtx, 4);
                            currentRow.addView(spacer, spLp);
                        }
                    }

                    seasonsContainer.addView(seasonBox, sbLp);
                }

                // Add Season / Extra Episodes button at bottom of scroll
                TextView btnAddSeason = createPillButton(
                        dialogCtx, "+ Add Season / Episodes (verify availability later)", "#222838", "#9FB4DF");
                LinearLayout.LayoutParams addLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, dp(dialogCtx, 32));
                btnAddSeason.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        int nextSe = loadedSeasons.size() + 1;
                        loadedSeasons.add(new DownloadHistoryManager.SeasonInfo(nextSe, Math.max(10, entry.episodes)));
                        renderSeasonsRef[0].run();
                    }
                });
                seasonsContainer.addView(btnAddSeason, addLp);
            }
        };

        btnFullSeries.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSet.clear();
                for (int i = 0; i < loadedSeasons.size(); i++) {
                    DownloadHistoryManager.SeasonInfo s = loadedSeasons.get(i);
                    for (int k = 0; k < s.episodes.size(); k++) {
                        selectedSet.add(s.se + ":" + s.episodes.get(k));
                    }
                }
                renderSeasonsRef[0].run();
            }
        });

        btnScreenshotCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                applyScreenshotDefaultSelection.run();
                renderSeasonsRef[0].run();
            }
        });

        btnRandomCount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                List<String> allKeys = new ArrayList<String>();
                for (int i = 0; i < loadedSeasons.size(); i++) {
                    DownloadHistoryManager.SeasonInfo s = loadedSeasons.get(i);
                    for (int k = 0; k < s.episodes.size(); k++) {
                        allKeys.add(s.se + ":" + s.episodes.get(k));
                    }
                }
                Collections.shuffle(allKeys, new Random());
                selectedSet.clear();
                int count = Math.min(Math.max(1, entry.episodes), allKeys.size());
                for (int i = 0; i < count; i++) {
                    selectedSet.add(allKeys.get(i));
                }
                renderSeasonsRef[0].run();
            }
        });

        btnClearAll.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                selectedSet.clear();
                renderSeasonsRef[0].run();
            }
        });

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedSet.isEmpty()) {
                    Toast.makeText(dialogCtx, "Please select at least 1 episode", Toast.LENGTH_SHORT).show();
                    return;
                }
                List<int[]> pairs = new ArrayList<int[]>();
                for (String key : selectedSet) {
                    int colon = key.indexOf(':');
                    if (colon > 0) {
                        try {
                            int se = Integer.parseInt(key.substring(0, colon));
                            int ep = Integer.parseInt(key.substring(colon + 1));
                            pairs.add(new int[]{se, ep});
                        } catch (Throwable ignored) {}
                    }
                }
                Collections.sort(pairs, new java.util.Comparator<int[]>() {
                    @Override
                    public int compare(int[] a, int[] b) {
                        if (a[0] != b[0]) return a[0] - b[0];
                        return a[1] - b[1];
                    }
                });
                String spec = DownloadHistoryManager.formatEpisodesSpec(pairs);
                commitCandidateMatch(ctx, entry, cand, totalCandidates, spec, 0, triggerRedownloadAfter,
                        onVerified, operation);
                epDialog.dismiss();
            }
        });

        epDialog.setContentView(root, new ViewGroup.LayoutParams(dialogW, dialogH));
        Window w = epDialog.getWindow();
        if (w != null) {
            w.setBackgroundDrawableResource(android.R.color.transparent);
            w.setLayout(dialogW, dialogH);
        }
        epDialog.show();

        DETAILS_POOL.execute(new Runnable() {
            @Override
            public void run() {
                final List<DownloadHistoryManager.SeasonInfo> fetched =
                        DownloadHistoryManager.fetchSeriesSeasons(cand.subjectId, entry.episodes);
                getMainHandler().post(new Runnable() {
                    @Override
                    public void run() {
                        if (!active(ctx, operation) || !epDialog.isShowing()) return;
                        loadedSeasons.clear();
                        loadedSeasons.addAll(fetched);
                        if (selectedSet.isEmpty()) {
                            applyScreenshotDefaultSelection.run();
                        }
                        renderSeasonsRef[0].run();
                    }
                });
            }
        });
    }

    private static void updateCandidateMetaText(
            TextView tvSubMeta,
            DownloadHistoryManager.HistoryEntry entry,
            DownloadHistoryManager.CandidateSubject cand) {
        StringBuilder sb = new StringBuilder();
        sb.append("Release: ").append(cand.releaseDate.isEmpty() ? "Unknown" : cand.releaseDate);
        if (!cand.imdbRate.isEmpty()) sb.append(" · ★ ").append(cand.imdbRate);
        if (cand.durationSeconds > 0) {
            int mins = cand.durationSeconds / 60;
            sb.append(" · ").append(mins).append(" min");
        }
        if (cand.totalEpisodes > 0 && cand.subjectType == 2) {
            sb.append(" · ").append(cand.totalEpisodes).append(" EPs");
        }
        if (!cand.countryName.isEmpty()) sb.append(" · ").append(cand.countryName);
        if (!cand.genre.isEmpty()) sb.append(" · ").append(cand.genre);
        sb.append("\nHistory Size: ").append(entry.sizeText);
        if (entry.resolution > 0) sb.append(" (").append(entry.resolution).append("P)");
        if (!cand.resolutionSummary.isEmpty()) {
            sb.append("  |  Catalog Sizes: ").append(cand.resolutionSummary);
        }
        if (cand.catalogCapability == CatalogSubjectCapability.NO_RESOURCES) {
            sb.append("\n⚠ Trailer-only catalog entry: no episode/movie files (0 B). Pick another match.");
        }
        tvSubMeta.setText(sb.toString());
    }

    private static void populatePicturesStrip(
            final Context ctx,
            final LinearLayout picStrip,
            final DownloadHistoryManager.CandidateSubject cand,
            final HistoryMatcherRequests.Operation operation,
            final boolean expanded) {
        picStrip.removeAllViews();
        final List<String> pictures = new ArrayList<String>(cand.pictureUrls);
        if (pictures.isEmpty() && !cand.coverUrl.isEmpty()) pictures.add(cand.coverUrl);
        int limit = expanded ? pictures.size() : Math.min(3, pictures.size());
        for (int i = 0; i < limit; i++) {
            final String imgUrl = pictures.get(i);
            final ImageView iv = new ImageView(ctx);
            int w = (i == 0) ? dp(ctx, 82) : dp(ctx, 130);
            int h = dp(ctx, 110);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(w, h);
            lp.rightMargin = dp(ctx, 6);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            iv.setBackground(roundRect("#101218", dp(ctx, 4), "#2C3040"));
            iv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showFullScreenImageDialog(ctx, cand.title + " (" + cand.getYear() + ")", imgUrl);
                }
            });
            picStrip.addView(iv, lp);
            String thumbnail = i == 0 && !cand.thumbnailUrl.isEmpty() ? cand.thumbnailUrl : imgUrl;
            loadImageAsync(thumbnail, iv, operation, false);
        }
        if (limit < pictures.size()) {
            TextView more = createPillButton(ctx, "+" + (pictures.size() - limit) + " pictures", "#273344", "#B8DBFF");
            more.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View view) { if (active(ctx, operation)) populatePicturesStrip(ctx, picStrip, cand, operation, true); }
            });
            picStrip.addView(more);
        }
    }

    private static void showFullScreenImageDialog(Context ctx, String title, String imageUrl) {
        final Dialog d = new Dialog(ctx);
        final HistoryMatcherRequests.Operation imageLifetime = new HistoryMatcherRequests.Operation();
        d.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override public void onDismiss(DialogInterface dialog) { imageLifetime.cancel(); }
        });
        d.requestWindowFeature(Window.FEATURE_NO_TITLE);
        LinearLayout box = new LinearLayout(ctx);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundColor(Color.parseColor("#0D0E12"));
        box.setPadding(dp(ctx, 10), dp(ctx, 10), dp(ctx, 10), dp(ctx, 10));

        LinearLayout header = new LinearLayout(ctx);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);

        TextView tv = new TextView(ctx);
        tv.setText(title);
        tv.setTextColor(Color.WHITE);
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        header.addView(tv, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f));

        TextView close = createPillButton(ctx, "Close ✕", "#2A2D3A", "#FF8A8A");
        close.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                d.dismiss();
            }
        });
        header.addView(close, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, dp(ctx, 28)));
        box.addView(header);

        ImageView fullIv = new ImageView(ctx);
        fullIv.setScaleType(ImageView.ScaleType.FIT_CENTER);
        LinearLayout.LayoutParams ivLp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, dp(ctx, 420));
        ivLp.topMargin = dp(ctx, 8);
        box.addView(fullIv, ivLp);
        loadImageAsync(imageUrl, fullIv, imageLifetime, true);

        d.setContentView(box);
        Window win = d.getWindow();
        if (win != null) {
            DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
            WindowManager.LayoutParams wlp = win.getAttributes();
            wlp.width = (int) (dm.widthPixels * 0.94f);
            wlp.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            win.setAttributes(wlp);
        }
        d.show();
    }

    private static void startVideoPlayback(
            final Context ctx,
            final VideoView videoView,
            final TextView tvPlayerStatus,
            final TextView btnPlayPause,
            final boolean[] playerTracking,
            final Runnable updateSeekLoop,
            final String label,
            final String url) {
        try {
            playerTracking[0] = false;
            videoView.stopPlayback();
            tvPlayerStatus.setText("Buffering " + label + "...");
            btnPlayPause.setText("Pause");
            videoView.setVideoURI(Uri.parse(url));
            videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                @Override
                public void onPrepared(MediaPlayer mp) {
                    tvPlayerStatus.setText("Playing " + label);
                    videoView.start();
                    playerTracking[0] = true;
                    getMainHandler().post(updateSeekLoop);
                }
            });
            videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                @Override
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    tvPlayerStatus.setText("Preview playback error (" + what + ") for " + label);
                    return true;
                }
            });
            videoView.requestFocus();
        } catch (Throwable t) {
            tvPlayerStatus.setText("Unable to start preview: " + t.getMessage());
        }
    }

    private static void loadImageAsync(String url, ImageView target) {
        loadImageAsync(url, target, null, false);
    }

    private static void loadImageAsync(final String url, ImageView target,
            final HistoryMatcherRequests.Operation operation, final boolean full) {
        if (url == null || url.isEmpty() || target == null || (operation != null && operation.isCancelled())) return;
        final int edge = full ? 1024 : 192;
        final String key = url + "|" + edge;
        final HistoryMatcherCache<Bitmap> cache = full ? FULL_IMAGE_CACHE : THUMB_CACHE;
        target.setTag(key);
        Bitmap cached = cache.get(key);
        if (cached != null && !cached.isRecycled()) { target.setImageBitmap(cached); return; }
        if (FAILED_IMAGES.get(key) != null) return;
        final java.lang.ref.WeakReference<ImageView> reference = new java.lang.ref.WeakReference<ImageView>(target);
        IMAGE_POOL.execute(new Runnable() {
            @Override public void run() {
                if (operation != null && operation.isCancelled()) return;
                final Bitmap bitmap = cache.getOrLoad(key, new java.util.concurrent.Callable<Bitmap>() {
                    @Override public Bitmap call() throws Exception {
                        HttpURLConnection conn = null;
                        try {
                            conn = (HttpURLConnection) new URL(url).openConnection();
                            conn.setConnectTimeout(5000); conn.setReadTimeout(5000);
                            conn.setRequestProperty("User-Agent", "Mozilla/5.0");
                            if (conn.getResponseCode() < 200 || conn.getResponseCode() >= 300) return null;
                            long deadline = System.nanoTime() + 8_000_000_000L;
                            InputStream input = conn.getInputStream();
                            try {
                                ByteArrayOutputStream out = new ByteArrayOutputStream(); byte[] buffer = new byte[8192]; int n;
                                while ((n = input.read(buffer)) >= 0) {
                                    if (out.size() + n > 8 * 1024 * 1024 || System.nanoTime() > deadline) return null;
                                    out.write(buffer, 0, n);
                                }
                                byte[] bytes = out.toByteArray();
                                BitmapFactory.Options options = new BitmapFactory.Options(); options.inJustDecodeBounds = true;
                                BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
                                if (options.outWidth <= 0 || options.outHeight <= 0) return null;
                                options.inSampleSize = 1;
                                while (options.outWidth / options.inSampleSize > edge || options.outHeight / options.inSampleSize > edge) options.inSampleSize *= 2;
                                options.inJustDecodeBounds = false; options.inPreferredConfig = Bitmap.Config.RGB_565;
                                return BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
                            } finally { input.close(); }
                        } finally { if (conn != null) conn.disconnect(); }
                    }
                });
                if (bitmap == null) { FAILED_IMAGES.put(key, Boolean.TRUE); return; }
                getMainHandler().post(new Runnable() {
                    @Override public void run() {
                        ImageView target = reference.get();
                        if (target != null && key.equals(target.getTag()) && active(target.getContext(), operation)) target.setImageBitmap(bitmap);
                    }
                });
            }
        });
    }

    private static TextView createPillButton(Context ctx, String text, String bgHex, String fgHex) {
        TextView tv = new TextView(ctx);
        tv.setText(text);
        tv.setTextColor(Color.parseColor(fgHex));
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        tv.setGravity(Gravity.CENTER);
        tv.setPadding(dp(ctx, 10), dp(ctx, 4), dp(ctx, 10), dp(ctx, 4));
        tv.setBackground(roundRect(bgHex, dp(ctx, 6), "#383E52"));
        return tv;
    }

    private static GradientDrawable roundRect(String fillHex, int radiusPx, String strokeHex) {
        GradientDrawable gd = new GradientDrawable();
        gd.setColor(Color.parseColor(fillHex));
        gd.setCornerRadius(radiusPx);
        if (strokeHex != null && !strokeHex.isEmpty()) {
            gd.setStroke(2, Color.parseColor(strokeHex));
        }
        return gd;
    }

    private static String formatMs(int ms) {
        int totalSec = Math.max(0, ms / 1000);
        int mins = totalSec / 60;
        int secs = totalSec % 60;
        return String.format(Locale.US, "%d:%02d", Integer.valueOf(mins), Integer.valueOf(secs));
    }

    private static int dp(Context context, int dp) {
        return (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }
}
