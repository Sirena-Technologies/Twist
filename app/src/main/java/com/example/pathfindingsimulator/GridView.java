package com.example.pathfindingsimulator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.AsyncTask;
import androidx.core.view.ViewCompat;

import androidx.core.view.InputDeviceCompat;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.example.pathfindingsimulator.Graph.Graph;
import java.lang.reflect.Array;

public class GridView extends View {
    public int[] Direction_angles;
    final int animationtime = 1;
    int cols = 35;
    //async dijkstrathread = new async();
    String[] directions = {"front", "front", "front", "front", "front"};
    //Graph graph;
    int[][] grid = {new int[]{3, 3, 3, 3, 3, 3, 3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new int[]{0, 3, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 0, 3, 3, 0, 3, 3, 3, 0, 0, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 3, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 0, 3, 3, 0, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 0, 3, 3, 0, 3, 3, 3, 0, 3, 3, 3, 0, 0, 0, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0, 3, 0, 3, 3, 3, 3, 3, 3, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 0, 0, 3, 3, 0, 0, 3, 3, 3, 3, 0, 3, 3, 3, 0, 0, 3, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 0, 3, 3, 3, 0, 0, 3, 3, 3, 3, 0, 3, 3, 3, 0, 3, 3, 3, 0, 0, 0, 3, 3, 3, 3, 3, 0}, new int[]{0, 3, 3, 3, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 3, 3, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 3, 3, 0, 3, 3, 0, 0, 0, 3, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0}, new int[]{0, 0, 0, 0, 3, 3, 3, 0, 0, 0, 3, 3, 0, 0, 3, 3, 3, 3, 0, 3, 3, 0, 0, 0, 3, 3, 0, 0, 0, 3, 3, 3, 0, 0, 0}, new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}};
    float height;
    int i;
    int j;
    int no_of_steps;
    Paint paint = new Paint();
    int rows = 15;
    int[] start = new int[2];
    int startClicked = 0;
    int start_x;
    int start_y;
    public boolean status = false;
    int[] stop = new int[2];
    int stopClicked = 0;
    int stop_x;
    int stop_y;
    int[][] temp_coordinates = ((int[][]) Array.newInstance(int.class, new int[]{2, 100}));
    int[][] temp_points = ((int[][]) Array.newInstance(int.class, new int[]{100, 2}));
    int[] test = new int[2];
    float tileHeight;
    float tileWidth;
    float width;

    public GridView(Context context) {
        super(context);
        init((AttributeSet) null, 0);
    }

    public GridView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs, 0);
    }

    public GridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(attrs, defStyle);
    }

    public void init(AttributeSet attrs, int defStyle) {
        this.paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.paint.setAntiAlias(true);
    }

    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.tileWidth = this.width / ((float) this.cols);
        this.tileHeight = this.height / ((float) this.rows);
        this.paint.setStyle(Paint.Style.STROKE);
        canvas.drawRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), this.paint);
        int border = 0;
        int r = 0;
        while (r < this.rows) {
            int border2 = border;
            for (int c = 0; c < this.cols; c++) {
                this.paint.setStyle(Paint.Style.FILL);
                switch (this.grid[r][c]) {
                    case 0:
                        this.paint.setColor(-1);
                        break;
                    case 1:
                        this.paint.setColor(-3388324);
                        break;
                    case 2:
                        this.paint.setColor(-14013910);
                        break;
                    case 3:
                        this.paint.setColor(-4473409);
                        break;
                    case 4:
                        this.paint.setColor(-817252);
                        border2 = 1;
                        break;
                    case 5:
                        border2 = 1;
                        break;
                    case 6:
                        this.paint.setColor(-9342093);
                        border2 = 1;
                        break;
                }
                canvas.drawRect(((float) c) * this.tileWidth, ((float) r) * this.tileHeight, (((float) c) * this.tileWidth) + this.tileWidth, (((float) r) * this.tileHeight) + this.tileHeight, this.paint);
            }
            r++;
            border = border2;
        }
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        this.width = (float) View.MeasureSpec.getSize(widthMeasureSpec);
        this.height = (float) View.MeasureSpec.getSize(heightMeasureSpec);
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int c = (int) (x / this.tileWidth);
            int r = (int) (y / this.tileHeight);
            if (this.startClicked == 1) {
                if (this.grid[r][c] == 3) {
                    this.grid[r][c] = 3;
                } else {
                    this.grid[r][c] = 1;
                    this.start[0] = r;
                    this.start[1] = c;
                }
                this.start_x = c;
                this.start_y = r;
                this.startClicked = 0;
            } else if (this.stopClicked == 1) {
                if (this.grid[r][c] == 3) {
                    this.grid[r][c] = 3;
                } else {
                    this.grid[r][c] = 2;
                    this.stop[0] = r;
                    this.stop[1] = c;
                }
                this.stop_x = c;
                this.stop_y = r;
                this.stopClicked = 0;
            } else if (!(this.grid[r][c] == 1 || this.grid[r][c] == 2)) {
                if (this.grid[r][c] == 3) {
                    this.grid[r][c] = 3;
                } else {
                    this.grid[r][c] = 0;
                }
            }
        }
        invalidate();
        return true;
    }

    /*
    public String Dijkstra() {
        System.gc();
        getGraph();
        this.dijkstrathread = new async();
        this.dijkstrathread.execute(new Void[0]);
        getGraph();
        return this.graph.Dijkstra(this.graph.getV((double) this.start_x, (double) this.start_y), this.graph.getV((double) this.stop_x, (double) this.stop_y));
    }
*/

    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Don't wrap MOVE or CONST insns: 0x022d: MOVE  (r8v4 'x8' int) = (r20v0 'x8' int)
        	at jadx.core.dex.instructions.args.InsnArg.wrapArg(InsnArg.java:164)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.assignInline(CodeShrinkVisitor.java:133)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.checkInline(CodeShrinkVisitor.java:118)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:65)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:43)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:35)
        */
    public void getGraph() {
        /*
            r37 = this;
            r0 = r37
            com.leartgjoni.app.pathfindingsimulator.Graph.Graph r1 = new com.leartgjoni.app.pathfindingsimulator.Graph.Graph
            r1.<init>()
            r2 = 0
            r8 = 0
            r3 = r2
            r2 = 0
        L_0x000b:
            r9 = r2
            int r2 = r0.rows
            r10 = 3
            if (r9 >= r2) goto L_0x0051
            r11 = r3
            r2 = 0
        L_0x0013:
            r12 = r2
            int r2 = r0.cols
            if (r12 >= r2) goto L_0x004d
            int[][] r2 = r0.grid
            r2 = r2[r9]
            r2 = r2[r12]
            if (r2 == r10) goto L_0x0027
            double r4 = (double) r12
            double r6 = (double) r9
            r2 = r1
            r3 = r11
            r2.addVertex(r3, r4, r6)
        L_0x0027:
            int[][] r2 = r0.grid
            r2 = r2[r9]
            r2 = r2[r12]
            r3 = 4
            if (r2 == r3) goto L_0x0042
            int[][] r2 = r0.grid
            r2 = r2[r9]
            r2 = r2[r12]
            r3 = 5
            if (r2 == r3) goto L_0x0042
            int[][] r2 = r0.grid
            r2 = r2[r9]
            r2 = r2[r12]
            r3 = 6
            if (r2 != r3) goto L_0x0048
        L_0x0042:
            int[][] r2 = r0.grid
            r2 = r2[r9]
            r2[r12] = r8
        L_0x0048:
            int r11 = r11 + 1
            int r2 = r12 + 1
            goto L_0x0013
        L_0x004d:
            int r2 = r9 + 1
            r3 = r11
            goto L_0x000b
        L_0x0051:
            r2 = 0
        L_0x0052:
            int r4 = r0.rows
            if (r2 >= r4) goto L_0x0264
            r4 = 0
        L_0x0057:
            int r5 = r0.cols
            if (r4 >= r5) goto L_0x025c
            int[][] r5 = r0.grid
            r5 = r5[r2]
            r5 = r5[r4]
            if (r5 != r10) goto L_0x0068
            r18 = r3
            goto L_0x0254
        L_0x0068:
            int r5 = r4 + -1
            int r6 = r2 + -1
            r7 = r4
            int r9 = r2 + -1
            int r11 = r4 + 1
            int r12 = r2 + -1
            int r13 = r4 + -1
            r14 = r2
            int r15 = r4 + 1
            r16 = r2
            int r8 = r4 + -1
            int r10 = r2 + 1
            r17 = r4
            r18 = r3
            int r3 = r2 + 1
            r19 = r3
            int r3 = r4 + 1
            r20 = r3
            int r3 = r2 + 1
            r21 = r14
            r22 = r15
            if (r5 < 0) goto L_0x00c2
            int r14 = r0.cols
            if (r5 >= r14) goto L_0x00c2
            if (r6 < 0) goto L_0x00c2
            int r14 = r0.rows
            if (r6 >= r14) goto L_0x00c2
            int[][] r14 = r0.grid
            r14 = r14[r6]
            r14 = r14[r5]
            r15 = 3
            if (r14 == r15) goto L_0x00c2
            double r14 = (double) r4
            r23 = r12
            r24 = r13
            double r12 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r12 = r1.getV(r14, r12)
            double r13 = (double) r5
            r26 = r10
            r25 = r11
            double r10 = (double) r6
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r10 = r1.getV(r13, r10)
            r13 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r1.addEdgeGrid(r12, r10, r13)
            goto L_0x00ca
        L_0x00c2:
            r26 = r10
            r25 = r11
            r23 = r12
            r24 = r13
        L_0x00ca:
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r7 < 0) goto L_0x00f5
            int r12 = r0.cols
            if (r7 >= r12) goto L_0x00f5
            if (r9 < 0) goto L_0x00f5
            int r12 = r0.rows
            if (r9 >= r12) goto L_0x00f5
            int[][] r12 = r0.grid
            r12 = r12[r9]
            r12 = r12[r7]
            r13 = 3
            if (r12 == r13) goto L_0x00f5
            double r12 = (double) r4
            double r14 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r12 = r1.getV(r12, r14)
            double r13 = (double) r7
            r27 = r5
            r28 = r6
            double r5 = (double) r9
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r5 = r1.getV(r13, r5)
            r1.addEdgeGrid(r12, r5, r10)
            goto L_0x00f9
        L_0x00f5:
            r27 = r5
            r28 = r6
        L_0x00f9:
            if (r25 < 0) goto L_0x012a
            int r5 = r0.cols
            r6 = r25
            if (r6 >= r5) goto L_0x0127
            if (r23 < 0) goto L_0x0127
            int r5 = r0.rows
            r12 = r23
            if (r12 >= r5) goto L_0x012e
            int[][] r5 = r0.grid
            r5 = r5[r12]
            r5 = r5[r6]
            r13 = 3
            if (r5 == r13) goto L_0x012e
            double r13 = (double) r4
            double r10 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r5 = r1.getV(r13, r10)
            double r10 = (double) r6
            double r13 = (double) r12
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r10 = r1.getV(r10, r13)
            r13 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r1.addEdgeGrid(r5, r10, r13)
            goto L_0x012e
        L_0x0127:
            r12 = r23
            goto L_0x012e
        L_0x012a:
            r12 = r23
            r6 = r25
        L_0x012e:
            if (r24 < 0) goto L_0x0169
            int r5 = r0.cols
            r10 = r24
            if (r10 >= r5) goto L_0x0162
            if (r21 < 0) goto L_0x0162
            int r5 = r0.rows
            r11 = r21
            if (r11 >= r5) goto L_0x015d
            int[][] r5 = r0.grid
            r5 = r5[r11]
            r5 = r5[r10]
            r13 = 3
            if (r5 == r13) goto L_0x015d
            double r13 = (double) r4
            r29 = r6
            double r5 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r5 = r1.getV(r13, r5)
            double r13 = (double) r10
            r30 = r7
            double r6 = (double) r11
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r6 = r1.getV(r13, r6)
            r13 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r1.addEdgeGrid(r5, r6, r13)
            goto L_0x0171
        L_0x015d:
            r29 = r6
            r30 = r7
            goto L_0x0171
        L_0x0162:
            r29 = r6
            r30 = r7
            r11 = r21
            goto L_0x0171
        L_0x0169:
            r29 = r6
            r30 = r7
            r11 = r21
            r10 = r24
        L_0x0171:
            if (r22 < 0) goto L_0x01ac
            int r5 = r0.cols
            r6 = r22
            if (r6 >= r5) goto L_0x01a5
            r5 = r16
            if (r5 < 0) goto L_0x01a0
            int r7 = r0.rows
            if (r5 >= r7) goto L_0x01a0
            int[][] r7 = r0.grid
            r7 = r7[r5]
            r7 = r7[r6]
            r13 = 3
            if (r7 == r13) goto L_0x01a0
            double r13 = (double) r4
            r31 = r9
            r32 = r10
            double r9 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r7 = r1.getV(r13, r9)
            double r9 = (double) r6
            double r13 = (double) r5
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r9 = r1.getV(r9, r13)
            r13 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r1.addEdgeGrid(r7, r9, r13)
            goto L_0x01b4
        L_0x01a0:
            r31 = r9
            r32 = r10
            goto L_0x01b4
        L_0x01a5:
            r31 = r9
            r32 = r10
            r5 = r16
            goto L_0x01b4
        L_0x01ac:
            r31 = r9
            r32 = r10
            r5 = r16
            r6 = r22
        L_0x01b4:
            if (r8 < 0) goto L_0x01e9
            int r7 = r0.cols
            if (r8 >= r7) goto L_0x01e9
            if (r26 < 0) goto L_0x01e9
            int r7 = r0.rows
            r9 = r26
            if (r9 >= r7) goto L_0x01e4
            int[][] r7 = r0.grid
            r7 = r7[r9]
            r7 = r7[r8]
            r10 = 3
            if (r7 == r10) goto L_0x01e4
            double r13 = (double) r4
            r34 = r5
            r33 = r6
            double r5 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r5 = r1.getV(r13, r5)
            double r6 = (double) r8
            double r13 = (double) r9
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r6 = r1.getV(r6, r13)
            r13 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r1.addEdgeGrid(r5, r6, r13)
            goto L_0x01ef
        L_0x01e4:
            r34 = r5
            r33 = r6
            goto L_0x01ef
        L_0x01e9:
            r34 = r5
            r33 = r6
            r9 = r26
        L_0x01ef:
            r5 = r17
            if (r5 < 0) goto L_0x0223
            int r6 = r0.cols
            if (r5 >= r6) goto L_0x0223
            if (r19 < 0) goto L_0x0223
            int r6 = r0.rows
            r7 = r19
            if (r7 >= r6) goto L_0x021e
            int[][] r6 = r0.grid
            r6 = r6[r7]
            r6 = r6[r5]
            r10 = 3
            if (r6 == r10) goto L_0x021e
            double r13 = (double) r4
            r35 = r8
            r36 = r9
            double r8 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r6 = r1.getV(r13, r8)
            double r8 = (double) r5
            double r13 = (double) r7
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r8 = r1.getV(r8, r13)
            r9 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            r1.addEdgeGrid(r6, r8, r9)
            goto L_0x0229
        L_0x021e:
            r35 = r8
            r36 = r9
            goto L_0x0229
        L_0x0223:
            r35 = r8
            r36 = r9
            r7 = r19
        L_0x0229:
            if (r20 < 0) goto L_0x0254
            int r6 = r0.cols
            r8 = r20
            if (r8 >= r6) goto L_0x0254
            if (r3 < 0) goto L_0x0254
            int r6 = r0.rows
            if (r3 >= r6) goto L_0x0254
            int[][] r6 = r0.grid
            r6 = r6[r3]
            r6 = r6[r8]
            r9 = 3
            if (r6 == r9) goto L_0x0254
            double r13 = (double) r4
            double r9 = (double) r2
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r6 = r1.getV(r13, r9)
            double r9 = (double) r8
            double r13 = (double) r3
            com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r9 = r1.getV(r9, r13)
            r13 = 4608983858650965606(0x3ff6666666666666, double:1.4)
            r1.addEdgeGrid(r6, r9, r13)
        L_0x0254:
            int r4 = r4 + 1
            r3 = r18
            r8 = 0
            r10 = 3
            goto L_0x0057
        L_0x025c:
            r18 = r3
            int r2 = r2 + 1
            r8 = 0
            r10 = 3
            goto L_0x0052
        L_0x0264:
            r18 = r3
            r0.graph = r1
            r37.invalidate()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.leartgjoni.app.pathfindingsimulator.GridView.getGraph():void");
    }

    public void understand_route_length(int[][] coordinates) {
        this.i = 0;
        while (this.i < this.rows) {
            this.j = 0;
            while (this.j < this.cols) {
                if (coordinates[this.i][this.j] == 6) {
                    this.no_of_steps++;
                }
                this.j++;
            }
            this.i++;
        }
        this.no_of_steps++;
    }

    public int[] understand_angles(int[][] points) {
        int[] temp_angles = new int[points.length];
        this.i = 1;
        while (this.i < temp_angles.length) {
            if (points[this.i][0] - points[this.i - 1][0] > 0 && points[this.i][1] - points[this.i - 1][1] == 0) {
                temp_angles[this.i] = 270;
            }
            if (points[this.i][0] - points[this.i - 1][0] > 0 && points[this.i][1] - points[this.i - 1][1] > 0) {
                temp_angles[this.i] = 225;
            }
            if (points[this.i][0] - points[this.i - 1][0] == 0 && points[this.i][1] - points[this.i - 1][1] > 0) {
                temp_angles[this.i] = 180;
            }
            if (points[this.i][0] - points[this.i - 1][0] < 0 && points[this.i][1] - points[this.i - 1][1] > 0) {
                temp_angles[this.i] = 135;
            }
            if (points[this.i][0] - points[this.i - 1][0] < 0 && points[this.i][1] - points[this.i - 1][1] == 0) {
                temp_angles[this.i] = 90;
            }
            if (points[this.i][0] - points[this.i - 1][0] < 0 && points[this.i][1] - points[this.i - 1][1] < 0) {
                temp_angles[this.i] = 45;
            }
            if (points[this.i][0] - points[this.i - 1][0] == 0 && points[this.i][1] - points[this.i - 1][1] < 0) {
                temp_angles[this.i] = 0;
            }
            if (points[this.i][0] - points[this.i - 1][0] > 0 && points[this.i][1] - points[this.i - 1][1] < 0) {
                temp_angles[this.i] = 315;
            }
            this.i++;
        }
        temp_angles[0] = 90;
        return temp_angles;
    }

    public class async extends AsyncTask<Void, Void, Void> {
        public async() {
        }

        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v34, resolved type: java.lang.Object} */
        /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v0, resolved type: com.leartgjoni.app.pathfindingsimulator.Graph.Vertex} */
        /* access modifiers changed from: protected */
        /* JADX WARNING: Multi-variable type inference failed */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public java.lang.Void doInBackground(java.lang.Void... r17) {
            /*
                r16 = this;
                r1 = r16
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                com.leartgjoni.app.pathfindingsimulator.Graph.Graph r0 = r0.graph
                com.leartgjoni.app.pathfindingsimulator.GridView r2 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r2 = r2.start_x
                double r2 = (double) r2
                com.leartgjoni.app.pathfindingsimulator.GridView r4 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r4 = r4.start_y
                double r4 = (double) r4
                com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r2 = r0.getV(r2, r4)
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                com.leartgjoni.app.pathfindingsimulator.Graph.Graph r0 = r0.graph
                com.leartgjoni.app.pathfindingsimulator.GridView r3 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r3 = r3.stop_x
                double r3 = (double) r3
                com.leartgjoni.app.pathfindingsimulator.GridView r5 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r5 = r5.stop_y
                double r5 = (double) r5
                com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r3 = r0.getV(r3, r5)
                java.util.LinkedList r0 = new java.util.LinkedList
                r0.<init>()
                r4 = r0
                java.util.PriorityQueue r0 = new java.util.PriorityQueue
                r0.<init>()
                r5 = r0
                r5.add(r2)
                r6 = 0
                r2.d_value = r6
            L_0x0039:
                boolean r0 = r5.isEmpty()
                r6 = 1
                r8 = 2
                r9 = 0
                r10 = 1
                if (r0 != 0) goto L_0x011f
                boolean r0 = r16.isCancelled()
                if (r0 == 0) goto L_0x004c
                goto L_0x011f
            L_0x004c:
                java.lang.Object r0 = r5.poll()
                r11 = r0
                com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r11 = (com.leartgjoni.app.pathfindingsimulator.Graph.Vertex) r11
                r11.discovered = r10
                r4.add(r11)
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r12 = r11.y
                int r12 = (int) r12
                r0 = r0[r12]
                double r12 = r11.x
                int r12 = (int) r12
                r0 = r0[r12]
                if (r0 == r10) goto L_0x0087
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r12 = r11.y
                int r12 = (int) r12
                r0 = r0[r12]
                double r12 = r11.x
                int r12 = (int) r12
                r0 = r0[r12]
                if (r0 == r8) goto L_0x0087
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r12 = r11.y
                int r12 = (int) r12
                r0 = r0[r12]
                double r12 = r11.x
                int r12 = (int) r12
                r13 = 4
                r0[r12] = r13
            L_0x0087:
                java.lang.Void[] r0 = new java.lang.Void[r9]
                r1.publishProgress(r0)
                java.lang.Thread.sleep(r6)     // Catch:{ InterruptedException -> 0x0090 }
                goto L_0x0096
            L_0x0090:
                r0 = move-exception
                r12 = r0
                r0 = r12
                r0.printStackTrace()
            L_0x0096:
                if (r11 != r3) goto L_0x009a
                goto L_0x011f
            L_0x009a:
                r0 = 0
            L_0x009b:
                r12 = r0
                java.util.LinkedList<com.leartgjoni.app.pathfindingsimulator.Graph.Edge> r0 = r11.edges
                int r0 = r0.size()
                if (r12 >= r0) goto L_0x011d
                java.util.LinkedList<com.leartgjoni.app.pathfindingsimulator.Graph.Edge> r0 = r11.edges
                java.lang.Object r0 = r0.get(r12)
                r13 = r0
                com.leartgjoni.app.pathfindingsimulator.Graph.Edge r13 = (com.leartgjoni.app.pathfindingsimulator.Graph.Edge) r13
                com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r14 = r13.destination
                boolean r0 = r14.discovered
                if (r0 != 0) goto L_0x0112
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r6 = r14.y
                int r6 = (int) r6
                r0 = r0[r6]
                double r6 = r14.x
                int r6 = (int) r6
                r0 = r0[r6]
                if (r0 == r10) goto L_0x00e2
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r6 = r14.y
                int r6 = (int) r6
                r0 = r0[r6]
                double r6 = r14.x
                int r6 = (int) r6
                r0 = r0[r6]
                if (r0 == r8) goto L_0x00e2
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r6 = r14.y
                int r6 = (int) r6
                r0 = r0[r6]
                double r6 = r14.x
                int r6 = (int) r6
                r7 = 5
                r0[r6] = r7
            L_0x00e2:
                java.lang.Void[] r0 = new java.lang.Void[r9]
                r1.publishProgress(r0)
                r6 = 1
                java.lang.Thread.sleep(r6)     // Catch:{ InterruptedException -> 0x00ed }
                goto L_0x00f3
            L_0x00ed:
                r0 = move-exception
                r6 = r0
                r0 = r6
                r0.printStackTrace()
            L_0x00f3:
                double r6 = r14.d_value
                double r8 = r11.d_value
                r15 = r11
                double r10 = r13.weight
                double r8 = r8 + r10
                int r0 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r0 <= 0) goto L_0x0110
                r6 = r15
                double r7 = r6.d_value
                double r9 = r13.weight
                double r7 = r7 + r9
                r14.d_value = r7
                r14.parent = r6
                r5.remove(r14)
                r5.add(r14)
                goto L_0x0113
            L_0x0110:
                r6 = r15
                goto L_0x0113
            L_0x0112:
                r6 = r11
            L_0x0113:
                int r0 = r12 + 1
                r11 = r6
                r6 = 1
                r8 = 2
                r9 = 0
                r10 = 1
                goto L_0x009b
            L_0x011d:
                goto L_0x0039
            L_0x011f:
                r0 = r3
            L_0x0120:
                r6 = r0
                if (r6 == 0) goto L_0x019a
                boolean r0 = r16.isCancelled()
                if (r0 == 0) goto L_0x012a
                goto L_0x019a
            L_0x012a:
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r7 = r6.y
                int r7 = (int) r7
                r0 = r0[r7]
                double r7 = r6.x
                int r7 = (int) r7
                r0 = r0[r7]
                r7 = 1
                if (r0 == r7) goto L_0x0183
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r7 = r6.y
                int r7 = (int) r7
                r0 = r0[r7]
                double r7 = r6.x
                int r7 = (int) r7
                r0 = r0[r7]
                r7 = 2
                if (r0 == r7) goto L_0x0184
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.grid
                double r8 = r6.y
                int r8 = (int) r8
                r0 = r0[r8]
                double r8 = r6.x
                int r8 = (int) r8
                r9 = 6
                r0[r8] = r9
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.temp_points
                com.leartgjoni.app.pathfindingsimulator.GridView r8 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r8 = r8.i
                r0 = r0[r8]
                double r8 = r6.x
                int r8 = (int) r8
                r9 = 0
                r0[r9] = r8
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int[][] r0 = r0.temp_points
                com.leartgjoni.app.pathfindingsimulator.GridView r8 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r8 = r8.i
                r0 = r0[r8]
                double r8 = r6.y
                int r8 = (int) r8
                r9 = 1
                r0[r9] = r8
                com.leartgjoni.app.pathfindingsimulator.GridView r0 = com.leartgjoni.app.pathfindingsimulator.GridView.this
                int r8 = r0.i
                int r8 = r8 + r9
                r0.i = r8
                goto L_0x0185
            L_0x0183:
                r7 = 2
            L_0x0184:
                r9 = 1
            L_0x0185:
                r8 = 0
                java.lang.Void[] r0 = new java.lang.Void[r8]
                r1.publishProgress(r0)
                r10 = 1
                java.lang.Thread.sleep(r10)     // Catch:{ InterruptedException -> 0x0191 }
                goto L_0x0197
            L_0x0191:
                r0 = move-exception
                r12 = r0
                r0 = r12
                r0.printStackTrace()
            L_0x0197:
                com.leartgjoni.app.pathfindingsimulator.Graph.Vertex r0 = r6.parent
                goto L_0x0120
            L_0x019a:
                r16.onPostExecute()
                r0 = 0
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.leartgjoni.app.pathfindingsimulator.GridView.async.doInBackground(java.lang.Void[]):java.lang.Void");
        }

        /* access modifiers changed from: protected */
        public void onProgressUpdate(Void... values) {
            GridView.this.invalidate();
        }

        /* access modifiers changed from: protected */
        public void onPostExecute() {
            GridView.this.temp_coordinates = GridView.this.grid;
            GridView.this.understand_route_length(GridView.this.temp_coordinates);
            int[][] final_points = GridView.this.getpoints();
            GridView.this.Direction_angles = GridView.this.understand_angles(final_points);
            GridView.this.status = true;
        }
    }

    public int[][] getpoints() {
        int[][] final_points = (int[][]) Array.newInstance(int.class, new int[]{this.no_of_steps + 1, 2});
        Object newInstance = Array.newInstance(int.class, new int[]{this.no_of_steps + 1, 2});
        final_points[0][0] = this.stop[1];
        final_points[0][1] = this.stop[0];
        this.i = 0;
        while (this.i < this.no_of_steps) {
            this.j = 0;
            while (this.j <= 1) {
                final_points[this.i + 1][this.j] = this.temp_points[this.i][this.j];
                this.j++;
            }
            this.i++;
        }
        final_points[this.no_of_steps][0] = this.start[1];
        final_points[this.no_of_steps][1] = this.start[0];
        int[][] final_final_points = final_points;
        int[] iArr = new int[final_final_points.length];
        for (int row = 0; row < final_final_points.length / 2; row++) {
            int[] temp = final_final_points[(final_final_points.length - row) - 1];
            final_final_points[(final_final_points.length - row) - 1] = final_final_points[row];
            final_final_points[row] = temp;
        }
        return final_points;
    }
}
