.class final LX/2057;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/ViewTreeObserver$OnScrollChangedListener;
.implements Ljava/lang/Runnable;


# instance fields
.field private final container:Landroid/widget/LinearLayout;

.field private pending:Z


# direct methods
.method static constructor <clinit>()V
    .locals 52

    const/16 v0, 0x2f

    invoke-static {v0}, Lcom/GETMODPC;->classesInit0(I)V

    return-void
.end method

.method constructor <init>(Landroid/widget/LinearLayout;)V
    .locals 51

    move-object/from16 v1, p1

    move-object/from16 v0, p0

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, LX/2057;->container:Landroid/widget/LinearLayout;

    return-void
.end method

.method public static native nnco(Ljava/lang/Object;)Landroid/widget/LinearLayout;
.end method

.method public static native nooc(Ljava/lang/Object;)Z
.end method

.method public static native oson(Ljava/lang/Object;)V
.end method


# virtual methods
.method public native onScrollChanged()V
.end method

.method public native run()V
.end method
