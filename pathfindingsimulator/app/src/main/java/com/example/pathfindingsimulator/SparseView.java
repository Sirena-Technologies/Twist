package com.example.pathfindingsimulator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.AsyncTask;
import androidx.core.view.ViewCompat;  // ✅ Use this for ViewCompat
import android.view.InputDevice;       // ✅ Replaces InputDeviceCompat
import android.view.Menu;              // ✅ Use Menu instead of SupportMenu
import android.graphics.Color;

import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.example.pathfindingsimulator.Graph.Edge;
import com.example.pathfindingsimulator.Graph.Graph;
import com.example.pathfindingsimulator.Graph.Vertex;

public class SparseView extends View {
    async animationthread = new async();
    int animationtime = 500;
    int buttonClicked = 0;
    int counter = 0;
    int edgeReady = 0;
    Vertex edgeStart;
    Vertex edgeStop;
    Graph graph = new Graph();
    float height;
    Paint paint = new Paint();
    int rrezenode = 50;
    float start_x;
    float start_y;
    float stop_x;
    float stop_y;
    float width;

    public SparseView(Context context) {
        super(context);
        init((AttributeSet) null, 0);
    }

    public SparseView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(attrs, 0);
    }

    public SparseView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(attrs, defStyle);
    }

    public void init(AttributeSet attrs, int defStyle) {
        this.paint.setColor(ViewCompat.MEASURED_STATE_MASK);
        this.paint.setAntiAlias(true);
    }

    public void onDraw(Canvas canvas) {
        Canvas canvas2 = canvas;
        super.onDraw(canvas);
        int i = 0;
        while (true) {
            int i2 = i;
            if (i2 < this.graph.vertex.size()) {
                this.paint.setStyle(Paint.Style.FILL);
                Vertex v = this.graph.vertex.get(i2);
                if (v.x == ((double) this.start_x) && v.y == ((double) this.start_y)) {
                    this.paint.setColor(Color.parseColor("#FF5733")); // Example custom color

                }
                if (v.x == ((double) this.stop_x) && v.y == ((double) this.stop_y)) {
                    this.paint.setColor(-16711936);
                }
                canvas2.drawCircle((float) v.x, (float) v.y, (float) this.rrezenode, this.paint);
                this.paint.setColor(-1);
                this.paint.setTextSize(80.0f);
                canvas2.drawText("" + v.id, (float) v.x, (float) v.y, this.paint);
                Paint paint2 = this.paint;
                int i3 = ViewCompat.MEASURED_STATE_MASK;
                paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
                int j = 0;
                while (true) {
                    int j2 = j;
                    if (j2 >= this.graph.vertex.get(i2).edges.size()) {
                        break;
                    }
                    Vertex v1 = this.graph.vertex.get(i2);
                    Vertex v2 = v1.edges.get(j2).destination;
                    if (v1.edges.get(j2).isPath == 1) {
                        this.paint.setColor(InputDevice.SOURCE_ANY);
                    } else {
                        this.paint.setColor(i3);
                    }
                    this.paint.setStyle(Paint.Style.STROKE);
                    this.paint.setStrokeWidth(8.0f);
                    canvas.drawLine((float) v1.x, (float) v1.y, (float) v2.x, (float) v2.y, this.paint);
                    this.paint.setColor(i3);
                    this.paint.setTextSize(30.0f);
                    this.paint.setStrokeWidth(2.0f);
                    canvas2.drawText("" + String.format("%.2f", new Object[]{Double.valueOf(v1.edges.get(j2).weight)}), ((float) (v1.x + v2.x)) / 2.0f, 40.0f + (((float) (v1.y + v2.y)) / 2.0f), this.paint);
                    j = j2 + 1;
                    i3 = ViewCompat.MEASURED_STATE_MASK;
                }
                i = i2 + 1;
            } else {
                return;
            }
        }
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        Vertex v;
        if (motionEvent.getAction() == 0) {
            if (this.buttonClicked == 1) {
                if (!kontrollPike(motionEvent.getX(), motionEvent.getY())) {
                    this.graph.addVertex(this.counter, (double) motionEvent.getX(), (double) motionEvent.getY());
                    this.start_x = motionEvent.getX();
                    this.start_y = motionEvent.getY();
                    this.counter++;
                    this.buttonClicked = 0;
                    invalidate();
                }
            } else if (this.buttonClicked == 2) {
                if (!kontrollPike(motionEvent.getX(), motionEvent.getY())) {
                    this.graph.addVertex(this.counter, (double) motionEvent.getX(), (double) motionEvent.getY());
                    this.stop_x = motionEvent.getX();
                    this.stop_y = motionEvent.getY();
                    this.counter++;
                    this.buttonClicked = 0;
                    invalidate();
                }
            } else if (this.buttonClicked == 3) {
                if (!kontrollPike(motionEvent.getX(), motionEvent.getY())) {
                    this.graph.addVertex(this.counter, (double) motionEvent.getX(), (double) motionEvent.getY());
                    this.counter++;
                    this.buttonClicked = 0;
                    invalidate();
                }
            } else if (this.buttonClicked == 4) {
                Vertex v2 = getVertex(motionEvent.getX(), motionEvent.getY());
                if (v2 != null) {
                    this.edgeStart = v2;
                    this.buttonClicked = 5;
                }
            } else if (this.buttonClicked == 5 && (v = getVertex(motionEvent.getX(), motionEvent.getY())) != null) {
                this.edgeStop = v;
                this.edgeReady = 1;
            }
        }
        return true;
    }

    public boolean kontrollPike(float x, float y) {
        for (int i = 0; i < this.graph.vertex.size(); i++) {
            Vertex v = this.graph.vertex.get(i);
            double d = (double) x;
            double d2 = v.x;
            Double.isNaN(d);
            double d3 = d - d2;
            double d4 = (double) x;
            double d5 = v.x;
            Double.isNaN(d4);
            double d6 = d3 * (d4 - d5);
            double d7 = (double) y;
            double d8 = v.y;
            Double.isNaN(d7);
            double d9 = d7 - d8;
            double d10 = (double) y;
            double d11 = v.y;
            Double.isNaN(d10);
            if (Math.sqrt(d6 + (d9 * (d10 - d11))) < ((double) (this.rrezenode * 2))) {
                return true;
            }
        }
        return false;
    }

    public Vertex getVertex(float x, float y) {
        for (int i = 0; i < this.graph.vertex.size(); i++) {
            Vertex v = this.graph.vertex.get(i);
            double d = (double) x;
            double d2 = v.x;
            Double.isNaN(d);
            double d3 = d - d2;
            double d4 = (double) x;
            double d5 = v.x;
            Double.isNaN(d4);
            double d6 = d3 * (d4 - d5);
            double d7 = (double) y;
            double d8 = v.y;
            Double.isNaN(d7);
            double d9 = d7 - d8;
            double d10 = (double) y;
            double d11 = v.y;
            Double.isNaN(d10);
            if (Math.sqrt(d6 + (d9 * (d10 - d11))) <= ((double) this.rrezenode)) {
                return v;
            }
        }
        return null;
    }

    public Graph freeGraph() {
        for (int i = 0; i < this.graph.vertex.size(); i++) {
            Vertex current = this.graph.vertex.get(i);
            current.parent = null;
            current.d_value = Double.POSITIVE_INFINITY;
            current.discovered = false;
            current.h_value = 0.0d;
            current.f_value = Double.POSITIVE_INFINITY;
            for (int j = 0; j < current.edges.size(); j++) {
                current.edges.get(j).isPath = 0;
            }
        }
        return this.graph;
    }

    public String Dijkstra() {
        System.gc();
        if (this.graph.vertex.size() == 0) {
            return "You have not created a graph yet";
        }
        this.graph = freeGraph();
        if (this.graph.getV((double) this.stop_x, (double) this.stop_y) == null) {
            return "You have not specified the destination node yet";
        }
        String text = this.graph.Dijkstra(this.graph.getV((double) this.start_x, (double) this.start_y), this.graph.getV((double) this.stop_x, (double) this.stop_y));
        this.animationthread = new async();
        this.animationthread.execute(new Void[0]);
        invalidate();
        return text;
    }

    public String Astar() {
        System.gc();
        if (this.graph.vertex.size() == 0) {
            return "You have not created a graph yet";
        }
        this.graph = freeGraph();
        if (this.graph.getV((double) this.stop_x, (double) this.stop_y) == null) {
            return "You have not specified the destination node yet";
        }
        String text = this.graph.Astar(this.graph.getV((double) this.start_x, (double) this.start_y), this.graph.getV((double) this.stop_x, (double) this.stop_y));
        this.animationthread = new async();
        this.animationthread.execute(new Void[0]);
        invalidate();
        return text;
    }

    public class async extends AsyncTask<Void, Void, Void> {
        public async() {
        }

        /* access modifiers changed from: protected */
        public Void doInBackground(Void... params) {
            Vertex current = SparseView.this.graph.getV((double) SparseView.this.stop_x, (double) SparseView.this.stop_y);
            if (current.parent == null) {
                return null;
            }
            while (current != SparseView.this.graph.getV((double) SparseView.this.start_x, (double) SparseView.this.start_y) && !isCancelled()) {
                Vertex parent = current.parent;
                for (int i = 0; i < current.edges.size(); i++) {
                    Edge current_edge = current.edges.get(i);
                    if (current_edge.destination == parent) {
                        current_edge.isPath = 1;
                        for (int j = 0; j < parent.edges.size(); j++) {
                            if (parent.edges.get(j).destination == current) {
                                parent.edges.get(j).isPath = 1;
                            }
                        }
                    }
                }
                current = parent;
            }
            return null;
        }
    }
}
