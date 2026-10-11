.class final LX/2022;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX/2014;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "Config"
.end annotation


# static fields
.field static final COLOR_BACKGROUND:Ljava/lang/String;

.field static final COLOR_BUTTON_EXIT:Ljava/lang/String;

.field static final COLOR_BUTTON_UPDATE:Ljava/lang/String;

.field static final COLOR_CONTENT_TEXT:Ljava/lang/String;

.field static final COLOR_DARK_BACKGROUND:Ljava/lang/String;

.field static final COLOR_DARK_BUTTON_EXIT:Ljava/lang/String;

.field static final COLOR_DARK_BUTTON_UPDATE:Ljava/lang/String;

.field static final COLOR_DARK_CONTENT_TEXT:Ljava/lang/String;

.field static final COLOR_DARK_EXIT_TEXT:Ljava/lang/String;

.field static final COLOR_DARK_SUBTITLE_TEXT:Ljava/lang/String;

.field static final COLOR_DARK_TITLE_TEXT:Ljava/lang/String;

.field static final COLOR_DARK_UPDATE_TEXT:Ljava/lang/String;

.field static final COLOR_EXIT_TEXT:Ljava/lang/String;

.field static final COLOR_SUBTITLE_TEXT:Ljava/lang/String;

.field static final COLOR_TITLE_TEXT:Ljava/lang/String;

.field static final COLOR_UPDATE_TEXT:Ljava/lang/String;

.field private static final short:[S


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x36

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    const v0, 0x70

    new-array v0, v0, [S

    fill-array-data v0, :array_0

    sput-object v0, LX/2022;->short:[S

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v11

    const v14, 0x57c

    const v12, 0x0

    const v13, 0x7

    invoke-static/range {v11 .. v14}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v11

    move-object/from16 v0, v11

    sput-object v0, LX/2022;->COLOR_BACKGROUND:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v26

    const v29, 0xa32

    const v27, 0x7

    const v28, 0x7

    invoke-static/range {v26 .. v29}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v26

    move-object/from16 v0, v26

    sput-object v0, LX/2022;->COLOR_BUTTON_EXIT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v14

    const v17, 0xb5c

    const v15, 0xe

    const v16, 0x7

    invoke-static/range {v14 .. v17}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v0, v14

    sput-object v0, LX/2022;->COLOR_BUTTON_UPDATE:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v33

    const v36, 0x164

    const v34, 0x15

    const v35, 0x7

    invoke-static/range {v33 .. v36}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v33

    move-object/from16 v0, v33

    sput-object v0, LX/2022;->COLOR_CONTENT_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v40

    const v43, 0x372

    const v41, 0x1c

    const v42, 0x7

    invoke-static/range {v40 .. v43}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v40

    move-object/from16 v0, v40

    sput-object v0, LX/2022;->COLOR_DARK_BACKGROUND:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v39

    const v42, 0xad0

    const v40, 0x23

    const v41, 0x7

    invoke-static/range {v39 .. v42}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v39

    move-object/from16 v0, v39

    sput-object v0, LX/2022;->COLOR_DARK_BUTTON_EXIT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v32

    const v35, 0x43e

    const v33, 0x2a

    const v34, 0x7

    invoke-static/range {v32 .. v35}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v32

    move-object/from16 v0, v32

    sput-object v0, LX/2022;->COLOR_DARK_BUTTON_UPDATE:Ljava/lang/String;

    invoke-static {}, LX/2022;->scss()[S

    move-result-object v6

    const v9, 0x2db

    const v7, 0x31

    const v8, 0x7

    invoke-static/range {v6 .. v9}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v6

    move-object/from16 v0, v6

    sput-object v0, LX/2022;->COLOR_DARK_CONTENT_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v34

    const v37, 0xccb

    const v35, 0x38

    const v36, 0x7

    invoke-static/range {v34 .. v37}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v34

    move-object/from16 v0, v34

    sput-object v0, LX/2022;->COLOR_DARK_EXIT_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v30

    const v33, 0x4af

    const v31, 0x3f

    const v32, 0x7

    invoke-static/range {v30 .. v33}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v30

    move-object/from16 v0, v30

    sput-object v0, LX/2022;->COLOR_DARK_SUBTITLE_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v34

    const v37, 0x316

    const v35, 0x46

    const v36, 0x7

    invoke-static/range {v34 .. v37}, LX/2106;->soco([SIII)Ljava/lang/String;

    move-result-object v34

    move-object/from16 v0, v34

    sput-object v0, LX/2022;->COLOR_DARK_TITLE_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v35

    const v38, 0x2e7

    const v36, 0x4d

    const v37, 0x7

    invoke-static/range {v35 .. v38}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v35

    move-object/from16 v0, v35

    sput-object v0, LX/2022;->COLOR_DARK_UPDATE_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v36

    const v39, 0x508

    const v37, 0x54

    const v38, 0x7

    invoke-static/range {v36 .. v39}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v36

    move-object/from16 v0, v36

    sput-object v0, LX/2022;->COLOR_EXIT_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v24

    const v27, 0x6f6

    const v25, 0x5b

    const v26, 0x7

    invoke-static/range {v24 .. v27}, LX/2105;->nons([SIII)Ljava/lang/String;

    move-result-object v24

    move-object/from16 v0, v24

    sput-object v0, LX/2022;->COLOR_SUBTITLE_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v19

    const v22, 0x82c

    const v20, 0x62

    const v21, 0x7

    invoke-static/range {v19 .. v22}, LX/2104;->oson([SIII)Ljava/lang/String;

    move-result-object v19

    move-object/from16 v0, v19

    sput-object v0, LX/2022;->COLOR_TITLE_TEXT:Ljava/lang/String;

    invoke-static/range {}, LX/2022;->scss()[S

    move-result-object v19

    const v22, 0x770

    const v20, 0x69

    const v21, 0x7

    invoke-static/range {v19 .. v22}, LX/2103;->nono([SIII)Ljava/lang/String;

    move-result-object v19

    move-object/from16 v0, v19

    sput-object v0, LX/2022;->COLOR_UPDATE_TEXT:Ljava/lang/String;

    return-void

    :array_0
    .array-data 2
        0x55fs
        0x53as
        0x53as
        0x53as
        0x53as
        0x53as
        0x53as
        0xa11s
        0xa00s
        0xa77s
        0xa07s
        0xa70s
        0xa74s
        0xa74s
        0xb7fs
        0xb6es
        0xb6ds
        0xb65s
        0xb6as
        0xb1as
        0xb6fs
        0x147s
        0x122s
        0x122s
        0x122s
        0x122s
        0x122s
        0x122s
        0x351s
        0x340s
        0x343s
        0x340s
        0x343s
        0x340s
        0x343s
        0xaf3s
        0xa96s
        0xa96s
        0xa96s
        0xa96s
        0xa96s
        0xa96s
        0x41ds
        0x40cs
        0x40fs
        0x407s
        0x408s
        0x478s
        0x40ds
        0x2f8s
        0x29ds
        0x29ds
        0x29ds
        0x29ds
        0x29ds
        0x29ds
        0xce8s
        0xc8es
        0xc8es
        0xc8es
        0xc8es
        0xc8es
        0xc8es
        0x48cs
        0x4e9s
        0x4e9s
        0x4e9s
        0x4e9s
        0x4e9s
        0x4e9s
        0x335s
        0x350s
        0x350s
        0x350s
        0x350s
        0x350s
        0x350s
        0x2c4s
        0x2a1s
        0x2a1s
        0x2a1s
        0x2a1s
        0x2a1s
        0x2a1s
        0x52bs
        0x54es
        0x54es
        0x54es
        0x54es
        0x54es
        0x54es
        0x6d5s
        0x6b0s
        0x6b0s
        0x6b0s
        0x6b0s
        0x6b0s
        0x6b0s
        0x80fs
        0x86as
        0x86as
        0x86as
        0x86as
        0x86as
        0x86as
        0x753s
        0x736s
        0x736s
        0x736s
        0x736s
        0x736s
        0x736s
    .end array-data
.end method

.method private constructor <init>()V
    .locals 51

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static native scss()[S
.end method
